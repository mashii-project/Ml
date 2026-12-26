package com.oplus.ocs.base.task;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Callable f3557a;

    /* renamed from: b, reason: collision with root package name */
    private TaskImpl f3558b;

    public a(TaskImpl taskImpl, Callable callable) {
        this.f3558b = taskImpl;
        this.f3557a = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3558b.setResult(this.f3557a.call());
        } catch (Exception e) {
            this.f3558b.setException(e);
        }
    }
}
