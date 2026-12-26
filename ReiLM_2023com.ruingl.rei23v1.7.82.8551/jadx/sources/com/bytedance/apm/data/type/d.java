package com.bytedance.apm.data.type;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ExceptionLogData.java */
/* loaded from: classes.dex */
public class d implements com.bytedance.apm.data.b {

    /* renamed from: a, reason: collision with root package name */
    private String f787a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f788b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f789c;
    private long d;

    @Override // com.bytedance.apm.data.b
    public boolean isSaveImmediately() {
        return false;
    }

    @Override // com.bytedance.apm.data.b
    public boolean isUploadImmediately() {
        return false;
    }

    @Override // com.bytedance.apm.data.b
    public boolean supportFetch() {
        return true;
    }

    public d(String str, JSONObject jSONObject) {
        this(str, jSONObject, System.currentTimeMillis());
    }

    public d(String str, JSONObject jSONObject, long j) {
        this.f787a = str;
        this.f788b = jSONObject;
        this.d = j;
    }

    @Override // com.bytedance.apm.data.b
    public JSONObject packLog() {
        JSONObject jSONObject = this.f788b;
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject.put("timestamp", this.d);
            this.f788b.put("crash_time", this.d);
            this.f788b.put("is_main_process", com.bytedance.apm.c.isMainProcess());
            this.f788b.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
            this.f788b.put("log_type", this.f787a);
            if (com.bytedance.apm.c.getAppLaunchStartTimestamp() <= com.bytedance.apm.c.getStartId() && com.bytedance.apm.c.getAppLaunchStartTimestamp() != 0) {
                this.f788b.put(com.bytedance.apm.constant.e.KEY_APP_START_TIME, com.bytedance.apm.c.getAppLaunchStartTimestamp());
            } else {
                this.f788b.put(com.bytedance.apm.constant.e.KEY_APP_START_TIME, com.bytedance.apm.c.getStartId());
            }
        } catch (JSONException unused) {
        }
        return this.f788b;
    }

    public void forceSample() {
        this.f789c = true;
    }

    @Override // com.bytedance.apm.data.b
    public boolean isSampled(JSONObject jSONObject) {
        return this.f789c || com.bytedance.apm.samplers.c.getPerfSecondStageSwitch(this.f787a);
    }

    @Override // com.bytedance.apm.data.b
    public String getTypeLabel() {
        return this.f787a;
    }

    @Override // com.bytedance.apm.data.b
    public String getSubTypeLabel() {
        return this.f787a;
    }

    public long crashTime() {
        return this.d;
    }

    public JSONObject getLogJson() {
        return this.f788b;
    }

    public String toString() {
        return "ExceptionLogData{eventType='" + this.f787a + "', logJson=" + this.f788b + ", forceSampled=" + this.f789c + ", time=" + this.d + '}';
    }
}
