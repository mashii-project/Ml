package com.bytedance.android.alog;

import java.io.File;
import java.util.HashMap;

/* compiled from: Log.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Alog f354a;

    public static void setInstance(Alog alog) {
        f354a = alog;
        Alog.nativeSetDefaultInstance(alog == null ? 0L : alog.getNativeRef());
    }

    public static Alog getInstance() {
        return f354a;
    }

    public static void close() {
        Alog.nativeSetDefaultInstance(0L);
        f354a.close();
        f354a = null;
    }

    public static void write(int i, String str, String str2) {
        Alog alog = f354a;
        if (alog != null) {
            alog.write(i, str, str2);
        }
    }

    public static void writeAsyncMsg(int i, String str, String str2, long j, long j2) {
        Alog alog = f354a;
        if (alog != null) {
            alog.writeAsyncMsg(i, str, str2, j, j2);
        }
    }

    public static void asyncFlush() {
        Alog alog = f354a;
        if (alog != null) {
            alog.asyncFlush();
        }
    }

    public static void syncFlush() {
        Alog alog = f354a;
        if (alog != null) {
            alog.syncFlush();
        }
    }

    public static void timedSyncFlush(int i) {
        Alog alog = f354a;
        if (alog != null) {
            alog.timedSyncFlush(i);
        }
    }

    public static void setLevel(int i) {
        Alog alog = f354a;
        if (alog != null) {
            alog.setLevel(i);
        }
    }

    public static void setSyslog(boolean z) {
        Alog alog = f354a;
        if (alog != null) {
            alog.setSyslog(z);
        }
    }

    public static void v(String str, String str2) {
        write(0, str, str2);
    }

    public static void d(String str, String str2) {
        write(1, str, str2);
    }

    public static void i(String str, String str2) {
        write(2, str, str2);
    }

    public static void w(String str, String str2) {
        write(3, str, str2);
    }

    public static void e(String str, String str2) {
        write(4, str, str2);
    }

    public static void f(String str, String str2) {
        write(5, str, str2);
    }

    public static File[] getLogs(long j, long j2) {
        Alog alog = f354a;
        return alog != null ? alog.getLogs(j, j2) : new File[0];
    }

    public static File[] getLogs(String str, String str2, long j, long j2) {
        Alog alog = f354a;
        return alog != null ? alog.getLogs(str, str2, j, j2) : new File[0];
    }

    public static HashMap<String, String> getLastFetchErrorInfo() {
        Alog alog = f354a;
        if (alog != null) {
            return alog.getLastFetchErrorInfo();
        }
        return null;
    }

    public static String getStatus() {
        Alog alog = f354a;
        return alog != null ? alog.getStatus() : "default log instance is null";
    }

    public static long getLegacyWriteFuncAddr() {
        Alog alog = f354a;
        if (alog != null) {
            return alog.getLegacyWriteFuncAddr();
        }
        return 0L;
    }

    public static long getLegacyFlushFuncAddr() {
        Alog alog = f354a;
        if (alog != null) {
            return alog.getLegacyFlushFuncAddr();
        }
        return 0L;
    }

    public static long getLegacyGetLogFileDirFuncAddr() {
        Alog alog = f354a;
        if (alog != null) {
            return alog.getLegacyGetLogFileDirFuncAddr();
        }
        return 0L;
    }

    public static long getNativeWriteFuncAddr() {
        Alog alog = f354a;
        if (alog != null) {
            return alog.getNativeWriteFuncAddr();
        }
        return 0L;
    }
}
