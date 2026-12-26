package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* loaded from: classes2.dex */
final class cm {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f3092a = new byte[4096];

    /* renamed from: b, reason: collision with root package name */
    private int f3093b;

    /* renamed from: c, reason: collision with root package name */
    private long f3094c;
    private long d;
    private int e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f3095g;
    private boolean h;
    private String i;

    public cm() {
        d();
    }

    private final int e(int i, byte[] bArr, int i2, int i3) {
        int i4 = this.f3093b;
        if (i4 >= i) {
            return 0;
        }
        int min = Math.min(i3, i - i4);
        System.arraycopy(bArr, i2, this.f3092a, this.f3093b, min);
        int i5 = this.f3093b + min;
        this.f3093b = i5;
        if (i5 < i) {
            return -1;
        }
        return min;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0055, code lost:
    
        if (r3 >= r4) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        r9.f3092a = java.util.Arrays.copyOf(r9.f3092a, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0052, code lost:
    
        if (r3 < r4) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0054, code lost:
    
        r3 = r3 + r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(byte[] bArr, int i, int i2) {
        int e = e(30, bArr, i, i2);
        if (e == -1) {
            return -1;
        }
        if (this.f3094c == -1) {
            long d = ck.d(this.f3092a, 0);
            this.f3094c = d;
            if (d == 67324752) {
                this.h = false;
                this.d = ck.d(this.f3092a, 18);
                this.f3095g = ck.e(this.f3092a, 8);
                this.e = ck.e(this.f3092a, 26);
                int e2 = this.e + 30 + ck.e(this.f3092a, 28);
                this.f = e2;
                int length = this.f3092a.length;
            } else {
                this.h = true;
            }
        }
        int e3 = e(this.f, bArr, i + e, i2 - e);
        if (e3 == -1) {
            return -1;
        }
        int i3 = e + e3;
        if (!this.h && this.i == null) {
            this.i = new String(this.f3092a, 30, this.e);
        }
        return i3;
    }

    public final de b() {
        int i = this.f3093b;
        int i2 = this.f;
        if (i < i2) {
            return de.a(this.i, this.d, this.f3095g, true, Arrays.copyOf(this.f3092a, i), this.h);
        }
        de a2 = de.a(this.i, this.d, this.f3095g, false, Arrays.copyOf(this.f3092a, i2), this.h);
        d();
        return a2;
    }

    public final int c() {
        return this.f;
    }

    public final void d() {
        this.f3093b = 0;
        this.e = -1;
        this.f3094c = -1L;
        this.h = false;
        this.f = 30;
        this.d = -1L;
        this.f3095g = -1;
        this.i = null;
    }
}
