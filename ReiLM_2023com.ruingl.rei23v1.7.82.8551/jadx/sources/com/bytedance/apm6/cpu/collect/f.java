package com.bytedance.apm6.cpu.collect;

import com.bytedance.apm6.cpu.collect.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: InitiativeCpuCollectManager.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, a> f1378a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static List<e> f1379b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f1380c = false;

    /* compiled from: InitiativeCpuCollectManager.java */
    /* loaded from: classes.dex */
    private static class a {
        public long appCpuTime;
        public long startTime;
        public long totalCpuTime;

        private a() {
        }
    }

    public static synchronized void onConfigReady() {
        synchronized (f.class) {
            f1380c = true;
            if (!f1379b.isEmpty()) {
                Iterator<e> it = f1379b.iterator();
                while (it.hasNext()) {
                    com.bytedance.apm6.monitor.b.record(it.next());
                }
                f1379b.clear();
            }
        }
    }

    public static synchronized void startCollect(String str) {
        synchronized (f.class) {
            a aVar = new a();
            aVar.startTime = System.currentTimeMillis();
            aVar.appCpuTime = com.bytedance.apm.util.d.getAppCPUTime();
            aVar.totalCpuTime = com.bytedance.apm.util.d.getTotalCPUTimeByTimeInStat();
            f1378a.put(str, aVar);
        }
    }

    public static synchronized void stopCollect(String str, boolean z) {
        synchronized (f.class) {
            a aVar = f1378a.get(str);
            if (aVar == null) {
                return;
            }
            if (aVar.appCpuTime >= 0 || aVar.totalCpuTime >= 0) {
                long appCPUTime = com.bytedance.apm.util.d.getAppCPUTime();
                long totalCPUTimeByTimeInStat = com.bytedance.apm.util.d.getTotalCPUTimeByTimeInStat();
                double d = -1.0d;
                if (totalCPUTimeByTimeInStat - aVar.totalCpuTime > 0) {
                    double d2 = appCPUTime;
                    double d3 = aVar.appCpuTime;
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    double d4 = d2 - d3;
                    double d5 = totalCPUTimeByTimeInStat - aVar.totalCpuTime;
                    Double.isNaN(d5);
                    d = d4 / d5;
                }
                double d6 = appCPUTime;
                double d7 = aVar.appCpuTime;
                Double.isNaN(d6);
                Double.isNaN(d7);
                double d8 = (d6 - d7) * 1000.0d;
                double currentTimeMillis = System.currentTimeMillis() - aVar.startTime;
                Double.isNaN(currentTimeMillis);
                double d9 = d8 / currentTimeMillis;
                double scClkTck = com.bytedance.apm.util.d.getScClkTck(100L);
                Double.isNaN(scClkTck);
                double d10 = d9 / scClkTck;
                f1378a.remove(str);
                a(str, d, d10, z);
            }
        }
    }

    private static void a(final String str, final double d, final double d2, final boolean z) {
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(new com.bytedance.apm6.util.timetask.a() { // from class: com.bytedance.apm6.cpu.collect.f.1
            @Override // java.lang.Runnable
            public void run() {
                e eVar = new e(!z ? a.EnumC0062a.FRONT : a.EnumC0062a.BACK, str, d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null);
                eVar.setIsAutoSample(false);
                if (!f.f1380c) {
                    f.f1379b.add(eVar);
                } else {
                    com.bytedance.apm6.monitor.b.record(eVar);
                }
            }
        });
    }
}
