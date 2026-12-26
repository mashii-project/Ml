package com.bytedance.hades.downloader.impl.okhttp;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.apm.perf.traffic.a;
import com.bytedance.hades.downloader.impl.DownloadComponentManager;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class OKHttpRealConnection implements RealConnection {
    static LruCache<String, OkHttpClient> hostIpClientCache = new LruCache<>(8);
    Call mRequestCall;
    Response mResponse;

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public void disconnect() {
    }

    static OkHttpClient getSpecialHostIpClient(String str, final String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                final String host = Uri.parse(str).getHost();
                if (!TextUtils.isEmpty(host)) {
                    String str3 = host + "_" + str2;
                    synchronized (hostIpClientCache) {
                        OkHttpClient okHttpClient = hostIpClientCache.get(str3);
                        if (okHttpClient != null) {
                            return okHttpClient;
                        }
                        OkHttpClient.Builder newBuilder = DownloadComponentManager.getDownloadClient().newBuilder();
                        newBuilder.dns(new Dns() { // from class: com.bytedance.hades.downloader.impl.okhttp.OKHttpRealConnection$$ExternalSyntheticLambda0
                            @Override // okhttp3.Dns
                            public final List lookup(String str4) {
                                return OKHttpRealConnection.lambda$getSpecialHostIpClient$0(host, str2, str4);
                            }
                        });
                        OkHttpClient build = newBuilder.build();
                        synchronized (hostIpClientCache) {
                            hostIpClientCache.put(str3, build);
                        }
                        return build;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return DownloadComponentManager.getDownloadClient();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ List lambda$getSpecialHostIpClient$0(String str, String str2, String str3) throws UnknownHostException {
        if (TextUtils.equals(str, str3)) {
            return Collections.singletonList(InetAddress.getByName(str2));
        }
        return Dns.SYSTEM.lookup(str3);
    }

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public void connect(String str, JSONObject jSONObject) throws Throwable {
        Request.Builder url = new Request.Builder().url(str);
        Iterator<String> keys = jSONObject.keys();
        String str2 = "";
        while (keys.hasNext()) {
            String next = keys.next();
            String optString = jSONObject.optString(next);
            if (next.equals("hades-direct-ip")) {
                str2 = optString;
            } else {
                url.addHeader(next, optString);
            }
        }
        Call newCall = getSpecialHostIpClient(str, str2).newCall(url.build());
        this.mRequestCall = newCall;
        this.mResponse = newCall.execute();
    }

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public InputStream getInputStream() throws Throwable {
        Response response = this.mResponse;
        if (response == null) {
            throw new IOException("response is null");
        }
        ResponseBody body = response.body();
        body.getClass();
        return body.byteStream();
    }

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public int getResponseCode() {
        Response response = this.mResponse;
        if (response == null) {
            return 0;
        }
        return response.code();
    }

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public String getResponseHeaderField(String str) {
        Response response = this.mResponse;
        return response == null ? "" : response.headers().get(str);
    }

    @Override // com.bytedance.hades.downloader.impl.okhttp.RealConnection
    public void cancel() {
        Call call = this.mRequestCall;
        if (call != null) {
            call.cancel();
        }
    }

    public static JSONObject doGet(String str, JSONObject jSONObject) throws Throwable {
        OkHttpClient downloadClient = DownloadComponentManager.getDownloadClient();
        Request.Builder url = new Request.Builder().url(str);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            url.addHeader(next, jSONObject.optString(next));
        }
        Response execute = downloadClient.newCall(url.build()).execute();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 0);
        jSONObject2.put(a.TTNET_RESPONSE, execute.body().string());
        return jSONObject2;
    }
}
