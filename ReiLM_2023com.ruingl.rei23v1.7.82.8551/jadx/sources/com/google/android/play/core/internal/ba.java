package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
final class ba implements aw {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f3232a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(char[] cArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(float[] fArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(int[] iArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(short[] sArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(boolean[] zArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ba(byte[][] bArr) {
    }

    static void c(ClassLoader classLoader, Set<File> set) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (File file : set) {
            String valueOf = String.valueOf(file.getParentFile().getAbsolutePath());
            Log.d("Splitcompat", valueOf.length() != 0 ? "Adding native library parent directory: ".concat(valueOf) : new String("Adding native library parent directory: "));
            hashSet.add(file.getParentFile());
        }
        bg e = bh.e(e(classLoader), "nativeLibraryDirectories", File.class);
        hashSet.removeAll(Arrays.asList((File[]) e.a()));
        synchronized (com.google.android.play.core.splitinstall.k.class) {
            int size = hashSet.size();
            StringBuilder sb = new StringBuilder(30);
            sb.append("Adding directories ");
            sb.append(size);
            Log.d("Splitcompat", sb.toString());
            e.e(hashSet);
        }
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z, az azVar, String str, ay ayVar) {
        ArrayList<IOException> arrayList = new ArrayList<>();
        Object e = e(classLoader);
        bg e2 = bh.e(e, "dexElements", Object.class);
        List asList = Arrays.asList((Object[]) e2.a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) bh.d(it.next(), str, File.class).a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z && !ayVar.a(e, file2, file)) {
            String valueOf = String.valueOf(file2.getPath());
            Log.w("SplitCompat", valueOf.length() != 0 ? "Should be optimized ".concat(valueOf) : new String("Should be optimized "));
            return false;
        }
        e2.d(Arrays.asList(azVar.a(e, new ArrayList<>(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        bf bfVar = new bf("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            IOException iOException = arrayList.get(i);
            Log.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            bz.a(bfVar, iOException);
        }
        bh.e(e, "dexElementsSuppressedExceptions", IOException.class).d(arrayList);
        throw bfVar;
    }

    static Object e(ClassLoader classLoader) {
        return bh.d(classLoader, "pathList", Object.class).a();
    }

    static az f() {
        return new bb(null);
    }

    static ay g() {
        return new be((byte[]) null);
    }

    public static void h(ClassLoader classLoader, Set<File> set, bc bcVar) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<File> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getParentFile());
        }
        Object e = e(classLoader);
        bg d = bh.d(e, "nativeLibraryDirectories", List.class);
        synchronized (com.google.android.play.core.splitinstall.k.class) {
            ArrayList arrayList = new ArrayList((Collection) d.a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            d.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] a2 = bcVar.a(e, new ArrayList(hashSet), arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (com.google.android.play.core.splitinstall.k.class) {
                bh.e(e, "nativeLibraryPathElements", Object.class).e(Arrays.asList(a2));
            }
            return;
        }
        bf bfVar = new bf("Error in makePathElements");
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            bz.a(bfVar, arrayList2.get(i));
        }
        throw bfVar;
    }

    static az i() {
        return new bb();
    }

    static bc j() {
        return new bd(null);
    }

    public static boolean k(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z, i(), "zip", g());
    }

    static void l(ClassLoader classLoader, Set<File> set) {
        h(classLoader, set, new bd());
    }

    static boolean m(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z, i(), "path", new be());
    }

    @Override // com.google.android.play.core.internal.aw
    public final void a(ClassLoader classLoader, Set set) {
        switch (this.f3232a) {
            case 0:
                c(classLoader, set);
                return;
            case 1:
                c(classLoader, set);
                return;
            case 2:
            case 3:
            case 4:
                h(classLoader, set, j());
                return;
            case 5:
                l(classLoader, set);
                return;
            case 6:
                l(classLoader, set);
                return;
            default:
                l(classLoader, set);
                return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // com.google.android.play.core.internal.aw
    public final boolean b(ClassLoader classLoader, File file, File file2, boolean z) {
        az f;
        ay g2;
        String str;
        switch (this.f3232a) {
            case 0:
            case 1:
                f = f();
                g2 = g();
                str = "zip";
                return d(classLoader, file, file2, z, f, str, g2);
            case 2:
                return k(classLoader, file, file2, z);
            case 3:
                return k(classLoader, file, file2, z);
            case 4:
                return k(classLoader, file, file2, z);
            case 5:
                return m(classLoader, file, file2, z);
            case 6:
                return m(classLoader, file, file2, z);
            default:
                f = i();
                g2 = new be((char[]) null);
                str = "path";
                return d(classLoader, file, file2, z, f, str, g2);
        }
    }
}
