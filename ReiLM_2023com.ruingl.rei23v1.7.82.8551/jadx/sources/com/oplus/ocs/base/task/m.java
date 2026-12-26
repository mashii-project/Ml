package com.oplus.ocs.base.task;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class m<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, b<TResult> {

    /* renamed from: a, reason: collision with root package name */
    public SuccessContinuation<TResult, TContinuationResult> f3583a;

    /* renamed from: b, reason: collision with root package name */
    private Executor f3584b;

    /* renamed from: c, reason: collision with root package name */
    private TaskImpl<TContinuationResult> f3585c;

    public m(Executor executor, SuccessContinuation<TResult, TContinuationResult> successContinuation, TaskImpl<TContinuationResult> taskImpl) {
        com.oplus.ocs.base.utils.d.a(executor, "executor is not null");
        com.oplus.ocs.base.utils.d.a(successContinuation, "successContinuation is not null");
        com.oplus.ocs.base.utils.d.a(taskImpl, "task is not null");
        this.f3584b = executor;
        this.f3583a = successContinuation;
        this.f3585c = taskImpl;
    }

    @Override // com.oplus.ocs.base.task.b
    public final void a(Task<TResult> task) {
        com.oplus.ocs.base.utils.d.a(task, "task is not null");
        this.f3584b.execute(new n(this, task));
    }

    @Override // com.oplus.ocs.base.task.OnCanceledListener
    public final void onCanceled() {
        this.f3585c.tryCancel();
    }

    @Override // com.oplus.ocs.base.task.OnFailureListener
    public final void onFailure(Exception exc) {
        com.oplus.ocs.base.utils.d.a(exc, "param exception is not null");
        this.f3585c.setException(exc);
    }

    @Override // com.oplus.ocs.base.task.OnSuccessListener
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f3585c.setResult(tcontinuationresult);
    }
}
