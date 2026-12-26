package com.bytedance.apm6.util.timetask;

/* compiled from: AsyncTask.java */
/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final long f1589a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1590b;

    /* renamed from: c, reason: collision with root package name */
    private long f1591c;

    public a() {
        this(0L);
    }

    public a(long j) {
        this(j, 0L);
    }

    public a(long j, long j2) {
        this.f1589a = j;
        this.f1591c = j2;
        if (j2 > 0) {
            this.f1590b = true;
        }
    }

    public final long getInitialDelay() {
        return this.f1589a;
    }

    public final boolean isLoop() {
        return this.f1590b;
    }

    public final long getLoopInterval() {
        return this.f1591c;
    }
}
