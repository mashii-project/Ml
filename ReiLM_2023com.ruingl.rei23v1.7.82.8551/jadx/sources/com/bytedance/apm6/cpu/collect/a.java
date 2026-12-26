package com.bytedance.apm6.cpu.collect;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* compiled from: CpuCacheItem.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private EnumC0062a f1355a;

    /* renamed from: b, reason: collision with root package name */
    private double f1356b;

    /* renamed from: c, reason: collision with root package name */
    private double f1357c;
    private double d;
    private double e;
    private String f;

    /* renamed from: g, reason: collision with root package name */
    private long f1358g;
    private int h;

    /* compiled from: CpuCacheItem.java */
    /* renamed from: com.bytedance.apm6.cpu.collect.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0062a {
        MIX,
        FRONT,
        BACK
    }

    public a(EnumC0062a enumC0062a, long j) {
        this.h = 0;
        this.f1355a = enumC0062a;
        this.f1358g = j;
        this.h = 0;
    }

    public a injectScene(String str) {
        this.f = str;
        return this;
    }

    public EnumC0062a getType() {
        return this.f1355a;
    }

    public double getMetricRate() {
        return this.f1356b;
    }

    public double getMetricMaxRate() {
        return this.f1357c;
    }

    public double getMetricCpuSpeed() {
        return this.d;
    }

    public double getMetricMaxCpuSpeed() {
        return this.e;
    }

    public String getSceneString() {
        return this.f;
    }

    public long getFirstTs() {
        return this.f1358g;
    }

    public int getTimes() {
        return this.h;
    }

    public void addTimes() {
        this.h++;
    }

    public void addRate(double d) {
        if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        this.f1356b += d;
    }

    public void refreshMaxRate(double d) {
        if (this.f1357c < d) {
            this.f1357c = d;
        }
    }

    public void addSpeed(double d) {
        if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        this.d += d;
    }

    public void refreshMaxSpeed(double d) {
        if (this.e < d) {
            this.e = d;
        }
    }

    public String toString() {
        return "CpuCacheItem{type=" + this.f1355a + ", metricRate=" + this.f1356b + ", metricMaxRate=" + this.f1357c + ", metricCpuStats=" + this.d + ", metricMaxCpuStats=" + this.e + ", sceneString='" + this.f + "', firstTs=" + this.f1358g + ", times=" + this.h + '}';
    }
}
