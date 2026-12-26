package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private h f3574a;

    /* renamed from: b, reason: collision with root package name */
    private Task f3575b;

    public i(h hVar, Task task) {
        this.f3574a = hVar;
        this.f3575b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3574a.a() != null) {
            this.f3574a.a().onFailure(this.f3575b.getException());
        }
    }
}
