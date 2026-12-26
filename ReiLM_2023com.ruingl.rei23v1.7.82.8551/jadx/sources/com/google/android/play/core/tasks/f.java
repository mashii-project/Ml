package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class f<ResultT> implements g<ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f3447a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3448b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final OnSuccessListener<? super ResultT> f3449c;

    public f(Executor executor, OnSuccessListener<? super ResultT> onSuccessListener) {
        this.f3447a = executor;
        this.f3449c = onSuccessListener;
    }

    @Override // com.google.android.play.core.tasks.g
    public final void a(Task<ResultT> task) {
        if (task.isSuccessful()) {
            synchronized (this.f3448b) {
                if (this.f3449c == null) {
                    return;
                }
                this.f3447a.execute(new e(this, task));
            }
        }
    }
}
