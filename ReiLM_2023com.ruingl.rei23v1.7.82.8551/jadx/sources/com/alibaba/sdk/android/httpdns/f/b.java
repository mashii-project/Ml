package com.alibaba.sdk.android.httpdns.f;

import java.util.HashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    private String f270c;
    private boolean i = true;

    /* renamed from: b, reason: collision with root package name */
    private static a f269b = new a();

    /* renamed from: a, reason: collision with root package name */
    private static StringBuilder f268a = new StringBuilder();
    private static HashMap<String, Boolean> h = new HashMap<>();

    private b(String str) {
        this.f270c = null;
        this.f270c = str;
    }

    public static b a() {
        return new b(f268a.toString());
    }

    public static b a(String str) {
        return new b(str);
    }

    public void a(String str, String str2, String str3, int i) {
    }

    public void a(String str, String str2, String str3, int i, int i2) {
    }

    public void h(String str) {
    }
}
