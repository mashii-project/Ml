package com.bytedance.apm6.commonevent.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: CommonLog.java */
/* loaded from: classes.dex */
public final class b implements com.bytedance.apm6.monitor.c {

    /* renamed from: a, reason: collision with root package name */
    private String f1246a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f1247b;

    public b(String str, JSONObject jSONObject) {
        this.f1246a = str;
        this.f1247b = jSONObject;
    }

    @Override // com.bytedance.apm6.monitor.c
    public String getLogType() {
        return this.f1246a;
    }

    public JSONObject getLogJson() {
        return this.f1247b;
    }

    @Override // com.bytedance.apm6.monitor.c
    public boolean isValid() {
        return !TextUtils.isEmpty(this.f1246a);
    }

    @Override // com.bytedance.apm6.monitor.c
    public JSONObject toJsonObject() {
        try {
            JSONObject logJson = getLogJson();
            if (logJson == null) {
                logJson = new JSONObject();
            }
            logJson.put("log_type", getLogType());
            return logJson;
        } catch (Exception e) {
            if (!com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                return null;
            }
            com.bytedance.apm6.util.log.b.w(com.bytedance.apm6.commonevent.c.TAG, "toJsonObject Error.", e);
            return null;
        }
    }

    public String toString() {
        return "CommonLog{logType='" + this.f1246a + "'}";
    }
}
