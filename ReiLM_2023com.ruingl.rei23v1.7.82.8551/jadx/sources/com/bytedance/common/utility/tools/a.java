package com.bytedance.common.utility.tools;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.common.utility.io.b;
import com.bytedance.librarian.c;
import com.facebook.internal.FacebookRequestErrorClassification;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: SafelyLibraryLoader.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1790a = "libso";

    /* renamed from: b, reason: collision with root package name */
    private static List<String> f1791b = new ArrayList();

    public static synchronized boolean loadLibrary(Context context, String str) {
        synchronized (a.class) {
            if (f1791b.contains(str)) {
                return true;
            }
            try {
                System.loadLibrary(str);
                f1791b.add(str);
            } catch (UnsatisfiedLinkError e) {
                File a2 = a(context, str);
                Log.e("UnsatisfiedLinkError", e.getStackTrace().toString());
                if (a2 == null) {
                    return false;
                }
                if (a2.exists()) {
                    a2.delete();
                }
                String a3 = a(context, str, a2);
                if (a3 != null) {
                    Log.e("loadLibrary", e.getMessage() + "[" + a3 + "]");
                    return false;
                }
                try {
                    System.load(a2.getAbsolutePath());
                    f1791b.add(str);
                } catch (Throwable th) {
                    Log.e("SystemLoadError", th.getStackTrace().toString());
                    return false;
                }
            } catch (Throwable th2) {
                Log.e("LoadError", th2.getStackTrace().toString());
                return false;
            }
            return true;
        }
    }

    private static File a(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), f1790a);
        if (!file.exists()) {
            b.mkdir(file.getAbsolutePath());
        }
        return file;
    }

    private static File a(Context context, String str) {
        String mapLibraryName = System.mapLibraryName(str);
        File a2 = a(context);
        if (a2 != null) {
            return new File(a2, mapLibraryName);
        }
        return null;
    }

    private static String a(Context context, String str, File file) {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        ZipEntry entry;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
            try {
                entry = zipFile.getEntry("lib/" + Build.CPU_ABI + c.a.SEPARATOR + System.mapLibraryName(str));
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            zipFile = null;
        }
        if (entry == null) {
            int indexOf = Build.CPU_ABI.indexOf(45);
            StringBuilder sb = new StringBuilder();
            sb.append("lib/");
            String str2 = Build.CPU_ABI;
            if (indexOf <= 0) {
                indexOf = Build.CPU_ABI.length();
            }
            sb.append(str2.substring(0, indexOf));
            sb.append(c.a.SEPARATOR);
            sb.append(System.mapLibraryName(str));
            String sb2 = sb.toString();
            ZipEntry entry2 = zipFile.getEntry(sb2);
            if (entry2 == null) {
                message = "Library entry not found:" + sb2;
                b.close((Closeable) null);
                b.close((Closeable) null);
                b.close(zipFile);
                return message;
            }
            entry = entry2;
        }
        file.createNewFile();
        InputStream inputStream2 = zipFile.getInputStream(entry);
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream2.read(bArr);
                    if (read <= 0) {
                        b.setPermissions(file.getAbsolutePath(), FacebookRequestErrorClassification.ESC_APP_INACTIVE);
                        b.close(fileOutputStream2);
                        b.close(inputStream2);
                        b.close(zipFile);
                        return null;
                    }
                    fileOutputStream2.write(bArr, 0, read);
                }
            } catch (Throwable th3) {
                fileOutputStream = fileOutputStream2;
                inputStream = inputStream2;
                th = th3;
                try {
                    message = th.getMessage();
                    b.close(fileOutputStream);
                    b.close(inputStream);
                    b.close(zipFile);
                    return message;
                } catch (Throwable th4) {
                    b.close(fileOutputStream);
                    b.close(inputStream);
                    b.close(zipFile);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            inputStream = inputStream2;
            th = th5;
        }
    }
}
