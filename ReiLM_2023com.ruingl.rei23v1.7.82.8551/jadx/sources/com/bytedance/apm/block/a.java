package com.bytedance.apm.block;

/* compiled from: AbsLooperObserver.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f633a = false;

    public void doFrame(String str, long j, long j2) {
    }

    public void dispatchBegin(String str) {
        this.f633a = true;
    }

    public void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        this.f633a = false;
    }

    public boolean isDispatchBegin() {
        return this.f633a;
    }
}
