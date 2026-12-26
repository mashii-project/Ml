package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private d f3565a;

    public e(d dVar) {
        this.f3565a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3565a.a() != null) {
            this.f3565a.a().onCanceled();
        }
    }
}
