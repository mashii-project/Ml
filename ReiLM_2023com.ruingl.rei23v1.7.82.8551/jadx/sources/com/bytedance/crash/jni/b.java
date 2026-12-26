package com.bytedance.crash.jni;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.bytedance.crash.util.p;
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
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1932a = "libso";

    /* renamed from: b, reason: collision with root package name */
    private static final List<String> f1933b = new ArrayList();

    public static synchronized boolean loadLibrary(Context context, String str) {
        synchronized (b.class) {
            List<String> list = f1933b;
            if (list.contains(str)) {
                return true;
            }
            try {
                System.loadLibrary(str);
                list.add(str);
            } catch (UnsatisfiedLinkError e) {
                File a2 = a(context, str);
                if (a2 == null) {
                    return false;
                }
                if (a2.exists()) {
                    a2.delete();
                }
                String unpackLibrary = unpackLibrary(context, str, a2);
                if (unpackLibrary != null) {
                    Log.e("loadLibrary", e.getMessage() + "[" + unpackLibrary + "]");
                    return false;
                }
                try {
                    System.load(a2.getAbsolutePath());
                    f1933b.add(str);
                } catch (Throwable unused) {
                    return false;
                }
            } catch (Throwable unused2) {
                return false;
            }
            return true;
        }
    }

    private static File a(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), f1932a);
        if (!file.exists()) {
            p.mkdir(file.getAbsolutePath());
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

    public static String unpackLibrary(Context context, String str, File file) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String unpackLibrary = unpackLibrary(applicationInfo.sourceDir, str, file);
        if (unpackLibrary == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 21) {
            return unpackLibrary;
        }
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            for (String str2 : strArr) {
                unpackLibrary = unpackLibrary(str2, str, file);
                if (unpackLibrary == null) {
                    return null;
                }
            }
        }
        return unpackLibrary;
    }

    public static String unpackLibrary(String str, String str2, File file) {
        InputStream inputStream;
        ZipFile zipFile;
        String message;
        ZipEntry entry;
        FileOutputStream fileOutputStream = null;
        try {
            zipFile = new ZipFile(new File(str), 1);
            try {
                entry = zipFile.getEntry("lib/" + Build.CPU_ABI + c.a.SEPARATOR + System.mapLibraryName(str2));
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
            String str3 = Build.CPU_ABI;
            if (indexOf <= 0) {
                indexOf = Build.CPU_ABI.length();
            }
            sb.append(str3.substring(0, indexOf));
            sb.append(c.a.SEPARATOR);
            sb.append(System.mapLibraryName(str2));
            String sb2 = sb.toString();
            ZipEntry entry2 = zipFile.getEntry(sb2);
            if (entry2 == null) {
                message = "Library entry not found:" + sb2;
                p.close((Closeable) null);
                p.close((Closeable) null);
                p.close(zipFile);
                return message;
            }
            entry = entry2;
        }
        file.createNewFile();
        InputStream inputStream2 = zipFile.getInputStream(entry);
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = inputStream2.read(bArr);
                    if (read <= 0) {
                        p.setPermissions(file.getAbsolutePath(), FacebookRequestErrorClassification.ESC_APP_INACTIVE);
                        p.close(fileOutputStream2);
                        p.close(inputStream2);
                        p.close(zipFile);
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
                    p.close(fileOutputStream);
                    p.close(inputStream);
                    p.close(zipFile);
                    return message;
                } catch (Throwable th4) {
                    p.close(fileOutputStream);
                    p.close(inputStream);
                    p.close(zipFile);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            inputStream = inputStream2;
            th = th5;
        }
    }
}
