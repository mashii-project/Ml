package com.bytedance.apm.battery.stats;

import com.bytedance.apm.battery.stats.info.b;

/* compiled from: AbsBatteryTimeStats.java */
/* loaded from: classes.dex */
public abstract class a<T extends com.bytedance.apm.battery.stats.info.b> extends c<T> implements h {
    private volatile int d;
    private long e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private long f616g;

    abstract void a(double d, double d2);

    protected abstract void a(T t, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str) {
        super(str);
        this.d = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.battery.stats.c
    public void a(long j, long j2) {
        this.f = 0;
        this.e = 0L;
        if (this.d > 0 && this.f616g > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            a(currentTimeMillis - this.f616g, this.f626b);
            this.f616g = currentTimeMillis;
        }
        super.a(j, j2);
        long currentTimeMillis2 = System.currentTimeMillis();
        double d = this.e;
        double d2 = currentTimeMillis2 - this.f625a;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = this.f;
        double d4 = currentTimeMillis2 - this.f625a;
        Double.isNaN(d3);
        Double.isNaN(d4);
        a((d / d2) * 60000.0d * 10.0d, (d3 / d4) * 60000.0d * 10.0d);
    }

    @Override // com.bytedance.apm.battery.stats.c
    protected void a(T t, long j, long j2) {
        this.f++;
        long j3 = t.startTime;
        if (j3 >= j) {
            j = j3;
        }
        long j4 = t.endTime;
        if (j4 > 0 && j2 >= j4) {
            j2 = j4;
        }
        a((a<T>) t, j2 - t.startTime);
        long j5 = j2 - j;
        if (j5 > 0) {
            this.e += j5;
        }
    }

    @Override // com.bytedance.apm.battery.stats.c, com.bytedance.apm.battery.stats.h
    public void onBack() {
        if (this.d > 0 && this.f616g > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            a(currentTimeMillis - this.f616g, this.f626b);
            this.f616g = currentTimeMillis;
        }
        super.onBack();
    }

    @Override // com.bytedance.apm.battery.stats.c, com.bytedance.apm.battery.stats.h
    public void onFront() {
        if (this.d > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            a(currentTimeMillis - this.f616g, this.f626b);
            this.f616g = currentTimeMillis;
        }
        super.onFront();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a() {
        this.d++;
        if (this.d == 1) {
            this.f616g = System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b() {
        this.d--;
        if (this.d == 0) {
            a(System.currentTimeMillis() - this.f616g, this.f626b);
            this.f616g = -1L;
        }
    }

    private void a(final long j, final boolean z) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.battery.stats.a.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(z, System.currentTimeMillis(), a.this.getType(), j));
            }
        });
    }
}
