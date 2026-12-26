package com.bytedance.apm.battery.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;

/* compiled from: BatteryUtils.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static BatteryManager f632a;

    private static void a(Context context) {
        f632a = (BatteryManager) context.getSystemService("batterymanager");
    }

    public static long getCurrentNow(Context context) {
        a(context);
        return f632a.getLongProperty(2);
    }

    public static boolean isCharging(Context context) {
        int intExtra;
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return registerReceiver == null || (intExtra = registerReceiver.getIntExtra("status", -1)) == 2 || intExtra == 5;
    }
}
