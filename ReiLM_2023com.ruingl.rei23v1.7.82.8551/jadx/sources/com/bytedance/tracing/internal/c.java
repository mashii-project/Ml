package com.bytedance.tracing.internal;

import com.bytedance.apm.util.m;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TraceData.java */
@Deprecated
/* loaded from: classes2.dex */
public class c implements com.bytedance.apm.data.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f2703a;

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.tracing.core.a f2704b;

    @Override // com.bytedance.apm.data.b
    public String getSubTypeLabel() {
        return "tracing";
    }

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

    public c(com.bytedance.tracing.core.a aVar) {
        this.f2703a = aVar.getServiceName();
        this.f2704b = aVar;
    }

    @Override // com.bytedance.apm.data.b
    public JSONObject packLog() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", e.VALUE_TRACING);
            jSONObject.put("service", this.f2703a);
            jSONObject.put(e.KEY_TRACE_ID, this.f2704b.getTraceId() + "");
            jSONObject.put(e.KEY_SPAN_ID, this.f2704b.getSpanId() + "");
            jSONObject.put(e.KEY_OP_NAME, this.f2704b.getOperationName());
            jSONObject.put(e.KEY_PARENT_ID, this.f2704b.getParentId() + "");
            jSONObject.put(e.KEY_REF_ID, this.f2704b.getRefId() + "");
            jSONObject.put(e.KEY_START_TIMESTAMP, this.f2704b.getStartTs());
            jSONObject.put(e.KEY_END_TIMESTAMP, this.f2704b.getFinishTs());
            Map<String, String> tags = this.f2704b.getTags();
            if (tags != null && !tags.isEmpty()) {
                jSONObject.put(e.KEY_TAGS, new JSONObject(this.f2704b.getTags()));
            }
            List<b> logs = this.f2704b.getLogs();
            if (!m.isEmpty(logs)) {
                JSONArray jSONArray = new JSONArray();
                Iterator<b> it = logs.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJson());
                }
                jSONObject.put(e.KEY_LOGS, jSONArray);
            }
            jSONObject.put(e.KEY_THREAD_NAME, this.f2704b.getThreadName());
            jSONObject.put("hit_rules", d.getInstance().isErrorOrSampleHit(this.f2704b.isErrorTag(), this.f2703a));
            jSONObject.put(e.KEY_SAMPLE_RATE, d.getInstance().getSampleRate(this.f2703a));
            jSONObject.put(e.KEY_FINISH_FLAG, 1);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.apm.data.b
    public boolean isSampled(JSONObject jSONObject) {
        return d.getInstance().isErrorOrSampleHit(this.f2704b.isErrorTag(), this.f2703a) != 0;
    }
}
