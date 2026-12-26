package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private j f3579a;

    /* renamed from: b, reason: collision with root package name */
    private Task f3580b;

    public k(j jVar, Task task) {
        this.f3579a = jVar;
        this.f3580b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3579a.a() != null) {
            this.f3579a.a().onSuccess(this.f3580b.getResult());
        }
    }
}
