package com.bytedance.apm.perf;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: TemperatureDataManager.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private BroadcastReceiver f976a;

    /* renamed from: b, reason: collision with root package name */
    private IntentFilter f977b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f978c;
    private float d;
    private int e;
    private int f;

    private i() {
        a();
    }

    /* compiled from: TemperatureDataManager.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final i f979a = new i();

        private a() {
        }
    }

    public static i getInstance() {
        return a.f979a;
    }

    private void a() {
        this.f976a = new BroadcastReceiver() { // from class: com.bytedance.apm.perf.TemperatureDataManager$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                i.this.d = intent.getIntExtra(com.bytedance.apm.constant.d.MONITOR_TYPE_TEMPERATURE, 0) / 10.0f;
                i.this.e = intent.getIntExtra("status", 1);
                i.this.f = intent.getIntExtra("plugged", -1);
            }
        };
        this.f977b = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    }

    public synchronized void registerTemperatureReceiver() {
        if (this.f978c) {
            return;
        }
        try {
            this.f978c = true;
            com.bytedance.apm.c.getContext().registerReceiver(this.f976a, this.f977b);
        } catch (Exception unused) {
        }
    }

    public synchronized void unRegisterTemperatureReceiver() {
        if (this.f978c) {
            try {
                com.bytedance.apm.c.getContext().unregisterReceiver(this.f976a);
                this.f978c = false;
            } catch (Exception unused) {
            }
        }
    }

    public float getTemperature() {
        return this.d;
    }

    public boolean isRegistered() {
        return this.f978c;
    }

    public int getStatus() {
        return this.e;
    }

    public int getPlugged() {
        return this.f;
    }
}
