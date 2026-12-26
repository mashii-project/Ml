package com.oplus.ocs.base.task;

/* loaded from: classes2.dex */
public class TaskCompletionSource<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private TaskImpl<TResult> f3547a = new TaskImpl<>();

    public Task<TResult> getTask() {
        return this.f3547a;
    }

    public void setException(Exception exc) {
        com.oplus.ocs.base.utils.d.a(exc);
        this.f3547a.setException(exc);
    }

    public void setResult(TResult tresult) {
        this.f3547a.setResult(tresult);
    }

    public boolean trySetException(Exception exc) {
        com.oplus.ocs.base.utils.d.a(exc);
        return this.f3547a.trySetException(exc);
    }

    public boolean trySetResult(TResult tresult) {
        return this.f3547a.trySetResult(tresult);
    }
}
