package com.bytedance.apm.config;

/* compiled from: ApmReportConfig.java */
/* loaded from: classes.dex */
public class d {
    public static final int REPORT_SMALL_BATCH_ONCE_SIZE_BYTES = 512000;

    /* renamed from: a, reason: collision with root package name */
    private int f731a;

    /* renamed from: b, reason: collision with root package name */
    private long f732b;

    public static a newBuilder() {
        return new a();
    }

    private d(a aVar) {
        this.f731a = aVar.f733a;
        this.f732b = aVar.f734b;
    }

    public int getReportMode() {
        return this.f731a;
    }

    public long getOnceReportMaxSizeBytes() {
        return this.f732b;
    }

    /* compiled from: ApmReportConfig.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f733a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f734b = 2147483647L;

        a() {
        }

        public a setReportMode(int i) {
            this.f733a = i;
            if (i == 1) {
                this.f734b = 512000L;
            }
            return this;
        }

        public a setOnceReportMaxSizeBytes(int i) {
            this.f734b = i;
            return this;
        }

        public d build() {
            return new d(this);
        }
    }
}
