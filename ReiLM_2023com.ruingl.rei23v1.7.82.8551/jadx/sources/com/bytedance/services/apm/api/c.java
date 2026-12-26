package com.bytedance.services.apm.api;

import org.json.JSONObject;

/* compiled from: EventConfig.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private String f2654a;

    /* renamed from: b, reason: collision with root package name */
    private int f2655b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f2656c;
    private JSONObject d;
    private JSONObject e;
    private boolean f;

    public String getServiceName() {
        return this.f2654a;
    }

    public JSONObject getCategory() {
        return this.f2656c;
    }

    public JSONObject getMetric() {
        return this.d;
    }

    public int getStatus() {
        return this.f2655b;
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

    public c(a aVar) {
        this.f2654a = aVar.f2657a;
        this.f2655b = aVar.f2658b;
        this.f2656c = aVar.f2659c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }

    /* compiled from: EventConfig.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2657a;

        /* renamed from: b, reason: collision with root package name */
        private int f2658b;

        /* renamed from: c, reason: collision with root package name */
        private JSONObject f2659c;
        private JSONObject d;
        private JSONObject e;
        private boolean f;

        private a() {
        }

        public a setServiceName(String str) {
            this.f2657a = str;
            return this;
        }

        public a setStatus(int i) {
            this.f2658b = i;
            return this;
        }

        public a setCategory(JSONObject jSONObject) {
            this.f2659c = jSONObject;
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

        public c build() {
            return new c(this);
        }
    }
}
