package com.moba.unityplugin;

/* loaded from: classes2.dex */
public class SystemProperties {
    private static final Class<?> SP = getSystemPropertiesClass();
    private static final String TAG = "SystemProperties";

    public static String get(String str) {
        return get(str, "");
    }

    public static String get(String str, String str2) {
        try {
            return (String) SP.getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "get, Throwable: " + th.toString());
            }
            return str2;
        }
    }

    public static int getInt(String str, int i) {
        try {
            return ((Integer) SP.getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "getInt, Throwable: " + th.toString());
            }
            return i;
        }
    }

    public static long getLong(String str, long j) {
        try {
            return ((Long) SP.getMethod("getLong", String.class, Long.TYPE).invoke(null, str, Long.valueOf(j))).longValue();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "getLong, Throwable: " + th.toString());
            }
            return j;
        }
    }

    public static boolean getBoolean(String str, boolean z) {
        try {
            return ((Boolean) SP.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.valueOf(z))).booleanValue();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "getBoolean, Throwable: " + th.toString());
            }
            return z;
        }
    }

    private static Class<?> getSystemPropertiesClass() {
        try {
            return Class.forName("android.os.SystemProperties");
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return null;
            }
            Utile.LogWarn(TAG, "getSystemPropertiesClass, Throwable: " + th.toString());
            return null;
        }
    }
}
