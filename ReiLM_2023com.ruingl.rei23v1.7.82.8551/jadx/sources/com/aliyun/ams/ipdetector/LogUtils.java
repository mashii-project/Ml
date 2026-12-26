package com.aliyun.ams.ipdetector;

import android.util.Log;

/* loaded from: classes.dex */
public class LogUtils {
    private static final String TAG = "IP_";
    private static boolean sLogEnabled;

    public static void setLogEnabled(boolean z) {
        sLogEnabled = z;
    }

    public static void d(String str, String str2) {
        if (sLogEnabled) {
            Log.d(TAG + str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (sLogEnabled) {
            Log.d(TAG + str, str2, th);
        }
    }

    public static void e(String str, String str2) {
        if (sLogEnabled) {
            Log.e(TAG + str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (sLogEnabled) {
            Log.e(TAG + str, str2, th);
        }
    }

    public static void i(String str, String str2) {
        if (sLogEnabled) {
            Log.i(TAG + str, str2);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (sLogEnabled) {
            Log.i(TAG + str, str2, th);
        }
    }
}
