package com.alibaba.sdk.android.httpdns.h;

import java.util.HashMap;

/* loaded from: classes.dex */
public class d {

    /* renamed from: g, reason: collision with root package name */
    private int f282g = 300000;
    private HashMap<String, c> i = new HashMap<>();

    public int[] a(String str) {
        c cVar = this.i.get(com.alibaba.sdk.android.httpdns.j.a.b(str));
        if (cVar == null || cVar.b() + this.f282g < System.currentTimeMillis()) {
            return null;
        }
        return cVar.m39b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public String[] m40a(String str) {
        c cVar = this.i.get(com.alibaba.sdk.android.httpdns.j.a.b(str));
        if (cVar == null || cVar.b() + this.f282g < System.currentTimeMillis()) {
            return null;
        }
        return cVar.a();
    }

    public void b(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        String b2 = com.alibaba.sdk.android.httpdns.j.a.b(str);
        this.i.put(b2, new c(b2, strArr, iArr, strArr2, iArr2));
    }

    public int[] b(String str) {
        c cVar = this.i.get(com.alibaba.sdk.android.httpdns.j.a.b(str));
        if (cVar == null || cVar.b() + this.f282g < System.currentTimeMillis()) {
            return null;
        }
        return cVar.c();
    }

    /* renamed from: b, reason: collision with other method in class */
    public String[] m41b(String str) {
        c cVar = this.i.get(com.alibaba.sdk.android.httpdns.j.a.b(str));
        if (cVar == null || cVar.b() + this.f282g < System.currentTimeMillis()) {
            return null;
        }
        return cVar.d();
    }
}
