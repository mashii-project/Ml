package com.alibaba.sdk.android.httpdns.h;

/* loaded from: classes.dex */
public class b {
    private String m;
    private int port;

    public b(String str, int i) {
        this.m = str;
        this.port = i;
    }

    public int a(String str) {
        return com.alibaba.sdk.android.httpdns.j.a.a(this.port, str);
    }

    public String b() {
        return this.m;
    }
}
