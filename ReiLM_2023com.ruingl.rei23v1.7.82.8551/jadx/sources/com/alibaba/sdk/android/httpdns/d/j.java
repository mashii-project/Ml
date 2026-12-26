package com.alibaba.sdk.android.httpdns.d;

import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes.dex */
public class j {

    /* renamed from: b, reason: collision with root package name */
    private long f217b = 0;
    private String e;

    public j(String str) {
        this.e = str;
    }

    public HashMap<String, String> a(String str) {
        if (this.e == null) {
            return null;
        }
        String l = Long.toString((System.currentTimeMillis() / 1000) + 600 + this.f217b);
        try {
            String c2 = com.alibaba.sdk.android.httpdns.j.a.c(str + "-" + this.e + "-" + l);
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("t", l);
            hashMap.put("s", c2);
            return hashMap;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public void c(long j) {
        this.f217b = j - (System.currentTimeMillis() / 1000);
    }

    public void f(String str) {
        this.e = str;
    }
}
