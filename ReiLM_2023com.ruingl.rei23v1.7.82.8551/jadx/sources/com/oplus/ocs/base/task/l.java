package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Task f3581a;

    /* renamed from: b, reason: collision with root package name */
    private c f3582b;

    public l(c cVar, Task task) {
        this.f3582b = cVar;
        this.f3581a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3581a.isCanceled()) {
            this.f3582b.f3560b.tryCancel();
            return;
        }
        Object obj = null;
        try {
            obj = this.f3582b.f3559a.then(this.f3581a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f3582b.f3560b.setException((Exception) e.getCause());
            } else {
                this.f3582b.f3560b.setException(e);
            }
        } catch (Exception e2) {
            this.f3582b.f3560b.setException(e2);
        }
        this.f3582b.f3560b.setResult(obj);
    }
}
