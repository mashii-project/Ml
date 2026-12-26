package com.bytedance.apm6.cpu.collect;

import android.os.Process;
import com.bytedance.apm.util.v;
import com.bytedance.apm6.cpu.a;
import com.bytedance.apm6.cpu.collect.a;
import com.bytedance.apm6.cpu.exception.i;
import com.bytedance.apm6.cpu.exception.j;
import com.bytedance.apm6.service.perf.a;
import com.bytedance.common.utility.l;
import com.bytedance.watson.assist.api.c;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CpuDataCollector.java */
/* loaded from: classes.dex */
public class d extends com.bytedance.apm6.service.lifecycle.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1371a = "MonitorCpu";

    /* renamed from: b, reason: collision with root package name */
    private static final long f1372b = 30000;

    /* renamed from: c, reason: collision with root package name */
    private c f1373c;
    private com.bytedance.apm6.util.timetask.a e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f1374g;
    private long h;
    private long i;
    private com.bytedance.apm6.cpu.config.a j;
    private com.bytedance.watson.assist.api.c k;
    private boolean l = true;
    private AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, com.bytedance.watson.assist.api.c cVar2) {
        this.f1373c = cVar;
        this.k = cVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.apm6.cpu.config.a aVar) {
        if (this.d.compareAndSet(false, true)) {
            this.j = aVar;
            b();
            if (this.e != null) {
                com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(this.e);
            }
            try {
                this.k.start();
            } catch (Throwable unused) {
            }
        }
    }

    void a() {
        if (!this.d.compareAndSet(true, false) || this.e == null) {
            return;
        }
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).removeTask(this.e);
        try {
            this.k.end();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        this.f = z ? this.j.getFrontCollectInterval() : this.j.getBackCollectInterval();
        this.h = this.j.getMonitorInterval();
    }

    private void b() {
        this.e = new com.bytedance.apm6.util.timetask.a(30000L, 30000L) { // from class: com.bytedance.apm6.cpu.collect.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.apm.c.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, "run: " + d.this.f);
                }
                d.this.a(b.getInstance().isFront());
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - d.this.f1374g > d.this.f) {
                    d.this.f1374g = currentTimeMillis;
                    if (!d.this.l) {
                        d.this.c();
                    }
                    d.this.l = false;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        boolean z;
        double d;
        long currentTimeMillis = System.currentTimeMillis();
        long appCPUTime = com.bytedance.apm.util.d.getAppCPUTime();
        long totalCPUTimeByTimeInStat = com.bytedance.apm.util.d.getTotalCPUTimeByTimeInStat();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (currentTimeMillis - this.i > this.h) {
            this.i = currentTimeMillis;
            z = true;
            i.getThreadInfo(Process.myPid(), hashMap);
        } else {
            z = false;
        }
        try {
            Thread.sleep(360L);
        } catch (InterruptedException unused) {
        }
        if (z) {
            i.getThreadInfo(Process.myPid(), hashMap2);
        }
        long appCPUTime2 = com.bytedance.apm.util.d.getAppCPUTime();
        long totalCPUTimeByTimeInStat2 = com.bytedance.apm.util.d.getTotalCPUTimeByTimeInStat() - totalCPUTimeByTimeInStat;
        if (totalCPUTimeByTimeInStat2 > 0) {
            d = (((float) appCPUTime2) - ((float) appCPUTime)) / ((float) totalCPUTimeByTimeInStat2);
            com.bytedance.apm.logging.a.feedbackI(f1371a, "appCpuRate -> " + d);
        } else {
            d = -1.0d;
        }
        double d2 = appCPUTime2;
        double d3 = appCPUTime;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double d4 = (d2 - d3) * 1000.0d;
        double currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Double.isNaN(currentTimeMillis2);
        double scClkTck = com.bytedance.apm.util.d.getScClkTck(100L);
        Double.isNaN(scClkTck);
        double d5 = (d4 / currentTimeMillis2) / scClkTck;
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, String.valueOf(d4) + " " + (System.currentTimeMillis() - currentTimeMillis) + " " + com.bytedance.apm.util.d.getScClkTck(100L));
        }
        com.bytedance.apm.logging.a.feedbackI(f1371a, "appCpuSpeed -> " + d5);
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, "collect cpu data, rate: " + d + " speed: " + d5);
        }
        try {
            this.k.refreshCpuStat();
        } catch (Throwable unused2) {
        }
        c.a aVar = null;
        try {
            aVar = this.k.getCpuFactorTag();
        } catch (Throwable unused3) {
        }
        if (this.f1373c.b()) {
            this.f1373c.a(d, d5);
            this.f1373c.triggerAssemble(aVar);
        }
        com.bytedance.apm6.cpu.service.a.getInstance().refreshData(d, d5);
        if (z) {
            a(((float) appCPUTime2) - ((float) appCPUTime), hashMap, hashMap2, aVar);
        }
        a.InterfaceC0061a dataListener = b.getInstance().getDataListener();
        if (dataListener != null) {
            dataListener.onCpuData(d5, d, com.bytedance.apm6.perf.base.e.getInstance().getSceneString(), aVar, l.getNetworkTypeFast(com.bytedance.apm.c.getContext()));
        }
    }

    private void a(float f, Map<Integer, j> map, Map<Integer, j> map2, c.a aVar) {
        j jVar;
        if (map.isEmpty() || map2.isEmpty() || f <= 0.0f) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList<a.C0064a> linkedList2 = new LinkedList<>();
        for (Map.Entry<Integer, j> entry : map.entrySet()) {
            j value = entry.getValue();
            if (value != null && (jVar = map2.get(entry.getKey())) != null && jVar.getThreadName().equals(value.getThreadName())) {
                double threadCpuTime = jVar.getThreadCpuTime();
                double threadCpuTime2 = value.getThreadCpuTime();
                Double.isNaN(threadCpuTime);
                Double.isNaN(threadCpuTime2);
                double d = threadCpuTime - threadCpuTime2;
                double d2 = f;
                Double.isNaN(d2);
                double d3 = d / d2;
                linkedList.add(new v(jVar.getThreadName(), Double.valueOf(String.format("%.2f", Double.valueOf(d3)))));
                linkedList2.add(new a.C0064a(jVar.getThreadName(), Double.valueOf(String.format("%.2f", Double.valueOf(d3))).doubleValue(), jVar.getThreadId()));
            }
        }
        if (linkedList.isEmpty()) {
            return;
        }
        Collections.sort(linkedList2, new Comparator<a.C0064a>() { // from class: com.bytedance.apm6.cpu.collect.d.2
            @Override // java.util.Comparator
            public int compare(a.C0064a c0064a, a.C0064a c0064a2) {
                return (int) ((c0064a2.getCpuUsage() * 100.0d) - (c0064a.getCpuUsage() * 100.0d));
            }
        });
        com.bytedance.apm6.cpu.service.a.getInstance().refreshTopThreadData(linkedList2);
        if (this.j.isEnableUpload()) {
            e eVar = new e(b.getInstance().isFront() ? a.EnumC0062a.FRONT : a.EnumC0062a.BACK, com.bytedance.apm6.perf.base.e.getInstance().getSceneString(), linkedList, aVar);
            try {
                eVar.setNormalSampleState(this.k.isCpuSampleEnvironment());
            } catch (Throwable unused) {
            }
            com.bytedance.apm6.monitor.b.record(eVar);
        }
    }
}
