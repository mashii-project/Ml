package com.bytedance.crash.nativecrash;

import android.content.Context;
import android.os.Build;
import com.bytedance.crash.NpthBuildConfig;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ad;
import com.bytedance.crash.util.u;
import com.bytedance.librarian.c;
import java.io.File;

/* loaded from: classes.dex */
public class NativeImpl {
    public static final double NATIVE_CHECK_FACT = 1.4d;

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f1947a = false;

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f1948b = false;

    /* renamed from: c, reason: collision with root package name */
    private static long f1949c = 100;
    private static final long d = 3600000;
    private static String e;
    private static boolean f;

    private static native void CoredumpNativeInit(int i);

    private static native void doChangeNativeLibraryDir(String str);

    private static native boolean doCheckNativeCrash();

    private static native int doCreateCallbackThread();

    private static native void doDelayCheck();

    private static native String doGetCrashHeader(String str);

    private static native long doGetNpthCatchAddr();

    private static native void doPthreadKeyMonitorInit(int i);

    private static native void doRebuildTombstone(String str, String str2, String str3);

    private static native void doSetAlogFlushAddr(long j);

    private static native void doSetCbDelayTime(long j);

    private static native void doSetCoredumpConfig(String[] strArr);

    private static native void doSetDropDataState(int i);

    private static native void doSetDumpEnvInfoAddr(long j);

    private static native void doSetMallocInfoFunctionAddress(long j);

    private static native void doSetNativeCallbackAddr(long j);

    private static native void doSetUploadEnd();

    private static native int doStartNativeCrashMonitor(int i, String str, String str2, String str3, long j, long j2);

    public static void setAlogFlushAddr(long j) {
    }

    public static void setAlogLogDirAddr(long j) {
    }

    public static void setAlogLogFilePathToNative() {
    }

    public static boolean loadLibrary() {
        if (f1948b) {
            return f1947a;
        }
        f1948b = true;
        if (!f1947a) {
            f1947a = ad.loadLib(com.bytedance.crash.constants.b.NPTH_NAME);
            if (f1947a) {
                f1947a = ad.loadLib(com.bytedance.crash.constants.b.NPTH_TOOL_NAME);
                doSetDumpEnvInfoAddr(NativeTools.get().getDumpEnvInfoAddr());
            }
        }
        return f1947a;
    }

    public static void doStartReRegisterNative() {
        if (f1947a) {
            n.getDefaultHandler().postDelayed(new Runnable() { // from class: com.bytedance.crash.nativecrash.NativeImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    double d2 = NativeImpl.f1949c;
                    Double.isNaN(d2);
                    long unused = NativeImpl.f1949c = (long) (d2 * 1.4d);
                    NativeImpl.delayCheck();
                    if (NativeImpl.f1949c > 3600000) {
                        return;
                    }
                    n.getDefaultHandler().postDelayed(this, NativeImpl.f1949c);
                }
            }, f1949c);
        }
    }

    public static boolean startMonitorNativeCrash(Context context) {
        if (loadLibrary()) {
            try {
                doStartNativeCrashMonitor(Build.VERSION.SDK_INT, checkNativeLibDir(context), u.getRootDirectory(context) + com.bytedance.crash.constants.a.NATIVE_ROOT, NpthBus.getNativeUUID(), NpthBus.getUpdateVersionCode(), NpthBus.getAppStartTime());
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String checkNativeLibDir(Context context) {
        String str = e;
        if (str != null) {
            return str;
        }
        if (new File(context.getApplicationInfo().nativeLibraryDir, com.bytedance.crash.constants.b.NPTH_DUMPER_FILE_NAME).exists()) {
            e = context.getApplicationInfo().nativeLibraryDir;
        } else {
            e = h.getSoDir();
            f = true;
            h.checkAndUpdateSo(com.bytedance.crash.constants.b.NPTH_DUMPER_NAME, NpthBuildConfig.VERSION_NAME);
            h.checkAndUpdateSo(com.bytedance.crash.constants.b.NPTH_WRAPPER_NAME, NpthBuildConfig.VERSION_NAME);
        }
        return e;
    }

    public static void checkSoFile(String str, String str2) {
        NpthBus.registerSdk(str + c.a.SO_SUFFIX, str2);
        if (f) {
            h.checkAndUpdateSo(str, str2);
        }
    }

    public static int createCallbackThread() {
        if (f1947a) {
            return doCreateCallbackThread();
        }
        return -1000;
    }

    public static void setAlogFlushV2Addr(long j) {
        if (f1947a) {
            try {
                doSetAlogFlushAddr(j);
            } catch (Throwable unused) {
            }
        }
    }

    public static void setNativeCallbackFuncAddr(long j) {
        if (f1947a) {
            try {
                doSetNativeCallbackAddr(j);
            } catch (Throwable unused) {
            }
        }
    }

    public static String getNativeCrashHeader(String str) {
        if (f1947a) {
            return doGetCrashHeader(str);
        }
        return null;
    }

    public static void rebuildTombstone(File file) {
        if (f1947a) {
            doRebuildTombstone(u.getNativeCrashHeaderFile(file).getAbsolutePath(), u.getNativeCrashTombstoneFile(file).getAbsolutePath(), u.getNativeCrashMapsFile(file).getAbsolutePath());
        }
    }

    public static boolean duringNativeCrash() {
        if (!f1947a) {
            return false;
        }
        try {
            return doCheckNativeCrash();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void setMallocInfoFunc(long j) {
        if (f1947a) {
            try {
                doSetMallocInfoFunctionAddress(j);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(int i) {
        try {
            CoredumpNativeInit(i);
        } catch (Throwable unused) {
        }
    }

    public static void a(String[] strArr) {
        try {
            doSetCoredumpConfig(strArr);
        } catch (Throwable unused) {
        }
    }

    public static void pthreadKeyMonitorInit(int i) {
        try {
            doPthreadKeyMonitorInit(i);
        } catch (Throwable unused) {
        }
    }

    private static void handleNativeCrash(String str) {
        NativeCrashCollector.onNativeCrash(str);
    }

    public static void setUploadEnd() {
        if (f1947a) {
            doSetUploadEnd();
        }
    }

    public static void delayCheck() {
        if (f1947a) {
            doDelayCheck();
        }
    }

    public static long getNpthCatchAddr() {
        if (f1947a) {
            return doGetNpthCatchAddr();
        }
        return 0L;
    }

    public static void b(int i) {
        if (f1947a) {
            doSetDropDataState(i);
        }
    }

    public static void b(long j) {
        doSetCbDelayTime(j);
    }

    public static void a(String str) {
        if (f1947a && new File(str).exists()) {
            e = str;
            doChangeNativeLibraryDir(str);
        }
    }
}
