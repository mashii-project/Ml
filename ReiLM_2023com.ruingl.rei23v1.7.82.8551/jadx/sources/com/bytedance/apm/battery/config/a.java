package com.bytedance.apm.battery.config;

/* compiled from: BatteryDetectConfig.java */
/* loaded from: classes.dex */
public class a {
    public static final String KEY_MAX_NORMAL_ALARM_INVOKE_COUNT_10_MINS = "max_normal_alarm_invoke_count";
    public static final String KEY_MAX_SINGLE_LOC_REQUEST_TIME = "max_single_loc_request_time_second";
    public static final String KEY_MAX_SINGLE_WAKE_LOCK_HOLD_TIME = "max_single_wake_lock_hold_time_second";
    public static final String KEY_MAX_TOTAL_LOC_REQUEST_COUNT_10_MINS = "max_total_loc_request_count";
    public static final String KEY_MAX_TOTAL_LOC_REQUEST_TIME_10_MINS = "max_total_loc_request_time_second";
    public static final String KEY_MAX_TOTAL_WAKE_LOCK_ACQUIRE_COUNT_10_MINS = "max_total_wake_lock_acquire_count";
    public static final String KEY_MAX_TOTAL_WAKE_LOCK_HOLD_TIME_10_MINS = "max_total_wake_lock_hold_time_second";
    public static final String KEY_MAX_WAKE_UP_ALARM_INVOKE_COUNT_10_MINS = "max_wake_up_alarm_invoke_count";
    public static final int MAX_NORMAL_ALARM_INVOKE_COUNT_10_MINS = 10;
    public static final long MAX_SINGLE_LOC_REQUEST_TIME_SECONDS = 120;
    public static final long MAX_SINGLE_WAKE_LOCK_HOLD_TIME_SECOND = 120;
    public static final int MAX_TOTAL_LOC_REQUEST_COUNT_10_MINS = 5;
    public static final int MAX_TOTAL_LOC_REQUEST_TIME_10_MINS_SECOND = 240;
    public static final int MAX_TOTAL_WAKE_LOCK_ACQUIRE_COUNT_10_MINS = 5;
    public static final long MAX_TOTAL_WAKE_LOCK_HOLD_TIME_10_MINS_SECOND = 240;
    public static final int MAX_WAKE_UP_ALARM_INVOKE_COUNT_10_MINS = 5;

    /* renamed from: a, reason: collision with root package name */
    private static long f584a = 120000;

    /* renamed from: b, reason: collision with root package name */
    private static long f585b = 5;

    /* renamed from: c, reason: collision with root package name */
    private static long f586c = 240000;
    private static int d = 5;
    private static int e = 10;
    private static long f = 120000;

    /* renamed from: g, reason: collision with root package name */
    private static int f587g = 5;
    private static long h = 240000;

    public static long getMaxSingleWakeLockHoldTimeMs() {
        return f584a;
    }

    public static void setMaxSingleWakeLockHoldTimeMs(long j) {
        f584a = j;
    }

    public static long getMaxTotalWakeLockAcquireCount() {
        return f585b;
    }

    public static void setMaxTotalWakeLockAcquireCount(int i) {
        f585b = i;
    }

    public static long getMaxTotalWakeLockHoldTimeMs() {
        return f586c;
    }

    public static void setMaxTotalWakeLockHoldTimeMs(long j) {
        f586c = j;
    }

    public static int getMaxWakeUpAlarmInvokeCount() {
        return d;
    }

    public static void setMaxWakeUpAlarmInvokeCount(int i) {
        d = i;
    }

    public static int getMaxNormalAlarmInvokeCount() {
        return e;
    }

    public static void setMaxNormalAlarmInvokeCount(int i) {
        e = i;
    }

    public static long getMaxSingleLocRequestTimeMs() {
        return f;
    }

    public static void setMaxSingleLocRequestTimeMs(long j) {
        f = j;
    }

    public static int getMaxTotalLocRequestCount() {
        return f587g;
    }

    public static void setMaxTotalLocRequestCount(int i) {
        f587g = i;
    }

    public static long getMaxTotalLocRequestTimeMs() {
        return h;
    }

    public static void setMaxTotalLocRequestTimeMs(long j) {
        h = j;
    }
}
