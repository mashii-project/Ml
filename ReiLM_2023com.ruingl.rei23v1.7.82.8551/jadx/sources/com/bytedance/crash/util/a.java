package com.bytedance.crash.util;

import java.util.concurrent.Callable;
import org.json.JSONArray;

/* compiled from: ActivityUtils.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static Callable<JSONArray> f2214a;

    public static JSONArray getActivityTrack() {
        Callable<JSONArray> callable = f2214a;
        if (callable == null) {
            return null;
        }
        try {
            return callable.call();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void setActivityImpl(Callable<JSONArray> callable) {
        f2214a = callable;
    }
}
