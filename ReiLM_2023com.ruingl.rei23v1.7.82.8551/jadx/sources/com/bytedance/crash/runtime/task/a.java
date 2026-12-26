package com.bytedance.crash.runtime.task;

import android.os.Handler;

/* compiled from: BaseTask.java */
/* loaded from: classes.dex */
abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f2116a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2117b;

    /* renamed from: c, reason: collision with root package name */
    private final long f2118c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Handler handler, long j, long j2) {
        this.f2116a = handler;
        this.f2117b = j;
        this.f2118c = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        if (j > 0) {
            this.f2116a.postDelayed(this, j);
        } else {
            this.f2116a.post(this);
        }
    }

    public Handler getHandler() {
        return this.f2116a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return this.f2118c;
    }
}
