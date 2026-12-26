package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
final class b<ResultT> implements g<ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f3437a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3438b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final OnCompleteListener<ResultT> f3439c;

    public b(Executor executor, OnCompleteListener<ResultT> onCompleteListener) {
        this.f3437a = executor;
        this.f3439c = onCompleteListener;
    }

    @Override // com.google.android.play.core.tasks.g
    public final void a(Task<ResultT> task) {
        synchronized (this.f3438b) {
            if (this.f3439c == null) {
                return;
            }
            this.f3437a.execute(new a(this, task));
        }
    }
}
