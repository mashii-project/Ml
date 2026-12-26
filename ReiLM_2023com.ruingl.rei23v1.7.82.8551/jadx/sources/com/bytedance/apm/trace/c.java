package com.bytedance.apm.trace;

/* compiled from: PageLoadTrace.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1102a = "PageLoadTrace";

    /* renamed from: b, reason: collision with root package name */
    private f f1103b;

    /* renamed from: c, reason: collision with root package name */
    private String f1104c;
    private int d;

    public c(String str) {
        this(str, 1);
    }

    public c(String str, int i) {
        this.f1104c = str;
        this.d = i;
    }

    public void startTrace() {
        f fVar = new f("page_load_trace", this.d == 1 ? "activity" : "fragment");
        this.f1103b = fVar;
        fVar.startTrace();
    }

    public void startSpan(String str) {
        f fVar = this.f1103b;
        if (fVar != null) {
            fVar.startSpan("", str);
        }
    }

    public void endSpan(String str) {
        f fVar = this.f1103b;
        if (fVar != null) {
            fVar.endSpan("", str);
        }
    }

    public void endTrace(int i, long j) {
        f fVar = this.f1103b;
        if (fVar != null) {
            fVar.endTrace(i, this.f1104c, j);
        }
    }

    public void cancelTrace() {
        f fVar = this.f1103b;
        if (fVar != null) {
            fVar.cancelTrace();
            this.f1103b = null;
        }
    }
}
