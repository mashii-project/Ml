package com.bytedance.apm;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ApmDebugger.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicInteger f770a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    private static volatile int f771b = 120;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f772c = false;
    private static volatile long d = 100000;
    private static volatile boolean e = false;
    private static volatile long f = 100000;

    /* renamed from: g, reason: collision with root package name */
    private static volatile boolean f773g = false;
    private static volatile int h = 1000;
    private static volatile boolean i = false;

    public static void forceReportBattery() {
    }

    public static void setAsyncTimer(long j) {
    }

    public static void setBatteryTimer(long j) {
    }

    public static boolean shouldForceReportBattery() {
        return false;
    }

    public static void endForceReportBattery() {
        f770a.decrementAndGet();
    }

    public static void setReportInterval(int i2) {
        f771b = i2;
        f772c = true;
    }

    public static boolean hasReportInterval() {
        return f772c;
    }

    public static int getReportInterval() {
        return f771b;
    }

    public static void setCpuInterval(long j) {
        d = j;
        e = true;
    }

    public static boolean hasCpuInterval() {
        return e;
    }

    public static long getCpuInterval() {
        return d;
    }

    public static void setMemInterval(long j) {
        f = j;
        f773g = true;
    }

    public static boolean hasMemInterval() {
        return f773g;
    }

    public static long getMemInterval() {
        return f;
    }
}
