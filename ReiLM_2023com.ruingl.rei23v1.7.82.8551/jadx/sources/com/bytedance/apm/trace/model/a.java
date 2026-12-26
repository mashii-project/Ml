package com.bytedance.apm.trace.model;

import android.os.Process;
import com.bytedance.tracing.internal.e;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: AbsTracing.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected long f1159a;

    /* renamed from: c, reason: collision with root package name */
    protected com.bytedance.apm.trace.api.d f1161c;

    /* renamed from: b, reason: collision with root package name */
    protected Map<String, String> f1160b = new ConcurrentHashMap();
    protected List<String> d = new CopyOnWriteArrayList();

    public abstract void cancelTrace();

    public abstract void endTrace(long j);

    public abstract void finishSpan(long j, JSONObject jSONObject, boolean z);

    public a(com.bytedance.apm.trace.api.d dVar) {
        this.f1161c = dVar;
    }

    public void addTag(String str, String str2) {
        this.f1160b.put(str, str2);
    }

    public void startTrace(long j) {
        this.f1159a = j;
    }

    public com.bytedance.apm.trace.api.a createSpan(String str) {
        return new d(str, e.VALUE_TRACING, this);
    }

    public com.bytedance.apm.trace.api.c createWindowSpan(String str) {
        return new d(str, e.VALUE_TRACING_WINDOW, this);
    }

    public com.bytedance.apm.trace.api.a createSpan(String str, long j) {
        return new d(str, e.VALUE_TRACING, this, j);
    }

    public com.bytedance.apm.trace.api.c createWindowSpan(String str, long j) {
        return new d(str, e.VALUE_TRACING_WINDOW, this, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(JSONObject jSONObject, boolean z) {
        jSONObject.put("service", this.f1161c.getService());
        jSONObject.put(e.KEY_TRACE_ID, this.f1161c.getTraceId() + "");
        if (this.f1161c.isForceTrace()) {
            jSONObject.put("hit_rules", 1);
            jSONObject.put(e.KEY_SAMPLE_RATE, 1);
        } else {
            jSONObject.put("hit_rules", com.bytedance.tracing.internal.d.getInstance().isErrorOrSampleHit(z, this.f1161c.getService()));
            jSONObject.put(e.KEY_SAMPLE_RATE, com.bytedance.tracing.internal.d.getInstance().getSampleRate(this.f1161c.getService()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        if (this.d.contains(str)) {
            return;
        }
        this.d.add(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a() {
        if (com.bytedance.apm.c.isDebugMode()) {
            for (String str : this.d) {
                if (this.f1160b.containsKey(str)) {
                    com.bytedance.apm.launch.b.getInstance().logE("span's tag key can't be same as trace's tag key: " + str);
                    Process.killProcess(Process.myPid());
                }
            }
        }
    }
}
