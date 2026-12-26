package com.ss.android.deviceregister;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import android.text.TextUtils;

/* compiled from: DeviceRegisterParameterFactory.java */
/* loaded from: classes3.dex */
public class h {
    public static final String CLASS_NAME_NEW_USER_MODE = "com.ss.android.deviceregister.newuser.DeviceParamsProvider";

    /* renamed from: a, reason: collision with root package name */
    private static final String f3745a = "new_user";

    /* renamed from: b, reason: collision with root package name */
    private static com.ss.android.deviceregister.core.cache.a f3746b;

    /* renamed from: c, reason: collision with root package name */
    private static String f3747c;
    private static AccountManager d;
    private static Account e;
    private static Account f;

    public static com.ss.android.deviceregister.core.cache.a getProvider(Context context) {
        if (!DeviceRegisterManager.hasInit()) {
            throw new IllegalStateException("please init TeaAgent first");
        }
        if (f3746b == null) {
            synchronized (h.class) {
                if (f3746b == null) {
                    if (context == null) {
                        throw new IllegalArgumentException("context == null");
                    }
                    if (isNewUserMode(context)) {
                        if (com.ss.android.deviceregister.newusermode.b.getInstance(context).isAutoMode()) {
                            com.ss.android.deviceregister.newusermode.b.getInstance(context).clearCache();
                        }
                        try {
                            f3746b = (com.ss.android.deviceregister.core.cache.a) Class.forName(CLASS_NAME_NEW_USER_MODE).getConstructor(Context.class).newInstance(context);
                            com.ss.android.common.util.b.d("create new user device param provider success");
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            com.ss.android.common.util.b.e("class com.ss.android.deviceregister.newuser.DeviceParamsProvider not fount", e2);
                        }
                    }
                    if (f3746b == null) {
                        f fVar = new f(context, DeviceRegisterManager.isLocalTest());
                        f3746b = fVar;
                        Account account = f;
                        if (account != null) {
                            fVar.setAccount(account);
                        }
                    }
                }
            }
        }
        return f3746b;
    }

    public static void setNewUserMode(Context context, boolean z) {
        if (context == null || !a()) {
            return;
        }
        com.ss.android.deviceregister.newusermode.b.getInstance(context).setNewUserMode(z).done();
    }

    public static boolean isNewUserMode(Context context) {
        if (context == null || !a()) {
            com.ss.android.common.util.b.d("#isNewUserMode false. context=" + context + " isDebugChannel()=" + a());
            return false;
        }
        return com.ss.android.deviceregister.newusermode.b.getInstance(context).isNewUserMode();
    }

    private static boolean a() {
        if (TextUtils.isEmpty(f3747c)) {
            f3747c = com.ss.android.deviceregister.base.e.getChannel();
        }
        return "local_test".equals(f3747c);
    }

    public static void setAccount(Context context, Account account) {
        com.ss.android.deviceregister.core.cache.a aVar = f3746b;
        if (aVar instanceof f) {
            ((f) aVar).setAccount(account);
        } else {
            f = account;
        }
        com.ss.android.deviceregister.newusermode.c.setAccount(account);
    }
}
