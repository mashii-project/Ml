package com.bytedance.apm6.util;

import android.app.Application;
import android.content.Context;

/* compiled from: ApmBaseContext.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1566a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1567b;

    /* renamed from: c, reason: collision with root package name */
    private static Application f1568c;

    public static void setDebugMode(boolean z) {
        f1566a = z;
    }

    public static boolean isDebugMode() {
        return f1566a && !f1567b;
    }

    public static void setSystraceMode(boolean z) {
        f1567b = z;
    }

    public static boolean isSystraceMode() {
        return f1567b;
    }

    public static Application getContext() {
        return f1568c;
    }

    public static void setContext(Context context) {
        if (context != null) {
            f1568c = a(context);
        }
    }

    private static Application a(Context context) {
        if (context == null) {
            return null;
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        return (Application) context;
    }
}
