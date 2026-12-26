package com.ss.android;

import com.bytedance.common.utility.o;

/* compiled from: CountryCommomParams.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static String f3632a;

    /* renamed from: b, reason: collision with root package name */
    private static String f3633b;

    /* renamed from: c, reason: collision with root package name */
    private static String f3634c;

    public static void setGoogleAID(String str) {
        if (o.isEmpty(str) || str.equals(f3632a)) {
            return;
        }
        f3632a = str;
    }

    public static void setAppLanguage(String str) {
        if (o.isEmpty(str) || str.equals(f3633b)) {
            return;
        }
        f3633b = str;
    }

    public static void setAppRegion(String str) {
        if (o.isEmpty(str) || str.equals(f3634c)) {
            return;
        }
        f3634c = str;
    }

    public static String getAppLanguage() {
        return f3633b;
    }

    public static String getAppRegion() {
        return f3634c;
    }
}
