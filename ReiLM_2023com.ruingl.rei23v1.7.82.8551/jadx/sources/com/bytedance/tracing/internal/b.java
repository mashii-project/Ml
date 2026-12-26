package com.bytedance.tracing.internal;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LogData.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final long f2700a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2701b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, String> f2702c;

    public b(long j, String str, Map<String, String> map) {
        this.f2700a = j;
        this.f2701b = str;
        this.f2702c = map;
    }

    public JSONObject toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", this.f2700a);
            jSONObject.put("message", this.f2701b);
            Map<String, String> map = this.f2702c;
            if (map != null && map.size() > 0) {
                jSONObject.put("fields", new JSONObject(this.f2702c));
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
