package com.bytedance.apm.ttnet;

import android.text.TextUtils;
import com.bytedance.apm.constant.p;
import com.bytedance.frameworks.baselib.network.http.exception.c;
import com.bytedance.ttgame.audio.f;
import com.ttnet.org.chromium.net.impl.NetworkExceptionImpl;
import com.ttnet.org.chromium.net.impl.QuicExceptionImpl;
import io.agora.rtc.internal.RtcEngineEvent;
import java.io.EOFException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okhttp3.internal.http.StatusLine;
import org.apache.http.HttpStatus;
import org.json.JSONObject;

/* compiled from: TTNetUtils.java */
/* loaded from: classes.dex */
public final class b {
    public static final String TAG = "TTNetUtils";

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, Map<String, Integer>> f1177a = new HashMap();

    private static void a() {
        if (f1177a.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put(" Bad Request", 101);
            hashMap.put(" Connection timed out", 102);
            hashMap.put(" Forbidden", 103);
            hashMap.put(" Gateway Time-out", 104);
            hashMap.put(" Internal Server Error", 105);
            hashMap.put(" Not Found", 106);
            hashMap.put(" Request Time-out", 107);
            hashMap.put(" Request-URI Too Large", 108);
            f1177a.put(c.class.getSimpleName(), hashMap);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("ERR_ABORTED", 301);
            hashMap2.put("ERR_ADDRESS_UNREACHABLE", 302);
            hashMap2.put("ERR_CERT_AUTHORITY_INVALID", 303);
            hashMap2.put("ERR_CERT_COMMON_NAME_INVALID", 304);
            hashMap2.put("ERR_CERT_DATE_INVALID", Integer.valueOf(HttpStatus.SC_USE_PROXY));
            hashMap2.put("ERR_CONNECTION_ABORTED", 306);
            hashMap2.put("ERR_CONNECTION_CLOSED", 307);
            hashMap2.put("ERR_CONNECTION_REFUSED", Integer.valueOf(StatusLine.HTTP_PERM_REDIRECT));
            hashMap2.put("ERR_CONNECTION_RESET", 309);
            hashMap2.put("ERR_CONNECTION_TIMED_OUT", 310);
            hashMap2.put("ERR_EMPTY_RESPONSE", 311);
            hashMap2.put("ERR_HTTP2_PING_FAILED", Integer.valueOf(f.B));
            hashMap2.put("ERR_INCOMPLETE_CHUNKED_ENCODING", Integer.valueOf(f.C));
            hashMap2.put("ERR_INTERNET_DISCONNECTED", 314);
            hashMap2.put("ERR_NAME_NOT_RESOLVED", 315);
            hashMap2.put("ERR_NETWORK_ACCESS_DENIED", 316);
            hashMap2.put("ERR_PROXY_CONNECTION_FAILED", 317);
            hashMap2.put("ERR_SOCKET_NOT_CONNECTED", 318);
            hashMap2.put("ERR_SSL_BAD_RECORD_MAC_ALERT", 319);
            hashMap2.put("ERR_SSL_PROTOCOL_ERROR", 320);
            hashMap2.put("ERR_TIMED_OUT", 321);
            hashMap2.put("ERR_TTNET_APP_TIMED_OUT", 322);
            hashMap2.put("ERR_TTNET_APP_UPLOAD_EXCEPTION", 323);
            hashMap2.put("ERR_TUNNEL_CONNECTION_FAILED", 324);
            f1177a.put(NetworkExceptionImpl.class.getSimpleName(), hashMap2);
            HashMap hashMap3 = new HashMap();
            hashMap3.put("ERR_NETWORK_CHANGED", 401);
            f1177a.put(QuicExceptionImpl.class.getSimpleName(), hashMap3);
            HashMap hashMap4 = new HashMap();
            hashMap4.put(" Unexpected end of ZLIB input stream", Integer.valueOf(HttpStatus.SC_NOT_IMPLEMENTED));
            f1177a.put("EOFException", hashMap4);
            HashMap hashMap5 = new HashMap();
            hashMap5.put(" unexpected end of stream on Connection", 601);
            hashMap5.put(" Unexpected request usage", 602);
            f1177a.put("IOException", hashMap5);
            HashMap hashMap6 = new HashMap();
            hashMap6.put("Cronet internal request fail", 701);
            f1177a.put("Exception", hashMap6);
            HashMap hashMap7 = new HashMap();
            hashMap7.put(" Content received is less than Content-Length", 801);
            hashMap7.put(" expected bytes but received", 802);
            hashMap7.put(" unexpected end of stream", 803);
            f1177a.put("ProtocolException", hashMap7);
            HashMap hashMap8 = new HashMap();
            hashMap8.put(" Connection closed by peer", 901);
            hashMap8.put(" Read error", 902);
            hashMap8.put(" SSL handshake aborted", 903);
            f1177a.put("SSLException", hashMap8);
            HashMap hashMap9 = new HashMap();
            hashMap9.put(" Connection closed by peer", 1001);
            hashMap9.put(" Handshake failed", 1002);
            hashMap9.put(" SSL handshake aborted", 1003);
            f1177a.put("SSLHandshakeException", hashMap9);
            HashMap hashMap10 = new HashMap();
            hashMap10.put(" Hostname not verified", Integer.valueOf(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY));
            f1177a.put("SSLPeerUnverifiedException", hashMap10);
            HashMap hashMap11 = new HashMap();
            hashMap11.put(" Read error", 1201);
            f1177a.put("SSLProtocolException", hashMap11);
        }
    }

    public static void updateNetAllExtraInfo(com.bytedance.ttnet.http.b bVar, JSONObject jSONObject) {
        a(bVar, jSONObject);
    }

    public static void updateNetErrorExtraInfo(com.bytedance.ttnet.http.b bVar, Throwable th, JSONObject jSONObject) {
        if (jSONObject != null && th != null) {
            try {
                jSONObject.put(p.EXT_SUBSTATUS, getSubStatus(th));
            } catch (Throwable unused) {
            }
        }
        a(bVar, jSONObject);
    }

    private static void a(com.bytedance.ttnet.http.b bVar, JSONObject jSONObject) {
        if (jSONObject == null || bVar == null) {
            return;
        }
        try {
            jSONObject.put(p.EXT_REQUEST_HEADER, bVar.requestHeaders);
            jSONObject.put(p.EXT_RESPONSE_HEADER, bVar.responseHeaders);
        } catch (Throwable unused) {
        }
    }

    public static int getSubStatus(Throwable th) {
        int i = -1;
        if (th == null) {
            return -1;
        }
        a();
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return -1;
        }
        int indexOf = message.indexOf(44);
        if (indexOf > 0) {
            message = message.substring(0, indexOf);
        }
        Map<String, Integer> map = f1177a.get(th.getClass().getSimpleName());
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                if (message.contains(next.getKey())) {
                    Integer value = next.getValue();
                    if (value != null) {
                        i = value.intValue();
                    }
                }
            }
        }
        if (i >= 0) {
            return i;
        }
        if (th instanceof c) {
            return 199;
        }
        if (th instanceof EOFException) {
            return 599;
        }
        if (th instanceof IOException) {
            return 699;
        }
        return i;
    }
}
