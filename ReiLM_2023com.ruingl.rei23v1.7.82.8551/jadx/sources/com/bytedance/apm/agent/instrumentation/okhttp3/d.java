package com.bytedance.apm.agent.instrumentation.okhttp3;

import android.text.TextUtils;
import com.bytedance.apm.agent.instrumentation.okhttp3.e;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.util.s;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OkHttpEventListener.java */
/* loaded from: classes.dex */
public class d extends EventListener {
    public static final String X_TT_CONTENT_ENCODING = "x-tt-content-encoding";
    public static final String X_TT_TRACE_HOST = "x-tt-trace-host";
    public static final String X_TT_TRACE_ID = "x-tt-trace-id";
    public static final String X_TT_TRACE_TAG = "x-tt-trace-tag";
    private static String d;

    /* renamed from: b, reason: collision with root package name */
    private String f408b;
    private long e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f410g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private JSONObject m;
    private JSONObject n;
    public EventListener originListener;

    /* renamed from: c, reason: collision with root package name */
    private boolean f409c = true;

    /* renamed from: a, reason: collision with root package name */
    private e f407a = new e();

    public static void setIgnoreMonitorLabel(String str) {
        d = str;
    }

    public d(EventListener eventListener) {
        this.originListener = eventListener;
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        super.callStart(call);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.callStart(call);
        }
        if (this.f409c) {
            this.f407a.timeRequest.start_time = System.currentTimeMillis();
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        super.dnsStart(call, str);
        if (this.f409c) {
            this.f = System.currentTimeMillis();
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.dnsStart(call, str);
        }
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        super.dnsEnd(call, str, list);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.dnsEnd(call, str, list);
        }
        if (this.f409c) {
            this.f407a.timeDetailedDuration.dns = (int) (System.currentTimeMillis() - this.f);
            if (list == null || list.size() <= 0) {
                return;
            }
            for (InetAddress inetAddress : list) {
                e.b bVar = new e.b();
                bVar.address = inetAddress.getHostAddress();
                this.f407a.addressList.add(bVar);
            }
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(call, inetSocketAddress, proxy);
        if (this.f409c) {
            this.f410g = System.currentTimeMillis();
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.connectStart(call, inetSocketAddress, proxy);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        super.secureConnectStart(call);
        if (this.f409c) {
            this.f407a.timeDetailedDuration.tcp = (int) (System.currentTimeMillis() - this.f410g);
            this.h = System.currentTimeMillis();
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.secureConnectStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        super.secureConnectEnd(call, handshake);
        if (this.f409c) {
            this.f407a.timeDetailedDuration.ssl = (int) (System.currentTimeMillis() - this.h);
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.secureConnectEnd(call, handshake);
        }
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.connectEnd(call, inetSocketAddress, proxy, protocol);
        }
        if (this.f409c) {
            this.f407a.recordResponse.via_Proxy = proxy.address() != null;
            if (inetSocketAddress == null || inetSocketAddress.getAddress() == null) {
                return;
            }
            this.f407a.socketInfo.remote = inetSocketAddress.getAddress().getHostAddress() + ":" + inetSocketAddress.getPort();
            this.f407a.socketInfo.host = inetSocketAddress.getAddress().getHostAddress();
            this.f407a.socketInfo.port = inetSocketAddress.getPort() + "";
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        }
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        super.connectionAcquired(call, connection);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.connectionAcquired(call, connection);
        }
        if (this.f409c) {
            if (this.f == 0) {
                this.f407a.socketInfo.socketReused = true;
            } else {
                this.f407a.socketInfo.socketReused = false;
            }
        }
    }

