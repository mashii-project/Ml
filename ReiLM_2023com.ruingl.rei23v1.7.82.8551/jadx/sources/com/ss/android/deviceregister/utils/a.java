package com.ss.android.deviceregister.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.UUID;

/* compiled from: Cdid.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3763a = "com.ss.android.deviceregister.utils.Cdid";

    /* renamed from: b, reason: collision with root package name */
    private static final String f3764b = "cdid";

    /* renamed from: c, reason: collision with root package name */
    private static f<String> f3765c = new C0137a();

    private a() {
    }

    public static String get(Context context) {
        return f3765c.get(context);
    }

    @Deprecated
    public static void clear(Context context) {
        context.getSharedPreferences(f3763a, 0).edit().putString("cdid", null).apply();
        f3765c = new C0137a();
    }

    /* compiled from: Cdid.java */
    /* renamed from: com.ss.android.deviceregister.utils.a$a, reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0137a extends f<String> {
        private C0137a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.ss.android.deviceregister.utils.f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String b(Object... objArr) {
            if (objArr == null || objArr[0] == null) {
                return null;
            }
            SharedPreferences sharedPreferences = ((Context) objArr[0]).getSharedPreferences(a.f3763a, 0);
            String string = sharedPreferences.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String uuid = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("cdid", uuid).apply();
            return uuid;
        }
    }
}
