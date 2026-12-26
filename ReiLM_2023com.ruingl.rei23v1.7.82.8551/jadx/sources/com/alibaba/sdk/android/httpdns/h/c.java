package com.alibaba.sdk.android.httpdns.h;

/* loaded from: classes.dex */
public class c {
    private long e;

    /* renamed from: e, reason: collision with other field name */
    private String[] f57e;
    private int[] f;

    /* renamed from: g, reason: collision with root package name */
    private int[] f281g;
    private String[] h;
    private String region;

    public c(String str, long j, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        this.region = str;
        this.e = j;
        this.f57e = strArr;
        this.f = iArr;
        this.h = strArr2;
        this.f281g = iArr2;
    }

    public c(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        this(str, System.currentTimeMillis(), strArr, iArr, strArr2, iArr2);
    }

    public String[] a() {
        return this.f57e;
    }

    public long b() {
        return this.e;
    }

    /* renamed from: b, reason: collision with other method in class */
    public int[] m39b() {
        return this.f;
    }

    public int[] c() {
        return this.f281g;
    }

    public String[] d() {
        return this.h;
    }
}
