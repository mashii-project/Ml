package com.bytedance.apm.entity;

/* compiled from: TrafficLogEntity.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private long f813a;

    /* renamed from: b, reason: collision with root package name */
    private int f814b;

    /* renamed from: c, reason: collision with root package name */
    private int f815c;
    private int d;
    private long e;
    private long f;

    public k(long j, int i, int i2, int i3, long j2) {
        this.f813a = j;
        this.f814b = i2;
        this.f815c = i3;
        this.d = i;
        this.e = j2;
    }

    public k(long j, int i, int i2, int i3, long j2, long j3) {
        this.f813a = j;
        this.f814b = i2;
        this.f815c = i3;
        this.d = i;
        this.e = j2;
        this.f = j3;
    }

    public long getValue() {
        return this.f813a;
    }

    public int getNetType() {
        return this.f814b;
    }

    public int getSend() {
        return this.f815c;
    }

    public int getFront() {
        return this.d;
    }

    public long getTime() {
        return this.e;
    }

    public long getSid() {
        return this.f;
    }

    public String toString() {
        return "TrafficLogEntity{value=" + this.f813a + ", netType=" + this.f814b + ", send=" + this.f815c + ", front=" + this.d + ", time=" + this.e + ", sid=" + this.f + '}';
    }
}
