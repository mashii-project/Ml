package com.bytedance.hades.downloader.impl;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.hades.downloader.impl.monitor.DownloadMonitor;
import com.bytedance.hades.downloader.impl.okhttp.HadesHttpDnsDepend;
import com.bytedance.hades.downloader.impl.okhttp.URLRealConnection;
import com.bytedance.hades.downloader.impl.service.DefaultDownloadServiceHandler;
import com.bytedance.hades.downloader.impl.service.IDownloadServiceHandler;
import com.bytedance.hades.downloader.impl.settings.DownloadSetting;
import com.bytedance.hades.downloader.impl.settings.DownloadSettingKeys;
import com.bytedance.ttgame.downloader.impl.thread.DefaultThreadFactory;
import com.bytedancehttpdns.httpdns.DnsResult;
import com.bytedancehttpdns.httpdns.DnsTaskInfo;
import com.bytedancehttpdns.httpdns.HttpDns;
import com.bytedancehttpdns.httpdns.Source;
import com.ss.android.common.applog.AppLog;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class DownloadComponentManager {
    private static final int HTTPDNS_CLOUD_CLOSE = -1;
    private static final String HTTPDNS_HOST_CN = "dig#bdurl#net";
    private static final String HTTPDNS_HOST_CN_BACKUP = "dig#zjurl#cn";
    private static final String HTTPDNS_HOST_OVERSEA = "34#102#215#99";
    private static final int HTTPDNS_RESULT_EMPTY = -2;
    private static final int HTTPDNS_RESULT_ERROR = -3;
    private static final String TAG = "Hades-J-DownloadComMan";
    private static volatile Context appContext;
    private static volatile ExecutorService cpuThreadExecutor;
    private static volatile IDownloadServiceHandler downloadServiceHandler;
    private static final int fixedCPUPoolSize = Runtime.getRuntime().availableProcessors() + 1;
    private static final int fixedIOPoolSize = (Runtime.getRuntime().availableProcessors() * 2) + 1;
    private static volatile ExecutorService ioThreadExecutor;
    private static volatile OkHttpClient sOkHttpClient;

    public static synchronized void setAppContext(Context context) {
        synchronized (DownloadComponentManager.class) {
            if (context != null) {
                if (appContext == null) {
                    appContext = context.getApplicationContext();
                }
            }
        }
    }

    public static synchronized Context getAppContext() {
        Context context;
        synchronized (DownloadComponentManager.class) {
            context = appContext;
        }
        return context;
    }

    public static IDownloadServiceHandler getDownloadServiceHandler() {
        if (downloadServiceHandler == null) {
            synchronized (DownloadComponentManager.class) {
                if (downloadServiceHandler == null) {
                    downloadServiceHandler = new DefaultDownloadServiceHandler();
                }
            }
        }
        return downloadServiceHandler;
    }

    public static ExecutorService getCPUThreadExecutor() {
        if (cpuThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                if (cpuThreadExecutor == null) {
                    int i = fixedCPUPoolSize;
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("HADES-CPU-J", true));
                    try {
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    cpuThreadExecutor = threadPoolExecutor;
                }
            }
        }
        return cpuThreadExecutor;
    }

    public static ExecutorService getIOThreadExecutor() {
        if (ioThreadExecutor == null) {
            synchronized (DownloadComponentManager.class) {
                int i = fixedIOPoolSize;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("Hades-IO-J", true));
                try {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                ioThreadExecutor = threadPoolExecutor;
            }
        }
        return ioThreadExecutor;
    }

    public static OkHttpClient getDownloadClient() {
        return sOkHttpClient;
    }

    public static void createDownloadClient(int i, int i2) {
        if (Build.VERSION.SDK_INT <= 19) {
            Log.w(TAG, "Build.VERSION.SDK_INT <= 19, use HttpURLConnection instead of OKHttp");
            URLRealConnection.setTimeout(i, i2);
            return;
        }
        if (sOkHttpClient == null) {
            synchronized (DownloadComponentManager.class) {
                if (sOkHttpClient == null) {
                    if (DownloaderImpl.getInstance().getServerRegion() == 0) {
                        HttpDns.getService().setHttpDnsDomain(HTTPDNS_HOST_CN.replace('#', '.'));
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(HTTPDNS_HOST_CN_BACKUP.replace('#', '.'));
                        HttpDns.getService().setHttpDnsBackupDomainList(arrayList);
                    } else {
                        HttpDns.getService().setHttpDnsDomain(HTTPDNS_HOST_OVERSEA.replace('#', '.'));
                    }
                    HttpDns.getService().setHttpDnsDepend(new HadesHttpDnsDepend(appContext));
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    builder.connectTimeout(i, TimeUnit.MILLISECONDS).readTimeout(i2, TimeUnit.MILLISECONDS).followRedirects(true).retryOnConnectionFailure(true).protocols(Collections.singletonList(Protocol.HTTP_1_1)).addNetworkInterceptor(new Interceptor() { // from class: com.bytedance.hades.downloader.impl.DownloadComponentManager.2
                        @Override // okhttp3.Interceptor
                        public Response intercept(Interceptor.Chain chain) throws IOException {
                            Response proceed = chain.proceed(chain.request());
                            try {
                                Connection connection = chain.connection();
                                if (connection != null) {
                                    InetSocketAddress socketAddress = connection.route().socketAddress();
                                    String hostAddress = socketAddress.getAddress().getHostAddress();
                                    int port = socketAddress.getPort();
                                    return proceed.newBuilder().addHeader("x-net-info.remoteaddr", hostAddress + ":" + port).build();
                                }
                            } catch (Throwable unused) {
                            }
                            return proceed;
                        }
                    }).dns(new Dns() { // from class: com.bytedance.hades.downloader.impl.DownloadComponentManager.1
                        /* JADX WARN: Can't wrap try/catch for region: R(13:126|(2:128|(6:130|(2:133|131)|134|135|(2:138|136)|139)(8:176|(1:178)|179|(1:181)|182|183|(3:186|187|184)|188))(7:189|190|(2:193|191)|194|195|(2:198|196)|199)|(13:147|148|(5:151|152|153|154|149)|170|171|157|(2:160|158)|161|162|163|164|165|166)|175|156|157|(1:158)|161|162|163|164|165|166) */
                        /* JADX WARN: Can't wrap try/catch for region: R(14:211|212|66|(14:68|70|75|76|(1:77)|106|107|88|(0)|95|96|97|98|99)|111|105|87|88|(0)|95|96|97|98|99) */
                        /* JADX WARN: Can't wrap try/catch for region: R(21:1|2|3|(1:5)(1:244)|6|7|(4:8|9|(3:11|(27:112|113|(2:229|230)|115|116|117|118|119|120|121|122|123|124|125|126|(2:128|(6:130|(2:133|131)|134|135|(2:138|136)|139)(8:176|(1:178)|179|(1:181)|182|183|(3:186|187|184)|188))(7:189|190|(2:193|191)|194|195|(2:198|196)|199)|(13:147|148|(5:151|152|153|154|149)|170|171|157|(2:160|158)|161|162|163|164|165|166)|175|156|157|(1:158)|161|162|163|164|165|166)|13)(1:239)|14)|15|16|(12:25|26|(8:29|30|31|32|33|34|35|27)|57|58|38|(3:40|(2:43|41)|44)|45|46|47|48|49)|62|56|37|38|(0)|45|46|47|48|49|(1:(0))) */
                        /* JADX WARN: Code restructure failed: missing block: B:101:0x052a, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:102:0x052b, code lost:
                        
                            r0.printStackTrace();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:168:0x023e, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:169:0x023f, code lost:
                        
                            r0.printStackTrace();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:231:0x0059, code lost:
                        
                            if (r5.ipv6List.isEmpty() == false) goto L20;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:52:0x03f9, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:53:0x03fa, code lost:
                        
                            r0.printStackTrace();
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:160:0x01ee A[LOOP:7: B:158:0x01e8->B:160:0x01ee, LOOP_END] */
                        /* JADX WARN: Removed duplicated region for block: B:18:0x0333  */
                        /* JADX WARN: Removed duplicated region for block: B:29:0x035a A[Catch: JSONException -> 0x0396, TRY_LEAVE, TryCatch #16 {JSONException -> 0x0396, blocks: (B:26:0x0349, B:27:0x0354, B:29:0x035a), top: B:25:0x0349 }] */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x03a4  */
                        /* JADX WARN: Removed duplicated region for block: B:79:0x048f A[Catch: JSONException -> 0x04c8, TRY_LEAVE, TryCatch #2 {JSONException -> 0x04c8, blocks: (B:76:0x047e, B:77:0x0489, B:79:0x048f), top: B:75:0x047e }] */
                        /* JADX WARN: Removed duplicated region for block: B:90:0x04d5  */
                        @Override // okhttp3.Dns
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public List<InetAddress> lookup(String str) throws UnknownHostException {
                            String str2;
                            String str3;
                            String str4;
                            String str5;
                            String str6;
                            String str7;
                            String str8;
                            String str9;
                            ArrayList arrayList2;
                            long j;
                            int i3;
                            String str10;
                            String str11;
                            String str12;
                            String str13;
                            DnsResult dnsResult;
                            long j2;
                            long j3;
                            Throwable th;
                            String str14;
                            int i4;
                            String str15;
                            int i5;
                            String str16;
                            String str17;
                            int i6;
                            DnsResult dnsResult2;
                            long j4;
                            long j5;
                            int i7;
                            String th2;
                            String str18;
                            int i8;
                            String str19;
                            Iterator<DnsTaskInfo> it;
                            List<InetAddress> lookup;
                            String str20;
                            String str21;
                            String str22;
                            String str23;
                            Iterator<DnsTaskInfo> it2;
                            String str24;
                            String str25;
                            String str26;
                            Object obj;
                            int i9;
                            long j6;
                            long j7;
                            ArrayList arrayList3;
                            String str27;
                            String str28;
                            String str29;
                            Iterator it3;
                            String str30 = "err_code";
                            String str31 = "source";
                            ArrayList arrayList4 = null;
                            long j8 = 0;
                            try {
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = "";
                                str3 = "task_info";
                                str4 = "ttl";
                                str5 = "rtt";
                                str6 = "source";
                                str7 = "err_msg";
                                str8 = "err_code";
                                str9 = "download_http_dns";
                            }
                            try {
                                try {
                                    int optInt = DownloadSetting.getInstance().optInt(DownloadSettingKeys.HTTPDNS_STRATEGY, DownloaderImpl.getInstance().getServerRegion() == 0 ? 0 : 1);
                                    if (optInt != 0) {
                                        DnsResult httpDnsResultForHostSyncBlock = HttpDns.getService().getHttpDnsResultForHostSyncBlock(str);
                                        if (httpDnsResultForHostSyncBlock != 0) {
                                            try {
                                                if (httpDnsResultForHostSyncBlock.ipv4List.isEmpty()) {
                                                    try {
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        arrayList2 = null;
                                                        i3 = -1;
                                                        arrayList4 = httpDnsResultForHostSyncBlock;
                                                        str5 = "rtt";
                                                        str6 = "source";
                                                        str7 = "err_msg";
                                                        str8 = "err_code";
                                                        str9 = "download_http_dns";
                                                        j = 0;
                                                        str2 = "";
                                                        str3 = "task_info";
                                                        str4 = "ttl";
                                                        try {
                                                            th.printStackTrace();
                                                        } catch (Throwable th5) {
                                                            String str32 = str7;
                                                            str10 = str3;
                                                            str11 = str32;
                                                            String str33 = str4;
                                                            str12 = str5;
                                                            String str34 = str9;
                                                            str13 = str33;
                                                            dnsResult = arrayList4;
                                                            j2 = j8;
                                                            j3 = j;
                                                            th = th5;
                                                            str14 = str34;
                                                            i4 = i3;
                                                            str15 = str2;
                                                            i5 = 0;
                                                        }
                                                        try {
                                                            str16 = str5;
                                                            str13 = str4;
                                                            str17 = str9;
                                                            i6 = i3;
                                                            dnsResult2 = arrayList4;
                                                            j4 = j8;
                                                            j5 = j;
                                                            arrayList4 = arrayList2;
                                                            i7 = -3;
                                                            th2 = th.toString();
                                                            lookup = Dns.SYSTEM.lookup(str);
                                                            if (dnsResult2 != 0) {
                                                            }
                                                            str20 = str3;
                                                            str21 = str7;
                                                            str22 = th2;
                                                            str23 = str2;
                                                            StringBuilder sb = new StringBuilder();
                                                            if (lookup != null) {
                                                            }
                                                            JSONObject jSONObject = new JSONObject();
                                                            jSONObject.put("host_name", str);
                                                            jSONObject.put("ip_list", sb.toString());
                                                            jSONObject.put(str6, i6);
                                                            jSONObject.put(str8, i7);
                                                            jSONObject.put(str21, str22);
                                                            jSONObject.put(str20, str23);
                                                            jSONObject.put(str16, j4);
                                                            jSONObject.put(str13, j5);
                                                            DownloadMonitor.onEvent(str17, jSONObject);
                                                            return lookup;
                                                        } catch (Throwable th6) {
                                                            String str35 = str7;
                                                            str10 = str3;
                                                            str11 = str35;
                                                            String str36 = str4;
                                                            str12 = str5;
                                                            String str37 = str9;
                                                            str13 = str36;
                                                            dnsResult = arrayList4;
                                                            j2 = j8;
                                                            j3 = j;
                                                            th = th6;
                                                            str14 = str37;
                                                            i4 = i3;
                                                            str15 = str2;
                                                            i5 = -3;
                                                            String str38 = str12;
                                                            if (dnsResult != 0) {
                                                                try {
                                                                    JSONArray jSONArray = new JSONArray();
                                                                    it = dnsResult.taskInfoList.iterator();
                                                                    while (it.hasNext()) {
                                                                    }
                                                                    str18 = str10;
                                                                    i8 = i5;
                                                                    str19 = jSONArray.toString();
                                                                } catch (JSONException unused) {
                                                                    str18 = str10;
                                                                    i8 = i5;
                                                                    str19 = str2;
                                                                    StringBuilder sb2 = new StringBuilder();
                                                                    if (arrayList2 != null) {
                                                                    }
                                                                    JSONObject jSONObject2 = new JSONObject();
                                                                    jSONObject2.put("host_name", str);
                                                                    jSONObject2.put("ip_list", sb2.toString());
                                                                    jSONObject2.put(str6, i4);
                                                                    jSONObject2.put(str8, i8);
                                                                    jSONObject2.put(str11, str15);
                                                                    jSONObject2.put(str18, str19);
                                                                    jSONObject2.put(str38, j2);
                                                                    jSONObject2.put(str13, j3);
                                                                    DownloadMonitor.onEvent(str14, jSONObject2);
                                                                    throw th;
                                                                }
                                                                StringBuilder sb22 = new StringBuilder();
                                                                if (arrayList2 != null) {
                                                                }
                                                                JSONObject jSONObject22 = new JSONObject();
                                                                jSONObject22.put("host_name", str);
                                                                jSONObject22.put("ip_list", sb22.toString());
                                                                jSONObject22.put(str6, i4);
                                                                jSONObject22.put(str8, i8);
                                                                jSONObject22.put(str11, str15);
                                                                jSONObject22.put(str18, str19);
                                                                jSONObject22.put(str38, j2);
                                                                jSONObject22.put(str13, j3);
                                                                DownloadMonitor.onEvent(str14, jSONObject22);
                                                                throw th;
                                                            }
                                                            str18 = str10;
                                                            i8 = i5;
                                                            str19 = str2;
                                                            StringBuilder sb222 = new StringBuilder();
                                                            if (arrayList2 != null) {
                                                            }
                                                            JSONObject jSONObject222 = new JSONObject();
                                                            jSONObject222.put("host_name", str);
                                                            jSONObject222.put("ip_list", sb222.toString());
                                                            jSONObject222.put(str6, i4);
                                                            jSONObject222.put(str8, i8);
                                                            jSONObject222.put(str11, str15);
                                                            jSONObject222.put(str18, str19);
                                                            jSONObject222.put(str38, j2);
                                                            jSONObject222.put(str13, j3);
                                                            DownloadMonitor.onEvent(str14, jSONObject222);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                i3 = httpDnsResultForHostSyncBlock.source.ordinal();
                                                try {
                                                    j6 = httpDnsResultForHostSyncBlock.rtt;
                                                    try {
                                                        j8 = httpDnsResultForHostSyncBlock.ttl;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        str8 = "err_code";
                                                        str9 = "download_http_dns";
                                                        str4 = "ttl";
                                                        j7 = j6;
                                                        str2 = "";
                                                        str3 = "task_info";
                                                        arrayList3 = httpDnsResultForHostSyncBlock;
                                                        str5 = "rtt";
                                                        str6 = "source";
                                                        str7 = "err_msg";
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    str8 = "err_code";
                                                    str9 = "download_http_dns";
                                                    str4 = "ttl";
                                                    str2 = "";
                                                    str3 = "task_info";
                                                    str5 = "rtt";
                                                    str6 = "source";
                                                    str7 = "err_msg";
                                                    arrayList2 = null;
                                                    j = 0;
                                                    arrayList4 = httpDnsResultForHostSyncBlock;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                str5 = "rtt";
                                                str6 = "source";
                                                str7 = "err_msg";
                                                str8 = "err_code";
                                                str9 = "download_http_dns";
                                                str2 = "";
                                                str3 = "task_info";
                                                str4 = "ttl";
                                                arrayList2 = null;
                                                j = 0;
                                                arrayList4 = httpDnsResultForHostSyncBlock;
                                                i3 = -1;
                                                th.printStackTrace();
                                                str16 = str5;
                                                str13 = str4;
                                                str17 = str9;
                                                i6 = i3;
                                                dnsResult2 = arrayList4;
                                                j4 = j8;
                                                j5 = j;
                                                arrayList4 = arrayList2;
                                                i7 = -3;
                                                th2 = th.toString();
                                                lookup = Dns.SYSTEM.lookup(str);
                                                if (dnsResult2 != 0) {
                                                }
                                                str20 = str3;
                                                str21 = str7;
                                                str22 = th2;
                                                str23 = str2;
                                                StringBuilder sb3 = new StringBuilder();
                                                if (lookup != null) {
                                                }
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("host_name", str);
                                                jSONObject3.put("ip_list", sb3.toString());
                                                jSONObject3.put(str6, i6);
                                                jSONObject3.put(str8, i7);
                                                jSONObject3.put(str21, str22);
                                                jSONObject3.put(str20, str23);
                                                jSONObject3.put(str16, j4);
                                                jSONObject3.put(str13, j5);
                                                DownloadMonitor.onEvent(str17, jSONObject3);
                                                return lookup;
                                            }
                                            try {
                                                ArrayList arrayList5 = new ArrayList(httpDnsResultForHostSyncBlock.ipv4List.size() + httpDnsResultForHostSyncBlock.ipv6List.size());
                                                try {
                                                    if (optInt == 2) {
                                                        try {
                                                            Iterator<String> it4 = httpDnsResultForHostSyncBlock.ipv6List.iterator();
                                                            while (it4.hasNext()) {
                                                                arrayList5.add(InetAddress.getByName(it4.next()));
                                                            }
                                                            Iterator<String> it5 = httpDnsResultForHostSyncBlock.ipv4List.iterator();
                                                            while (it5.hasNext()) {
                                                                arrayList5.add(InetAddress.getByName(it5.next()));
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            str8 = "err_code";
                                                            str6 = "source";
                                                            str9 = "download_http_dns";
                                                            str7 = "err_msg";
                                                            j7 = j6;
                                                            arrayList2 = arrayList5;
                                                            str4 = "ttl";
                                                            str2 = "";
                                                            str3 = "task_info";
                                                            arrayList3 = httpDnsResultForHostSyncBlock;
                                                            str5 = "rtt";
                                                            arrayList4 = arrayList3;
                                                            long j9 = j8;
                                                            j8 = j7;
                                                            j = j9;
                                                            th.printStackTrace();
                                                            str16 = str5;
                                                            str13 = str4;
                                                            str17 = str9;
                                                            i6 = i3;
                                                            dnsResult2 = arrayList4;
                                                            j4 = j8;
                                                            j5 = j;
                                                            arrayList4 = arrayList2;
                                                            i7 = -3;
                                                            th2 = th.toString();
                                                            lookup = Dns.SYSTEM.lookup(str);
                                                            if (dnsResult2 != 0) {
                                                                try {
                                                                    JSONArray jSONArray2 = new JSONArray();
                                                                    it2 = dnsResult2.taskInfoList.iterator();
                                                                    while (it2.hasNext()) {
                                                                    }
                                                                    str20 = str3;
                                                                    str21 = str7;
                                                                    str22 = th2;
                                                                    str23 = jSONArray2.toString();
                                                                } catch (JSONException unused2) {
                                                                }
                                                                StringBuilder sb32 = new StringBuilder();
                                                                if (lookup != null) {
                                                                }
                                                                JSONObject jSONObject32 = new JSONObject();
                                                                jSONObject32.put("host_name", str);
                                                                jSONObject32.put("ip_list", sb32.toString());
                                                                jSONObject32.put(str6, i6);
                                                                jSONObject32.put(str8, i7);
                                                                jSONObject32.put(str21, str22);
                                                                jSONObject32.put(str20, str23);
                                                                jSONObject32.put(str16, j4);
                                                                jSONObject32.put(str13, j5);
                                                                DownloadMonitor.onEvent(str17, jSONObject32);
                                                                return lookup;
                                                            }
                                                            str20 = str3;
                                                            str21 = str7;
                                                            str22 = th2;
                                                            str23 = str2;
                                                            StringBuilder sb322 = new StringBuilder();
                                                            if (lookup != null) {
                                                            }
                                                            JSONObject jSONObject322 = new JSONObject();
                                                            jSONObject322.put("host_name", str);
                                                            jSONObject322.put("ip_list", sb322.toString());
                                                            jSONObject322.put(str6, i6);
                                                            jSONObject322.put(str8, i7);
                                                            jSONObject322.put(str21, str22);
                                                            jSONObject322.put(str20, str23);
                                                            jSONObject322.put(str16, j4);
                                                            jSONObject322.put(str13, j5);
                                                            DownloadMonitor.onEvent(str17, jSONObject322);
                                                            return lookup;
                                                        }
                                                    } else if (optInt == 3) {
                                                        int size = httpDnsResultForHostSyncBlock.ipv6List.size();
                                                        List<String> list = httpDnsResultForHostSyncBlock.ipv4List;
                                                        if (httpDnsResultForHostSyncBlock.ipv4List.size() < size) {
                                                            size = httpDnsResultForHostSyncBlock.ipv4List.size();
                                                            list = httpDnsResultForHostSyncBlock.ipv6List;
                                                        }
                                                        int i10 = 0;
                                                        while (i10 < size) {
                                                            arrayList5.add(InetAddress.getByName(httpDnsResultForHostSyncBlock.ipv6List.get(i10)));
                                                            arrayList5.add(InetAddress.getByName(httpDnsResultForHostSyncBlock.ipv4List.get(i10)));
                                                            i10++;
                                                            size = size;
                                                        }
                                                        for (int i11 = size; i11 < list.size(); i11++) {
                                                            arrayList5.add(InetAddress.getByName(list.get(i11)));
                                                        }
                                                    } else {
                                                        Iterator<String> it6 = httpDnsResultForHostSyncBlock.ipv4List.iterator();
                                                        while (it6.hasNext()) {
                                                            arrayList5.add(InetAddress.getByName(it6.next()));
                                                        }
                                                        Iterator<String> it7 = httpDnsResultForHostSyncBlock.ipv6List.iterator();
                                                        while (it7.hasNext()) {
                                                            arrayList5.add(InetAddress.getByName(it7.next()));
                                                        }
                                                    }
                                                    if (httpDnsResultForHostSyncBlock != 0 && httpDnsResultForHostSyncBlock.taskInfoList != null && !httpDnsResultForHostSyncBlock.taskInfoList.isEmpty() && i3 >= Source.LOCALDNS_REQUEST.ordinal()) {
                                                        try {
                                                            JSONArray jSONArray3 = new JSONArray();
                                                            Iterator<DnsTaskInfo> it8 = httpDnsResultForHostSyncBlock.taskInfoList.iterator();
                                                            while (it8.hasNext()) {
                                                                DnsTaskInfo next = it8.next();
                                                                JSONObject jSONObject4 = new JSONObject();
                                                                Iterator<DnsTaskInfo> it9 = it8;
                                                                jSONObject4.put("netError", next.getNetError());
                                                                str27 = str30;
                                                                str28 = str31;
                                                                try {
                                                                    jSONObject4.put(AppLog.KEY_DURATION, next.getDuration());
                                                                    jSONObject4.put("type", next.getType());
                                                                    jSONArray3.put(jSONObject4);
                                                                    it8 = it9;
                                                                    str30 = str27;
                                                                    str31 = str28;
                                                                } catch (JSONException unused3) {
                                                                }
                                                            }
                                                            str27 = str30;
                                                            str28 = str31;
                                                            str29 = jSONArray3.toString();
                                                        } catch (JSONException unused4) {
                                                        }
                                                        StringBuilder sb4 = new StringBuilder();
                                                        it3 = arrayList5.iterator();
                                                        while (it3.hasNext()) {
                                                            sb4.append(((InetAddress) it3.next()).getHostAddress() + ";");
                                                        }
                                                        JSONObject jSONObject5 = new JSONObject();
                                                        jSONObject5.put("host_name", str);
                                                        jSONObject5.put("ip_list", sb4.toString());
                                                        jSONObject5.put(str28, i3);
                                                        jSONObject5.put(str27, 0);
                                                        jSONObject5.put("err_msg", "");
                                                        jSONObject5.put("task_info", str29);
                                                        jSONObject5.put("rtt", j6);
                                                        jSONObject5.put("ttl", j8);
                                                        DownloadMonitor.onEvent("download_http_dns", jSONObject5);
                                                        return arrayList5;
                                                    }
                                                    str27 = str30;
                                                    str28 = str31;
                                                    str29 = "";
                                                    StringBuilder sb42 = new StringBuilder();
                                                    it3 = arrayList5.iterator();
                                                    while (it3.hasNext()) {
                                                    }
                                                    JSONObject jSONObject52 = new JSONObject();
                                                    jSONObject52.put("host_name", str);
                                                    jSONObject52.put("ip_list", sb42.toString());
                                                    jSONObject52.put(str28, i3);
                                                    jSONObject52.put(str27, 0);
                                                    jSONObject52.put("err_msg", "");
                                                    jSONObject52.put("task_info", str29);
                                                    jSONObject52.put("rtt", j6);
                                                    jSONObject52.put("ttl", j8);
                                                    DownloadMonitor.onEvent("download_http_dns", jSONObject52);
                                                    return arrayList5;
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    arrayList4 = httpDnsResultForHostSyncBlock;
                                                    str8 = "err_code";
                                                    str6 = "source";
                                                    str9 = "download_http_dns";
                                                    str7 = "err_msg";
                                                    str5 = "rtt";
                                                    arrayList2 = arrayList5;
                                                    j = j8;
                                                    str4 = "ttl";
                                                    j8 = j6;
                                                    str2 = "";
                                                    str3 = "task_info";
                                                    th.printStackTrace();
                                                    str16 = str5;
                                                    str13 = str4;
                                                    str17 = str9;
                                                    i6 = i3;
                                                    dnsResult2 = arrayList4;
                                                    j4 = j8;
                                                    j5 = j;
                                                    arrayList4 = arrayList2;
                                                    i7 = -3;
                                                    th2 = th.toString();
                                                    lookup = Dns.SYSTEM.lookup(str);
                                                    if (dnsResult2 != 0) {
                                                    }
                                                    str20 = str3;
                                                    str21 = str7;
                                                    str22 = th2;
                                                    str23 = str2;
                                                    StringBuilder sb3222 = new StringBuilder();
                                                    if (lookup != null) {
                                                    }
                                                    JSONObject jSONObject3222 = new JSONObject();
                                                    jSONObject3222.put("host_name", str);
                                                    jSONObject3222.put("ip_list", sb3222.toString());
                                                    jSONObject3222.put(str6, i6);
                                                    jSONObject3222.put(str8, i7);
                                                    jSONObject3222.put(str21, str22);
                                                    jSONObject3222.put(str20, str23);
                                                    jSONObject3222.put(str16, j4);
                                                    jSONObject3222.put(str13, j5);
                                                    DownloadMonitor.onEvent(str17, jSONObject3222);
                                                    return lookup;
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                                str8 = "err_code";
                                                str6 = "source";
                                                str9 = "download_http_dns";
                                                str4 = "ttl";
                                                str7 = "err_msg";
                                                j7 = j6;
                                                str2 = "";
                                                str3 = "task_info";
                                                arrayList3 = httpDnsResultForHostSyncBlock;
                                                str5 = "rtt";
                                                arrayList2 = null;
                                                arrayList4 = arrayList3;
                                                long j92 = j8;
                                                j8 = j7;
                                                j = j92;
                                                th.printStackTrace();
                                                str16 = str5;
                                                str13 = str4;
                                                str17 = str9;
                                                i6 = i3;
                                                dnsResult2 = arrayList4;
                                                j4 = j8;
                                                j5 = j;
                                                arrayList4 = arrayList2;
                                                i7 = -3;
                                                th2 = th.toString();
                                                lookup = Dns.SYSTEM.lookup(str);
                                                if (dnsResult2 != 0) {
                                                }
                                                str20 = str3;
                                                str21 = str7;
                                                str22 = th2;
                                                str23 = str2;
                                                StringBuilder sb32222 = new StringBuilder();
                                                if (lookup != null) {
                                                }
                                                JSONObject jSONObject32222 = new JSONObject();
                                                jSONObject32222.put("host_name", str);
                                                jSONObject32222.put("ip_list", sb32222.toString());
                                                jSONObject32222.put(str6, i6);
                                                jSONObject32222.put(str8, i7);
                                                jSONObject32222.put(str21, str22);
                                                jSONObject32222.put(str20, str23);
                                                jSONObject32222.put(str16, j4);
                                                jSONObject32222.put(str13, j5);
                                                DownloadMonitor.onEvent(str17, jSONObject32222);
                                                return lookup;
                                            }
                                        }
                                        obj = httpDnsResultForHostSyncBlock;
                                        str24 = "rtt";
                                        str6 = "source";
                                        str7 = "err_msg";
                                        str8 = "err_code";
                                        str25 = "download_http_dns";
                                        str2 = "";
                                        str3 = "task_info";
                                        str26 = "ttl";
                                        i9 = -2;
                                    } else {
                                        str24 = "rtt";
                                        str6 = "source";
                                        str7 = "err_msg";
                                        str8 = "err_code";
                                        str25 = "download_http_dns";
                                        str2 = "";
                                        str3 = "task_info";
                                        str26 = "ttl";
                                        obj = null;
                                        i9 = -1;
                                    }
                                    str16 = str24;
                                    str13 = str26;
                                    j4 = 0;
                                    j5 = 0;
                                    th2 = str2;
                                    dnsResult2 = obj;
                                    i6 = -1;
                                    str17 = str25;
                                    i7 = i9;
                                } catch (Throwable th13) {
                                    th = th13;
                                    str5 = "rtt";
                                    str6 = "source";
                                    str7 = "err_msg";
                                    str8 = "err_code";
                                    str9 = "download_http_dns";
                                    str2 = "";
                                    str3 = "task_info";
                                    str4 = "ttl";
                                    arrayList2 = null;
                                    j = 0;
                                    i3 = -1;
                                    th.printStackTrace();
                                    str16 = str5;
                                    str13 = str4;
                                    str17 = str9;
                                    i6 = i3;
                                    dnsResult2 = arrayList4;
                                    j4 = j8;
                                    j5 = j;
                                    arrayList4 = arrayList2;
                                    i7 = -3;
                                    th2 = th.toString();
                                    lookup = Dns.SYSTEM.lookup(str);
                                    if (dnsResult2 != 0) {
                                    }
                                    str20 = str3;
                                    str21 = str7;
                                    str22 = th2;
                                    str23 = str2;
                                    StringBuilder sb322222 = new StringBuilder();
                                    if (lookup != null) {
                                    }
                                    JSONObject jSONObject322222 = new JSONObject();
                                    jSONObject322222.put("host_name", str);
                                    jSONObject322222.put("ip_list", sb322222.toString());
                                    jSONObject322222.put(str6, i6);
                                    jSONObject322222.put(str8, i7);
                                    jSONObject322222.put(str21, str22);
                                    jSONObject322222.put(str20, str23);
                                    jSONObject322222.put(str16, j4);
                                    jSONObject322222.put(str13, j5);
                                    DownloadMonitor.onEvent(str17, jSONObject322222);
                                    return lookup;
                                }
                                lookup = Dns.SYSTEM.lookup(str);
                                if (dnsResult2 != 0 && dnsResult2.taskInfoList != null && !dnsResult2.taskInfoList.isEmpty() && (i7 != 0 || i6 >= Source.LOCALDNS_REQUEST.ordinal())) {
                                    JSONArray jSONArray22 = new JSONArray();
                                    it2 = dnsResult2.taskInfoList.iterator();
                                    while (it2.hasNext()) {
                                        DnsTaskInfo next2 = it2.next();
                                        Iterator<DnsTaskInfo> it10 = it2;
                                        JSONObject jSONObject6 = new JSONObject();
                                        str20 = str3;
                                        try {
                                            jSONObject6.put("netError", next2.getNetError());
                                            str21 = str7;
                                            str22 = th2;
                                            try {
                                                jSONObject6.put(AppLog.KEY_DURATION, next2.getDuration());
                                                jSONObject6.put("type", next2.getType());
                                                jSONArray22.put(jSONObject6);
                                                str7 = str21;
                                                it2 = it10;
                                                th2 = str22;
                                                str3 = str20;
                                            } catch (JSONException unused5) {
                                            }
                                        } catch (JSONException unused6) {
                                        }
                                    }
                                    str20 = str3;
                                    str21 = str7;
                                    str22 = th2;
                                    str23 = jSONArray22.toString();
                                    StringBuilder sb3222222 = new StringBuilder();
                                    if (lookup != null) {
                                        Iterator<InetAddress> it11 = lookup.iterator();
                                        while (it11.hasNext()) {
                                            sb3222222.append(it11.next().getHostAddress() + ";");
                                        }
                                    }
                                    JSONObject jSONObject3222222 = new JSONObject();
                                    jSONObject3222222.put("host_name", str);
                                    jSONObject3222222.put("ip_list", sb3222222.toString());
                                    jSONObject3222222.put(str6, i6);
                                    jSONObject3222222.put(str8, i7);
                                    jSONObject3222222.put(str21, str22);
                                    jSONObject3222222.put(str20, str23);
                                    jSONObject3222222.put(str16, j4);
                                    jSONObject3222222.put(str13, j5);
                                    DownloadMonitor.onEvent(str17, jSONObject3222222);
                                    return lookup;
                                }
                                str20 = str3;
                                str21 = str7;
                                str22 = th2;
                                str23 = str2;
                                StringBuilder sb32222222 = new StringBuilder();
                                if (lookup != null) {
                                }
                                JSONObject jSONObject32222222 = new JSONObject();
                                jSONObject32222222.put("host_name", str);
                                jSONObject32222222.put("ip_list", sb32222222.toString());
                                jSONObject32222222.put(str6, i6);
                                jSONObject32222222.put(str8, i7);
                                jSONObject32222222.put(str21, str22);
                                jSONObject32222222.put(str20, str23);
                                jSONObject32222222.put(str16, j4);
                                jSONObject32222222.put(str13, j5);
                                DownloadMonitor.onEvent(str17, jSONObject32222222);
                                return lookup;
                            } catch (Throwable th14) {
                                Object obj2 = dnsResult2;
                                int i12 = i7;
                                String str39 = str17;
                                int i13 = i6;
                                str12 = str16;
                                String str40 = th2;
                                String str41 = str3;
                                str11 = str7;
                                j2 = j4;
                                j3 = j5;
                                dnsResult = obj2;
                                str14 = str39;
                                str15 = str40;
                                str10 = str41;
                                i5 = i12;
                                arrayList2 = arrayList4;
                                th = th14;
                                i4 = i13;
                                String str382 = str12;
                                if (dnsResult != 0 && dnsResult.taskInfoList != null && !dnsResult.taskInfoList.isEmpty() && (i5 != 0 || i4 >= Source.LOCALDNS_REQUEST.ordinal())) {
                                    JSONArray jSONArray4 = new JSONArray();
                                    it = dnsResult.taskInfoList.iterator();
                                    while (it.hasNext()) {
                                        DnsTaskInfo next3 = it.next();
                                        Iterator<DnsTaskInfo> it12 = it;
                                        JSONObject jSONObject7 = new JSONObject();
                                        str18 = str10;
                                        try {
                                            jSONObject7.put("netError", next3.getNetError());
                                            i8 = i5;
                                        } catch (JSONException unused7) {
                                            i8 = i5;
                                            str19 = str2;
                                            StringBuilder sb2222 = new StringBuilder();
                                            if (arrayList2 != null) {
                                            }
                                            JSONObject jSONObject2222 = new JSONObject();
                                            jSONObject2222.put("host_name", str);
                                            jSONObject2222.put("ip_list", sb2222.toString());
                                            jSONObject2222.put(str6, i4);
                                            jSONObject2222.put(str8, i8);
                                            jSONObject2222.put(str11, str15);
                                            jSONObject2222.put(str18, str19);
                                            jSONObject2222.put(str382, j2);
                                            jSONObject2222.put(str13, j3);
                                            DownloadMonitor.onEvent(str14, jSONObject2222);
                                            throw th;
                                        }
                                        try {
                                            jSONObject7.put(AppLog.KEY_DURATION, next3.getDuration());
                                            jSONObject7.put("type", next3.getType());
                                            jSONArray4.put(jSONObject7);
                                            it = it12;
                                            i5 = i8;
                                            str10 = str18;
                                        } catch (JSONException unused8) {
                                            str19 = str2;
                                            StringBuilder sb22222 = new StringBuilder();
                                            if (arrayList2 != null) {
                                            }
                                            JSONObject jSONObject22222 = new JSONObject();
                                            jSONObject22222.put("host_name", str);
                                            jSONObject22222.put("ip_list", sb22222.toString());
                                            jSONObject22222.put(str6, i4);
                                            jSONObject22222.put(str8, i8);
                                            jSONObject22222.put(str11, str15);
                                            jSONObject22222.put(str18, str19);
                                            jSONObject22222.put(str382, j2);
                                            jSONObject22222.put(str13, j3);
                                            DownloadMonitor.onEvent(str14, jSONObject22222);
                                            throw th;
                                        }
                                    }
                                    str18 = str10;
                                    i8 = i5;
                                    str19 = jSONArray4.toString();
                                    StringBuilder sb222222 = new StringBuilder();
                                    if (arrayList2 != null) {
                                        Iterator it13 = arrayList2.iterator();
                                        while (it13.hasNext()) {
                                            sb222222.append(((InetAddress) it13.next()).getHostAddress() + ";");
                                        }
                                    }
                                    JSONObject jSONObject222222 = new JSONObject();
                                    jSONObject222222.put("host_name", str);
                                    jSONObject222222.put("ip_list", sb222222.toString());
                                    jSONObject222222.put(str6, i4);
                                    jSONObject222222.put(str8, i8);
                                    jSONObject222222.put(str11, str15);
                                    jSONObject222222.put(str18, str19);
                                    jSONObject222222.put(str382, j2);
                                    jSONObject222222.put(str13, j3);
                                    DownloadMonitor.onEvent(str14, jSONObject222222);
                                    throw th;
                                }
                                str18 = str10;
                                i8 = i5;
                                str19 = str2;
                                StringBuilder sb2222222 = new StringBuilder();
                                if (arrayList2 != null) {
                                }
                                JSONObject jSONObject2222222 = new JSONObject();
                                jSONObject2222222.put("host_name", str);
                                jSONObject2222222.put("ip_list", sb2222222.toString());
                                jSONObject2222222.put(str6, i4);
                                jSONObject2222222.put(str8, i8);
                                jSONObject2222222.put(str11, str15);
                                jSONObject2222222.put(str18, str19);
                                jSONObject2222222.put(str382, j2);
                                jSONObject2222222.put(str13, j3);
                                DownloadMonitor.onEvent(str14, jSONObject2222222);
                                throw th;
                            }
                        }
                    });
                    sOkHttpClient = builder.build();
                }
            }
        }
    }
}
