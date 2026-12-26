package com.bytedance.watson.assist.api;

/* compiled from: AssistConfig.java */
/* loaded from: classes2.dex */
public class a {
    public static a DEFAULT = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f2755a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2756b;

    /* renamed from: c, reason: collision with root package name */
    private int f2757c;
    private int d;
    private C0098a e;

    public a() {
        this.f2755a = true;
        this.f2756b = false;
        this.f2757c = 37;
        this.d = 30;
        this.e = new C0098a();
    }

    public a(C0098a c0098a) {
        this.f2755a = true;
        this.f2756b = false;
        this.f2757c = 37;
        this.d = 30;
        this.e = new C0098a();
        this.e = c0098a;
    }

    public C0098a getCpuAbnormalConfig() {
        return this.e;
    }

    public void setCpuAbnormalConfig(C0098a c0098a) {
        this.e = c0098a;
    }

    public int getCpuSampleBatteryTemp() {
        return this.f2757c;
    }

    public void setCpuSampleBatteryTemp(int i) {
        this.f2757c = i;
    }

    public int getCpuSampleBatteryLevel() {
        return this.d;
    }

    public void setCpuSampleBatteryLevel(int i) {
        this.d = i;
    }

    public void setEnableCpuUsageStat(boolean z) {
        this.f2756b = z;
    }

    public void setEnableProcessTimeFreqPercent(boolean z) {
        this.f2755a = z;
    }

    public boolean isEnableCpuUsageStat() {
        return this.f2756b;
    }

    public boolean isEnableProcessTimeFreqPercent() {
        return this.f2755a;
    }

    /* compiled from: AssistConfig.java */
    /* renamed from: com.bytedance.watson.assist.api.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0098a {

        /* renamed from: a, reason: collision with root package name */
        private String f2758a = "unknown";

        /* renamed from: b, reason: collision with root package name */
        private String f2759b = "default";

        /* renamed from: c, reason: collision with root package name */
        private float f2760c = 0.0f;
        private float d = 0.0f;
        private float e = 0.0f;
        private float f = 0.0f;

        public float getCpuSpeed() {
            return this.f2760c;
        }

        public void setCpuSpeed(float f) {
            this.f2760c = f;
        }

        public float getSmallCpuCoreTimePercent() {
            return this.d;
        }

        public void setSmallCpuCoreTimePercent(float f) {
            this.d = f;
        }

        public float getMiddleCpuCoreTimePercent() {
            return this.e;
        }

        public void setMiddleCpuCoreTimePercent(float f) {
            this.e = f;
        }

        public float getBigCpuCoreTimePercent() {
            return this.f;
        }

        public void setBigCpuCoreTimePercent(float f) {
            this.f = f;
        }
    }
}
