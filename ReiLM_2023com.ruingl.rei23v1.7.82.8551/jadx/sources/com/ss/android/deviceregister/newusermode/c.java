package com.ss.android.deviceregister.newusermode;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.common.utility.o;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* compiled from: NewUserModeUtil.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Account f3757a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final String f3758b = "newUserModeUtil:";

    public static void setData(Context context, String str) {
        String str2 = f3758b + str;
        b(context, str2);
        a(context, str2);
    }

    public static String getData(Context context) {
        String c2 = c(context);
        if (c2 != null && c2.startsWith(f3758b)) {
            return c2.substring(16);
        }
        String b2 = b(context);
        return (b2 == null || !b2.startsWith(f3758b)) ? "" : b2.substring(16);
    }

    public static void setAccount(Account account) {
        f3757a = account;
    }

    private static Account a(Context context) {
        String str;
        Account account = f3757a;
        if (account != null) {
            return account;
        }
        AccountManager accountManager = AccountManager.get(context);
        String packageName = context.getPackageName();
        try {
            str = context.getString(context.getApplicationInfo().labelRes);
        } catch (Throwable th) {
            com.ss.android.common.util.b.e("getAccount:", th);
            str = null;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(packageName)) {
            return null;
        }
        Account[] accountsByType = accountManager.getAccountsByType(packageName);
        int length = accountsByType.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Account account2 = accountsByType[i];
            if (account2 != null && str.equals(account2.name)) {
                f3757a = account2;
                break;
            }
            i++;
        }
        return f3757a;
    }

    private static void a(Context context, String str) {
        try {
            AccountManager accountManager = AccountManager.get(context);
            Account a2 = a(context);
            if (accountManager != null && a2 != null) {
                accountManager.setUserData(a2, a.KEY_NEW_USER_MODE_ACCOUNT, str);
                return;
            }
            com.ss.android.common.util.b.d("OnEncryptToAccount: failed");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static String b(Context context) {
        try {
            return AccountManager.get(context).getUserData(a(context), a.KEY_NEW_USER_MODE_ACCOUNT);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static void b(Context context, String str) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("", o.encryptWithXor(str)));
            }
        } catch (Throwable th) {
            com.ss.android.common.util.b.e("fail to encryptToClipboard", th);
        }
    }

    private static String c(final Context context) {
        final Callable<String> callable = new Callable<String>() { // from class: com.ss.android.deviceregister.newusermode.c.1
            @Override // java.util.concurrent.Callable
            public String call() {
                ClipData primaryClip;
                ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
                if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) {
                    return null;
                }
                return o.decryptWithXor(primaryClip.getItemAt(0).getText().toString(), new Boolean[0]);
            }
        };
        try {
            return callable.call();
        } catch (Throwable unused) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final String[] strArr = new String[1];
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ss.android.deviceregister.newusermode.c.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        strArr[0] = (String) callable.call();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return strArr[0];
        }
    }
}
