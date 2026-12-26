package com.benchmark.tools;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.librarian.c;
import com.facebook.internal.FacebookRequestErrorClassification;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class BXSafelyLibsLoader {
    private static final String LIB_DIR = "libso";
    private static final String TAG = "BXSafelyLibsLoader";
    private static List<String> sLoadedLibs = new ArrayList();

    private static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    public static synchronized boolean loadLibrary(String str, Context context) {
        synchronized (BXSafelyLibsLoader.class) {
            if (sLoadedLibs.contains(str)) {
                return true;
            }
            try {
                System.loadLibrary(str);
                sLoadedLibs.add(str);
            } catch (UnsatisfiedLinkError e) {
                Log.e(TAG, "loadLibrary " + str + " error", e);
                File libraryFile = getLibraryFile(context, str);
                if (libraryFile == null) {
                    return false;
                }
                if (libraryFile.exists()) {
                    libraryFile.delete();
                }
                String unpackLibrary = unpackLibrary(context, str, libraryFile);
                if (unpackLibrary != null) {
                    Log.e("loadLibrary", e.getMessage() + "[" + unpackLibrary + "]");
                    return false;
                }
                try {
                    System.load(libraryFile.getAbsolutePath());
                    sLoadedLibs.add(str);
                } catch (Throwable unused) {
                    return false;
                }
            } catch (Throwable th) {
                Log.e(TAG, "loadLibrary " + str + " error", th);
                return false;
            }
            return true;
        }
    }

    private static File getLibraryFolder(Context context) {
        if (context == null || context.getFilesDir() == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), LIB_DIR);
        if (!file.exists()) {
            new File(file.getAbsolutePath()).mkdirs();
        }
        return file;
    }

    private static File getLibraryFile(Context context, String str) {
        String mapLibraryName = System.mapLibraryName(str);
        File libraryFolder = getLibraryFolder(context);
        if (libraryFolder != null) {
            return new File(libraryFolder, mapLibraryName);
        }
        return null;
    }

    private static String unpackLibrary(Context context, String str, File file) {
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
                BXFileUtils.close(null);
                BXFileUtils.close(null);
                BXFileUtils.close(zipFile);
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
                        BXFileUtils.setPermissions(file.getAbsolutePath(), FacebookRequestErrorClassification.ESC_APP_INACTIVE);
                        BXFileUtils.close(fileOutputStream2);
                        BXFileUtils.close(inputStream2);
                        BXFileUtils.close(zipFile);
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
                    BXFileUtils.close(fileOutputStream);
                    BXFileUtils.close(inputStream);
                    BXFileUtils.close(zipFile);
                    return message;
                } catch (Throwable th4) {
                    BXFileUtils.close(fileOutputStream);
                    BXFileUtils.close(inputStream);
                    BXFileUtils.close(zipFile);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            inputStream = inputStream2;
            th = th5;
        }
    }
}
