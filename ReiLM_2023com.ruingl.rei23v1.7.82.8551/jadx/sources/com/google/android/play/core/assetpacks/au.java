package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class au {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f2980a = new com.google.android.play.core.internal.ag("AssetPackStorage");

    /* renamed from: b, reason: collision with root package name */
    private static final long f2981b = TimeUnit.DAYS.toMillis(14);

    /* renamed from: c, reason: collision with root package name */
    private static final long f2982c = TimeUnit.DAYS.toMillis(28);
    private final Context d;
    private final cv e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public au(Context context, cv cvVar) {
        this.d = context;
        this.e = cvVar;
    }

    private final File D(String str, int i) {
        return new File(E(str), String.valueOf(i));
    }

    private final File E(String str) {
        return new File(O(), str);
    }

    private final File F(String str, int i, long j) {
        return new File(j(str, i, j), "merge.tmp");
    }

    private static void G(File file) {
        if (file.listFiles() == null || file.listFiles().length <= 1) {
            return;
        }
        long J = J(file);
        for (File file2 : file.listFiles()) {
            if (!file2.getName().equals(String.valueOf(J)) && !file2.getName().equals("stale.tmp")) {
                P(file2);
            }
        }
    }

    private static long H(File file) {
        return I(file, true);
    }

    private static long I(File file, boolean z) {
        if (!file.exists()) {
            return -1L;
        }
        ArrayList arrayList = new ArrayList();
        if (z && file.listFiles().length > 1) {
            f2980a.e("Multiple pack versions found, using highest version code.", new Object[0]);
        }
        try {
            for (File file2 : file.listFiles()) {
                if (!file2.getName().equals("stale.tmp")) {
                    arrayList.add(Long.valueOf(file2.getName()));
                }
            }
        } catch (NumberFormatException e) {
            f2980a.c(e, "Corrupt asset pack directories.", new Object[0]);
        }
        if (arrayList.isEmpty()) {
            return -1L;
        }
        Collections.sort(arrayList);
        return ((Long) arrayList.get(arrayList.size() - 1)).longValue();
    }

    private static long J(File file) {
        return I(file, false);
    }

    private static List<String> K(PackageInfo packageInfo, String str) {
        ArrayList arrayList = new ArrayList();
        if (packageInfo.splitNames == null) {
            return arrayList;
        }
        for (int i = (-Arrays.binarySearch(packageInfo.splitNames, str)) - 1; i < packageInfo.splitNames.length && packageInfo.splitNames[i].startsWith(str); i++) {
            arrayList.add(packageInfo.applicationInfo.splitSourceDirs[i]);
        }
        return arrayList;
    }

    private final List<File> L() {
        ArrayList arrayList = new ArrayList();
        try {
        } catch (IOException e) {
            f2980a.b("Could not process directory while scanning installed packs. %s", e);
        }
        if (O().exists() && O().listFiles() != null) {
            for (File file : O().listFiles()) {
                if (!file.getCanonicalPath().equals(N().getCanonicalPath())) {
                    arrayList.add(file);
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    private final File M(String str, int i, long j) {
        return new File(new File(new File(N(), str), String.valueOf(i)), String.valueOf(j));
    }

    private final File N() {
        return new File(O(), "_tmp");
    }

    private final File O() {
        return new File(this.d.getFilesDir(), "assetpacks");
    }

    private static boolean P(File file) {
        boolean z;
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            z = true;
            for (File file2 : listFiles) {
                z &= P(file2);
            }
        } else {
            z = true;
        }
        return file.delete() && true == z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A(List<String> list) {
        int a2 = this.e.a();
        for (File file : L()) {
            if (!list.contains(file.getName()) && H(file) != a2) {
                P(file);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B(String str, int i, long j) {
        if (M(str, i, j).exists()) {
            P(M(str, i, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C(String str, int i, long j) {
        if (f(str, i, j).exists()) {
            P(f(str, i, j));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(String str) {
        return e(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<String, AssetPackLocation> b() {
        HashMap hashMap = new HashMap();
        try {
            for (File file : L()) {
                AssetPackLocation d = d(file.getName());
                if (d != null) {
                    hashMap.put(file.getName(), d);
                }
            }
        } catch (IOException e) {
            f2980a.b("Could not process directory while scanning installed packs: %s", e);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map<String, Long> c() {
        HashMap hashMap = new HashMap();
        for (String str : b().keySet()) {
            hashMap.put(str, Long.valueOf(u(str)));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final AssetPackLocation d(String str) throws IOException {
        String e = e(str);
        if (e == null) {
            return null;
        }
        File file = new File(e, "assets");
        if (file.isDirectory()) {
            return AssetPackLocation.b(e, file.getCanonicalPath());
        }
        f2980a.b("Failed to find assets directory: %s", file);
        return null;
    }

    final String e(String str) throws IOException {
        int length;
        File file = new File(O(), str);
        if (!file.exists()) {
            f2980a.a("Pack not found with pack name: %s", str);
            return null;
        }
        File file2 = new File(file, String.valueOf(this.e.a()));
        if (!file2.exists()) {
            f2980a.a("Pack not found with pack name: %s app version: %s", str, Integer.valueOf(this.e.a()));
            return null;
        }
        File[] listFiles = file2.listFiles();
        if (listFiles == null || (length = listFiles.length) == 0) {
            f2980a.a("No pack version found for pack name: %s app version: %s", str, Integer.valueOf(this.e.a()));
            return null;
        }
        if (length <= 1) {
            return listFiles[0].getCanonicalPath();
        }
        f2980a.b("Multiple pack versions found for pack name: %s app version: %s", str, Integer.valueOf(this.e.a()));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File f(String str, int i, long j) {
        return new File(D(str, i), String.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File g(String str, int i, long j) {
        return new File(f(str, i, j), "_metadata");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File h(String str, int i, long j, String str2) {
        return new File(new File(new File(M(str, i, j), "_slices"), "_unverified"), str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File i(String str, int i, long j, String str2) {
        return new File(new File(new File(M(str, i, j), "_slices"), "_verified"), str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File j(String str, int i, long j) {
        return new File(M(str, i, j), "_packs");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int k(String str, int i, long j) throws IOException {
        File F = F(str, i, j);
        if (!F.exists()) {
            return 0;
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(F);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("numberOfMerges") == null) {
                throw new bk("Merge checkpoint file corrupt.");
            }
            try {
                return Integer.parseInt(properties.getProperty("numberOfMerges"));
            } catch (NumberFormatException e) {
                throw new bk("Merge checkpoint file corrupt.", e);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                com.google.android.play.core.internal.bz.a(th, th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l(String str, int i, long j, int i2) throws IOException {
        File F = F(str, i, j);
        Properties properties = new Properties();
        properties.put("numberOfMerges", String.valueOf(i2));
        F.getParentFile().mkdirs();
        F.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(F);
        properties.store(fileOutputStream, (String) null);
        fileOutputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File m(String str, int i, long j, String str2) {
        return new File(o(str, i, j, str2), "checkpoint.dat");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File n(String str, int i, long j, String str2) {
        return new File(o(str, i, j, str2), "checkpoint_ext.dat");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File o(String str, int i, long j, String str2) {
        return new File(p(str, i, j), str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final File p(String str, int i, long j) {
        return new File(new File(M(str, i, j), "_slices"), "_metadata");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean q(String str) {
        if (E(str).exists()) {
            return P(E(str));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r(String str, int i, long j) {
        File E = E(str);
        if (E.exists()) {
            for (File file : E.listFiles()) {
                if (!file.getName().equals(String.valueOf(i)) && !file.getName().equals("stale.tmp")) {
                    P(file);
                } else if (file.getName().equals(String.valueOf(i))) {
                    for (File file2 : file.listFiles()) {
                        if (!file2.getName().equals(String.valueOf(j))) {
                            P(file2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s() {
        for (File file : L()) {
            if (file.listFiles() != null) {
                G(file);
                long J = J(file);
                if (this.e.a() != J) {
                    try {
                        new File(new File(file, String.valueOf(J)), "stale.tmp").createNewFile();
                    } catch (IOException unused) {
                        f2980a.b("Could not write staleness marker.", new Object[0]);
                    }
                }
                for (File file2 : file.listFiles()) {
                    G(file2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int t(String str) {
        return (int) H(E(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long u(String str) {
        return H(D(str, t(str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v() {
        for (File file : L()) {
            if (file.listFiles() != null) {
                for (File file2 : file.listFiles()) {
                    File file3 = new File(file2, "stale.tmp");
                    if (file3.exists() && System.currentTimeMillis() - file3.lastModified() > f2982c) {
                        P(file2);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void w() {
        if (N().exists()) {
            for (File file : N().listFiles()) {
                if (System.currentTimeMillis() - file.lastModified() > f2981b) {
                    P(file);
                } else {
                    G(file);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void x() {
        P(O());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AssetLocation y(String str, String str2) {
        PackageInfo packageInfo;
        ArrayList<String> arrayList;
        String str3;
        String concat;
        try {
            packageInfo = this.d.getPackageManager().getPackageInfo(this.d.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            f2980a.b("Could not find PackageInfo.", new Object[0]);
            packageInfo = null;
        }
        if (packageInfo == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            if (Build.VERSION.SDK_INT < 21) {
                arrayList.add(packageInfo.applicationInfo.sourceDir);
            } else {
                if (packageInfo.splitNames == null || packageInfo.applicationInfo.splitSourceDirs == null) {
                    f2980a.a("No splits present for package %s.", str);
                } else {
                    int binarySearch = Arrays.binarySearch(packageInfo.splitNames, str);
                    if (binarySearch < 0) {
                        f2980a.a("Asset Pack '%s' is not installed.", str);
                    } else {
                        str3 = packageInfo.applicationInfo.splitSourceDirs[binarySearch];
                        if (str3 != null) {
                            arrayList.add(packageInfo.applicationInfo.sourceDir);
                            concat = "config.";
                        } else {
                            arrayList.add(str3);
                            concat = String.valueOf(str).concat(".config.");
                        }
                        arrayList.addAll(K(packageInfo, concat));
                    }
                }
                str3 = null;
                if (str3 != null) {
                }
                arrayList.addAll(K(packageInfo, concat));
            }
        }
        if (arrayList == null) {
            return null;
        }
        String path = new File("assets", str2).getPath();
        for (String str4 : arrayList) {
            try {
                AssetLocation b2 = ck.b(str4, path);
                if (b2 != null) {
                    return b2;
                }
            } catch (IOException e) {
                f2980a.c(e, "Failed to parse APK file '%s' looking for asset '%s'.", str4, str2);
                return null;
            }
        }
        f2980a.a("The asset %s is not present in Asset Pack %s. Searched in APKs: %s", str2, str, arrayList);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final AssetLocation z(String str, String str2, AssetPackLocation assetPackLocation) {
        File file = new File(assetPackLocation.assetsPath(), str2);
        if (file.exists()) {
            return AssetLocation.a(file.getPath(), 0L, file.length());
        }
        f2980a.a("The asset %s is not present in Asset Pack %s. Searched in folder: %s", str2, str, assetPackLocation.assetsPath());
        return null;
    }
}
