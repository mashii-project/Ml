package com.bytedance.crash.runtime;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;

/* compiled from: ProcessCpuTracker.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static long f2081a = -1;

    /* compiled from: ProcessCpuTracker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static final long f2082a = 100;

        /* renamed from: b, reason: collision with root package name */
        private static final String f2083b = "Sysconf";

        /* renamed from: c, reason: collision with root package name */
        private static long f2084c = -1;

        static long a(long j) {
            long a2;
            long j2 = f2084c;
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
            f2084c = j;
            return j;
        }

        public static long getJiffyMills() {
            if (o.f2081a == -1) {
                long unused = o.f2081a = 1000 / a();
            }
            return o.f2081a;
        }

        static long a() {
            return a(100L);
        }

        public static long getScNProcessorsConf(long j) {
            if (Build.VERSION.SDK_INT >= 21) {
                return Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
            }
            return Build.VERSION.SDK_INT >= 14 ? a("_SC_NPROCESSORS_CONF", j) : j;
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
}
