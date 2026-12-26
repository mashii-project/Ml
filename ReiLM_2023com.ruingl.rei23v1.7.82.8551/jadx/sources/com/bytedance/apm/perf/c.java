package com.bytedance.apm.perf;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: DataAggregator.java */
@Deprecated
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f946a = "DataAggregator";

    /* renamed from: b, reason: collision with root package name */
    private final HashMap<String, a> f947b = new HashMap<>();

    private void a(String str, double d, double d2, double d3, double d4) {
    }

    public void init() {
    }

    public static c getInstance() {
        return b.f952a;
    }

    /* compiled from: DataAggregator.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final c f952a = new c();

        private b() {
        }
    }

    /* compiled from: DataAggregator.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f948a;

        /* renamed from: b, reason: collision with root package name */
        double f949b;

        /* renamed from: c, reason: collision with root package name */
        double f950c;
        double d;
        double e;
        String f;

        /* renamed from: g, reason: collision with root package name */
        Map<String, String> f951g;
        long h;
        int i = 1;

        public a(String str, long j, double d, double d2, double d3, double d4) {
            this.f948a = str;
            this.f949b = d;
            this.e = d2;
            this.d = d3;
            this.e = d4;
            this.h = j;
        }

        public a injectScene(String str) {
            this.f = str;
            return this;
        }

        private a a(Map<String, String> map) {
            this.f951g = map;
            return this;
        }

        public String toString() {
            return "CpuItem{service='" + this.f948a + "', metricRate=" + this.f949b + ", metricMaxRate=" + this.f950c + ", metricCpuStats=" + this.d + ", metricMaxCpuStats=" + this.e + ", sceneString='" + this.f + "', tagMap=" + this.f951g + ", firstTs=" + this.h + ", times=" + this.i + '}';
        }
    }

    public void enqueuePerfLog(double d, double d2, double d3, double d4) {
        String str = g.getInstance().getSceneString();
        a aVar = this.f947b.get(str);
        if (aVar == null) {
            a aVar2 = new a("cpu", System.currentTimeMillis(), d, d2, d3, d4);
            aVar2.injectScene(g.getInstance().getSceneString());
            this.f947b.put(str, aVar2);
            return;
        }
        aVar.i++;
        aVar.d += d3;
        aVar.f949b += d;
        if (aVar.f949b < d) {
            aVar.f949b = d;
        }
        if (aVar.d < d3) {
            aVar.d = d3;
        }
        this.f947b.put(str, aVar);
    }

    public void handleCpuTimer(long j) {
        long j2;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (this.f947b) {
                if (!this.f947b.isEmpty()) {
                    Iterator<Map.Entry<String, a>> it = this.f947b.entrySet().iterator();
                    while (it.hasNext()) {
                        a value = it.next().getValue();
                        com.bytedance.apm.logging.e.d("CpuApm2", "cache data: " + value);
                        if (currentTimeMillis - value.h > j) {
                            it.remove();
                            double d = value.f949b;
                            double d2 = value.i;
                            Double.isNaN(d2);
                            double d3 = d / d2;
                            double d4 = value.f950c;
                            double d5 = value.i;
                            Double.isNaN(d5);
                            double d6 = d4 / d5;
                            double d7 = value.d;
                            double d8 = value.i;
                            Double.isNaN(d8);
                            double d9 = d7 / d8;
                            double d10 = value.e;
                            double d11 = value.i;
                            Double.isNaN(d11);
                            double d12 = d10 / d11;
                            StringBuilder sb = new StringBuilder();
                            sb.append("assemble cpu data, rate: ");
                            sb.append(d3);
                            sb.append(" maxRate: ");
                            j2 = currentTimeMillis;
                            sb.append(d6);
                            sb.append(" speed: ");
                            sb.append(d9);
                            sb.append(" maxSpeed: ");
                            sb.append(d12);
                            com.bytedance.apm.logging.e.d("CpuApm2", sb.toString());
                            a(value.f, d3, d6, d9, d12);
                        } else {
                            j2 = currentTimeMillis;
                        }
                        currentTimeMillis = j2;
                    }
                }
            }
        } catch (Exception e) {
            Log.e(f946a, "handleLogToQueue function failed :" + e.toString());
        }
    }
}
