package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class d<ResultT> implements g<ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f3442a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3443b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final OnFailureListener f3444c;

    public d(Executor executor, OnFailureListener onFailureListener) {
        this.f3442a = executor;
        this.f3444c = onFailureListener;
    }

    @Override // com.google.android.play.core.tasks.g
    public final void a(Task<ResultT> task) {
        if (task.isSuccessful()) {
            return;
        }
        synchronized (this.f3443b) {
            if (this.f3444c == null) {
                return;
            }
            this.f3442a.execute(new c(this, task));
        }
    }
}
