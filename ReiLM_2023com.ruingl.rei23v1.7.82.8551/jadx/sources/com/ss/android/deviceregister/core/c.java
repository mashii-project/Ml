package com.ss.android.deviceregister.core;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.deviceregister.j;
import com.ss.android.deviceregister.utils.f;

/* compiled from: PrivateAgreement.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3716a = "_install_started_v2";

    /* renamed from: b, reason: collision with root package name */
    private static final String f3717b = "ug_install_settings_pref";

    /* renamed from: c, reason: collision with root package name */
    private static boolean f3718c;
    private static f<SharedPreferences> d = new f<SharedPreferences>() { // from class: com.ss.android.deviceregister.core.c.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.ss.android.deviceregister.utils.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedPreferences b(Object... objArr) {
            return ((Context) objArr[0]).getSharedPreferences(c.f3717b, 0);
        }
    };

    public static boolean hasAccept(Context context) {
        if (j.isI18n()) {
            return true;
        }
        if (context == null) {
            return false;
        }
        if (f3718c) {
            return true;
        }
        return a(context).getBoolean(f3716a, false);
    }

    private static SharedPreferences a(Context context) {
        return d.get(context);
    }

    public static void setAccepted(final Context context) {
        f3718c = true;
        com.bytedance.common.utility.concurrent.e.submitRunnable(new Runnable() { // from class: com.ss.android.deviceregister.core.c.2
            @Override // java.lang.Runnable
            public void run() {
                ((SharedPreferences) c.d.get(context)).edit().putBoolean(c.f3716a, true).apply();
            }
        });
    }
}
