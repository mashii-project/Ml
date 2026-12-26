package com.bytedance.apm.trace.model.wrapper;

/* compiled from: AbsTracingWrapper.java */
/* loaded from: classes.dex */
public abstract class a implements com.bytedance.apm.trace.api.wrapper.a {

    /* renamed from: a, reason: collision with root package name */
    protected final com.bytedance.apm.trace.api.d f1169a;

    /* renamed from: b, reason: collision with root package name */
    protected long f1170b;

    /* renamed from: c, reason: collision with root package name */
    private long f1171c;

    public a(com.bytedance.apm.trace.api.d dVar) {
        this.f1169a = dVar;
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void start() {
        long id = Thread.currentThread().getId();
        this.f1170b = id;
        this.f1171c = id;
        this.f1169a.start();
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void startWithCross() {
        long id = Thread.currentThread().getId();
        this.f1170b = id;
        this.f1171c = id;
        this.f1169a.startWithCross();
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void end() {
        a(this.f1171c);
        this.f1169a.end();
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void end(long j) {
        a(this.f1171c);
        this.f1169a.end(j);
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void cancel() {
        a(this.f1171c);
        this.f1169a.cancel();
    }

    @Override // com.bytedance.apm.trace.api.wrapper.a
    public void addTracingTag(String str, String str2) {
        this.f1169a.addTracingTag(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(long j) {
        if (com.bytedance.apm.c.isDebugMode() && Thread.currentThread().getId() != j) {
            throw new IllegalStateException("ITracingWrapper start() should invoke in same thread as end()");
        }
    }
}
