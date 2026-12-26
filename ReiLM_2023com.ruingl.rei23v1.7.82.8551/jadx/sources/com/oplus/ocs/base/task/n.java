package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private m f3586a;

    /* renamed from: b, reason: collision with root package name */
    private Task f3587b;

    public n(m mVar, Task task) {
        this.f3586a = mVar;
        this.f3587b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task then = this.f3586a.f3583a.then(this.f3587b.getResult());
            if (then == null) {
                this.f3586a.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = TaskExecutors.CURRENT_THREAD;
            then.addOnSuccessListener(executor, this.f3586a);
            then.addOnFailureListener(executor, this.f3586a);
            then.addOnCanceledListener(executor, this.f3586a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f3586a.onFailure((Exception) e.getCause());
            } else {
                this.f3586a.onFailure(e);
            }
        } catch (Exception e2) {
            this.f3586a.onFailure(e2);
        }
    }
}
