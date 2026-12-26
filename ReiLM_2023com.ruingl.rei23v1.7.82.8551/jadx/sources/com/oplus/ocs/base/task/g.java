package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private f f3569a;

    /* renamed from: b, reason: collision with root package name */
    private Task f3570b;

    public g(f fVar, Task task) {
        this.f3569a = fVar;
        this.f3570b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f3569a.f3566a) {
            if (this.f3569a.a() != null) {
                this.f3569a.a().onComplete(this.f3570b);
            }
        }
    }
}
