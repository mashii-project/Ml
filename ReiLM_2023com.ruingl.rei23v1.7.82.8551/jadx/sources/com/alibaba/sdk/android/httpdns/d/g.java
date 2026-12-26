package com.alibaba.sdk.android.httpdns.d;

import android.content.Context;
import android.os.Looper;
import com.alibaba.sdk.android.crashdefend.CrashDefendApi;
import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;
import com.alibaba.sdk.android.httpdns.DegradationFilter;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.ILogger;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.SyncService;
import com.alibaba.sdk.android.httpdns.e.k;
import com.alibaba.sdk.android.httpdns.e.o;
import com.alibaba.sdk.android.httpdns.h.a;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector;
import com.alibaba.sdk.android.httpdns.net.a;
import com.alibaba.sdk.android.httpdns.probe.IPProbeItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class g implements HttpDnsService, SyncService, a.InterfaceC0036a, a.b {

    /* renamed from: a, reason: collision with other field name */
    protected d f16a;

    /* renamed from: a, reason: collision with other field name */
    private j f17a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.e.b f18a;

    /* renamed from: a, reason: collision with other field name */
    protected com.alibaba.sdk.android.httpdns.e.g f19a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.e.j f20a;

    /* renamed from: a, reason: collision with other field name */
    protected k f21a;

    /* renamed from: a, reason: collision with other field name */
    protected o f22a;

    /* renamed from: a, reason: collision with other field name */
    protected com.alibaba.sdk.android.httpdns.h.a f23a;

    /* renamed from: a, reason: collision with other field name */
    protected com.alibaba.sdk.android.httpdns.probe.b f24a;
    private boolean e = true;

    /* renamed from: a, reason: collision with root package name */
    private c f213a = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.sdk.android.httpdns.d.g$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[NetType.values().length];
            d = iArr;
            try {
                iArr[NetType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[NetType.v4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public g(Context context, String str, String str2) {
        try {
            this.f16a = new d(context, str);
            this.f18a = new com.alibaba.sdk.android.httpdns.e.b();
            this.f17a = new j(str2);
            com.alibaba.sdk.android.httpdns.probe.b bVar = new com.alibaba.sdk.android.httpdns.probe.b(this.f16a);
            this.f24a = bVar;
            this.f20a = new com.alibaba.sdk.android.httpdns.e.j(this.f16a, bVar, new com.alibaba.sdk.android.httpdns.a.b(this.f16a.getContext(), this.f16a.getAccountId()), new com.alibaba.sdk.android.httpdns.e.d());
            com.alibaba.sdk.android.httpdns.h.a aVar = new com.alibaba.sdk.android.httpdns.h.a(this.f16a, this);
            this.f23a = aVar;
            com.alibaba.sdk.android.httpdns.e.g gVar = new com.alibaba.sdk.android.httpdns.e.g(this.f16a, aVar, this.f17a);
            this.f19a = gVar;
            this.f21a = new k(this.f16a, this.f24a, gVar, this.f20a, this.f18a, this.f213a);
            this.f22a = new o(this.f16a, this.f20a, this.f19a, this.f24a, this.f18a, this.f213a);
            this.f16a.a(HttpDnsNetworkDetector.getInstance());
            b();
            c(str);
            c(context, this.f16a);
            if (!this.f16a.isEnabled()) {
                HttpDnsLog.w("init fail, crashdefend");
                return;
            }
            com.alibaba.sdk.android.httpdns.net.a.a().m47a(context);
            com.alibaba.sdk.android.httpdns.net.a.a().a(this);
            if (this.f16a.m18a().a() || !this.f16a.m23b()) {
                this.f23a.h();
            }
            a(context, str);
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("httpdns service is inited " + str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private RequestIpType a(HttpDnsSettings.NetworkDetector networkDetector, RequestIpType requestIpType) {
        if (requestIpType != RequestIpType.auto) {
            return requestIpType;
        }
        if (networkDetector == null) {
            return RequestIpType.both;
        }
        int i = AnonymousClass3.d[networkDetector.getNetType(this.f16a.getContext()).ordinal()];
        return i != 1 ? i != 2 ? RequestIpType.both : RequestIpType.v4 : RequestIpType.v6;
    }

    private void c(String str) {
        InitConfig initConfig = InitConfig.getInitConfig(str);
        if (initConfig != null) {
            this.f16a.setTimeout(initConfig.getTimeout());
            this.f16a.a(initConfig.isEnableHttps());
            setExpiredIPEnabled(initConfig.isEnableExpiredIp());
            if (initConfig.getIpProbeItems() != null) {
                setIPProbeList(initConfig.getIpProbeItems());
            }
            if (initConfig.getRegion() != InitConfig.NOT_SET) {
                this.f16a.a(initConfig.getRegion());
            }
            this.f20a.c(initConfig.getHostListWithFixedIp());
            setCachedIPEnabled(initConfig.isEnableCacheIp());
            this.f20a.a(initConfig.getCacheTtlChanger());
        }
    }

    protected void a(Context context, String str) {
    }

    protected void b() {
    }

    protected void c(Context context, final d dVar) {
        CrashDefendApi.registerCrashDefendSdk(context, "httpdns", "2.3.0", 2, 7, new CrashDefendCallback() { // from class: com.alibaba.sdk.android.httpdns.d.g.1
            @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
            public void onSdkClosed(int i) {
                dVar.b(true);
                HttpDnsLog.e("sdk will not run any more");
            }

            @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
            public void onSdkStart(int i, int i2, int i3) {
                dVar.b(false);
            }

            @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
            public void onSdkStop(int i, int i2, int i3, long j) {
                dVar.b(true);
                HttpDnsLog.w("sdk is not safe to run");
            }
        });
    }

    @Override // com.alibaba.sdk.android.httpdns.h.a.InterfaceC0036a
    public void c(boolean z) {
        if (this.f16a.isEnabled()) {
            if (z) {
                this.f20a.f();
            }
            this.f19a.e();
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void cleanHostCache(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            this.f20a.clear();
        } else {
            this.f20a.a(arrayList);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void clearSdnsGlobalParams() {
        if (this.f16a.isEnabled()) {
            this.f19a.clearSdnsGlobalParams();
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.net64.Net64Service
    public void enableIPv6(boolean z) {
    }

    public void f(String str) {
        if (this.f16a.isEnabled()) {
            if (str == null || str.equals("")) {
                HttpDnsLog.e("set empty secret!?");
            }
            this.f17a.f(str);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.net.a.b
    public void g(String str) {
        if (this.f16a.isEnabled()) {
            try {
                this.f16a.m19a().execute(new Runnable() { // from class: com.alibaba.sdk.android.httpdns.d.g.2
                    @Override // java.lang.Runnable
                    public void run() {
                        HashMap<String, RequestIpType> b2 = g.this.f20a.b();
                        if (HttpDnsLog.e()) {
                            HttpDnsLog.d("network change, clean record");
                        }
                        g.this.f20a.g();
                        if (g.this.e && g.this.f16a.isEnabled()) {
                            ArrayList<String> arrayList = new ArrayList<>();
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            ArrayList<String> arrayList3 = new ArrayList<>();
                            for (Map.Entry<String, RequestIpType> entry : b2.entrySet()) {
                                if (entry.getValue() == RequestIpType.v4) {
                                    arrayList.add(entry.getKey());
                                } else {
                                    RequestIpType value = entry.getValue();
                                    RequestIpType requestIpType = RequestIpType.v6;
                                    String key = entry.getKey();
                                    if (value == requestIpType) {
                                        arrayList2.add(key);
                                    } else {
                                        arrayList3.add(key);
                                    }
                                }
                            }
                            if (arrayList.size() > 0) {
                                g.this.f22a.a(arrayList, RequestIpType.v4);
                            }
                            if (arrayList2.size() > 0) {
                                g.this.f22a.a(arrayList2, RequestIpType.v6);
                            }
                            if (arrayList3.size() > 0) {
                                g.this.f22a.a(arrayList3, RequestIpType.both);
                            }
                            if ((arrayList.size() > 0 || arrayList2.size() > 0 || arrayList3.size() > 0) && HttpDnsLog.e()) {
                                HttpDnsLog.d("network change, resolve hosts");
                            }
                        }
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getAllByHostAsync(String str) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, RequestIpType.both, (Map<String, String>) null, (String) null);
        }
        HttpDnsLog.i("host is ip. " + str);
        return com.alibaba.sdk.android.httpdns.j.b.f286a;
    }

    @Override // com.alibaba.sdk.android.httpdns.SyncService
    public HTTPDNSResult getByHost(String str, RequestIpType requestIpType) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            HttpDnsLog.i("host is ip. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        RequestIpType a2 = a(this.f16a.a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f21a.b(str, a2, null, null);
        }
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("request in main thread, use async request");
        }
        return this.f21a.m31a(str, a2, (Map<String, String>) null, (String) null);
    }

    @Override // com.alibaba.sdk.android.httpdns.net64.Net64Service
    public String getIPv6ByHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String sb2;
        if (this.f16a.isEnabled()) {
            if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
                    String[] iPv6sByHostAsync = getIPv6sByHostAsync(str);
                    if (iPv6sByHostAsync == null || iPv6sByHostAsync.length == 0) {
                        return null;
                    }
                    return iPv6sByHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            sb2 = sb.toString();
        } else {
            sb2 = "service is disabled";
        }
        HttpDnsLog.i(sb2);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6sByHostAsync(String str) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return new String[0];
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return new String[0];
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, RequestIpType.v6, (Map<String, String>) null, (String) null).getIpv6s();
        }
        HttpDnsLog.i("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIpByHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String sb2;
        if (this.f16a.isEnabled()) {
            if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
                    String[] ipsByHostAsync = getIpsByHostAsync(str);
                    if (ipsByHostAsync == null || ipsByHostAsync.length == 0) {
                        return null;
                    }
                    return ipsByHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            sb2 = sb.toString();
        } else {
            sb2 = "service is disabled";
        }
        HttpDnsLog.i(sb2);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, a(this.f16a.a(), requestIpType), (Map<String, String>) null, (String) null);
        }
        HttpDnsLog.i("host is ip. " + str);
        return com.alibaba.sdk.android.httpdns.j.b.f286a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, a(this.f16a.a(), requestIpType), map, str2);
        }
        HttpDnsLog.i("host is ip. " + str);
        return com.alibaba.sdk.android.httpdns.j.b.f286a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, Map<String, String> map, String str2) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, RequestIpType.v4, map, str2);
        }
        HttpDnsLog.i("host is ip. " + str);
        return com.alibaba.sdk.android.httpdns.j.b.f286a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIpsByHostAsync(String str) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return new String[0];
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.f(str)) {
            HttpDnsLog.i("host is invalid. " + str);
            return new String[0];
        }
        if (!com.alibaba.sdk.android.httpdns.j.a.h(str)) {
            return this.f21a.m31a(str, RequestIpType.v4, (Map<String, String>) null, (String) null).getIps();
        }
        HttpDnsLog.i("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getSessionId() {
        return com.alibaba.sdk.android.httpdns.i.a.a().getSessionId();
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setAuthCurrentTime(long j) {
        if (this.f16a.isEnabled()) {
            this.f17a.c(j);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setCachedIPEnabled(boolean z) {
        if (this.f16a.isEnabled()) {
            setCachedIPEnabled(z, false);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setCachedIPEnabled(boolean z, boolean z2) {
        if (this.f16a.isEnabled()) {
            this.f20a.setCachedIPEnabled(z, z2);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setDegradationFilter(DegradationFilter degradationFilter) {
        if (this.f16a.isEnabled()) {
            this.f18a.a(degradationFilter);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setExpiredIPEnabled(boolean z) {
        if (this.f16a.isEnabled()) {
            this.f21a.e(z);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setHTTPSRequestEnabled(boolean z) {
        if (this.f16a.isEnabled() && this.f16a.a(z) && z && this.f16a.m18a().a()) {
            this.f23a.h();
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setIPProbeList(List<IPProbeItem> list) {
        if (this.f16a.isEnabled()) {
            this.f24a.d(list);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setLogEnabled(boolean z) {
        if (this.f16a.isEnabled()) {
            HttpDnsLog.enable(z);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setLogger(ILogger iLogger) {
        HttpDnsLog.setLogger(iLogger);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveAfterNetworkChanged(boolean z) {
        if (this.f16a.isEnabled()) {
            this.e = z;
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(ArrayList<String> arrayList) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
        } else if (arrayList == null || arrayList.size() == 0) {
            HttpDnsLog.i("setPreResolveHosts empty list");
        } else {
            setPreResolveHosts(arrayList, RequestIpType.v4);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(ArrayList<String> arrayList, RequestIpType requestIpType) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
        } else if (arrayList == null || arrayList.size() == 0) {
            HttpDnsLog.i("setPreResolveHosts empty list");
        } else {
            this.f22a.a(arrayList, a(this.f16a.a(), requestIpType));
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(String str) {
        if (!this.f16a.isEnabled()) {
            HttpDnsLog.i("service is disabled");
            return;
        }
        String b2 = com.alibaba.sdk.android.httpdns.j.a.b(str);
        if (!com.alibaba.sdk.android.httpdns.j.a.a(this.f16a.getRegion(), b2) || !this.f16a.m23b() || this.f16a.c()) {
            if (this.f16a.a(b2)) {
                this.f20a.f();
            }
            this.f23a.k(b2);
        } else if (HttpDnsLog.e()) {
            HttpDnsLog.d("region " + b2 + " is same, do not update serverIps");
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setSdnsGlobalParams(Map<String, String> map) {
        if (this.f16a.isEnabled()) {
            this.f19a.setSdnsGlobalParams(map);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setTimeoutInterval(int i) {
        if (this.f16a.isEnabled()) {
            this.f16a.setTimeout(i);
        }
    }
}
