package com.bytedance.apm6.cpu.collect;

import com.bytedance.apm6.cpu.collect.a;
import com.bytedance.watson.assist.api.c;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CpuDataAssembler.java */
/* loaded from: classes.dex */
public class c extends com.bytedance.apm6.service.lifecycle.b {

    /* renamed from: a, reason: collision with root package name */
    private AtomicBoolean f1367a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.apm6.cpu.config.a f1368b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.watson.assist.api.c f1369c;
    private HashMap<String, a> d;
    private HashMap<String, a> e;
    private HashMap<String, a> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(com.bytedance.watson.assist.api.c cVar) {
        this.f1369c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.apm6.cpu.config.a aVar) {
        if (this.f1367a.compareAndSet(false, true)) {
            this.d = new HashMap<>();
            this.e = new HashMap<>();
            this.f = new HashMap<>();
            this.f1368b = aVar;
        }
    }

    void a() {
        if (this.f1367a.compareAndSet(true, false)) {
            synchronized (c.class) {
                this.e.clear();
                this.f.clear();
                this.d.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f1367a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(double d, double d2) {
        if (this.f1367a.get()) {
            String str = com.bytedance.apm6.perf.base.e.getInstance().getSceneString();
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, str);
            }
            synchronized (c.class) {
                a.EnumC0062a enumC0062a = b.getInstance().isFront() ? a.EnumC0062a.FRONT : a.EnumC0062a.BACK;
                a a2 = a(enumC0062a, a(enumC0062a, str), d, d2);
                a(enumC0062a, str, a2);
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, "after add cache data: " + a2);
                }
                a(a.EnumC0062a.MIX, str, a(a.EnumC0062a.MIX, a(a.EnumC0062a.MIX, str), d, d2));
            }
        }
    }

    private a a(a.EnumC0062a enumC0062a, a aVar, double d, double d2) {
        if (aVar == null) {
            aVar = new a(enumC0062a, System.currentTimeMillis());
            aVar.injectScene(com.bytedance.apm6.perf.base.e.getInstance().getSceneString());
        }
        if (d >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            aVar.addTimes();
        }
        aVar.addSpeed(d2);
        aVar.addRate(d);
        aVar.refreshMaxRate(d);
        aVar.refreshMaxSpeed(d2);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CpuDataAssembler.java */
    /* renamed from: com.bytedance.apm6.cpu.collect.c$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1370a;

        static {
            int[] iArr = new int[a.EnumC0062a.values().length];
            f1370a = iArr;
            try {
                iArr[a.EnumC0062a.MIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1370a[a.EnumC0062a.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1370a[a.EnumC0062a.FRONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void a(a.EnumC0062a enumC0062a, String str, a aVar) {
        int i = AnonymousClass1.f1370a[enumC0062a.ordinal()];
        if (i == 1) {
            this.d.put(str, aVar);
        } else if (i == 2) {
            this.f.put(str, aVar);
        } else {
            if (i != 3) {
                return;
            }
            this.e.put(str, aVar);
        }
    }

    private a a(a.EnumC0062a enumC0062a, String str) {
        int i = AnonymousClass1.f1370a[enumC0062a.ordinal()];
        if (i == 1) {
            return this.d.get(str);
        }
        if (i == 2) {
            return this.f.get(str);
        }
        if (i != 3) {
            return null;
        }
        return this.e.get(str);
    }

    public void triggerAssemble(c.a aVar) {
        if (this.f1367a.get()) {
            synchronized (c.class) {
                a(a.EnumC0062a.FRONT, aVar);
                a(a.EnumC0062a.BACK, aVar);
                a(a.EnumC0062a.MIX, aVar);
            }
        }
    }

    private void a(a.EnumC0062a enumC0062a, c.a aVar) {
        Iterator<Map.Entry<String, a>> it;
        long currentTimeMillis = System.currentTimeMillis();
        int i = AnonymousClass1.f1370a[enumC0062a.ordinal()];
        if (i == 1) {
            it = this.d.entrySet().iterator();
        } else if (i == 2) {
            it = this.f.entrySet().iterator();
        } else {
            it = i != 3 ? null : this.e.entrySet().iterator();
        }
        Iterator<Map.Entry<String, a>> it2 = it;
        if (it2 == null) {
            return;
        }
        while (it2.hasNext()) {
            a value = it2.next().getValue();
            if (currentTimeMillis - value.getFirstTs() > this.f1368b.getMonitorInterval()) {
                it2.remove();
                double metricRate = value.getMetricRate();
                double times = value.getTimes();
                Double.isNaN(times);
                double d = metricRate / times;
                double metricMaxRate = value.getMetricMaxRate();
                double metricCpuSpeed = value.getMetricCpuSpeed();
                double times2 = value.getTimes();
                Double.isNaN(times2);
                double d2 = metricCpuSpeed / times2;
                double metricMaxCpuSpeed = value.getMetricMaxCpuSpeed();
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, "cpu cache item: " + value);
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, "assemble cpu data, type: " + enumC0062a + " rate: " + d + " maxRate: " + metricMaxRate + " speed: " + d2 + " maxSpeed: " + metricMaxCpuSpeed);
                }
                a(enumC0062a, value.getSceneString(), d, metricMaxRate, d2, metricMaxCpuSpeed, aVar);
            }
        }
    }

    private void a(a.EnumC0062a enumC0062a, String str, double d, double d2, double d3, double d4, c.a aVar) {
        e eVar = new e(enumC0062a, str, d, d2, d3, d4, aVar);
        try {
            eVar.setNormalSampleState(this.f1369c.isCpuSampleEnvironment());
        } catch (Throwable unused) {
        }
        com.bytedance.apm6.monitor.b.record(eVar);
    }
}
