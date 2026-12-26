package com.google.android.play.core.tasks;

/* loaded from: classes2.dex */
final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f3440a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f3441b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar, Task task) {
        this.f3441b = dVar;
        this.f3440a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnFailureListener onFailureListener;
        OnFailureListener onFailureListener2;
        obj = this.f3441b.f3443b;
        synchronized (obj) {
            onFailureListener = this.f3441b.f3444c;
            if (onFailureListener != null) {
                onFailureListener2 = this.f3441b.f3444c;
                onFailureListener2.onFailure(this.f3440a.getException());
            }
        }
    }
}
