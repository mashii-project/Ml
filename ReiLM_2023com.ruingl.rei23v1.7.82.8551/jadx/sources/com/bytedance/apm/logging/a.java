package com.bytedance.apm.logging;

/* compiled from: ApmAlogHelper.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f922a = true;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f923b;

    /* renamed from: c, reason: collision with root package name */
    private static c f924c;
    private static c d;
    private static volatile com.bytedance.apm6.foundation.b e;

    public static void setEnable(boolean z) {
        f922a = z;
    }

    public static void setFeedbackALogEnabled(boolean z) {
        f923b = z;
    }

    public static boolean isFeedbackALogEnabled() {
        return f923b;
    }

    public static void setApmLogger(c cVar) {
        f924c = cVar;
        if (cVar != null) {
            f922a = true;
        }
    }

    public static void setUnSampleListener(com.bytedance.apm6.foundation.b bVar) {
        e = bVar;
    }

    public static c getApmLogger() {
        return f924c;
    }

    public static void d(String str, String str2) {
        c cVar;
        if (!f922a || (cVar = f924c) == null) {
            return;
        }
        cVar.d(str, str2);
    }

    public static void e(String str, String str2) {
        c cVar;
        if (!f922a || (cVar = f924c) == null) {
            return;
        }
        cVar.e(str, str2);
    }

    public static void i(String str, String str2) {
        c cVar;
        if (!f922a || (cVar = f924c) == null) {
            return;
        }
        cVar.i(str, str2);
    }

    public static void feedbackI(String str, String str2) {
        c cVar;
        if (!f923b || (cVar = f924c) == null) {
            return;
        }
        cVar.i(str, str2);
    }

    public static void onUnSampleLog(String str, String str2) {
        if (e != null) {
            e.onLog(str, str2);
        }
    }

    public static boolean isUnSampleEnable() {
        return e != null;
    }

    public static void setApmInnerAlog(c cVar) {
        d = cVar;
    }

    public static c getInnerLogger() {
        return d;
    }
}
