package com.bytedance.monitor.collector;

/* compiled from: MonitorConfig.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2535a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2536b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2537c;
    private boolean d;
    private boolean e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private int f2538g;
    private long h = 0;

    public m(a aVar) {
        this.f2535a = aVar.f2539a;
        this.f2536b = aVar.f2540b;
        this.d = aVar.d;
        this.f2537c = aVar.f2541c;
        this.f = aVar.f;
        this.f2538g = aVar.f2542g;
        this.e = aVar.e;
    }

    public boolean isEnableAtrace() {
        return this.f2535a;
    }

    public boolean isEnableBinder() {
        return this.f2536b;
    }

    public boolean isEnableLooperMonitor() {
        return this.d;
    }

    public boolean isEnableStackSampling() {
        return this.e;
    }

    public boolean isEnableLock() {
        return this.f2537c;
    }

    public long getAtraceTag() {
        return this.f;
    }

    public int getRunMode() {
        return this.f2538g;
    }

    public long getAlogRef() {
        return this.h;
    }

    /* compiled from: MonitorConfig.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2539a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2540b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2541c;
        private boolean d;
        private boolean e;
        private long f;

        /* renamed from: g, reason: collision with root package name */
        private int f2542g;
        private long h;

        public a enableLock(boolean z) {
            this.f2541c = z;
            return this;
        }

        public a enableAtrace(boolean z) {
            this.f2539a = z;
            return this;
        }

        public a enableBinder(boolean z) {
            this.f2540b = z;
            return this;
        }

        public a enableLooperMonitor(boolean z) {
            this.d = z;
            return this;
        }

        public a enableStackSampling(boolean z) {
            this.e = z;
            return this;
        }

        public a atraceTag(long j) {
            this.f = j;
            return this;
        }

        public a runMode(int i) {
            this.f2542g = i;
            return this;
        }

        public a alogRef(long j) {
            this.h = j;
            return this;
        }

        public m build() {
            return new m(this);
        }
    }
}
