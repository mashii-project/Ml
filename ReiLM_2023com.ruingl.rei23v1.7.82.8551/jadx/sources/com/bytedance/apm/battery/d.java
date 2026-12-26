package com.bytedance.apm.battery;

/* compiled from: BatteryWidget.java */
/* loaded from: classes.dex */
public class d {
    public static void init() {
        if (com.bytedance.apm.util.b.isMainProcess(com.bytedance.apm.c.getContext())) {
            new c().init();
            BatteryEnergyCollector.getInstance().init();
        }
        new b().init();
        a.getInstance().init();
    }
}
