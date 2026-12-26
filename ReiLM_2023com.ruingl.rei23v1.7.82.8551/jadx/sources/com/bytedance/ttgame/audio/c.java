package com.bytedance.ttgame.audio;

import android.util.Log;

/* compiled from: Logger.java */
@Deprecated
/* loaded from: classes2.dex */
public class c {
    public static final int LOG_LEVEL_DEBUG = 1;
    public static final int LOG_LEVEL_ERROR = 4;
    public static final int LOG_LEVEL_INFO = 2;
    public static final int LOG_LEVEL_NO_OUTPUT = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_VERBOSE = 0;
    public static final int LOG_LEVEL_WARN = 3;
    public static final String TAG = "GameREC_Audio[Java]";

    /* renamed from: a, reason: collision with root package name */
    private static a f2712a = null;

    /* renamed from: b, reason: collision with root package name */
    private static int f2713b = 3;

    /* compiled from: Logger.java */
    /* loaded from: classes2.dex */
    public interface a {
        int d(String str, String str2, Throwable th);

        int e(String str, String str2, Throwable th);

        int i(String str, String str2, Throwable th);

        int v(String str, String str2, Throwable th);

        int w(String str, String str2, Throwable th);
    }

    public static void setLogLevel(int i) {
        f2713b = i;
    }

    public static int getLogLevel() {
        return f2713b;
    }

    public static void setLogger(a aVar) {
        f2712a = aVar;
    }

    public static int v(String str) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.v(TAG, str, null);
        }
        return Log.v(TAG, str);
    }

    public static int v(String str, String str2) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.v(a(str), str2, null);
        }
        return Log.v(a(str), str2);
    }

    public static int v(String str, String str2, Throwable th) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.v(a(str), str2, th);
        }
        return Log.v(a(str), str2, th);
    }

    public static int d(String str) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.d(TAG, str, null);
        }
        return Log.d(TAG, str);
    }

    public static int d(String str, String str2) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.d(a(str), str2, null);
        }
        return Log.d(a(str), str2);
    }

    public static int d(String str, String str2, Throwable th) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.d(a(str), str2, th);
        }
        return Log.d(a(str), str2, th);
    }

    public static int i(String str) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.i(TAG, str, null);
        }
        return Log.i(TAG, str);
    }

    public static int i(String str, String str2) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.i(a(str), str2, null);
        }
        return Log.i(a(str), str2);
    }

    public static int i(String str, String str2, Throwable th) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.i(a(str), str2, th);
        }
        return Log.i(a(str), str2, th);
    }

    public static int w(String str) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.w(TAG, str, null);
        }
        return Log.w(TAG, str);
    }

    public static int w(String str, String str2) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.w(a(str), str2, null);
        }
        return Log.w(a(str), str2);
    }

    public static int w(String str, String str2, Throwable th) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.w(a(str), str2, th);
        }
        return Log.w(a(str), str2, th);
    }

    public static int e(String str) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.e(TAG, str, null);
        }
        return Log.e(TAG, str);
    }

    public static int e(String str, String str2) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.e(a(str), str2, null);
        }
        return Log.e(a(str), str2);
    }

    public static int e(String str, String str2, Throwable th) {
        a aVar = f2712a;
        if (aVar != null) {
            return aVar.e(a(str), str2, th);
        }
        return Log.e(a(str), str2, th);
    }

    public static String throwableToMsg(Throwable th) {
        if (th == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(Log.getStackTraceString(th));
        if (sb.length() < 2048) {
            return sb.toString();
        }
        return sb.substring(0, 2048);
    }

    private static String a(String str) {
        return "GameREC_Audio[Java][" + str + "]";
    }
}
