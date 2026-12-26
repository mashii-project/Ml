package com.bytedance.apm.config;

/* compiled from: ActivityLeakDetectConfig.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f717a;

    /* renamed from: b, reason: collision with root package name */
    private long f718b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f719c;
    private boolean d;
    private com.bytedance.apm.perf.memory.b e;

    public boolean isGcDetect() {
        return this.f717a;
    }

    public long getWaitDetectActivityTimeMs() {
        return this.f718b;
    }

    public boolean isReportActivityLeakEvent() {
        return this.f719c;
    }

    public boolean isUnbindActivityLeak() {
        return this.d;
    }

    public com.bytedance.apm.perf.memory.b getActivityLeakListener() {
        return this.e;
    }

    public static a builder() {
        return new a();
    }

    public b(a aVar) {
        this.f717a = aVar.f720a;
        this.f718b = aVar.f721b;
        this.f719c = aVar.f722c;
        this.d = aVar.d;
        this.e = aVar.e;
    }

    /* compiled from: ActivityLeakDetectConfig.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f720a;

        /* renamed from: b, reason: collision with root package name */
        private long f721b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f722c;
        private boolean d;
        private com.bytedance.apm.perf.memory.b e;

        private a() {
            this.f720a = false;
            this.f721b = 60000L;
            this.f722c = false;
            this.d = true;
        }

        public a gcDetectActivityLeak(boolean z) {
            this.f720a = z;
            return this;
        }

        public a waitDetectActivityTimeMs(long j) {
            this.f721b = j;
            return this;
        }

        public a reportActivityLeakEvent(boolean z) {
            this.f722c = z;
            return this;
        }

        public a unbindActivityLeakSwitch(boolean z) {
            this.d = z;
            return this;
        }

        public a activityLeakListener(com.bytedance.apm.perf.memory.b bVar) {
            this.e = bVar;
            return this;
        }

        public b build() {
            return new b(this);
        }
    }
}
