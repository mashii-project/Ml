package com.bytedance.apm.trace.model;

import com.bytedance.tracing.internal.e;
import com.bytedance.tracing.internal.f;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IndependentTracing.java */
/* loaded from: classes.dex */
public class c extends a {
    private AtomicBoolean e;

    public c(com.bytedance.apm.trace.api.d dVar) {
        super(dVar);
        this.e = new AtomicBoolean(false);
    }

    @Override // com.bytedance.apm.trace.model.a
    public void endTrace(long j) {
        if (this.e.get()) {
            return;
        }
        this.e.set(true);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(e.KEY_START_TIMESTAMP, this.f1159a);
            jSONObject.put(e.KEY_END_TIMESTAMP, System.currentTimeMillis());
            jSONObject.put(e.KEY_FINISH_FLAG, 1);
            jSONObject.put(e.KEY_REPORT_MODE, 0);
            jSONObject.put("log_type", e.TRACE_LOG_TYPE);
            a(jSONObject, false);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new f(jSONObject, this.f1161c.getService(), false, "tracing"));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.apm.trace.model.a
    public void finishSpan(long j, JSONObject jSONObject, boolean z) {
        if (jSONObject == null || this.e.get()) {
            return;
        }
        try {
            a(jSONObject, z);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new f(jSONObject, this.f1161c.getService(), z, "tracing"));
        } catch (JSONException unused) {
        }
    }

    @Override // com.bytedance.apm.trace.model.a
    public void cancelTrace() {
        this.e.set(true);
    }
}
