package org.onepf.oms.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public final class Utils {
    private Utils() {
    }

    public static boolean hasRequestedPermission(Context context, String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Permission can't be null or empty.");
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (!CollectionUtils.isEmpty(packageInfo.requestedPermissions)) {
                for (String str2 : packageInfo.requestedPermissions) {
                    if (str.equals(str2)) {
                        z = true;
                        break;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            if (Logger.isLoggable()) {
                Logger.e(e, "Error during checking permission ", str);
            }
        }
        z = false;
        if (Logger.isLoggable()) {
            Logger.d("hasRequestedPermission() is ", Boolean.valueOf(z), " for ", str);
        }
        return z;
    }

    public static boolean packageInstalled(Context context, String str) {
        boolean z;
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            z = true;
        } catch (PackageManager.NameNotFoundException unused) {
            z = false;
        }
        if (Logger.isLoggable()) {
            Logger.d("packageInstalled() is ", Boolean.valueOf(z), " for ", str);
        }
        return z;
    }

    public static boolean isPackageInstaller(Context context, String str) {
        boolean equals = TextUtils.equals(context.getPackageManager().getInstallerPackageName(context.getPackageName()), str);
        if (Logger.isLoggable()) {
            Logger.d("isPackageInstaller() is ", Boolean.valueOf(equals), " for ", str);
        }
        return equals;
    }

    public static boolean uiThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
