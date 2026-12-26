package com.ss.android.deviceregister;

import android.content.Context;
import android.util.Pair;

/* compiled from: GaidGetter.java */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Pair<String, Boolean> f3748a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final String f3749b = "gaid_limited";

    public static Pair<String, Boolean> getGaid(Context context) {
        if (f3748a == null) {
            synchronized (i.class) {
                if (f3748a == null) {
                    f3748a = com.ss.android.deviceregister.utils.d.getGaid(context);
                }
            }
        }
        return f3748a;
    }

    public static boolean isInitGaid() {
        return f3748a != null;
    }

    public static void clearSp(Context context) {
        com.ss.android.deviceregister.base.a.getApplogStatsSp(context).edit().remove("google_aid").remove("gaid_limited").apply();
    }
}
