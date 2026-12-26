package com.ss.android.common.util;

import android.util.Log;

/* compiled from: TLog.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3686a = "AppLog";

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f3687b;

    public static void setLogger(a aVar) {
        f3687b = aVar;
    }

    public static void v(String str) {
        v(str, null);
    }

    public static void d(String str) {
        d(str, null);
    }

    public static void i(String str) {
        i(str, null);
    }

    public static void w(String str) {
        w(str, null);
    }

    public static void e(String str) {
        e(str, null);
    }

    public static void v(String str, Throwable th) {
        a aVar = f3687b;
        if (aVar != null) {
            aVar.v(str, th);
        } else {
            Log.v(f3686a, str, th);
        }
    }

    public static void d(String str, Throwable th) {
        a aVar = f3687b;
        if (aVar != null) {
            aVar.d(str, th);
        } else {
            Log.d(f3686a, str, th);
        }
    }

    public static void i(String str, Throwable th) {
        a aVar = f3687b;
        if (aVar != null) {
            aVar.i(str, th);
        } else {
            Log.i(f3686a, str, th);
        }
    }

    public static void w(String str, Throwable th) {
        a aVar = f3687b;
        if (aVar != null) {
            aVar.w(str, th);
        } else {
            Log.w(f3686a, str, th);
        }
    }

    public static void e(String str, Throwable th) {
        a aVar = f3687b;
        if (aVar != null) {
            aVar.e(str, th);
        } else {
            Log.e(f3686a, str, th);
        }
    }
}
