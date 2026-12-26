package com.bytedance.tracing.core;

/* compiled from: SpanContext.java */
@Deprecated
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f2686a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2687b;

    /* renamed from: c, reason: collision with root package name */
    private long f2688c;
    private final String d;
    private final long e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private d f2689g;

    /* compiled from: SpanContext.java */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    b(String str, long j, long j2, String str2, long j3, long j4) {
        this.f2686a = str;
        this.f2687b = j;
        this.f2688c = j2;
        this.d = str2;
        this.e = j3;
        this.f = j4;
    }

    public b(String str, String str2) {
        this.f2686a = str;
        this.d = str2;
        this.f2687b = com.bytedance.tracing.internal.utils.a.uniqueId();
        this.e = com.bytedance.tracing.internal.utils.a.uniqueId();
    }

    public synchronized d getTracer() {
        if (this.f2689g == null) {
            this.f2689g = new d(this);
        }
        return this.f2689g;
    }

    public b makeChild(String str) {
        return new b(this.f2686a, this.f2687b, this.e, str, com.bytedance.tracing.internal.utils.a.uniqueId(), 0L);
    }

    public b makeChildAndRef(String str, long j) {
        return new b(this.f2686a, this.f2687b, this.e, str, com.bytedance.tracing.internal.utils.a.uniqueId(), j);
    }

    public String toString() {
        return "SpanContext{service='" + this.f2686a + "', traceId='" + this.f2687b + "', parentId='" + this.f2688c + "', operationName='" + this.d + "', spanId='" + this.e + "'}";
    }

    public String getService() {
        return this.f2686a;
    }

    public long getTraceId() {
        return this.f2687b;
    }

    public long getParentId() {
        return this.f2688c;
    }

    public String getOperationName() {
        return this.d;
    }

    public long getSpanId() {
        return this.e;
    }

    public long getRefId() {
        return this.f;
    }
}
