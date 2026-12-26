package com.bytedance.apm.entity;

/* compiled from: ReportTrafficEntity.java */
/* loaded from: classes.dex */
public class h extends k {

    /* renamed from: a, reason: collision with root package name */
    private long f808a;

    public h(long j, int i, int i2, int i3, long j2, long j3, long j4) {
        super(j, i, i2, i3, j2, j4);
        this.f808a = j3;
    }

    public long getEndTime() {
        return this.f808a;
    }

    public long getStartTime() {
        return getTime();
    }
}
