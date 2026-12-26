package com.alibaba.sdk.android.httpdns.log;

import android.util.Log;
import com.alibaba.sdk.android.httpdns.ILogger;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class HttpDnsLog {
    private static HashSet<ILogger> d = new HashSet<>();
    private static boolean h;

    private static void c(Throwable th) {
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log(Log.getStackTraceString(th));
            }
        }
    }

    public static void d(String str) {
        if (h) {
            Log.d("httpdns", str);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[D]" + str);
            }
        }
    }

    public static void e(String str) {
        if (h) {
            Log.e("httpdns", str);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[E]" + str);
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (h) {
            Log.e("httpdns", str, th);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[E]" + str);
            }
            c(th);
        }
    }

    public static boolean e() {
        return h;
    }

    public static void enable(boolean z) {
        h = z;
    }

    public static void i(String str) {
        if (h) {
            Log.i("httpdns", str);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[I]" + str);
            }
        }
    }

    public static void removeLogger(ILogger iLogger) {
        if (iLogger != null) {
            d.remove(iLogger);
        }
    }

    public static void setLogger(ILogger iLogger) {
        if (iLogger != null) {
            d.add(iLogger);
        }
    }

    public static void w(String str) {
        if (h) {
            Log.w("httpdns", str);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[W]" + str);
            }
        }
    }

    public static void w(String str, Throwable th) {
        if (h) {
            Log.e("httpdns", str, th);
        }
        if (d.size() > 0) {
            Iterator<ILogger> it = d.iterator();
            while (it.hasNext()) {
                it.next().log("[W]" + str);
            }
            c(th);
        }
    }
}
