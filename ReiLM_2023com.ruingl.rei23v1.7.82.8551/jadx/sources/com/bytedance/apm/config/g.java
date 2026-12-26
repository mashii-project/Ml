package com.bytedance.apm.config;

import org.json.JSONObject;

/* compiled from: FluencyConfig.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f750a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f751b;

    /* renamed from: c, reason: collision with root package name */
    private long f752c;
    private boolean d;
    private boolean e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f753g;
    private long h;
    private boolean i;
    private boolean j;
    private boolean k;
    private long l;
    private long m;
    private boolean n;
    private boolean o;
    private JSONObject p;

    public boolean isEnableStackSampling() {
        return this.f750a;
    }

    public void setEnableStackSampling(boolean z) {
        this.f750a = z;
    }

    public boolean isEnableTrace() {
        return this.f751b;
    }

    public void setEnableTrace(boolean z) {
        this.f751b = z;
    }

    public long getAtraceTag() {
        return this.f752c;
    }

    public void setAtraceTag(long j) {
        this.f752c = j;
    }

    public boolean isBlockDumpStackEnable() {
        return this.d;
    }

    public void setBlockDumpStackEnable(boolean z) {
        this.d = z;
    }

    public boolean isEnableGfxMonitor() {
        return this.e;
    }

    public void setEnableGfxMonitor(boolean z) {
        this.e = z;
    }

    public int getBlockMonitorMode() {
        return this.f;
    }

    public void setBlockMonitorMode(int i) {
        this.f = i;
    }

    public boolean isSeriousBlockEnableUpload() {
        return this.f753g;
    }

    public void setSeriousBlockEnableUpload(boolean z) {
        this.f753g = z;
    }

    public long getSeriousBlockThreshold() {
        return this.h;
    }

    public void setSeriousBlockThreshold(long j) {
        this.h = j;
    }

    public boolean isSlowMethodEnableUpload() {
        return this.i;
    }

    public void setSlowMethodEnableUpload(boolean z) {
        this.i = z;
    }

    public boolean isDropEnableUpload() {
        return this.j;
    }

    public void setDropEnableUpload(boolean z) {
        this.j = z;
    }

    public boolean isFpsEnableUpload() {
        return this.k;
    }

    public void setFpsEnableUpload(boolean z) {
        this.k = z;
    }

    public long getBlockThreshold() {
        return this.l;
    }

    public void setBlockThreshold(long j) {
        this.l = j;
    }

    public long getSlowMethodDropThreshold() {
        return this.m;
    }

    public void setSlowMethodDropThreshold(long j) {
        this.m = j;
    }

    public boolean isBlockEnableUpload() {
        return this.n;
    }

    public void setBlockEnableUpload(boolean z) {
        this.n = z;
    }

    public boolean isDropSlowMethodSwitch() {
        return this.o;
    }

    public void setDropSlowMethodSwitch(boolean z) {
        this.o = z;
    }

    public boolean isAllowSceneEnable(String str) {
        JSONObject jSONObject = this.p;
        return jSONObject != null && jSONObject.optInt(str, 0) == 1;
    }

    public void setAllowScene(JSONObject jSONObject) {
        this.p = jSONObject;
    }

    public String toString() {
        return "FluencyConfig{enableStackSampling=" + this.f750a + ", enableTrace=" + this.f751b + ", atraceTag=" + this.f752c + ", blockDumpStackEnable=" + this.d + ", enableGfxMonitor=" + this.e + ", blockMonitorMode=" + this.f + ", seriousBlockEnableUpload=" + this.f753g + ", seriousBlockThreshold=" + this.h + ", slowMethodEnableUpload=" + this.i + ", dropEnableUpload=" + this.j + ", fpsEnableUpload=" + this.k + ", blockThreshold=" + this.l + ", slowMethodDropThreshold=" + this.m + ", blockEnableUpload=" + this.n + ", dropSlowMethodSwitch=" + this.o + '}';
    }
}