    @Override // okhttp3.EventListener
    public void connectionReleased(Call call, Connection connection) {
        super.connectionReleased(call, connection);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.connectionReleased(call, connection);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        super.requestHeadersStart(call);
        if (this.f409c) {
            this.i = System.currentTimeMillis();
            this.f407a.timeRequest.request_sent_time = this.i;
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.requestHeadersStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        super.requestHeadersEnd(call, request);
        if (this.f409c) {
            this.e = System.currentTimeMillis();
            this.f407a.timeDetailedDuration.send = (int) (System.currentTimeMillis() - this.i);
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.requestHeadersEnd(call, request);
        }
        String header = request.header("User-Agent");
        String str = d;
        if (str != null && header != null && header.contains(str)) {
            this.f409c = false;
        }
        if (this.f409c) {
            this.f407a.recordResponse.sent_bytes += request.headers().byteCount();
            this.f408b = request.url().getUrl();
            this.m = a(request.headers());
        }
    }

    private JSONObject a(Headers headers) {
        JSONObject jSONObject = new JSONObject();
        if (headers != null) {
            try {
                for (String str : headers.names()) {
                    try {
                        jSONObject.put(str, headers.get(str));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        super.requestBodyStart(call);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.requestBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j) {
        super.requestBodyEnd(call, j);
        if (this.f409c) {
            this.j = System.currentTimeMillis();
            this.f407a.timeDetailedDuration.send = (int) (System.currentTimeMillis() - this.i);
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.requestBodyEnd(call, j);
        }
        if (this.f409c) {
            this.f407a.recordResponse.sent_bytes += j;
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        long currentTimeMillis;
        long j;
        super.responseHeadersStart(call);
        if (this.f409c) {
            this.k = System.currentTimeMillis();
            if (this.j != 0) {
                currentTimeMillis = System.currentTimeMillis();
                j = this.j;
            } else {
                currentTimeMillis = System.currentTimeMillis();
                j = this.e;
            }
            this.f407a.timeDetailedDuration.ttfb = (int) (currentTimeMillis - j);
            this.f407a.timeRequest.response_recv_time = System.currentTimeMillis();
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.responseHeadersStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        super.responseHeadersEnd(call, response);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.responseHeadersEnd(call, response);
        }
        if (this.f409c) {
            this.f407a.timeDetailedDuration.header_recv = (int) (System.currentTimeMillis() - this.k);
            this.f407a.recordResponse.code = response.code();
            this.f407a.recordResponse.received_bytes += response.headers().byteCount();
            this.f407a.recordResponse.network_accessed = s.isNetworkAvailable(com.bytedance.apm.c.getContext());
            this.f407a.headerRequest.x_tt_trace_id = response.header(X_TT_TRACE_ID, "");
            this.f407a.headerRequest.x_tt_trace_host = response.header(X_TT_TRACE_HOST, "");
            this.f407a.headerRequest.x_tt_trace_tag = response.header(X_TT_TRACE_TAG, "");
            this.f407a.headerRequest.x_tt_content_encoding = response.header(X_TT_CONTENT_ENCODING, "");
            try {
                a(response);
            } catch (Exception unused) {
            }
            this.n = a(response.headers());
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x006a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x009b. Please report as an issue. */
    private void a(Response response) {
        for (String str : response.headers("server-timing")) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f407a.headerRequest.serverTimings.add(str);
            for (String str2 : str.split(",")) {
                if (!TextUtils.isEmpty(str2) && str2.contains(";")) {
                    String[] split = str2.split(";");
                    if (split.length >= 2) {
                        String replace = split[0].replace(" ", "");
                        String replace2 = split[1].replace(" ", "");
                        if (!TextUtils.isEmpty(replace)) {
                            replace.hashCode();
                            char c2 = 65535;
                            switch (replace.hashCode()) {
                                case -1008619738:
                                    if (replace.equals("origin")) {
                                        c2 = 0;
                                        break;
                                    }
                                    break;
                                case -138105374:
                                    if (replace.equals("cdn-cache")) {
                                        c2 = 1;
                                        break;
                                    }
                                    break;
                                case 3108285:
                                    if (replace.equals("edge")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                                case 100355670:
                                    if (replace.equals("inner")) {
                                        c2 = 3;
                                        break;
                                    }
                                    break;
                            }
                            switch (c2) {
                                case 0:
                                    if (!TextUtils.isEmpty(replace2)) {
                                        String[] split2 = replace2.split("=");
                                        if (split2.length >= 2) {
                                            this.f407a.timeDetailedDuration.origin = !TextUtils.isEmpty(split2[1]) ? Integer.parseInt(split2[1]) : 0;
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (!TextUtils.isEmpty(replace2)) {
                                        String[] split3 = replace2.split("=");
                                        if (split3.length >= 2) {
                                            this.f407a.timeDetailedDuration.cdn_hit_cache = !TextUtils.isEmpty(split3[1]) && split3[1].equalsIgnoreCase("hit");
                                            break;
                                        }
                                    }
                                    break;
                                case 2:
                                    if (!TextUtils.isEmpty(replace2)) {
                                        String[] split4 = replace2.split("=");
                                        if (split4.length >= 2) {
                                            this.f407a.timeDetailedDuration.edge = !TextUtils.isEmpty(split4[1]) ? Integer.parseInt(split4[1]) : 0;
                                            break;
                                        }
                                    }
                                    break;
                                case 3:
                                    if (!TextUtils.isEmpty(replace2)) {
                                        String[] split5 = replace2.split("=");
                                        if (split5.length >= 2) {
                                            this.f407a.timeDetailedDuration.inner = !TextUtils.isEmpty(split5[1]) ? Integer.parseInt(split5[1]) : 0;
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                }
            }
        }
        int i = (this.f407a.timeDetailedDuration.ttfb - this.f407a.timeDetailedDuration.edge) - this.f407a.timeDetailedDuration.origin;
        if (i > 0) {
            this.f407a.timeDetailedDuration.rtt = i;
        }
        int i2 = this.f407a.timeDetailedDuration.origin - this.f407a.timeDetailedDuration.inner;
        if (i2 > 0) {
            this.f407a.timeDetailedDuration.origin = i2;
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        super.responseBodyStart(call);
        if (this.f409c) {
            this.l = System.currentTimeMillis();
        }
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.responseBodyStart(call);
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j) {
        super.responseBodyEnd(call, j);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.responseBodyEnd(call, j);
        }
        if (this.f409c) {
            this.f407a.recordResponse.received_bytes += j;
            this.f407a.timeDetailedDuration.body_recv = (int) (System.currentTimeMillis() - this.l);
        }
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        super.callEnd(call);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.callEnd(call);
        }
        a();
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        super.callFailed(call, iOException);
        EventListener eventListener = this.originListener;
        if (eventListener != null) {
            eventListener.callFailed(call, iOException);
        }
        a();
    }

    private void a() {
        e eVar;
        if (this.f409c && (eVar = this.f407a) != null) {
            eVar.timeRequest.duration = System.currentTimeMillis() - this.f407a.timeRequest.start_time;
            try {
                JSONObject jSONObject = new JSONObject(this.f407a.toString());
                jSONObject.put(com.bytedance.apm.constant.s.KEY_SENT_BYTES, this.f407a.recordResponse.sent_bytes);
                jSONObject.put(com.bytedance.apm.constant.s.KEY_RECEIVED_BYTES, this.f407a.recordResponse.received_bytes);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(com.bytedance.apm.perf.traffic.a.TTNET_REQUEST_LOG, jSONObject);
                jSONObject2.put(com.bytedance.apm.constant.s.KEY_NET_CONSUME_TYPE, "okhttp");
                JSONObject jSONObject3 = this.m;
                jSONObject2.put(p.EXT_REQUEST_HEADER, jSONObject3 != null ? jSONObject3.toString() : "");
                JSONObject jSONObject4 = this.n;
                jSONObject2.put(p.EXT_RESPONSE_HEADER, jSONObject4 != null ? jSONObject4.toString() : "");
                com.bytedance.apm.agent.monitor.a.monitorSLA(this.f407a.timeRequest.duration, this.f407a.timeRequest.start_time, this.f408b, this.f407a.socketInfo.remote, "", this.f407a.recordResponse.code, jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
