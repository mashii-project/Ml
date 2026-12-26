package com.bytedance.apm6.memory.config;

/* compiled from: MemoryConfig.java */
/* loaded from: classes.dex */
public final class a {
    public static final double BENCHMARK_RATE = 0.8d;
    public static final long MEM_MONITOR_INTERVAL_SECONDS = 120;
    public static final double REACH_TOP_MIN_RATE = 0.5d;

    /* renamed from: a, reason: collision with root package name */
    private long f1537a;

    /* renamed from: b, reason: collision with root package name */
    private double f1538b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1539c;
    private boolean d;
    private boolean e;
    private boolean f;

    public a(long j, double d, boolean z, boolean z2, boolean z3, boolean z4) {
        if (j <= 0) {
            this.f1537a = 120L;
        } else {
            this.f1537a = j;
        }
        this.f1538b = d;
        this.f = z4;
        this.f1539c = z;
        this.d = z2;
        this.e = z3;
    }

    public boolean isApm6SampleEnable() {
        return this.f;
    }

    public double memoryTopCheckThreshold() {
        double d = this.f1538b;
        if (d > 0.5d) {
            return d;
        }
        return 0.8d;
    }

    public long memoryCollectionInterval() {
        return this.f1537a;
    }

    public boolean isStopWhenBackground() {
        return this.f1539c;
    }

    public boolean isRealTimeMemEnable() {
        return this.d;
    }

    public boolean isUploadEnable() {
        return this.e;
    }

    public void setRealTimeMemEnable(boolean z) {
        this.d = z;
    }

    public void setStopWhenBackground(boolean z) {
        this.f1539c = z;
    }

    public String toString() {
        return "MemoryConfig{memoryCollectionInterval=" + this.f1537a + ", memoryTopCheckThreshold=" + this.f1538b + ", isStopWhenBackground=" + this.f1539c + ", isRealTimeMemEnable=" + this.d + ", isUploadEnable=" + this.e + ", isApm6SampleEnable=" + this.f + '}';
    }
}
