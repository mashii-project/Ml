package com.bytedance.apm.battery.internal;

import com.bytedance.apm.data.type.f;
import com.bytedance.apm.logging.e;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.json.JSONObject;

/* compiled from: BatteryStatsRet.java */
/* loaded from: classes.dex */
public class b {
    private long A;

    /* renamed from: a, reason: collision with root package name */
    private long f612a;

    /* renamed from: b, reason: collision with root package name */
    private long f613b;

    /* renamed from: c, reason: collision with root package name */
    private long f614c = 0;
    private long d = 0;
    private long e = 0;
    private long f = 0;

    /* renamed from: g, reason: collision with root package name */
    private long f615g = 0;
    private long h = 0;
    private long i = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private boolean m = true;
    private String n;
    private String o;
    private long p;
    private long q;
    private int r;
    private int s;
    private int t;
    private int u;
    private long v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.f613b += j;
    }

    public void addBackCpuMs(long j) {
        this.h += j;
    }

    public void addBackWakeLockMs(long j) {
        this.j += j;
    }

    public void addBackTrafficBytes(long j) {
        this.l += j;
    }

    public void addBackLocMs(long j) {
        this.i += j;
    }

    public void addBackWakeUpAlarmCount(long j) {
        this.k += j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j) {
        this.f612a += j;
    }

    public void addFrontCpuMs(long j) {
        this.f614c += j;
    }

    public void addFrontWakeLockMs(long j) {
        this.e += j;
    }

    public void addFrontTrafficBytes(long j) {
        this.f615g += j;
    }

    public void addFrontLocMs(long j) {
        this.d += j;
    }

    public void addFrontWakeUpAlarmCount(long j) {
        this.f += j;
    }

    public boolean isMainProcess() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.m = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.n = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.o = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f612a = 0L;
        this.f613b = 0L;
        this.f614c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.f615g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.m = true;
        this.n = "";
        this.o = "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f = this.r;
        this.f614c = this.u;
        this.d = this.s;
        this.f615g = this.v;
        this.e = this.t;
        this.f612a = this.p;
        this.k = this.w;
        this.h = this.z;
        this.i = this.x;
        this.l = this.A;
        this.j = this.y;
        this.f613b = this.q;
        this.m = false;
        this.n = "all_process";
        try {
            report(false);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return this.f612a > 60000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f613b > 5000;
    }

    public boolean report(boolean z) {
        boolean b2 = b(z);
        if (!b2 && com.bytedance.apm.c.isDebugMode()) {
            e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "stats report failed, processName: " + this.n);
        }
        a();
        return b2;
    }

    private boolean b(boolean z) {
        JSONObject computeAndReturnJSONObject = computeAndReturnJSONObject(z);
        if (computeAndReturnJSONObject == null || computeAndReturnJSONObject.length() <= 0) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_main_process", this.m);
        jSONObject.put("process_name", this.n);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sid", this.o);
        com.bytedance.apm.data.pipeline.a.getInstance().handle(new f("battery", "", computeAndReturnJSONObject, jSONObject, jSONObject2));
        if (com.bytedance.apm.c.isDebugMode()) {
            e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "stats report, processName: " + this.n);
        }
        return true;
    }

    public JSONObject computeAndReturnJSONObject(boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (c()) {
            jSONObject.put("front_alarm", this.f);
            jSONObject.put("front_loc_p_time", this.d / 1000);
            jSONObject.put("front_power_p_time", this.e / 1000);
            long j = this.f614c;
            if (j < 0) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(com.bytedance.apm.logging.b.TAG_BATTERY, " report data invalid, frontCpuMs < 0 : " + this.f614c);
                }
                return null;
            }
            jSONObject.put("front_cpu_active_time_p_time", j / 1000);
            long j2 = this.f615g;
            if (j2 < 0) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.i(com.bytedance.apm.logging.b.TAG_BATTERY, " report data invalid, mFrontTrafficBytes < 0 : " + this.f615g);
                }
                return null;
            }
            if (!z) {
                jSONObject.put("front_traffic_p_capacity", j2 / 1024);
            }
            double d = this.f;
            Double.isNaN(d);
            double d2 = this.f614c;
            Double.isNaN(d2);
            double d3 = (d * 0.002083333383779973d) + (d2 * 6.944444612599909E-5d);
            double d4 = this.d;
            Double.isNaN(d4);
            double d5 = d3 + (d4 * 7.499999810534064E-6d);
            double d6 = this.e;
            Double.isNaN(d6);
            double d7 = d5 + (d6 * 6.944444521650439E-6d);
            if (!z) {
                double d8 = this.f615g;
                Double.isNaN(d8);
                d7 += d8 * 5.464481073431671E-4d;
            }
            if (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(com.bytedance.apm.logging.b.TAG_BATTERY, " report data invalid, frontScore < 0 : " + d7);
                }
                return null;
            }
            jSONObject.put("front_score", d7);
            jSONObject.put("front_p_time", this.f612a / 1000);
            float f = 60000.0f / ((float) this.f612a);
            jSONObject.put("front_alarm_per_min", ((float) this.f) * f);
            jSONObject.put("front_loc_per_min_p_time", (((float) this.d) / 1000.0f) * f);
            jSONObject.put("front_power_per_min_p_time", (((float) this.e) / 1000.0f) * f);
            jSONObject.put("front_cpu_active_time_per_min_p_time", (((float) this.f614c) / 1000.0f) * f);
            if (!z) {
                jSONObject.put("front_traffic_per_min_p_capacity", (((float) this.f615g) / 1024.0f) * f);
            }
            double d9 = f;
            Double.isNaN(d9);
            jSONObject.put("front_score_per_min", d7 * d9);
            if (z) {
                this.r = (int) (this.r + this.f);
                this.u = (int) (this.u + this.f614c);
                this.s = (int) (this.s + this.d);
                this.t = (int) (this.t + this.e);
                boolean z2 = this.m;
                if (z2) {
                    this.v = this.f615g;
                }
                if (z2) {
                    this.p = this.f612a;
                }
            }
        }
        if (d()) {
            jSONObject.put("back_alarm", this.k);
            jSONObject.put("back_loc_p_time", this.i / 1000);
            jSONObject.put("back_power_p_time", this.j / 1000);
            long j3 = this.h;
            if (j3 < 0) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(com.bytedance.apm.logging.b.TAG_BATTERY, " report data invalid, mBackCpuMs < 0 : " + this.h);
                }
                return null;
            }
            jSONObject.put("back_cpu_active_time_p_time", j3 / 1000);
            long j4 = this.l;
            if (j4 < 0) {
                if (com.bytedance.apm.c.isDebugMode()) {
                    e.w(com.bytedance.apm.logging.b.TAG_BATTERY, " report data invalid, mBackTrafficBytes < 0 : " + this.l);
                }
                return null;
            }
            if (!z) {
                jSONObject.put("back_traffic_p_capacity", j4 / 1024);
            }
            double d10 = this.k;
            Double.isNaN(d10);
            double d11 = this.h;
            Double.isNaN(d11);
            double d12 = (d10 * 0.002083333383779973d) + (d11 * 6.944444612599909E-5d);
            double d13 = this.i;
            Double.isNaN(d13);
            double d14 = d12 + (d13 * 7.499999810534064E-6d);
            double d15 = this.j;
            Double.isNaN(d15);
            double d16 = d14 + (d15 * 6.944444521650439E-6d);
            if (!z) {
                double d17 = this.l;
                Double.isNaN(d17);
                d16 += d17 * 5.464481073431671E-4d;
            }
            jSONObject.put("back_score", d16);
            jSONObject.put("back_p_time", this.f613b / 1000);
            float f2 = 60000.0f / ((float) this.f613b);
            jSONObject.put("back_alarm_per_min", ((float) this.k) * f2);
            jSONObject.put("back_loc_per_min_p_time", (((float) this.i) / 1000.0f) * f2);
            jSONObject.put("back_power_per_min_p_time", (((float) this.j) / 1000.0f) * f2);
            jSONObject.put("back_cpu_active_time_per_min_p_time", (((float) this.h) / 1000.0f) * f2);
            if (!z) {
                jSONObject.put("back_traffic_per_min_p_capacity", (((float) this.l) / 1024.0f) * f2);
            }
            double d18 = f2;
            Double.isNaN(d18);
            jSONObject.put("back_score_per_min", d16 * d18);
            if (z) {
                this.w = (int) (this.w + this.k);
                this.z = (int) (this.z + this.h);
                this.x = (int) (this.x + this.i);
                this.y = (int) (this.y + this.j);
                if (this.m) {
                    this.A = this.l;
                }
                long j5 = this.f613b;
                if (j5 > this.q) {
                    this.q = j5;
                }
            }
        }
        return jSONObject;
    }
}
