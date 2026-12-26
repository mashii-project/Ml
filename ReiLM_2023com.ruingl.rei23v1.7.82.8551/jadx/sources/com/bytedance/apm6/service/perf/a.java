package com.bytedance.apm6.service.perf;

import android.util.Pair;
import java.util.LinkedList;

/* compiled from: ICpuDataService.java */
/* loaded from: classes.dex */
public interface a {
    double getCpuRate();

    double getCpuSpeed();

    Pair<Long, LinkedList<C0064a>> getExceptionThreadList();

    Pair<Long, LinkedList<C0064a>> getThreadList();

    /* compiled from: ICpuDataService.java */
    /* renamed from: com.bytedance.apm6.service.perf.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0064a {

        /* renamed from: a, reason: collision with root package name */
        private String f1563a;

        /* renamed from: b, reason: collision with root package name */
        private double f1564b;

        /* renamed from: c, reason: collision with root package name */
        private int f1565c;

        public C0064a(String str, double d, int i) {
            this.f1563a = str;
            this.f1564b = d;
            this.f1565c = i;
        }

        public String getThreadName() {
            return this.f1563a;
        }

        public double getCpuUsage() {
            return this.f1564b;
        }

        public int getTid() {
            return this.f1565c;
        }
    }
}
