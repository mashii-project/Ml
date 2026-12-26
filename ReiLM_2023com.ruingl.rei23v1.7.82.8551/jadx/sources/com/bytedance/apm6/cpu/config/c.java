package com.bytedance.apm6.cpu.config;

import java.util.Map;

/* compiled from: CpuExceptionConfig.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final double f1388a = 3.0d;

    /* renamed from: b, reason: collision with root package name */
    private static final double f1389b = 6.0d;

    /* renamed from: c, reason: collision with root package name */
    private static final double f1390c = 0.05d;
    private boolean d = false;
    private boolean e = false;
    private double f = f1388a;

    /* renamed from: g, reason: collision with root package name */
    private double f1391g = f1389b;
    private double h = f1390c;
    private boolean i = false;
    private Map<String, Double> j;
    private Map<String, Double> k;

    public boolean isOpen() {
        return this.d;
    }

    public void setOpen(boolean z) {
        this.d = z;
    }

    public Map<String, Double> getBackSceneMaxSpeedMap() {
        return this.j;
    }

    public void setBackSceneMaxSpeedMap(Map<String, Double> map) {
        this.j = map;
    }

    public Map<String, Double> getForeSceneMaxSpeedMap() {
        return this.k;
    }

    public void setForeSceneMaxSpeedMap(Map<String, Double> map) {
        this.k = map;
    }

    public boolean isCollectMainThread() {
        return this.e;
    }

    public void setCollectMainThread(boolean z) {
        this.e = z;
    }

    public double getMaxProcessBackCpuSpeed() {
        return this.f;
    }

    public void setMaxProcessBackCpuSpeed(double d) {
        this.f = d;
    }

    public double getMaxThreadCpuRate() {
        return this.h;
    }

    public void setMaxThreadCpuRate(double d) {
        this.h = d;
    }

    public boolean isCollectAllProcess() {
        return this.i;
    }

    public void setCollectAllProcess(boolean z) {
        this.i = z;
    }

    public double getMaxProcessForeCpuSpeed() {
        return this.f1391g;
    }

    public void setMaxProcessForeCpuSpeed(double d) {
        this.f1391g = d;
    }

    public String toString() {
        return "CpuExceptionConfig{isOpen=" + this.d + ", isCollectMainThread=" + this.e + ", maxProcessBackCpuSpeed=" + this.f + ", maxProcessForeCpuSpeed=" + this.f1391g + ", maxThreadCpuRate=" + this.h + ", isCollectAllProcess=" + this.i + ", backSceneMaxSpeedMap=" + this.j + ", foreSceneMaxSpeedMap=" + this.k + '}';
    }
}
