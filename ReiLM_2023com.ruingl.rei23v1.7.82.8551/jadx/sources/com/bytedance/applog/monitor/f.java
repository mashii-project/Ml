package com.bytedance.applog.monitor;

import java.util.Calendar;

/* compiled from: TimeUtils.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    static final int f1618a = 86400000;

    /* renamed from: b, reason: collision with root package name */
    static long f1619b;

    /* renamed from: c, reason: collision with root package name */
    static long f1620c;

    private static void a() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        f1619b = timeInMillis;
        f1620c = timeInMillis + 86400000;
    }

    private static long b() {
        if (System.currentTimeMillis() >= f1620c) {
            a();
        }
        return f1619b;
    }

    public static boolean isToday(long j) {
        return j >= b();
    }
}
