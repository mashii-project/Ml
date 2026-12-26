package com.bytedance.crash.util;

import android.os.Build;
import android.system.ErrnoException;
import com.bytedance.crash.jni.a;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

/* compiled from: IoUtil.java */
/* loaded from: classes.dex */
public final class p {
    public static final int E2BIG = 7;
    public static final int EACCES = 13;
    public static final int EAGAIN = 11;
    public static final int EBADF = 9;
    public static final int EBUSY = 16;
    public static final int ECHILD = 10;
    public static final int EDOM = 33;
    public static final int EEXIST = 17;
    public static final int EFAULT = 14;
    public static final int EFBIG = 27;
    public static final int EINTR = 4;
    public static final int EINVAL = 22;
    public static final int EIO = 5;
    public static final int EISDIR = 21;
    public static final int EMFILE = 24;
    public static final int EMLINK = 31;
    public static final int ENFILE = 23;
    public static final int ENODEV = 19;
    public static final int ENOENT = 2;
    public static final int ENOEXEC = 8;
    public static final int ENOMEM = 12;
    public static final int ENOSPC = 28;
    public static final int ENOTBLK = 15;
    public static final int ENOTDIR = 20;
    public static final int ENOTTY = 25;
    public static final int ENXIO = 6;
    public static final int EPERM = 1;
    public static final int EPIPE = 32;
    public static final int ERANGE = 34;
    public static final int EROFS = 30;
    public static final int ESPIPE = 29;
    public static final int ESRCH = 3;
    public static final int ETXTBSY = 26;
    public static final int EXDEV = 18;

    /* renamed from: a, reason: collision with root package name */
    private static int f2249a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2250b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2251c;

    private p() {
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void close(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }

    public static void mkdir(String str) {
        new File(str).mkdirs();
    }

    public static void setPermissions(String str, int i) {
        com.bytedance.crash.jni.a.callStaticMethod("android.os.FileUtils", "setPermissions", str, new a.C0081a(Integer.TYPE, Integer.valueOf(i)), new a.C0081a(Integer.TYPE, -1), new a.C0081a(Integer.TYPE, -1));
    }

    public static void catchIOException(IOException iOException) {
        Throwable cause;
        if (iOException != null && (cause = iOException.getCause()) != null && Build.VERSION.SDK_INT >= 21 && (cause instanceof ErrnoException)) {
            ErrnoException errnoException = (ErrnoException) cause;
            y.i("find errnor " + errnoException.errno);
            int i = errnoException.errno;
            if (i == 2 || i == 28) {
                f2249a = errnoException.errno;
                return;
            }
            if (i == 23 || i == 24) {
                f2249a = errnoException.errno;
                if (f2250b) {
                    return;
                }
                f2250b = true;
                NativeTools.get().increaseFdLimit();
            }
        }
    }

    public static void checkInnerSpace() {
        if (mayNoSpace() || af.getInnerFreeSizeReal() >= 25165824) {
            return;
        }
        f2251c = true;
    }

    public static boolean mayNoSpace() {
        int i = f2249a;
        return i == 28 || i == 2 || f2251c;
    }

    public static boolean mayFDLimit() {
        int i = f2249a;
        return i == 24 || i == 23;
    }
}
