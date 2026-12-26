package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class c<TResult, TContinuationResult> implements b<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public Continuation<TResult, TContinuationResult> f3559a;

    /* renamed from: b, reason: collision with root package name */
    public TaskImpl<TContinuationResult> f3560b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f3561c;

    public c(Executor executor, Continuation<TResult, TContinuationResult> continuation, TaskImpl<TContinuationResult> taskImpl) {
        com.oplus.ocs.base.utils.d.a(executor, "Executor is not null");
        com.oplus.ocs.base.utils.d.a(continuation, "Continuation is not null");
        com.oplus.ocs.base.utils.d.a(taskImpl, "TaskImpl is not null");
        this.f3561c = executor;
        this.f3559a = continuation;
        this.f3560b = taskImpl;
    }

    @Override // com.oplus.ocs.base.task.b
    public final void a(Task<TResult> task) {
        com.oplus.ocs.base.utils.d.a(task, "Task is not null");
        this.f3561c.execute(new l(this, task));
    }
}
