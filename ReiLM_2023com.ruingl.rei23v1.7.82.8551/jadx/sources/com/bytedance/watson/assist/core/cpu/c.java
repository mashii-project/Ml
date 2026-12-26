package com.bytedance.watson.assist.core.cpu;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* compiled from: ProcStatInfo.java */
/* loaded from: classes2.dex */
public class c implements com.bytedance.watson.assist.file.b {

    /* renamed from: a, reason: collision with root package name */
    protected String f2777a;

    /* renamed from: b, reason: collision with root package name */
    protected int f2778b;

    /* renamed from: c, reason: collision with root package name */
    protected long f2779c;
    protected long d;
    protected long e;
    protected double f;

    /* renamed from: g, reason: collision with root package name */
    protected double f2780g;

    public c() {
        this.f2777a = null;
        this.f2778b = -1;
        this.f2779c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f2780g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public c(String str, int i) {
        this.f2777a = null;
        this.f2778b = -1;
        this.f2779c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f2780g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f2777a = str;
        this.f2778b = i;
    }

    public long getDeltaCpuTime() {
        return this.d;
    }

    public long getMergedCpuTime() {
        return this.e;
    }

    public double getCpuUsage() {
        return this.f;
    }

    public void setCpuUsage(long j) {
        if (this.d >= 0) {
            double cpuCoreNum = com.bytedance.watson.assist.utils.a.getCpuCoreNum();
            double deltaCpuTime = getDeltaCpuTime();
            Double.isNaN(cpuCoreNum);
            Double.isNaN(deltaCpuTime);
            double d = j;
            Double.isNaN(d);
            this.f = (cpuCoreNum * deltaCpuTime) / d;
        }
    }

    public void setMergedCpuUsage(long j) {
        if (this.e >= 0) {
            double cpuCoreNum = com.bytedance.watson.assist.utils.a.getCpuCoreNum();
            double mergedCpuTime = getMergedCpuTime();
            Double.isNaN(cpuCoreNum);
            Double.isNaN(mergedCpuTime);
            double d = j;
            Double.isNaN(d);
            this.f2780g = (cpuCoreNum * mergedCpuTime) / d;
        }
    }

    @Override // com.bytedance.watson.assist.file.b
    public void calculateDelta(com.bytedance.watson.assist.file.b bVar) {
        long cpuTime = getCpuTime() - (bVar == null ? 0L : ((c) bVar).getCpuTime());
        this.d = cpuTime;
        if (this.e == 0) {
            this.e = cpuTime;
        }
    }

    @Override // com.bytedance.watson.assist.file.b
    public void merge(com.bytedance.watson.assist.file.b bVar) {
        if (bVar == null) {
            return;
        }
        this.e += ((c) bVar).getMergedCpuTime();
    }

    public int getPid() {
        return this.f2778b;
    }

    public void setPid(int i) {
        this.f2778b = i;
    }

    public String getProcessName() {
        return this.f2777a;
    }

    public void setProcessName(String str) {
        this.f2777a = str;
    }

    public long getCpuTime() {
        return this.f2779c;
    }

    public void setCpuTime(long j) {
        this.f2779c = j;
    }

    public void reset() {
        this.f2777a = null;
        this.f2778b = -1;
        this.f2779c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f2780g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public String toString() {
        return "proc_stat:{pid=" + this.f2778b + " process_name:" + this.f2777a + " history cpu_time:" + getCpuTime() + " delta cpu_time:" + getDeltaCpuTime() + " delta cpu_time * cpuNum:" + (getDeltaCpuTime() * com.bytedance.watson.assist.utils.a.getCpuCoreNum()) + " cpu_usage:" + (this.f * 100.0d) + "%}";
    }

    public String toMergeString() {
        return "proc_stat:{pid=" + this.f2778b + " process_name:" + this.f2777a + " merged cpu_time:" + getMergedCpuTime() + " cpu_usage:" + (this.f2780g * 100.0d) + "%}";
    }
}
