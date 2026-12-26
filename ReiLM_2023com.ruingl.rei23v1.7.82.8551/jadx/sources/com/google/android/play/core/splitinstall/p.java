package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3383a = new com.google.android.play.core.internal.ag("SplitInstallInfoProvider");

    /* renamed from: b, reason: collision with root package name */
    private final Context f3384b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3385c;

    public p(Context context) {
        this.f3384b = context;
        this.f3385c = context.getPackageName();
    }

    public p(Context context, String str) {
        this.f3384b = context;
        this.f3385c = str;
    }

    public static boolean d(String str) {
        return str.startsWith("config.");
    }

    public static boolean e(String str) {
        return d(str) || str.contains(".config.");
    }

    private final Set<String> f() {
        HashSet hashSet = new HashSet();
        Bundle g2 = g();
        if (g2 != null) {
            String string = g2.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                f3383a.a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove("");
                hashSet.remove(com.bytedance.apm.constant.r.STATS_BASE_MODULE);
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr = null;
            try {
                PackageInfo packageInfo = this.f3384b.getPackageManager().getPackageInfo(this.f3385c, 0);
                if (packageInfo != null) {
                    strArr = packageInfo.splitNames;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f3383a.e("App is not found in PackageManager", new Object[0]);
            }
            if (strArr != null) {
                f3383a.a("Adding splits from package manager: %s", Arrays.toString(strArr));
                Collections.addAll(hashSet, strArr);
            } else {
                f3383a.a("No splits are found or app cannot be found in package manager.", new Object[0]);
            }
            n a2 = o.a();
            if (a2 != null) {
                hashSet.addAll(a2.a());
            }
        }
        return hashSet;
    }

    private final Bundle g() {
        try {
            ApplicationInfo applicationInfo = this.f3384b.getPackageManager().getApplicationInfo(this.f3385c, 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                return applicationInfo.metaData;
            }
            f3383a.a("App has no applicationInfo or metaData", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            f3383a.e("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }

    public final Set<String> a() {
        HashSet hashSet = new HashSet();
        for (String str : f()) {
            if (!e(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final Set<String> b() {
        h c2 = c();
        if (c2 == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Set<String> f = f();
        f.add("");
        Set<String> a2 = a();
        a2.add("");
        for (Map.Entry<String, Set<String>> entry : c2.a(a2).entrySet()) {
            if (f.containsAll(entry.getValue())) {
                hashSet.add(entry.getKey());
            }
        }
        return hashSet;
    }

    public final h c() {
        Bundle g2 = g();
        if (g2 == null) {
            f3383a.e("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i = g2.getInt("com.android.vending.splits");
        if (i == 0) {
            f3383a.e("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            h b2 = k.b(this.f3384b.getResources().getXml(i), new g());
            if (b2 == null) {
                f3383a.e("Can't parse languages metadata.", new Object[0]);
            }
            return b2;
        } catch (Resources.NotFoundException unused) {
            f3383a.e("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }
}
