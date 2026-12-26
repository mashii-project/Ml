package com.google.ads.conversiontracking;

import com.google.ads.conversiontracking.g;

/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2835a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2836b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2837c;
    public final long d;
    public final String e;
    public final String f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2838g;
    public long h;

    public d(String str, g.c cVar, boolean z, boolean z2) {
        this.f2838g = str;
        this.f2836b = z2;
        this.f2835a = z;
        this.h = 0L;
        this.d = g.a();
        this.f2837c = 0;
        if (!z2 && z) {
            this.f = g.b(cVar);
            this.e = g.a(cVar);
        } else {
            this.f = null;
            this.e = null;
        }
    }

    public d(long j, String str, String str2, boolean z, boolean z2, String str3, long j2, int i) {
        this.h = j;
        this.f2838g = str;
        this.f = str2;
        this.f2836b = z;
        this.f2835a = z2;
        this.e = str3;
        this.d = j2;
        this.f2837c = i;
    }
}
