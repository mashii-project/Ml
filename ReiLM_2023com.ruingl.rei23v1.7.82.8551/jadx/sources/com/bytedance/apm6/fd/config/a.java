package com.bytedance.apm6.fd.config;

/* compiled from: FdConfig.java */
/* loaded from: classes.dex */
public class a {
    public static final long DEFAULT_COLLECT_INTERVAL_MINUTE = 10;
    public static final int DEFAULT_FD_COUNT_THRESHOLD = 800;

    /* renamed from: a, reason: collision with root package name */
    private long f1460a;

    /* renamed from: b, reason: collision with root package name */
    private long f1461b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1462c;

    public a(long j, long j2, boolean z) {
        this.f1460a = j;
        this.f1461b = j2;
        this.f1462c = z;
    }

    public long getFdCountThreshold() {
        return this.f1460a;
    }

    public long getCollectIntervalMs() {
        return this.f1461b;
    }

    public boolean isSampled() {
        return this.f1462c;
    }

    public String toString() {
        return "FdConfig{fdCountThreshold=" + this.f1460a + ", collectIntervalMs=" + this.f1461b + ", isSampled=" + this.f1462c + '}';
    }
}
