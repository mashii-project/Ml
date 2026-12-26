package com.bytedance.crash.nativecrash;

import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.c;
import java.io.File;
import java.util.HashMap;

/* compiled from: NpthSoData.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, String> f1980a;

    public static String getSoPath(String str) {
        return NpthBus.getApplicationContext().getFilesDir() + com.bytedance.crash.constants.a.NPTH_LIB_DIR + c.a.LIB_PREFIX + str + c.a.SO_SUFFIX;
    }

    public static String getSoDir() {
        return NpthBus.getApplicationContext().getFilesDir() + com.bytedance.crash.constants.a.NPTH_LIB_DIR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        return NpthBus.getApplicationContext().getFilesDir() + com.bytedance.crash.constants.a.NPTH_LIB_DIR + str + ".ver";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        if (f1980a != null) {
            return;
        }
        f1980a = new HashMap<>();
        File file = new File(NpthBus.getApplicationContext().getFilesDir(), com.bytedance.crash.constants.a.NPTH_LIB_DIR);
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                try {
                    f1980a.put(str.substring(0, str.length() - 4), m.readFile(file.getAbsolutePath() + c.a.SEPARATOR + str));
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            } else if (!str.endsWith(c.a.SO_SUFFIX)) {
                m.deleteFile(new File(file, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, String str2) {
        if (str2.equals(f1980a.get(str))) {
            return new File(getSoPath(str)).exists();
        }
        return false;
    }

    public static void checkAndUpdateSo(final String str, final String str2) {
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.nativecrash.h.1
            @Override // java.lang.Runnable
            public void run() {
                h.c();
                if (h.b(str, str2)) {
                    return;
                }
                File file = new File(h.getSoPath(str));
                file.getParentFile().mkdirs();
                if (file.exists()) {
                    file.delete();
                }
                y.w("doUnpackLibrary: " + str);
                if (com.bytedance.crash.jni.b.unpackLibrary(NpthBus.getApplicationContext(), str, file) == null) {
                    h.f1980a.put(file.getName(), str2);
                    try {
                        m.writeFile(new File(h.b(str)), str2, false);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }
}
