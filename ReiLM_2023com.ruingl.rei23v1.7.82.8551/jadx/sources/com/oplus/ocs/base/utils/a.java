package com.oplus.ocs.base.utils;

import android.util.Log;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3594a = true;

    public static void a(String str, String str2) {
        if (f3594a) {
            Log.d("CapabilityBase.".concat(String.valueOf(str)), str2);
        }
    }

    public static void b(String str, String str2) {
        Log.i("CapabilityBase.".concat(String.valueOf(str)), str2);
    }

    public static void c(String str, String str2) {
        Log.w("CapabilityBase.".concat(String.valueOf(str)), str2);
    }

    public static void d(String str, String str2) {
        Log.e("CapabilityBase.".concat(String.valueOf(str)), str2);
    }

    public static void a(String str) {
        if (f3594a) {
            Log.d("CapabilityBase", str);
        }
    }
}
