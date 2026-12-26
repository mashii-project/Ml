package com.google.android.play.core.tasks;

/* loaded from: classes2.dex */
final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f3445a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f3446b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f fVar, Task task) {
        this.f3446b = fVar;
        this.f3445a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnSuccessListener onSuccessListener;
        OnSuccessListener onSuccessListener2;
        obj = this.f3446b.f3448b;
        synchronized (obj) {
            onSuccessListener = this.f3446b.f3449c;
            if (onSuccessListener != null) {
                onSuccessListener2 = this.f3446b.f3449c;
                onSuccessListener2.onSuccess(this.f3445a.getResult());
            }
        }
    }
}
