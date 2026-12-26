package com.google.android.play.core.tasks;

/* loaded from: classes2.dex */
public class NativeOnCompleteListener implements OnCompleteListener<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final long f3432a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3433b;

    public NativeOnCompleteListener(long j, int i) {
        this.f3432a = j;
        this.f3433b = i;
    }

    public native void nativeOnComplete(long j, int i, Object obj, int i2);

    @Override // com.google.android.play.core.tasks.OnCompleteListener
    public void onComplete(Task<Object> task) {
        if (!task.isComplete()) {
            int i = this.f3433b;
            StringBuilder sb = new StringBuilder(50);
            sb.append("onComplete called for incomplete task: ");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        }
        if (task.isSuccessful()) {
            nativeOnComplete(this.f3432a, this.f3433b, task.getResult(), 0);
            return;
        }
        Exception exception = task.getException();
        if (!(exception instanceof j)) {
            nativeOnComplete(this.f3432a, this.f3433b, null, -100);
            return;
        }
        int errorCode = ((j) exception).getErrorCode();
        if (errorCode != 0) {
            nativeOnComplete(this.f3432a, this.f3433b, null, errorCode);
            return;
        }
        int i2 = this.f3433b;
        StringBuilder sb2 = new StringBuilder(51);
        sb2.append("TaskException has error code 0 on task: ");
        sb2.append(i2);
        throw new IllegalStateException(sb2.toString());
    }
}
