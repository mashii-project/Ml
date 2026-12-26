package com.bytedance.tracing.internal;

import org.json.JSONObject;

/* compiled from: TracingData.java */
/* loaded from: classes2.dex */
public class f implements com.bytedance.apm.data.b {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f2708a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2709b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f2710c;
    private final String d;

    @Override // com.bytedance.apm.data.b
    public String getTypeLabel() {
        return "tracing";
    }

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
        return false;
    }

    public f(JSONObject jSONObject, String str, boolean z, String str2) {
        this.f2708a = jSONObject;
        this.f2709b = str;
        this.f2710c = z;
        this.d = str2;
    }

    @Override // com.bytedance.apm.data.b
    public JSONObject packLog() {
        return this.f2708a;
    }

    @Override // com.bytedance.apm.data.b
    public boolean isSampled(JSONObject jSONObject) {
        if (com.bytedance.apm.launch.c.LAUNCH_TASK_TRACING_SERVICE_NAME.equals(this.f2709b)) {
            return com.bytedance.apm.samplers.c.getPerfAllowSwitch("start_trace");
        }
        return d.getInstance().isErrorOrSampleHit(this.f2710c, this.f2709b) != 0;
    }

    @Override // com.bytedance.apm.data.b
    public String getSubTypeLabel() {
        return this.d;
    }
}
