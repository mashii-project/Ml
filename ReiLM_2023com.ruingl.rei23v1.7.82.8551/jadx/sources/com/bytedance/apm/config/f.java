package com.bytedance.apm.config;

import org.json.JSONObject;

/* compiled from: EventConfig.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private String f744a;

    /* renamed from: b, reason: collision with root package name */
    private int f745b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f746c;
    private JSONObject d;
    private JSONObject e;
    private boolean f;

    public String getServiceName() {
        return this.f744a;
    }

    public JSONObject getCategory() {
        return this.f746c;
    }

    public JSONObject getMetric() {
        return this.d;
    }

    public int getStatus() {
        return this.f745b;
    }

    public JSONObject getExtraLog() {
        return this.e;
    }

    public boolean isUploadImmediate() {
        return this.f;
    }

    public static a builder() {
        return new a();
    }

    public f(a aVar) {
        this.f744a = aVar.f747a;
        this.f745b = aVar.f748b;
        this.f746c = aVar.f749c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    /* compiled from: EventConfig.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f747a;

        /* renamed from: b, reason: collision with root package name */
        private int f748b;

        /* renamed from: c, reason: collision with root package name */
        private JSONObject f749c;
        private JSONObject d;
        private JSONObject e;
        private boolean f;

        private a() {
        }

        public a setServiceName(String str) {
            this.f747a = str;
            return this;
        }

        public a setStatus(int i) {
            this.f748b = i;
            return this;
        }

        public a setCategory(JSONObject jSONObject) {
            this.f749c = jSONObject;
            return this;
        }

        public a setMetric(JSONObject jSONObject) {
            this.d = jSONObject;
            return this;
        }

        public a setExtraLog(JSONObject jSONObject) {
            this.e = jSONObject;
            return this;
        }

        public a isUploadImmediate(boolean z) {
            this.f = z;
            return this;
        }

        public f build() {
            return new f(this);
        }
    }
}
