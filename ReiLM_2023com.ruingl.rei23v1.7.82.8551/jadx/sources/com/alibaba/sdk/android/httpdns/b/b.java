package com.alibaba.sdk.android.httpdns.b;

import java.util.Arrays;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int[] f194a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f195b;
    private String[] e;
    private String[] f;
    private String region;

    public b(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2, String str) {
        this.e = strArr == null ? new String[0] : strArr;
        this.f194a = iArr;
        this.region = str;
        this.f = strArr2 == null ? new String[0] : strArr2;
        this.f195b = iArr2;
    }

    public boolean a(b bVar) {
        return Arrays.equals(this.e, bVar.e) && Arrays.equals(this.f194a, bVar.f194a) && Arrays.equals(this.f, bVar.f) && Arrays.equals(this.f195b, bVar.f195b) && com.alibaba.sdk.android.httpdns.j.a.equals(this.region, bVar.region);
    }

    public boolean a(String str, String[] strArr, int[] iArr) {
        if (com.alibaba.sdk.android.httpdns.j.a.a(this.e, this.f194a, strArr, iArr) && str.equals(this.region)) {
            return false;
        }
        this.region = str;
        this.e = strArr;
        this.f194a = iArr;
        return true;
    }

    public boolean a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        boolean a2 = com.alibaba.sdk.android.httpdns.j.a.a(this.e, this.f194a, strArr, iArr);
        boolean a3 = com.alibaba.sdk.android.httpdns.j.a.a(this.f, this.f195b, strArr2, iArr2);
        if (a2 && a3 && str.equals(this.region)) {
            return false;
        }
        this.region = str;
        this.e = strArr;
        this.f194a = iArr;
        this.f = strArr2;
        this.f195b = iArr2;
        return true;
    }

    public boolean a(String[] strArr, int[] iArr) {
        if (com.alibaba.sdk.android.httpdns.j.a.a(this.f, this.f195b, strArr, iArr)) {
            return false;
        }
        this.f = strArr;
        this.f195b = iArr;
        return true;
    }

    public int[] a() {
        return this.f195b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String[] m9a() {
        return this.e;
    }

    public String[] b() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Arrays.equals(this.e, bVar.e) && Arrays.equals(this.f194a, bVar.f194a) && Arrays.equals(this.f, bVar.f) && Arrays.equals(this.f195b, bVar.f195b) && com.alibaba.sdk.android.httpdns.j.a.equals(this.region, bVar.region);
    }

    public int[] getPorts() {
        return this.f194a;
    }

    public String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (((((((Arrays.hashCode(new Object[]{this.region}) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f194a)) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.f195b);
    }
}
