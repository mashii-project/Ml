package com.bytedance.apm.entity;

import java.util.ArrayList;
import java.util.List;

/* compiled from: TrafficEntity.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private long f809a;

    /* renamed from: b, reason: collision with root package name */
    private long f810b;
    public long backTotalBytes;

    /* renamed from: c, reason: collision with root package name */
    private long f811c;
    private long d;
    private long e;
    private long f;
    public long frontTotalBytes;

    /* renamed from: g, reason: collision with root package name */
    private long f812g;
    private long h;
    public long sid;

    public List<k> convertToTrafficLogList() {
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.d;
        if (j > 0) {
            arrayList.add(new k(j, 1, 0, 0, currentTimeMillis));
        }
        long j2 = this.f811c;
        if (j2 > 0) {
            arrayList.add(new k(j2, 1, 0, 1, currentTimeMillis));
        }
        long j3 = this.f810b;
        if (j3 > 0) {
            arrayList.add(new k(j3, 1, 1, 0, currentTimeMillis));
        }
        long j4 = this.f809a;
        if (j4 > 0) {
            arrayList.add(new k(j4, 1, 1, 1, currentTimeMillis));
        }
        long j5 = this.h;
        if (j5 > 0) {
            arrayList.add(new k(j5, 0, 0, 0, currentTimeMillis));
        }
        long j6 = this.f812g;
        if (j6 > 0) {
            arrayList.add(new k(j6, 0, 0, 1, currentTimeMillis));
        }
        long j7 = this.f;
        if (j7 > 0) {
            arrayList.add(new k(j7, 0, 1, 0, currentTimeMillis));
        }
        long j8 = this.e;
        if (j8 > 0) {
            arrayList.add(new k(j8, 0, 1, 1, currentTimeMillis));
        }
        return arrayList;
    }

    public void setSid(long j) {
        this.sid = j;
    }

    public long getFrontWifiSendBytes() {
        return this.f809a;
    }

    public void setFrontWifiSendBytes(long j) {
        this.f809a = j;
    }

    public long getFrontWifiRecBytes() {
        return this.f810b;
    }

    public void setFrontWifiRecBytes(long j) {
        this.f810b = j;
    }

    public long getFrontMobileSendBytes() {
        return this.f811c;
    }

    public void setFrontMobileSendBytes(long j) {
        this.f811c = j;
    }

    public long getFrontMobileRecBytes() {
        return this.d;
    }

    public void setFrontMobileRecBytes(long j) {
        this.d = j;
    }

    public long getBackWifiSendBytes() {
        return this.e;
    }

    public void setBackWifiSendBytes(long j) {
        this.e = j;
    }

    public long getBackWifiRecBytes() {
        return this.f;
    }

    public void setBackWifiRecBytes(long j) {
        this.f = j;
    }

    public long getBackMobileSendBytes() {
        return this.f812g;
    }

    public void setBackMobileSendBytes(long j) {
        this.f812g = j;
    }

    public long getBackMobileRecBytes() {
        return this.h;
    }

    public void setBackMobileRecBytes(long j) {
        this.h = j;
    }

    public long getFrontTotalBytes() {
        return this.frontTotalBytes;
    }

    public void setFrontTotalBytes(long j) {
        this.frontTotalBytes = j;
    }

    public long getBackTotalBytes() {
        return this.backTotalBytes;
    }

    public void setBackTotalBytes(long j) {
        this.backTotalBytes = j;
    }

    public String toString() {
        return "TrafficEntity{frontWifiSendBytes=" + this.f809a + ", frontWifiRecBytes=" + this.f810b + ", frontMobileSendBytes=" + this.f811c + ", frontMobileRecBytes=" + this.d + ", backWifiSendBytes=" + this.e + ", backWifiRecBytes=" + this.f + ", backMobileSendBytes=" + this.f812g + ", backMobileRecBytes=" + this.h + ", frontTotalBytes=" + this.frontTotalBytes + ", backTotalBytes=" + this.backTotalBytes + "=" + this.sid + '}';
    }
}
