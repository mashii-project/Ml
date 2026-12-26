package com.bytedance.apm.agent.instrumentation.transaction;

import org.json.JSONObject;

/* compiled from: TransactionData.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private long f413b;

    /* renamed from: c, reason: collision with root package name */
    private String f414c;
    private String d;
    private long e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f415g;
    private long h;
    private long i;
    private String j;
    private String k;
    private JSONObject l;

    /* renamed from: a, reason: collision with root package name */
    private long f412a = System.currentTimeMillis();
    private Object m = new Object();

    public a(String str, String str2, long j, int i, int i2, long j2, long j3, String str3, String str4, JSONObject jSONObject) {
        this.f414c = str;
        this.d = str2;
        this.e = j;
        this.f = i;
        this.f415g = i2;
        this.h = j2;
        this.i = j3;
        this.j = str3;
        this.k = str4;
        this.l = jSONObject;
    }

    public String getUrl() {
        return this.f414c;
    }

    public String getHttpMethod() {
        return this.k;
    }

    public String getCarrier() {
        return this.d;
    }

    public int getStatusCode() {
        return this.f;
    }

    public int getErrorCode() {
        return this.f415g;
    }

    public void setErrorCode(int i) {
        synchronized (this.m) {
            this.f415g = i;
        }
    }

    public long getBytesSent() {
        return this.h;
    }

    public long getBytesReceived() {
        return this.i;
    }

    public String getWanType() {
        return this.j;
    }

    public long getRequestStart() {
        return this.f412a;
    }

    public long getTotalTime() {
        return this.e;
    }

    public JSONObject getExtraData() {
        return this.l;
    }

    public long getRequestEnd() {
        return this.f413b;
    }

    public void setRequestEnd(long j) {
        this.f413b = j;
    }

    public String toString() {
        return "TransactionData{requestStart=" + this.f412a + ", url='" + this.f414c + "', carrier='" + this.d + "', totalTime=" + this.e + ", statusCode=" + this.f + ", errorCode=" + this.f415g + ", bytesSent=" + this.h + ", bytesReceived=" + this.i + ", wanType='" + this.j + "', httpMethod='" + this.k + "', extraData=" + this.l + '}';
    }
}
