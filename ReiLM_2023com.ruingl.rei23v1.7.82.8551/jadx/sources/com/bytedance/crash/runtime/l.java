package com.bytedance.crash.runtime;

import android.os.SystemClock;
import com.bytedance.crash.util.y;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MainThreadEvents.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static JSONObject f2069a;

    /* renamed from: b, reason: collision with root package name */
    private static long f2070b;

    /* renamed from: c, reason: collision with root package name */
    private static long f2071c;

    public static void onStartStep(String str) {
        long uptimeMillis = SystemClock.uptimeMillis();
        JSONObject jSONObject = f2069a;
        if (jSONObject == null) {
            f2069a = new JSONObject();
            f2071c = uptimeMillis;
        } else {
            try {
                jSONObject.put(str, uptimeMillis - f2070b);
            } catch (JSONException unused) {
            }
        }
        f2070b = uptimeMillis;
    }

    public static void onStartEnd() {
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            f2069a.put(com.bytedance.apm.constant.i.PERF_DISK_TOTAL, uptimeMillis - f2071c);
            y.i("npth init total cost : " + (uptimeMillis - f2071c) + " ms");
        } catch (JSONException unused) {
        }
    }

    public static void uploadStartEvent() {
        m.reportEvent("npthStart", null, f2069a);
    }
}
