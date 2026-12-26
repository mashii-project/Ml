package com.bytedance.services.apm.api;

import java.util.Map;

/* compiled from: HttpResponse.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private int f2660a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, String> f2661b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f2662c;

    public d(int i, byte[] bArr) {
        this.f2660a = i;
        this.f2662c = bArr;
    }

    public d(int i, Map<String, String> map, byte[] bArr) {
        this.f2660a = i;
        this.f2661b = map;
        this.f2662c = bArr;
    }

    public int getStatusCode() {
        return this.f2660a;
    }

    public byte[] getResponseBytes() {
        return this.f2662c;
    }

    public Map<String, String> getHeaders() {
        return this.f2661b;
    }
}
