package com.bytedance.apm.launch;

/* compiled from: LaunchInitConfig.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private boolean f905a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f906b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f907c;
    private boolean d;
    private boolean e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f908g;

    public f(boolean z, boolean z2, boolean z3, long j, boolean z4, long j2, boolean z5) {
        this.f905a = z;
        this.f906b = z2;
        this.f907c = z3;
        this.f = j;
        this.d = z4;
        this.f908g = j2;
        this.e = z5;
    }

    public boolean isNeedCollectPerfData() {
        return this.f905a;
    }

    public boolean isNeedCollectNetData() {
        return this.f906b;
    }

    public boolean isNeedCollectTimingTrace() {
        return this.f907c;
    }

    public boolean isNeedCollectDeviceInfo() {
        return this.d;
    }

    public long getMaxCollectTimeMs() {
        return this.f;
    }

    public long getSlowLaunchThreshold() {
        return this.f908g;
    }

    public boolean isNeedCollectSlowLaunchTrace() {
        return this.e;
    }

    /* compiled from: LaunchInitConfig.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final long f909a = 1000;

        /* renamed from: b, reason: collision with root package name */
        private boolean f910b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f911c = false;
        private boolean d = false;
        private boolean e = false;
        private boolean f = false;

        /* renamed from: g, reason: collision with root package name */
        private long f912g = -1;
        private long h = 1000;

        public a collectPerfData() {
            this.f910b = true;
            return this;
        }

        public a collectNetData() {
            this.f911c = true;
            return this;
        }

        public a collectTimingTrace() {
            this.d = true;
            return this;
        }

        public a collectDeviceInfo() {
            this.e = true;
            return this;
        }

        public a collectSlowLaunchTrace() {
            this.f = true;
            return this;
        }

        public a setSlowLaunchThreshold(long j) {
            this.h = j;
            return this;
        }

        public a setMaxCollectTimeMs(long j) {
            this.f912g = j;
            return this;
        }

        public f build() {
            return new f(this.f910b, this.f911c, this.d, this.f912g, this.e, this.h, this.f);
        }
    }
}
