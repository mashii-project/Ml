package com.bytedance.monitor.collector;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;

/* compiled from: Sysconf.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    protected static final long f2556a = 100;

    /* renamed from: b, reason: collision with root package name */
    private static long f2557b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static long f2558c = -1;

    public static long getJiffyMills() {
        if (f2558c == -1) {
            f2558c = 1000 / getScClkTck();
        }
        return f2558c;
    }

    public static long getScClkTck() {
        return getScClkTck(100L);
    }

    public static long getScClkTck(long j) {
        long a2;
        long j2 = f2557b;
        if (j2 > 0) {
            return j2;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            a2 = Os.sysconf(OsConstants._SC_CLK_TCK);
        } else {
            a2 = Build.VERSION.SDK_INT >= 14 ? a("_SC_CLK_TCK", j) : j;
        }
        if (a2 > 0) {
            j = a2;
        }
        f2557b = j;
        return j;
    }

    private static long a(String str, long j) {
        try {
            int i = Class.forName("libcore.io.OsConstants").getField(str).getInt(null);
            Class<?> cls = Class.forName("libcore.io.Libcore");
            Class<?> cls2 = Class.forName("libcore.io.Os");
            return ((Long) cls2.getMethod("sysconf", Integer.TYPE).invoke(cls.getField("os").get(null), Integer.valueOf(i))).longValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return j;
        }
    }
}
