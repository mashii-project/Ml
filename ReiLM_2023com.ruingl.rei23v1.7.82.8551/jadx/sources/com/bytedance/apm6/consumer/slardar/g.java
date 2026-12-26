package com.bytedance.apm6.consumer.slardar;

import android.app.Application;
import java.util.Properties;

/* compiled from: SlardarProperties.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1275a = "slardar.properties";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1276b = "release_build";

    /* renamed from: c, reason: collision with root package name */
    private static Properties f1277c;

    private static void a() {
        Application context = com.bytedance.apm6.foundation.context.a.getContext();
        if (f1277c == null) {
            Properties properties = new Properties();
            f1277c = properties;
            try {
                properties.load(context.getApplicationContext().getAssets().open(f1275a));
            } catch (Throwable unused) {
            }
        }
    }

    private static Object a(String str) {
        a();
        try {
            if (f1277c.containsKey(str)) {
                return f1277c.get(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getReleaseBuild() {
        return String.valueOf(a("release_build"));
    }
}
