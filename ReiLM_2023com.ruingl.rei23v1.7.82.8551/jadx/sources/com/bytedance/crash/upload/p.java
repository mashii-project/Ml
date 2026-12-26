package com.bytedance.crash.upload;

import android.text.TextUtils;
import com.bytedance.crash.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Response.java */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private int f2192a;

    /* renamed from: b, reason: collision with root package name */
    private String f2193b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f2194c;
    private byte[] d;
    private int e;
    private Map<String, List<String>> f;

    public p(int i) {
        this.f2192a = i;
    }

    public p(int i, byte[] bArr) {
        this.f2192a = i;
        this.d = bArr;
    }

    public p(int i, Throwable th) {
        this.f2192a = i;
        if (th != null) {
            this.f2193b = th.getMessage();
        }
    }

    public p(int i, String str) {
        this.f2192a = i;
        this.f2193b = str;
    }

    public p(int i, JSONObject jSONObject) {
        this.f2192a = i;
        this.f2194c = jSONObject;
    }

    public boolean isSuccess() {
        int i = this.f2192a;
        return (i == 207 || i == 214) ? false : true;
    }

    public boolean a() {
        return this.f2192a == 213;
    }

    public boolean isStateOk() {
        JSONObject jSONObject = this.f2194c;
        return jSONObject != null && jSONObject.optInt("state") == 0;
    }

    public byte[] getData() {
        return this.d;
    }

    public void a(byte[] bArr) {
        this.d = bArr;
    }

    public void a(int i) {
        this.f2192a = i;
    }

    public JSONObject getServerJson() {
        return this.f2194c;
    }

    public void a(JSONObject jSONObject) {
        this.f2194c = jSONObject;
        try {
            String str = "";
            if (this.f != null) {
                new ArrayList();
                Iterator<Map.Entry<String, List<String>>> it = this.f.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, List<String>> next = it.next();
                    if ("Alog_quota".equalsIgnoreCase(next.getKey())) {
                        List<String> value = next.getValue();
                        if (value.size() > 0) {
                            str = value.get(0);
                            break;
                        }
                    }
                }
            }
            this.f2194c.putOpt("Alog_quota", str);
            String optString = this.f2194c.optString("message");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            if (optString.equals("drop all data") || optString.equals("drop data")) {
                a(Constants.ErrorCode.f1795b);
            }
        } catch (Throwable unused) {
        }
    }

    public void b(int i) {
        this.e = i;
    }

    public int errorCode() {
        return this.f2192a;
    }

    public int b() {
        return this.e;
    }

    public String errorInfo() {
        return this.f2193b;
    }

    public void a(String str) {
        this.f2193b = str;
    }

    public void a(Map<String, List<String>> map) {
        this.f = map;
    }

    public String toString() {
        String str = "Response:mErrorCode=" + this.f2192a + ", mServerErrorCode=" + this.e;
        if (this.f2194c == null) {
            return str;
        }
        return str + ", mServerJson=" + this.f2194c.toString();
    }
}
