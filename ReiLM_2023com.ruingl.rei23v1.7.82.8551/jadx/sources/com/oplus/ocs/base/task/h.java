package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class h<TResult> implements b<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private Executor f3571a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3572b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private volatile OnFailureListener f3573c;

    public h(Executor executor, OnFailureListener onFailureListener) {
        com.oplus.ocs.base.utils.d.a(executor, "Executor is not null");
        com.oplus.ocs.base.utils.d.a(onFailureListener, "OnFailureListener is not null");
        this.f3571a = executor;
        this.f3573c = onFailureListener;
    }

    public final OnFailureListener a() {
        OnFailureListener onFailureListener;
        synchronized (this.f3572b) {
            onFailureListener = this.f3573c;
        }
        return onFailureListener;
    }

    @Override // com.oplus.ocs.base.task.b
    public final void a(Task<TResult> task) {
        com.oplus.ocs.base.utils.d.a(task, "Task is not null");
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        synchronized (this.f3572b) {
            if (this.f3573c == null) {
                return;
            }
            this.f3571a.execute(new i(this, task));
        }
    }
}
