package com.bytedance.tracing.core;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: Span.java */
@Deprecated
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2681a = "Span";

    /* renamed from: b, reason: collision with root package name */
    private long f2682b;

    /* renamed from: c, reason: collision with root package name */
    private long f2683c;
    private String d;
    private String e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f2684g;
    private long h;
    private long i;
    private String j;
    private Map<String, String> k;
    private List<com.bytedance.tracing.internal.b> l;
    private boolean m;
    private b n;

    public a(b bVar) {
        this.n = bVar;
        this.f2682b = bVar.getTraceId();
        this.f2683c = bVar.getParentId();
        this.d = bVar.getService();
        this.e = bVar.getOperationName();
        this.f = bVar.getSpanId();
        this.f2684g = bVar.getRefId();
    }

    public a(String str, String str2) {
        this(str, str2, com.bytedance.tracing.internal.utils.a.uniqueId(), 0L, com.bytedance.tracing.internal.utils.a.uniqueId(), 0L);
    }

    public a(String str, String str2, long j, long j2, long j3, long j4) {
        this.f2682b = j;
        this.f2683c = j2;
        this.d = str;
        this.e = str2;
        this.f = j3;
        this.f2684g = j4;
    }

    public a start() {
        this.h = System.currentTimeMillis();
        return this;
    }

    public void finish() {
        this.i = System.currentTimeMillis();
        this.j = Thread.currentThread().getName();
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.tracing.core.a.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.tracing.internal.c(a.this));
            }
        });
    }

    public a makeChild(String str) {
        return new a(this.d, str, this.f2682b, this.f, com.bytedance.tracing.internal.utils.a.uniqueId(), 0L);
    }

    public a makeChildAndRef(String str, long j) {
        return new a(this.d, str, this.f2682b, this.f, com.bytedance.tracing.internal.utils.a.uniqueId(), j);
    }

    public a addReference(long j) {
        this.f2684g = j;
        return this;
    }

    public a addLog(String str) {
        if (str == null) {
            return this;
        }
        if (this.l == null) {
            this.l = new LinkedList();
        }
        this.l.add(new com.bytedance.tracing.internal.b(System.currentTimeMillis(), str, null));
        return this;
    }

    public a addLog(String str, Map<String, String> map) {
        if (str == null) {
            return this;
        }
        if (this.l == null) {
            this.l = new LinkedList();
        }
        this.l.add(new com.bytedance.tracing.internal.b(System.currentTimeMillis(), str, map));
        return this;
    }

    public a setErrorTag(String str) {
        return addTag("error", str);
    }

    public a addTag(String str, String str2) {
        if (this.k == null) {
            this.k = new HashMap();
        }
        if (TextUtils.equals(str, "error")) {
            this.m = true;
        }
        this.k.put(str, str2);
        return this;
    }

    public long getStartTs() {
        return this.h;
    }

    public long getFinishTs() {
        return this.i;
    }

    public String getThreadName() {
        return this.j;
    }

    public Map<String, String> getTags() {
        return this.k;
    }

    public List<com.bytedance.tracing.internal.b> getLogs() {
        return this.l;
    }

    public boolean isErrorTag() {
        return this.m;
    }

    public long getRefId() {
        return this.f2684g;
    }

    public long getTraceId() {
        return this.f2682b;
    }

    public long getParentId() {
        return this.f2683c;
    }

    public String getOperationName() {
        return this.e;
    }

    public String getServiceName() {
        return this.d;
    }

    public long getSpanId() {
        return this.f;
    }

    public b getContext() {
        return this.n;
    }

    public String toString() {
        return "Span{traceId='" + this.f2682b + "', parentId='" + this.f2683c + "', serviceName='" + this.d + "', operationName='" + this.e + "', spanId='" + this.f + "', refId='" + this.f2684g + "', startTs=" + this.h + ", finishTs=" + this.i + ", threadName='" + this.j + "', tags=" + this.k + ", logs=" + this.l + ", errorTag=" + this.m + '}';
    }
}
