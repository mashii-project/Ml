package com.google.android.play.core.tasks;

/* loaded from: classes2.dex */
final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Task f3435a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f3436b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, Task task) {
        this.f3436b = bVar;
        this.f3435a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCompleteListener onCompleteListener;
        OnCompleteListener onCompleteListener2;
        obj = this.f3436b.f3438b;
        synchronized (obj) {
            onCompleteListener = this.f3436b.f3439c;
            if (onCompleteListener != null) {
                onCompleteListener2 = this.f3436b.f3439c;
                onCompleteListener2.onComplete(this.f3435a);
            }
        }
    }
}
