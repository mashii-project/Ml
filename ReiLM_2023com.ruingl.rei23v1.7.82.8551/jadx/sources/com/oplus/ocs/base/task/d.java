package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class d<TResult> implements b<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private Executor f3562a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3563b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private volatile OnCanceledListener f3564c;

    public d(Executor executor, OnCanceledListener onCanceledListener) {
        com.oplus.ocs.base.utils.d.a(executor, "Executor is not null");
        com.oplus.ocs.base.utils.d.a(onCanceledListener, "OnCanceledListener is not null");
        this.f3562a = executor;
        this.f3564c = onCanceledListener;
    }

    public final OnCanceledListener a() {
        OnCanceledListener onCanceledListener;
        synchronized (this.f3563b) {
            onCanceledListener = this.f3564c;
        }
        return onCanceledListener;
    }

    @Override // com.oplus.ocs.base.task.b
    public final void a(Task task) {
        com.oplus.ocs.base.utils.d.a(task, "Task is not null");
        if (task.isCanceled()) {
            synchronized (this.f3563b) {
                if (this.f3564c == null) {
                    return;
                }
                this.f3562a.execute(new e(this));
            }
        }
    }
}
