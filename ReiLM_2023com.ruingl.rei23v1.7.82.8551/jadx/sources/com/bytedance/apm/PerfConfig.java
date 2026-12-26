package com.bytedance.apm;

import android.util.Log;

/* loaded from: classes.dex */
public class PerfConfig {

    /* renamed from: a, reason: collision with root package name */
    static boolean f363a;

    public static void setReportMessage() {
        Log.e("PerfConfig", "setReportMessage set true");
        f363a = true;
    }

    public static boolean isReportMessage() {
        return f363a;
    }
}
