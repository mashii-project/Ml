package com.ss.thor;

import android.os.Build;
import android.text.TextUtils;

/* compiled from: Utils.java */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final int f3806a = 1;

    /* renamed from: b, reason: collision with root package name */
    private static final int f3807b = 2;

    /* renamed from: c, reason: collision with root package name */
    private static final int f3808c = 3;
    private static int d = 3;
    private static int e = 3;
    private static int f = 3;

    public static boolean isOppo() {
        int i = d;
        if (i != 3) {
            return i == 1;
        }
        String str = Build.BRAND;
        int i2 = (TextUtils.isEmpty(str) || !str.toLowerCase().contains("oppo")) ? 2 : 1;
        d = i2;
        return i2 == 1;
    }

    public static boolean isSihi() {
        int i = e;
        if (i != 3) {
            return i == 1;
        }
        String str = Build.HARDWARE;
        int i2 = (TextUtils.isEmpty(str) || !(str.toLowerCase().contains("hi") || str.toLowerCase().contains("kirin"))) ? 2 : 1;
        e = i2;
        return i2 == 1;
    }

    public static boolean isSamsung() {
        int i = f;
        if (i != 3) {
            return i == 1;
        }
        String str = Build.BRAND;
        int i2 = (TextUtils.isEmpty(str) || !str.toLowerCase().contains(com.bytedance.common.utility.e.ROM_SAMSUNG)) ? 2 : 1;
        f = i2;
        return i2 == 1;
    }
}
