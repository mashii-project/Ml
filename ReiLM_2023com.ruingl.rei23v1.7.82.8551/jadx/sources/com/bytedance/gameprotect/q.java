package com.bytedance.gameprotect;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private static Context f2446a;

    public static void a(Context context) {
        f2446a = context.getApplicationContext();
    }

    public static boolean a() {
        return a("android.permission.READ_EXTERNAL_STORAGE");
    }

    public static boolean a(String str) {
        Context context = f2446a;
        return (context == null || -1 == ContextCompat.checkSelfPermission(context, str)) ? false : true;
    }

    public static boolean b() {
        return a("android.permission.ACCESS_WIFI_STATE");
    }
}
