package com.bytedance.crash.util;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.util.v;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NativeTools {

    /* renamed from: a, reason: collision with root package name */
    private static NativeTools f2209a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final int f2210b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final int f2211c = 1;
    private static final int d = 2;
    private static final int e = 3;
    private static final int f = 4;

    /* renamed from: g, reason: collision with root package name */
    private static final int f2212g = 5;
    private static final int h = 0;
    private static final int i = 1;
    private volatile boolean j;
    private static ConcurrentHashMap<String, String> l = new ConcurrentHashMap<>();
    private static HashMap<String, String> k = new HashMap<>();

    private static native int doCommonLogPath(int i2, String str);

    private static native long doDumpEnvInfo();

    private static native void doEnvMonitorInit(int i2);

    private static native void doSetNpthCatchAddr(long j);

    private static native int nativeAnrDump(String str);

    private static native int nativeAnrMonitorInit();

    private static native int nativeAnrMonitorLoop();

    private static native int nativeCloseFile(int i2);

    private static native int nativeDumpCrashInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z);

    private static native int nativeDumpLogcat(String str, String str2);

    private static native int nativeDumpPthreadList(String str, String str2);

    private static native int nativeDumpThrowable(String str, Throwable th);

    private static native int nativeFillNativeHeapSize(NativeHeapSize nativeHeapSize);

    private static native String nativeGetBuildID(String str);

    private static native int nativeGetFDCount();

    private static native String[] nativeGetFdListForAPM();

    private static native int nativeGetMapsSize(String str);

    private static native String nativeGetOOMReason(String str, String str2);

    private static native long nativeGetPathSize(String str, int i2);

    private static native int nativeGetResendSigquit();

    private static native long nativeGetSymbolAddress(String str, String str2, int i2);

    private static native long nativeGetThreadCpuTimeMills(int i2);

    private static native int nativeGetThreadInfoFromTombStone(String str, String str2);

    private static native boolean nativeIs64BitLibrary();

    private static native int nativeLockFile(String str);

    private static native int nativeOpenFile(String str);

    private static native boolean nativePidExists(int i2);

    private static native void nativeSetAppLibDir(String str);

    private static native void nativeSetFdLimit();

    private static native void nativeSetMallocInfoFunctionAddress(long j);

    private static native void nativeSetResendSigquit(int i2);

    private static native int nativeTerminateMonitorWait(long j, String str, String str2, String str3, boolean z, boolean z2, boolean z3);

    private static native int nativeToolsInit(int i2, String str);

    private static native int nativeUnlockFile(int i2);

    private static native int nativeUpdateEspInfoFromTombStone(String str, String str2);

    private static native int nativeWriteFile(int i2, String str, int i3);

    private static void onClearExcept(int[] iArr) {
    }

    public void CheckCompatibility() {
    }

    public boolean soLoadedSuccess() {
        return this.j;
    }

    private NativeTools() {
        if (this.j) {
            return;
        }
        try {
            try {
                System.loadLibrary(com.bytedance.crash.constants.b.NPTH_TOOL_NAME);
                this.j = true;
            } catch (Throwable unused) {
                com.bytedance.librarian.b.loadLibraryForModule(com.bytedance.crash.constants.b.NPTH_TOOL_NAME, NpthBus.getApplicationContext());
                this.j = true;
            }
        } catch (Throwable unused2) {
        }
        if (this.j) {
            v.setLogcatImpl(new v.a() { // from class: com.bytedance.crash.util.NativeTools.1
                @Override // com.bytedance.crash.util.v.a
                String a() {
                    return null;
                }

                @Override // com.bytedance.crash.util.v.a
                void a(String str) {
                    NativeTools.get().dumpLogcat(str, new File(u.getRootDirectory(NpthBus.getApplicationContext()), u.TMP_LOGERR_PATH).getAbsolutePath());
                }
            });
        }
    }

    public static NativeTools get() {
        if (f2209a == null) {
            synchronized (NativeTools.class) {
                if (f2209a == null) {
                    NativeTools nativeTools = new NativeTools();
                    f2209a = nativeTools;
                    try {
                        if (nativeTools.j) {
                            nativeToolsInit(Build.VERSION.SDK_INT, NativeImpl.checkNativeLibDir(NpthBus.getApplicationContext()));
                            doSetNpthCatchAddr(NativeImpl.getNpthCatchAddr());
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return f2209a;
    }

    /* loaded from: classes.dex */
    public class NativeHeapSize {
        public long allocate;
        public long free;
        public long total;

        public NativeHeapSize() {
        }

        public void print() {
            y.i("NativeHeapSize.total = " + this.total);
            y.i("NativeHeapSize.allocate = " + this.allocate);
            y.i("NativeHeapSize.free = " + this.free);
        }
    }

    public int dumpMaps(String str, boolean z) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeDumpCrashInfo(null, str, null, null, null, null, null, z);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int dumpAllThread(String str, boolean z) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeDumpCrashInfo(null, null, null, str, null, null, null, z);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void a(String str, String str2) {
        l.put(str, str2);
    }

    public static Map<String, String> a() {
        return l;
    }

    public void dumpAllCrashInfo(String str, String str2, String str3, String str4, String str5) {
        nativeDumpCrashInfo(str, str2, str3, str4, str5, null, null, false);
    }

    public int dumpMallocInfo(String str) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeDumpCrashInfo(null, null, null, null, null, null, str, false);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int dumpLogcat(String str, String str2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeDumpLogcat(str, str2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int dumpHprof(String str) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeDumpCrashInfo(null, null, null, null, null, str, null, false);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public long getFolderSize(String str) {
        return nativeGetPathSize(str, 1);
    }

    public int openFile(String str) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeOpenFile(str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int writeFile(int i2, String str) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeWriteFile(i2, str, str.length());
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int closeFile(int i2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeCloseFile(i2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int lockFile(String str) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeLockFile(str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int unlockFile(int i2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeUnlockFile(i2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int getFDCount() {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeGetFDCount();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public long getFileSize(String str) {
        return nativeGetPathSize(str, 0);
    }

    public void fillNativeHeapSize() {
        NativeHeapSize nativeHeapSize = new NativeHeapSize();
        nativeFillNativeHeapSize(nativeHeapSize);
        nativeHeapSize.print();
    }

    public boolean is64BitRuntime() {
        if (!this.j) {
            return false;
        }
        try {
            return nativeIs64BitLibrary();
        } catch (Throwable unused) {
            return false;
        }
    }

    public long getThreadCpuTimeMills(int i2) {
        if (!this.j) {
            return -1L;
        }
        try {
            return nativeGetThreadCpuTimeMills(i2);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public List<String> getFdListForAPM() {
        if (!this.j) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String[] nativeGetFdListForAPM = nativeGetFdListForAPM();
            if (nativeGetFdListForAPM != null) {
                arrayList.addAll(Arrays.asList(nativeGetFdListForAPM));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int initAnrMonitor() {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeAnrMonitorInit();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int enterAnrMonitorLooper() {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeAnrMonitorLoop();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public void setResendSigquit(boolean z) {
        if (this.j) {
            try {
                nativeSetResendSigquit(z ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
    }

    public boolean getResendSigquit() {
        if (!this.j) {
            return false;
        }
        try {
            return nativeGetResendSigquit() != 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean anrDump(String str) {
        if (!this.j) {
            return false;
        }
        try {
            nativeAnrDump(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getCommonLogPath() {
        File externalFileDir = u.getExternalFileDir(NpthBus.getApplicationContext());
        if (!externalFileDir.exists()) {
            externalFileDir.mkdirs();
        }
        return externalFileDir.getAbsolutePath() + '/' + NpthBus.getNativeUUID();
    }

    public void EnvMonitor(boolean z, int i2) {
        if (this.j) {
            try {
                if (ByteHook.init() != 0) {
                    return;
                }
                if (z) {
                    setCommonLogPath(1, getCommonLogPath());
                } else {
                    setCommonLogPath(0, getCommonLogPath());
                }
                doEnvMonitorInit(i2);
            } catch (Throwable unused) {
            }
        }
    }

    public void setCommonLogPath(int i2, String str) {
        if (this.j) {
            try {
                doCommonLogPath(i2, str);
            } catch (Throwable unused) {
            }
        }
    }

    public long getDumpEnvInfoAddr() {
        if (!this.j) {
            return 0L;
        }
        try {
            return doDumpEnvInfo();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public String getSoUUIDCurrent(String str) {
        String str2 = k.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String compatibleBuildID = compatibleBuildID(get().getBuildID(str));
        k.put(str, compatibleBuildID);
        return compatibleBuildID;
    }

    public static String compatibleBuildID(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return sb.toString();
        }
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable unused) {
        }
        return sb.toString().toUpperCase();
    }

    public String getBuildID(String str) {
        try {
            String nativeGetBuildID = nativeGetBuildID(str);
            return (TextUtils.isEmpty(nativeGetBuildID) && l.containsKey(str)) ? l.get(str) : nativeGetBuildID;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void increaseFdLimit() {
        if (this.j) {
            try {
                nativeSetFdLimit();
            } catch (Throwable th) {
                y.e(th);
            }
        }
    }

    public void dumpPthreadList(String str, String str2) {
        if (this.j) {
            try {
                nativeDumpPthreadList(str, str2);
            } catch (Throwable unused) {
            }
        }
    }

    public int getMapSize(String str) {
        if (!this.j) {
            return 0;
        }
        try {
            return nativeGetMapsSize(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean supportAnrDump() {
        return Build.VERSION.SDK_INT >= 21 && !Header.isX86Device();
    }

    public int terminateMonitorWait(long j, String str, String str2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeTerminateMonitorWait(j, str, str2, b.getCurProcessName(NpthBus.getApplicationContext()), b.isMainProcess(NpthBus.getApplicationContext()), !com.bytedance.crash.runtime.b.disableKillHistoryData() && (b.isMainProcess(NpthBus.getApplicationContext()) || com.bytedance.crash.runtime.b.enableKillHistoryDataSub()), !com.bytedance.crash.runtime.b.disableKillHistorySubProcess());
        } catch (Throwable th) {
            y.e(th);
            return -1;
        }
    }

    public String getOOMReason(String str, String str2) {
        if (!this.j) {
            return "UNKNOWN";
        }
        try {
            String nativeGetOOMReason = nativeGetOOMReason(str, str2);
            return nativeGetOOMReason == null ? "UNKNOWN" : nativeGetOOMReason;
        } catch (Throwable unused) {
            return "UNKNOWN";
        }
    }

    public int getThreadInfoFromTombStone(String str, String str2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeGetThreadInfoFromTombStone(str, str2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public boolean pidExists(int i2) {
        if (!this.j) {
            return false;
        }
        try {
            return nativePidExists(i2);
        } catch (Throwable unused) {
            return false;
        }
    }

    public int updateEspInfoFromTombStone(String str, String str2) {
        if (!this.j) {
            return -1;
        }
        try {
            return nativeUpdateEspInfoFromTombStone(str, str2);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public JSONArray getSoUUID(String str) {
        JSONArray jSONArray = new JSONArray();
        HashSet hashSet = new HashSet();
        for (String str2 : str.split("\n")) {
            String[] a2 = com.bytedance.crash.nativecrash.j.a(str2);
            if (a2 != null) {
                String soUUIDCurrent = get().getSoUUIDCurrent(a2[1]);
                if (!TextUtils.isEmpty(soUUIDCurrent) && !hashSet.contains(a2[0])) {
                    hashSet.add(a2[0]);
                    JSONObject jSONObject = new JSONObject();
                    q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LIB_NAME, a2[0]);
                    q.jsonPutWithCatch(jSONObject, com.bytedance.crash.entity.b.LIB_UUID, soUUIDCurrent);
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    public long getSymbolAddress(String str, String str2, boolean z) {
        if (!this.j) {
            return -1L;
        }
        try {
            return nativeGetSymbolAddress(str, str2, z ? 1 : 0);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public void setMallocInfoFunc(long j) {
        if (this.j) {
            try {
                nativeSetMallocInfoFunctionAddress(j);
            } catch (Throwable unused) {
            }
        }
    }

    private static void onFindOneDied(int i2, String str) {
        com.bytedance.crash.nativecrash.i.a(i2, str);
    }

    private static void onStartAllClear() {
        com.bytedance.crash.nativecrash.i.g();
    }

    private static void onProcessBeWorker() {
        y.e("TermianteMonitor", "current be worker " + b.getCurProcessName(NpthBus.getApplicationContext()));
        com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.util.NativeTools.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.crash.nativecrash.i.beWorker();
            }
        });
    }

    private static void reportEventForAnrMonitor() {
        JSONArray jSONArray;
        long j;
        if (com.bytedance.crash.anr.e.shouldEnableNewAnr()) {
            com.bytedance.crash.anr.k.doSignalDumpTrace();
            return;
        }
        try {
            com.bytedance.crash.anr.l.getInstance(NpthBus.getApplicationContext()).getAnrManager().doSignalTrace();
            try {
                com.bytedance.apm.block.j.notifySigQuit();
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
            if (supportAnrDump()) {
                File traceFile = u.getTraceFile();
                com.bytedance.crash.runtime.p.addEvent("anr_signal_trace", traceFile.getParentFile().getName());
                long uptimeMillis = SystemClock.uptimeMillis();
                nativeAnrDump(traceFile.getAbsolutePath());
                j = SystemClock.uptimeMillis() - uptimeMillis;
                com.bytedance.crash.runtime.p.addEvent("after_signal_trace", traceFile.getParentFile().getName());
                try {
                    com.bytedance.apm.block.j.notifySigQuitEnd();
                } catch (Throwable th2) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
                }
                try {
                    jSONArray = m.readFileArray(traceFile.getAbsolutePath());
                } catch (Throwable unused) {
                    jSONArray = new JSONArray();
                }
            } else {
                jSONArray = new JSONArray();
                j = -1;
            }
            try {
                com.bytedance.crash.anr.l.getInstance(NpthBus.getApplicationContext()).getAnrManager().startCheck(jSONArray, j);
            } catch (Throwable th3) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th3);
            }
        } catch (Throwable th4) {
            y.e(th4);
        }
    }

    public static void setAppLibDir(String str) {
        NativeTools nativeTools = f2209a;
        if (nativeTools != null && nativeTools.j && new File(str).exists()) {
            nativeSetAppLibDir(str);
        }
    }
}
