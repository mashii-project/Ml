package com.bytedance.apm6.cpu.service;

import android.util.Pair;
import com.bytedance.apm6.service.perf.a;
import java.util.Collection;
import java.util.LinkedList;

/* compiled from: CurrentCpuDataHolder.java */
/* loaded from: classes.dex */
public class a implements com.bytedance.apm6.service.perf.a {

    /* renamed from: a, reason: collision with root package name */
    private double f1427a;

    /* renamed from: b, reason: collision with root package name */
    private double f1428b;

    /* renamed from: c, reason: collision with root package name */
    private Pair<Long, LinkedList<a.C0064a>> f1429c;
    private Pair<Long, LinkedList<a.C0064a>> d;

    private a() {
        this.f1427a = -1.0d;
        this.f1428b = -1.0d;
        this.f1429c = new Pair<>(0L, new LinkedList());
        this.d = new Pair<>(0L, new LinkedList());
    }

    /* compiled from: CurrentCpuDataHolder.java */
    /* renamed from: com.bytedance.apm6.cpu.service.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0063a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f1430a = new a();

        private C0063a() {
        }
    }

    public static a getInstance() {
        return C0063a.f1430a;
    }

    public void refreshData(double d, double d2) {
        this.f1427a = d;
        this.f1428b = d2;
    }

    public synchronized void refreshTopThreadData(LinkedList<a.C0064a> linkedList) {
        this.f1429c = new Pair<>(Long.valueOf(System.currentTimeMillis()), linkedList);
    }

    public synchronized void refreshExceptionTopThreadData(LinkedList<a.C0064a> linkedList) {
        this.d = new Pair<>(Long.valueOf(System.currentTimeMillis()), linkedList);
    }

    @Override // com.bytedance.apm6.service.perf.a
    public double getCpuRate() {
        return this.f1427a;
    }

    @Override // com.bytedance.apm6.service.perf.a
    public double getCpuSpeed() {
        return this.f1428b;
    }

    @Override // com.bytedance.apm6.service.perf.a
    public Pair<Long, LinkedList<a.C0064a>> getThreadList() {
        if (((LinkedList) this.f1429c.second).isEmpty()) {
            return this.f1429c;
        }
        return new Pair<>(this.f1429c.first, new LinkedList((Collection) this.f1429c.second));
    }

    @Override // com.bytedance.apm6.service.perf.a
    public Pair<Long, LinkedList<a.C0064a>> getExceptionThreadList() {
        if (((LinkedList) this.d.second).isEmpty()) {
            return this.d;
        }
        return new Pair<>(this.d.first, new LinkedList((Collection) this.d.second));
    }
}
