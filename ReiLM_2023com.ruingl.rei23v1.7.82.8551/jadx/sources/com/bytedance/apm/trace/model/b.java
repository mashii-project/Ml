package com.bytedance.apm.trace.model;

import android.util.Log;
import com.bytedance.tracing.internal.e;
import com.bytedance.tracing.internal.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BatchTracing.java */
/* loaded from: classes.dex */
public class b extends a {
    private List<JSONObject> e;
    private List<Long> f;

    /* renamed from: g, reason: collision with root package name */
    private AtomicBoolean f1162g;

    public b(com.bytedance.apm.trace.api.d dVar) {
        super(dVar);
        this.e = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        this.f1162g = new AtomicBoolean(false);
    }

    @Override // com.bytedance.apm.trace.model.a
    public void endTrace(long j) {
        if (this.f1162g.get()) {
            return;
        }
        this.f1162g.set(true);
        try {
            try {
                a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(e.KEY_START_TIMESTAMP, this.f1159a);
                jSONObject.put(e.KEY_END_TIMESTAMP, j);
                jSONObject.put(e.KEY_FINISH_FLAG, 1);
                jSONObject.put(e.KEY_REPORT_MODE, 1);
                jSONObject.put(e.KEY_INSERT_MODE, 2);
                jSONObject.put("log_type", e.TRACE_LOG_TYPE);
                a(jSONObject, false);
                if (this.f1160b != null && !this.f1160b.isEmpty()) {
                    jSONObject.put(e.KEY_TAGS, new JSONObject(this.f1160b));
                }
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                Iterator<JSONObject> it = this.e.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                com.bytedance.apm.launch.b.getInstance().logD(com.bytedance.tracing.internal.a.wrapData(jSONArray) + "");
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new f(com.bytedance.tracing.internal.a.wrapData(jSONArray), this.f1161c.getService(), false, "batch_tracing"));
            } catch (JSONException e) {
                com.bytedance.apm.logging.e.e("TracingData", "error when BatchTracing end trace: " + e.getLocalizedMessage());
            }
        } finally {
            this.e.clear();
        }
    }

    @Override // com.bytedance.apm.trace.model.a
    public void finishSpan(long j, JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        if (this.f1162g.get()) {
            com.bytedance.apm.launch.b.getInstance().logE(jSONObject + " is end after Trace finish not Trace not being !!!!!, it will be ignore!!!!");
            return;
        }
        if (this.f.contains(Long.valueOf(j))) {
            return;
        }
        try {
            if (this.f1161c.isForceTrace() || com.bytedance.tracing.internal.d.getInstance().isErrorOrSampleHit(z, this.f1161c.getService()) != 0) {
                a(jSONObject, z);
                this.e.add(jSONObject);
                this.f.add(Long.valueOf(j));
            }
        } catch (Throwable th) {
            Log.e("TracingData", "error: " + th.getLocalizedMessage());
        }
    }

    @Override // com.bytedance.apm.trace.model.a
    public void cancelTrace() {
        this.f1162g.set(true);
        this.e.clear();
        this.f.clear();
    }
}
