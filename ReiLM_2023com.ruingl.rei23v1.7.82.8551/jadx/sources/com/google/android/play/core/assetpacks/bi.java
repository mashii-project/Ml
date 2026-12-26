package com.google.android.play.core.assetpacks;

import java.io.InputStream;

/* loaded from: classes2.dex */
final class bi extends cc {

    /* renamed from: a, reason: collision with root package name */
    final int f3016a;

    /* renamed from: b, reason: collision with root package name */
    final long f3017b;

    /* renamed from: c, reason: collision with root package name */
    final String f3018c;
    final int d;
    final int e;
    final int f;

    /* renamed from: g, reason: collision with root package name */
    final long f3019g;
    final int h;
    final InputStream i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bi(int i, String str, int i2, long j, String str2, int i3, int i4, int i5, long j2, int i6, InputStream inputStream) {
        super(i, str);
        this.f3016a = i2;
        this.f3017b = j;
        this.f3018c = str2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.f3019g = j2;
        this.h = i6;
        this.i = inputStream;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        return this.e + 1 == this.f;
    }
}
