package com.bytedance.framwork.core.sdkmonitor;

import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ServiceMonitorData.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    String f2418a;

    /* renamed from: b, reason: collision with root package name */
    int f2419b;

    /* renamed from: c, reason: collision with root package name */
    JSONObject f2420c;
    public JSONObject category;
    JSONObject d;
    long e;
    public JSONObject metric;

    public k(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
        this.f2418a = str;
        this.f2419b = i;
        this.f2420c = jSONObject;
        this.category = jSONObject2;
        this.metric = jSONObject3;
        this.d = jSONObject4;
        this.e = j;
    }
}
