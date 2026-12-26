package com.bytedance.crash.anr;

import android.content.Context;

/* compiled from: CrashANRHandler.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static volatile l f1866a;

    /* renamed from: b, reason: collision with root package name */
    private final c f1867b;

    public static l getInstance(Context context) {
        if (f1866a == null) {
            synchronized (l.class) {
                if (f1866a == null) {
                    f1866a = new l(context);
                }
            }
        }
        return f1866a;
    }

    private l(Context context) {
        this.f1867b = new c(context);
    }

    public c getAnrManager() {
        return this.f1867b;
    }

    public void startAnrMonitor() {
        this.f1867b.startMonitorAnr();
    }

    public void stopMonitorANR() {
        this.f1867b.endMonitorAnr();
    }
}
