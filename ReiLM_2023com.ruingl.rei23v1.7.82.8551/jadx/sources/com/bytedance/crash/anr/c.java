package com.bytedance.crash.anr;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.NpthBuildConfig;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.entity.a;
import com.bytedance.crash.runtime.o;
import com.bytedance.crash.runtime.p;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.c;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.internal.ServerProtocol;
import com.ss.android.common.applog.AppLog;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ANRManager.java */
/* loaded from: classes.dex */
public class c {
    public static final String ANR_INFO = "anr_info";
    public static final String ANR_TIME = "anr_time";
    public static final String ANR_TYPE = "anrType";
    public static final long BACKGROUND_CHECK_INTERVAL = 2000;
    public static final String CURRENT_MESSAGE = "current_message";
    public static final String DUMP_TRACE = "dump_trace";
    public static final String ERR_ANR_INFO = "invalid";
    public static final String HISTORY_MESSAGE = "history_message";
    public static final String IS_ANR = "is_anr";
    public static final String IS_REMOTE_PROCESS = "is_remote_process";
    public static final String NORMAL = "normal";
    public static final String PACKAGE = "package";
    public static final String PENDING_MESSAGES = "pending_messages";
    public static final String PID = "pid";
    public static final long SIG_CATCHER_KILL_TIME = 2000;
    public static final String TRACE_AFTER = "trace_after";
    public static final String TRACE_LAST = "trace_last";
    public static final String TRACE_ONLY = "trace_only";
    public static final long USE_TMP_TRACE_TIME = 35000;

    /* renamed from: a, reason: collision with root package name */
    static Pattern f1828a = null;
    public static long anrTimeFromAnrinfo = 0;

    /* renamed from: b, reason: collision with root package name */
    static String f1829b = "";
    public static long mTmpDstateCount = 0;
    public static long mTmpThreadCount = 0;
    private static final int n = 2;
    private static volatile boolean p;

    /* renamed from: c, reason: collision with root package name */
    private e f1830c;
    private final Context d;
    private volatile boolean e;

    /* renamed from: g, reason: collision with root package name */
    private File f1831g;
    private final i j;
    private long k;
    private a l;
    private int m;
    private File o;
    private long f = -1;
    private boolean h = true;
    private final Object i = new Object();

    private String c(long j) {
        return j < 100 ? "0 - 100ms" : j < 500 ? "100mss - 500ms" : j < 1000 ? "500ms - 1s" : j < 5000 ? "1s - 5s" : j < 10000 ? "5s - 10s" : j < 20000 ? "10s - 20s" : "20s - ";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ANRManager.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        JSONObject f1835a;

        /* renamed from: b, reason: collision with root package name */
        JSONObject f1836b;

        /* renamed from: c, reason: collision with root package name */
        JSONArray f1837c;
        JSONObject d;
        JSONArray f;

        /* renamed from: g, reason: collision with root package name */
        JSONArray f1838g;
        JSONObject h;
        boolean i;
        boolean k;
        boolean l;
        long e = -1;
        long j = -1;

        a() {
        }

        void a() {
            this.f1835a = null;
            this.f1836b = null;
            this.f1837c = null;
            this.d = null;
            this.e = -1L;
            this.f = null;
            this.f1838g = null;
            this.h = null;
            this.k = false;
        }
    }

    public c(Context context) {
        i iVar = new i();
        this.j = iVar;
        this.k = -1L;
        this.l = new a();
        this.d = context;
        iVar.a(com.bytedance.crash.util.b.getCurProcessName(context), context.getPackageName());
        m.startMainLooperMonitor(100, 300);
    }

    public void startMonitorAnr() {
        if (this.e) {
            return;
        }
        this.f1830c = new e(this);
        m.restartLooperMonitor();
        this.f = NpthBus.getAppStartTime();
        this.e = true;
    }

    public void endMonitorAnr() {
        if (this.e) {
            this.e = false;
            e eVar = this.f1830c;
            if (eVar != null) {
                eVar.stop();
            }
            m.stopMainLooperMonitor();
            this.f1830c = null;
        }
    }

    public void restartAnrWhenCrash() {
        e eVar = this.f1830c;
        if (eVar != null) {
            eVar.rePostWhenCrash();
        }
    }

    public void startCheck(JSONArray jSONArray, long j) {
        try {
            synchronized (c.class) {
                while (p) {
                    try {
                        c.class.wait();
                    } catch (Throwable unused) {
                    }
                }
                p = true;
            }
            buildAndSendData(jSONArray, j);
            synchronized (c.class) {
                p = false;
                c.class.notifyAll();
            }
        } catch (Throwable th) {
            try {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                synchronized (c.class) {
                    p = false;
                    c.class.notifyAll();
                }
            } catch (Throwable th2) {
                synchronized (c.class) {
                    p = false;
                    c.class.notifyAll();
                    throw th2;
                }
            }
        }
    }

    public void doSignalTrace() {
        f.onSignal();
        if (NativeTools.get().getResendSigquit()) {
            try {
                com.bytedance.crash.util.m.writeFile(b(), String.valueOf(this.m + 1), false);
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        this.l.a();
        a(SystemClock.uptimeMillis());
    }

    public void checkSignalFileExist() {
        File b2 = b();
        try {
            int intValue = Integer.decode(com.bytedance.crash.util.m.readFile(b2.getAbsolutePath())).intValue();
            this.m = intValue;
            if (intValue >= 2) {
                NativeTools.get().setResendSigquit(false);
            } else {
                NativeTools.get().setResendSigquit(true);
            }
        } catch (IOException unused) {
            NativeTools.get().setResendSigquit(true);
        } catch (Throwable unused2) {
            com.bytedance.crash.util.m.deleteFile(b2);
        }
    }

    private boolean a(long j, JSONArray jSONArray, long j2) {
        if (jSONArray == null) {
            return false;
        }
        this.l.l = true;
        if (j2 >= 0) {
            this.l.j = j2;
        }
        a(j, jSONArray);
        return !a();
    }

    public static boolean backGroundAnr() {
        boolean isApplicationBackground = com.bytedance.crash.util.b.isApplicationBackground(NpthBus.getApplicationContext());
        if (!isApplicationBackground || com.bytedance.crash.runtime.assembly.a.getInstance().backgroundTime() > 2000) {
            return isApplicationBackground;
        }
        return false;
    }

    private boolean a() {
        if (com.bytedance.crash.runtime.b.enableBackgroundKilledAnr()) {
            return false;
        }
        boolean z = !com.bytedance.crash.runtime.assembly.a.getInstance().isForeground();
        if (!z || com.bytedance.crash.runtime.assembly.a.getInstance().backgroundTime() > 2000) {
            return z;
        }
        return false;
    }

    private void a(long j) {
        if (this.l.f1838g != null) {
            return;
        }
        this.l.f1836b = m.dumpDispatchingMessageAsJson();
        this.l.f1838g = m.dumpMsgAsJson();
        this.l.f = m.dumpPendingMessagesAsJson(100, j);
    }

    private void a(long j, JSONArray jSONArray) {
        if (jSONArray == null && !this.l.k) {
            if (NativeTools.supportAnrDump()) {
                File traceFile = u.getTraceFile();
                p.addEvent("anr_trace", traceFile.getParentFile().getName());
                long uptimeMillis = SystemClock.uptimeMillis();
                if (NativeTools.get().anrDump(traceFile.getAbsolutePath())) {
                    this.l.j = SystemClock.uptimeMillis() - uptimeMillis;
                }
                p.addEvent("after_trace", traceFile.getParentFile().getName());
                try {
                    jSONArray = com.bytedance.crash.util.m.readFileArray(traceFile.getAbsolutePath());
                } catch (IOException unused) {
                    jSONArray = new JSONArray();
                } catch (Throwable th) {
                    JSONArray jSONArray2 = new JSONArray();
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                    jSONArray = jSONArray2;
                }
            } else {
                jSONArray = new JSONArray();
            }
        }
        this.l.k = true;
        if (jSONArray != null) {
            try {
                this.l.f1837c = jSONArray;
                this.l.e = System.currentTimeMillis();
                this.f = this.l.e;
                a(j);
                this.l.h = new JSONObject();
                com.bytedance.crash.util.b.getMemoryInfo(this.d, this.l.h);
                this.l.i = backGroundAnr();
                this.h = !NpthCore.hasCrash();
            } catch (Throwable unused2) {
            }
            try {
                Pair<JSONObject, JSONObject> parseTraceInfo = parseTraceInfo(this.l.f1837c, this.j, true);
                this.l.f1835a = (JSONObject) parseTraceInfo.first;
                this.l.d = (JSONObject) parseTraceInfo.second;
            } catch (Throwable unused3) {
            }
            if (this.l.f1835a == null) {
                this.l.f1835a = f.getMainThreadAnrTrace();
            }
            if (this.l.d == null) {
                this.l.d = ae.getAllStackTraces(null);
            }
            com.bytedance.crash.util.i.doAllNativeDumps();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair<JSONObject, JSONObject> parseTraceInfo(JSONArray jSONArray, i iVar, boolean z) {
        JSONObject jSONObject = null;
        if (jSONArray == null) {
            return new Pair<>(null, null);
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        String str = null;
        JSONObject jSONObject2 = null;
        boolean z2 = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i);
            if (TextUtils.isEmpty(optString)) {
                JSONObject a2 = a(jSONArray4, str, jSONArray2, iVar, z);
                if (a2 != null) {
                    jSONObject2 = a2;
                }
                if (jSONArray4.length() > 0) {
                    jSONArray4 = new JSONArray();
                }
                str = null;
            } else if (!z2) {
                if (!optString.startsWith("DALVIK THREADS") && !optString.startsWith("suspend") && !optString.startsWith("\"")) {
                    jSONArray3.put(optString);
                } else {
                    z2 = true;
                    if (!optString.contains(" prio=")) {
                    }
                }
            } else {
                if (!z2) {
                }
                if (!optString.contains(" prio=")) {
                    JSONObject a3 = a(jSONArray4, str, jSONArray2, iVar, z);
                    if (a3 != null) {
                        jSONObject2 = a3;
                    }
                    String substring = optString.substring(1, optString.indexOf(34, 1));
                    str = (z && "main".equals(substring)) ? substring : substring + "  (" + optString.substring(optString.indexOf(34, 2) + 1) + " )";
                    if (jSONArray4.length() > 0) {
                        jSONArray4 = new JSONArray();
                    }
                    jSONArray4.put(optString);
                } else if (TextUtils.isEmpty(str)) {
                    jSONArray3.put(optString);
                } else {
                    jSONArray4.put(optString);
                }
            }
        }
        if (iVar != null) {
            iVar.endFindTraceInfo();
        }
        if (jSONArray2.length() > 0) {
            jSONObject = new JSONObject();
            q.jsonPutWithCatch(jSONObject, "thread_all_count", Integer.valueOf(jSONArray2.length()));
            q.jsonPutWithCatch(jSONObject, "thread_stacks", jSONArray2);
            mTmpThreadCount = jSONArray2.length();
        }
        return new Pair<>(jSONObject2, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013e A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:66:0x0138, B:68:0x013e), top: B:65:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONObject a(JSONArray jSONArray, String str, JSONArray jSONArray2, i iVar, boolean z) {
        int[] iArr;
        int i;
        String str2;
        String optString;
        if (jSONArray.length() >= 0 && !TextUtils.isEmpty(str)) {
            try {
                iArr = a(jSONArray);
            } catch (IllegalArgumentException e) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, e);
                iArr = null;
                long[] jArr = {-1, -1, -1};
                String str3 = "0";
                int i2 = 0;
                while (i < 6) {
                    optString = jSONArray.optString(i);
                    if (TextUtils.isEmpty(optString)) {
                    }
                }
                if (!z) {
                }
                jSONArray2.put(a(str, jSONArray));
                try {
                    str2 = !"main".equals(str) ? str.substring(0, str.indexOf(40)).trim() : str;
                } catch (Throwable unused) {
                    str2 = str;
                }
                if (iVar != null) {
                }
                return null;
            } catch (Throwable unused2) {
                iArr = null;
                long[] jArr2 = {-1, -1, -1};
                String str32 = "0";
                int i22 = 0;
                while (i < 6) {
                }
                if (!z) {
                }
                jSONArray2.put(a(str, jSONArray));
                str2 = !"main".equals(str) ? str.substring(0, str.indexOf(40)).trim() : str;
                if (iVar != null) {
                }
                return null;
            }
            long[] jArr22 = {-1, -1, -1};
            String str322 = "0";
            int i222 = 0;
            for (i = 0; i < 6 && i < jSONArray.length(); i++) {
                optString = jSONArray.optString(i);
                if (TextUtils.isEmpty(optString)) {
                    try {
                        int indexOf = optString.indexOf("sysTid=");
                        if (indexOf >= 0) {
                            int i3 = indexOf + 7;
                            str322 = optString.substring(i3, optString.indexOf(" ", i3));
                        }
                        int indexOf2 = optString.indexOf("nice=");
                        if (indexOf2 >= 0) {
                            int i4 = indexOf2 + 5;
                            try {
                                i222 = Integer.decode(optString.substring(i4, optString.indexOf(" ", i4))).intValue();
                            } catch (Throwable unused3) {
                            }
                        }
                        int indexOf3 = optString.indexOf("state=");
                        if (indexOf3 >= 0) {
                            int i5 = indexOf3 + 6;
                            if (optString.substring(i5, optString.indexOf(" ", i5)) == "D") {
                                mTmpDstateCount++;
                            }
                        }
                        int indexOf4 = optString.indexOf("schedstat=(");
                        if (indexOf4 >= 0) {
                            int i6 = indexOf4 + 11;
                            String[] split = optString.substring(i6, optString.indexOf(")", i6)).trim().split(" ");
                            if (split.length == 3) {
                                jArr22[0] = Long.valueOf(split[0]).longValue();
                                jArr22[1] = Long.valueOf(split[1]).longValue();
                                jArr22[2] = Long.valueOf(split[2]).longValue();
                            }
                        }
                    } catch (Exception e2) {
                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, e2);
                    }
                }
            }
            if (!z && "main".equals(str)) {
                if (iVar != null) {
                    iVar.onFindTraceInfo(String.valueOf(Process.myPid()), com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()), "main", jSONArray, iArr != null ? iArr[0] : -1, iArr != null ? iArr[1] : -1, i222, jArr22[0], jArr22[1], jArr22[2]);
                }
                return b(jSONArray);
            }
            jSONArray2.put(a(str, jSONArray));
            str2 = !"main".equals(str) ? str.substring(0, str.indexOf(40)).trim() : str;
            if (iVar != null) {
                iVar.onFindTraceInfo(str322, com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()), str2, jSONArray, iArr != null ? iArr[0] : -1, iArr != null ? iArr[1] : -1, i222, jArr22[0], jArr22[1], jArr22[2]);
            }
        }
        return null;
    }

    private static int[] a(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (f1828a == null) {
                    f1828a = Pattern.compile("[^0-9]+");
                }
                String[] split = f1828a.split(optString.substring(indexOf));
                if (split == null || split.length < 2) {
                    return null;
                }
                int intValue = Integer.decode(split[1]).intValue();
                int intValue2 = Integer.decode(split[2]).intValue();
                return new int[]{intValue, intValue2, intValue + intValue2};
            }
        }
        return null;
    }

    private static JSONObject b(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray splitArray = q.splitArray(256, 128, jSONArray);
        q.jsonPutWithCatch(jSONObject, "thread_number", 1);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        f1829b = "";
        for (int i = 0; i < splitArray.length(); i++) {
            String optString = splitArray.optString(i);
            sb.append(optString);
            sb.append('\n');
            if (optString.startsWith("  | ") || optString.startsWith("\"main\" ")) {
                sb2.append(optString);
                sb2.append('\n');
            }
        }
        f1829b = sb2.toString();
        q.jsonPutWithCatch(jSONObject, "mainStackFromTrace", sb.toString());
        return jSONObject;
    }

    private static JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray splitArray = q.splitArray(256, 128, jSONArray);
        q.jsonPutWithCatch(jSONObject, "thread_name", str);
        q.jsonPutWithCatch(jSONObject, "thread_stack", splitArray);
        return jSONObject;
    }

    private File b() {
        if (this.o == null) {
            this.o = new File(this.d.getFilesDir(), com.bytedance.crash.constants.a.HAS_SIGNAL_ANR + com.bytedance.crash.util.b.getCurProcessName(this.d).replaceAll(":", "_"));
        }
        return this.o;
    }

    private void c() {
        File file = this.f1831g;
        if (file != null) {
            com.bytedance.crash.util.m.deleteFile(file);
            this.f1831g = null;
        }
    }

    private String b(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j));
    }

    public static long[] getHistoryMsgCostAvg(JSONArray jSONArray) {
        long[] jArr = {0, 0};
        if (jSONArray == null) {
            return jArr;
        }
        long j = 0;
        long j2 = 0;
        int i = 0;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                if (jSONArray.getJSONObject(i2).getInt("type") == 8) {
                    j += jSONArray.getJSONObject(i2).getInt("cpuDuration");
                    j2 += jSONArray.getJSONObject(i2).getInt(AppLog.KEY_DURATION);
                    i++;
                }
            } catch (Throwable unused) {
            }
        }
        if (i > 0) {
            long j3 = i;
            jArr[0] = j / j3;
            jArr[1] = j2 / j3;
        }
        return jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean buildAndSendData(JSONArray jSONArray, long j) {
        boolean z;
        String str;
        a aVar;
        boolean noRun = d.noRun();
        long uptimeMillis = SystemClock.uptimeMillis();
        boolean a2 = a(uptimeMillis, jSONArray, j);
        String a3 = f.a(this.d, 1);
        String str2 = "normal";
        boolean z2 = TextUtils.isEmpty(a3) && a2;
        if (a2 || !TextUtils.isEmpty(a3)) {
            synchronized (this.i) {
                z = !z2;
            }
            if (this.l.k) {
                str = "normal";
                if (System.currentTimeMillis() - this.f <= USE_TMP_TRACE_TIME) {
                    str2 = z2 ? TRACE_ONLY : TRACE_LAST;
                    y.w(z2 ? "found foreground ANR signal" : "found ANR with signal");
                    aVar = this.l;
                    if (!z2) {
                        this.l = new a();
                    }
                }
            } else {
                str = "normal";
            }
            if (this.l.k) {
                this.l.a();
            }
            a(uptimeMillis, (JSONArray) null);
            y.w("found ANR without signal");
            str2 = str;
            aVar = this.l;
            if (!z2) {
            }
        } else {
            aVar = null;
            z = false;
        }
        if (!z2 && TextUtils.isEmpty(a3)) {
            if (this.l.f1835a != null && System.currentTimeMillis() - this.f > USE_TMP_TRACE_TIME) {
                this.l.a();
                this.j.a();
                c();
                return false;
            }
            if (this.l.f1835a != null && System.currentTimeMillis() - this.f > 2000 && NativeTools.get().getResendSigquit()) {
                com.bytedance.crash.util.m.deleteFile(b());
            }
            return false;
        }
        if (aVar != null) {
            try {
                aVar.f1835a.put("pid", Process.myPid());
                aVar.f1835a.put("package", this.d.getPackageName());
                aVar.f1835a.put(IS_REMOTE_PROCESS, 0);
                aVar.f1835a.put("is_new_stack", 10);
                com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b(new JSONObject());
                bVar.put("data", aVar.f1835a.toString());
                bVar.put(IS_ANR, 1);
                bVar.put(ANR_TYPE, str2);
                bVar.put(HISTORY_MESSAGE, aVar.f1838g);
                bVar.put(CURRENT_MESSAGE, aVar.f1836b);
                bVar.put(PENDING_MESSAGES, aVar.f);
                bVar.put(ANR_TIME, Long.valueOf(System.currentTimeMillis()));
                bVar.put("crash_time", Long.valueOf(aVar.e));
                bVar.put("crash_time_readable", b(aVar.e));
                bVar.expandCustom(aVar.h);
                bVar.put(ANR_INFO, z2 ? ERR_ANR_INFO : a3);
                bVar.put(com.bytedance.crash.entity.b.ALL_THREAD_STACKS, (z2 || !(aVar.d == null || aVar.d.length() == 0)) ? aVar.d : ae.getAllStackTraces(null));
                com.bytedance.crash.entity.b assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(CrashType.ANR, bVar);
                assemblyCrash.put(com.bytedance.crash.entity.b.IS_BACKGROUND, Boolean.valueOf(aVar.i));
                assemblyCrash.put(com.bytedance.crash.entity.b.LOGCAT, com.bytedance.crash.runtime.j.getLogcatFromNative(NpthBus.getNativeUUID()));
                assemblyCrash.put(com.bytedance.crash.entity.b.HAS_DUMP, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                assemblyCrash.addCustom("npth_trace_cost", String.valueOf(aVar.j));
                long j2 = this.k;
                if (j2 > 0) {
                    assemblyCrash.addCustom("last_anr_interval", String.valueOf(uptimeMillis - j2));
                } else {
                    assemblyCrash.addCustom("last_anr_interval", IntegrityManager.INTEGRITY_TYPE_NONE);
                }
                assemblyCrash.put(com.bytedance.crash.entity.b.CRASH_UUID, NpthBus.getUUID(aVar.e, CrashType.ANR, false, false));
                assemblyCrash.put("jiffy", Long.valueOf(o.a.getJiffyMills()));
                JSONObject optJSONObject = assemblyCrash.getJson().optJSONObject("filters");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                    assemblyCrash.put("filters", optJSONObject);
                }
                com.bytedance.crash.entity.e.expandFilter(assemblyCrash.getJson());
                try {
                    optJSONObject.put(ANR_TYPE, str2);
                    optJSONObject.put("crash_length", getCrashTimeRange(aVar.e));
                    optJSONObject.put("disable_looper_monitor", String.valueOf(com.bytedance.crash.runtime.b.disableLooperMonitor()));
                    optJSONObject.put("sdk_version", NpthBuildConfig.VERSION_NAME);
                    optJSONObject.put(com.bytedance.crash.entity.b.MEMORY_LEAK, String.valueOf(assemblyCrash.isMemoryLeak()));
                    optJSONObject.put(com.bytedance.crash.entity.b.FD_LEAK, String.valueOf(assemblyCrash.isFdLeak()));
                    optJSONObject.put(com.bytedance.crash.entity.b.THEADS_LEAK, String.valueOf(assemblyCrash.isThreadLeak()));
                    optJSONObject.put(com.bytedance.crash.entity.b.IS_64_DEVICES, String.valueOf(Header.is64BitDevice()));
                    optJSONObject.put(com.bytedance.crash.entity.b.IS_64_RUNTIME, String.valueOf(NativeTools.get().is64BitRuntime()));
                    optJSONObject.put(com.bytedance.crash.entity.b.IS_X86_DEVICES, String.valueOf(Header.isX86Device()));
                    optJSONObject.put(com.bytedance.crash.entity.b.IS_ROOT, com.bytedance.crash.nativecrash.e.checkRoot() ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
                    optJSONObject.put("anr_no_run", String.valueOf(noRun));
                    optJSONObject.put(com.bytedance.crash.entity.b.HAS_CRASH_BEFORE, NpthCore.hasCrash() ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
                    optJSONObject.put("from_file", String.valueOf(f.isLastAnrFromFile()));
                    optJSONObject.put(com.bytedance.crash.entity.b.HAS_DUMP, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                    optJSONObject.put("from_kill", String.valueOf(z2));
                    optJSONObject.put(com.bytedance.crash.entity.b.LAST_RESUME_ACTIVITY, com.bytedance.crash.runtime.assembly.a.getInstance().getLastResumeActivity());
                    optJSONObject.put(com.bytedance.crash.entity.b.START_UUID, NpthBus.getNativeUUID());
                    optJSONObject.put("npth_trace_cost", c(aVar.j));
                    if (!z2) {
                        try {
                            doParseAnrInfo(a3, this.j);
                        } catch (Throwable th) {
                            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                        }
                    } else if (!d()) {
                        optJSONObject.put("aid", String.valueOf(assemblyCrash.getHeader().getHeaderJson().opt("aid")));
                        assemblyCrash.getHeader().getHeaderJson().put("aid", 2010);
                    }
                    assemblyCrash.addFeature("use_time", (aVar.e - NpthBus.getAppStartTime()) / 1000);
                    assemblyCrash.addFeature("dstate_count", mTmpDstateCount);
                    assemblyCrash.addFeature("thread_all_count", mTmpThreadCount);
                    long[] historyMsgCostAvg = getHistoryMsgCostAvg(aVar.f1838g);
                    assemblyCrash.addFeature("history_message_cpu_avg", historyMsgCostAvg[0]);
                    assemblyCrash.addFeature("history_message_wall_avg", historyMsgCostAvg[1]);
                    aVar.h.optJSONObject("sys_memory_info");
                } catch (Throwable unused) {
                }
                JSONObject optJSONObject2 = assemblyCrash.getJson().optJSONObject(com.bytedance.crash.entity.b.FEATURES_NUM);
                JSONObject optJSONObject3 = assemblyCrash.getJson().optJSONObject(com.bytedance.crash.entity.b.FEATURES_STR);
                if (optJSONObject2 == null) {
                    optJSONObject2 = new JSONObject();
                    assemblyCrash.put(com.bytedance.crash.entity.b.FEATURES_NUM, optJSONObject2);
                }
                if (optJSONObject3 == null) {
                    optJSONObject3 = new JSONObject();
                    assemblyCrash.put(com.bytedance.crash.entity.b.FEATURES_STR, optJSONObject3);
                }
                if (z2) {
                    this.j.a(optJSONObject);
                    this.j.c(optJSONObject2);
                    this.j.b(optJSONObject3);
                    this.j.d(assemblyCrash.getJson());
                    String javaUploadUrl = com.bytedance.crash.upload.g.getJavaUploadUrl();
                    File file = new File(u.getJavaCrashLogPath(this.d), NpthBus.getUUID(aVar.e, CrashType.ANR, false, false));
                    this.f1831g = file;
                    com.bytedance.crash.util.m.writeCrashFile(file, file.getName(), javaUploadUrl, assemblyCrash.getJson(), com.bytedance.crash.upload.g.isCrashEncrypt());
                } else {
                    this.j.endAll();
                    this.k = SystemClock.uptimeMillis();
                    assemblyCrash.addFeature("top_cpu_process_name", this.j.getTopProcessName());
                    assemblyCrash.put("anr_atribute", this.j.b());
                    this.j.a(optJSONObject);
                    this.j.c(optJSONObject2);
                    this.j.b(optJSONObject3);
                    this.j.d(assemblyCrash.getJson());
                    c();
                    if (!com.bytedance.crash.runtime.b.disableForceAnrBlock()) {
                        com.bytedance.apm.block.j.notifyANR();
                    }
                    com.bytedance.crash.alog.a.getInstance().flushData();
                    final List<String> collectAlog = com.bytedance.crash.alog.a.getInstance().collectAlog(aVar.e, com.bytedance.crash.util.b.getCurProcessName(this.d));
                    assemblyCrash.addCustomLong("alogFiles", collectAlog);
                    try {
                        if (com.bytedance.crash.util.i.dumpAnrTrace(u.getExternalFilePath(this.d)).length() > 1024) {
                            assemblyCrash.addFilter("has_system_traces", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                        }
                    } catch (Throwable unused2) {
                    }
                    try {
                        JSONArray leakThreads = com.bytedance.crash.nativecrash.g.getLeakThreads(u.getNativeCrashThreadsLeakFile(NpthBus.getNativeUUID()), u.getNativeCrashThreadsRoutineFile(NpthBus.getNativeUUID()));
                        optJSONObject.put("leak_threads_count", String.valueOf(leakThreads.length()));
                        if (leakThreads.length() > 0) {
                            com.bytedance.crash.util.m.writeFile(u.getNativeCrashThreadsLeakResultFile(NpthBus.getNativeUUID()), leakThreads, false);
                        }
                    } catch (Throwable unused3) {
                    }
                    com.bytedance.crash.util.k.changeContentOfFDsFile(u.getExternalFilePath(this.d), u.getNativeCrashFdsFile(NpthBus.getNativeUUID()));
                    JSONArray onAnr = com.bytedance.crash.entity.c.onAnr(aVar.f1835a.optString("mainStackFromTrace"));
                    a(a3);
                    final long j3 = aVar.e;
                    com.bytedance.crash.upload.e.upload(assemblyCrash.getJson(), onAnr, new a.InterfaceC0080a() { // from class: com.bytedance.crash.anr.c.1
                        @Override // com.bytedance.crash.entity.a.InterfaceC0080a
                        public boolean upload(JSONObject jSONObject) {
                            com.bytedance.crash.upload.f.getInstance().uploadANR(jSONObject, j3, c.this.h, collectAlog);
                            return true;
                        }
                    });
                    j.a(aVar);
                }
            } catch (Throwable th2) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
            }
        }
        return z;
    }

    private boolean d() {
        return com.bytedance.crash.runtime.b.enableKilledAnr();
    }

    public static String getCrashTimeRange(long j) {
        long appStartTime = j - NpthBus.getAppStartTime();
        return appStartTime < 30000 ? "0 - 30s" : appStartTime < 60000 ? "30s - 1min" : appStartTime < 120000 ? "1min - 2min" : appStartTime < 300000 ? "2min - 5min" : appStartTime < 600000 ? "5min - 10min" : appStartTime < 1800000 ? "10min - 30min" : appStartTime < com.bytedance.common.utility.date.a.HOUR ? "30min - 1h" : "1h - ";
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:96:0x0252. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0313 A[Catch: all -> 0x030d, TRY_LEAVE, TryCatch #10 {all -> 0x030d, blocks: (B:164:0x0305, B:173:0x0313), top: B:163:0x0305 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x062b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0557  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void doParseAnrInfo(String str, i iVar) {
        float f;
        float f2;
        String str2;
        int i;
        String[] strArr;
        int i2;
        String str3;
        String str4;
        int i3;
        String str5;
        char c2;
        int i4;
        char c3;
        char c4;
        char c5;
        char c6;
        boolean z;
        String trim;
        int i5;
        String str6;
        char c7;
        int i6;
        String str7;
        String str8;
        String str9;
        int i7;
        String str10;
        int i8;
        char c8;
        String str11;
        String str12;
        int i9;
        int i10;
        String[] strArr2;
        String str13;
        String lowerCase;
        int hashCode;
        char c9;
        int i11;
        String str14;
        char c10;
        int i12;
        String[] split = str.split("\n");
        float[] fArr = {-1.0f, -1.0f, -1.0f};
        int length = split.length;
        float f3 = 0.0f;
        String str15 = "unknown";
        String str16 = "unknown";
        String str17 = str16;
        String str18 = str17;
        String str19 = str18;
        float f4 = 0.0f;
        int i13 = 0;
        int i14 = 0;
        char c11 = 0;
        int i15 = 0;
        boolean z2 = true;
        while (i15 < length) {
            String str20 = split[i15];
            if (TextUtils.isEmpty(str20)) {
                str2 = str16;
                i = i15;
                strArr = split;
                i2 = length;
                str3 = str15;
            } else {
                if (c11 != 0) {
                    f = f3;
                    f2 = f4;
                    if (c11 == 1) {
                        str2 = str16;
                        i = i15;
                        strArr = split;
                        i2 = length;
                        str3 = str15;
                        str4 = str19;
                        c5 = 1;
                        c6 = 0;
                        i3 = i13;
                        str5 = str17;
                        c2 = c11;
                        i4 = i14;
                        str20 = str20.trim();
                        String lowerCase2 = str20.toLowerCase();
                        if (lowerCase2.contains("appfreeze")) {
                            c3 = '\n';
                            iVar.onFindReason("AppFreeze");
                            i14 = i4;
                            i13 = i3;
                            str17 = str5;
                            f3 = f;
                            f4 = f2;
                            str19 = str4;
                        } else {
                            if (lowerCase2.startsWith("shortmsg")) {
                                z = false;
                            } else if (lowerCase2.startsWith("reason:")) {
                                z = true;
                            } else {
                                i14 = i4;
                                i13 = i3;
                                str17 = str5;
                                c3 = c2;
                                f3 = f;
                                f4 = f2;
                                str19 = str4;
                            }
                            String str21 = "executing service";
                            if (lowerCase2.contains("input dispatch") || lowerCase2.contains("keyDispatchingTimedOut")) {
                                if (lowerCase2.contains("reason:")) {
                                    String str22 = "window is paused";
                                    if (lowerCase2.contains("no window has focus but there is a focused application") || lowerCase2.contains("does not have a focused window")) {
                                        str18 = "no focused window";
                                    } else if (lowerCase2.contains("waiting to send non-key event because the touched window has not finished")) {
                                        str18 = "non-key event not finished";
                                    } else if (lowerCase2.contains("waiting to send key event because the focused window has not finished")) {
                                        str18 = "key event not finished";
                                    } else {
                                        if (!lowerCase2.contains("window is paused")) {
                                            if (lowerCase2.contains("window’s input channel is not registered")) {
                                                str18 = "input channel not registered";
                                            } else if (lowerCase2.contains("window’s input connection is")) {
                                                str18 = "window being removed";
                                            } else if (lowerCase2.contains("window’s input channel is full")) {
                                                str18 = "input channel is full";
                                            } else if (lowerCase2.contains("is not responding. waited")) {
                                                str18 = "activity is not responding";
                                            }
                                        }
                                        iVar.onFindInputTimeoutType(str22);
                                        str18 = str22;
                                    }
                                    str22 = str18;
                                    iVar.onFindInputTimeoutType(str22);
                                    str18 = str22;
                                }
                                str21 = "Input dispatching timed out";
                            } else {
                                if (lowerCase2.contains("broadcast of intent")) {
                                    if ("null".equalsIgnoreCase(str5)) {
                                        String trim2 = str20.substring(str20.indexOf("{") + 1, str20.indexOf("}")).trim();
                                        try {
                                            String[] split2 = trim2.split(c.a.SEPARATOR);
                                            if (split2.length > 1) {
                                                trim2 = split2[split2.length - 1];
                                            }
                                            iVar.onFindTag(trim2);
                                        } catch (Throwable unused) {
                                        }
                                        str17 = trim2;
                                        str21 = "Broadcast of Intent";
                                    }
                                    str17 = str5;
                                    str21 = "Broadcast of Intent";
                                } else if (lowerCase2.contains("executing service")) {
                                    try {
                                        if ("null".equalsIgnoreCase(str5)) {
                                            String trim3 = str20.substring(str20.indexOf("service ") + 8).trim();
                                            try {
                                                String[] split3 = trim3.split(c.a.SEPARATOR);
                                                if (split3.length > 1) {
                                                    trim3 = split3[split3.length - 1];
                                                }
                                                iVar.onFindTag(trim3);
                                            } catch (Throwable unused2) {
                                            }
                                            str17 = trim3;
                                        }
                                    } catch (Throwable unused3) {
                                    }
                                } else if (lowerCase2.contains("service.startforeground")) {
                                    str21 = "not call Service.startForeground";
                                } else {
                                    str17 = str5;
                                    str21 = str3;
                                }
                                iVar.onFindReason(str21);
                                if (z) {
                                    i14 = i4;
                                    i13 = i3;
                                    f3 = f;
                                    f4 = f2;
                                    str19 = str4;
                                    c4 = 4;
                                    c3 = 2;
                                    if (c3 >= c4) {
                                    }
                                }
                                trim = str20.trim();
                                if (trim.startsWith("Load:")) {
                                }
                            }
                            str17 = str5;
                            iVar.onFindReason(str21);
                            if (z) {
                            }
                            trim = str20.trim();
                            if (trim.startsWith("Load:")) {
                            }
                        }
                    } else if (c11 != 2) {
                        if (c11 != 3) {
                            str2 = str16;
                        } else {
                            String[] split4 = str20.split("\\s");
                            str2 = str16;
                            if (split4.length >= 2) {
                                if ("CPU".equalsIgnoreCase(split4[0]) && "usage".equalsIgnoreCase(split4[1])) {
                                    i14++;
                                    if (str20.contains("ago")) {
                                        z2 = true;
                                    } else if (str20.contains("later")) {
                                        z2 = false;
                                    }
                                    if (split4.length >= 6 && split4[3].contains("ms") && split4[5].contains("ms")) {
                                        try {
                                            i12 = Integer.valueOf(split4[3].replace("ms", "")).intValue();
                                            i13 = Math.abs(Integer.valueOf(split4[5].replace("ms", "")).intValue() - i12);
                                        } catch (Throwable unused4) {
                                            i12 = 0;
                                            i13 = 0;
                                        }
                                    } else {
                                        i12 = 0;
                                    }
                                    if (split4.length >= 12 && split4[7].contains("(") && split4[11].contains(")") && anrTimeFromAnrinfo == 0) {
                                        try {
                                            long time = com.bytedance.crash.util.e.getDateMsInstance().parse(split4[7].substring(1, split4[7].length()) + " " + split4[8]).getTime();
                                            anrTimeFromAnrinfo = time;
                                            if (z2) {
                                                anrTimeFromAnrinfo = time + i12;
                                            } else {
                                                anrTimeFromAnrinfo = time - i12;
                                            }
                                        } catch (Throwable unused5) {
                                            anrTimeFromAnrinfo = 0L;
                                        }
                                    }
                                    c3 = c11;
                                    i = i15;
                                    strArr = split;
                                    i2 = length;
                                    str3 = str15;
                                    f3 = f;
                                    f4 = f2;
                                    c4 = 4;
                                    if (c3 >= c4) {
                                        iVar.endFindAnrInfo();
                                    }
                                    c11 = c3;
                                } else {
                                    boolean equalsIgnoreCase = split4[1].equalsIgnoreCase("TOTAL:");
                                    boolean z3 = (equalsIgnoreCase || str20.charAt(2) == ' ') ? false : true;
                                    String str23 = str17;
                                    int i16 = 0;
                                    while (true) {
                                        i5 = i14;
                                        str6 = "%";
                                        if (!split4[i16].contains("%") && (i16 = i16 + 1) < split4.length) {
                                            i14 = i5;
                                        }
                                    }
                                    int i17 = i16 + 1;
                                    if (i17 >= split4.length) {
                                        strArr = split;
                                        i2 = length;
                                        str3 = str15;
                                        str5 = str23;
                                        i3 = i13;
                                        i = i15;
                                        String str24 = str19;
                                        c2 = c11;
                                        i4 = i5;
                                        str4 = str24;
                                    } else {
                                        if (equalsIgnoreCase) {
                                            str8 = "TOTAL";
                                            c7 = c11;
                                            i6 = i15;
                                            str9 = str2;
                                            str7 = null;
                                        } else {
                                            c7 = c11;
                                            i6 = i15;
                                            String[] split5 = split4[i17].substring(0, split4[i17].length() - 1).split(c.a.SEPARATOR);
                                            if (split5.length <= 1) {
                                                y.e(NotificationCompat.CATEGORY_ERROR, "err cmdLine: " + str20);
                                                strArr = split;
                                                i2 = length;
                                                str3 = str15;
                                                str5 = str23;
                                                i4 = i5;
                                                i = i6;
                                                i3 = i13;
                                                str4 = str19;
                                                c2 = c7;
                                            } else {
                                                str7 = split5[0];
                                                str8 = split5[1];
                                                str9 = z3 ? str8 : str2;
                                            }
                                        }
                                        strArr = split;
                                        int i18 = i17 + 1;
                                        float f5 = -1.0f;
                                        float f6 = -1.0f;
                                        float f7 = -1.0f;
                                        float f8 = -1.0f;
                                        float f9 = -1.0f;
                                        while (i18 < split4.length && split4[i18].endsWith(str6)) {
                                            int i19 = i18 + 1;
                                            String str25 = str6;
                                            if (i19 < split4.length) {
                                                try {
                                                    i11 = length;
                                                    str14 = str15;
                                                    try {
                                                        float floatValue = Float.valueOf(split4[i18].substring(0, split4[i18].length() - 1)).floatValue();
                                                        String lowerCase3 = split4[i19].toLowerCase();
                                                        switch (lowerCase3.hashCode()) {
                                                            case -2035663874:
                                                                if (lowerCase3.equals("softirq")) {
                                                                    c10 = 4;
                                                                    if (c10 != 0) {
                                                                        if (c10 != 1) {
                                                                            if (c10 != 2) {
                                                                                if (c10 != 3) {
                                                                                    if (c10 != 4) {
                                                                                        break;
                                                                                    } else {
                                                                                        f8 = floatValue;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    f7 = floatValue;
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                f5 = floatValue;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            f9 = floatValue;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        f6 = floatValue;
                                                                        break;
                                                                    }
                                                                }
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                            case -1182753893:
                                                                if (lowerCase3.equals("iowait")) {
                                                                    c10 = 2;
                                                                    if (c10 != 0) {
                                                                    }
                                                                }
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                                break;
                                                            case -1134867395:
                                                                if (lowerCase3.equals("kernel")) {
                                                                    c10 = 1;
                                                                    if (c10 != 0) {
                                                                    }
                                                                }
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                                break;
                                                            case 104552:
                                                                if (lowerCase3.equals("irq")) {
                                                                    c10 = 3;
                                                                    if (c10 != 0) {
                                                                    }
                                                                }
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                                break;
                                                            case 3599307:
                                                                if (lowerCase3.equals("user")) {
                                                                    c10 = 0;
                                                                    if (c10 != 0) {
                                                                    }
                                                                }
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                                break;
                                                            default:
                                                                c10 = 65535;
                                                                if (c10 != 0) {
                                                                }
                                                                break;
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                } catch (Throwable unused7) {
                                                    i11 = length;
                                                    str14 = str15;
                                                }
                                                i18 += 3;
                                                str6 = str25;
                                                str15 = str14;
                                                length = i11;
                                            }
                                        }
                                        i2 = length;
                                        str3 = str15;
                                        while (i18 < split4.length && (i10 = i18 + 1) < split4.length) {
                                            try {
                                                lowerCase = split4[i10].toLowerCase();
                                                hashCode = lowerCase.hashCode();
                                            } catch (Throwable unused8) {
                                            }
                                            if (hashCode != 103658937) {
                                                if (hashCode == 103901109 && lowerCase.equals("minor")) {
                                                    c9 = 0;
                                                    if (c9 == 0) {
                                                        if (c9 == 1) {
                                                            try {
                                                                float longValue = (float) Long.valueOf(split4[i18]).longValue();
                                                                str13 = str19;
                                                                try {
                                                                    if (str13.equals(str9)) {
                                                                        f2 = longValue;
                                                                    }
                                                                } catch (Throwable unused9) {
                                                                }
                                                            } catch (Throwable unused10) {
                                                                str13 = str19;
                                                            }
                                                            strArr2 = split4;
                                                        }
                                                        strArr2 = split4;
                                                        str13 = str19;
                                                    } else {
                                                        str13 = str19;
                                                        strArr2 = split4;
                                                        try {
                                                            float longValue2 = (float) Long.valueOf(split4[i18]).longValue();
                                                            if (str13.equals(str9)) {
                                                                f = longValue2;
                                                            }
                                                        } catch (Throwable unused11) {
                                                        }
                                                    }
                                                    split4 = strArr2;
                                                    i18 = i10;
                                                    str19 = str13;
                                                }
                                                c9 = 65535;
                                                if (c9 == 0) {
                                                }
                                                split4 = strArr2;
                                                i18 = i10;
                                                str19 = str13;
                                            } else {
                                                if (lowerCase.equals("major")) {
                                                    c9 = 1;
                                                    if (c9 == 0) {
                                                    }
                                                    split4 = strArr2;
                                                    i18 = i10;
                                                    str19 = str13;
                                                }
                                                c9 = 65535;
                                                if (c9 == 0) {
                                                }
                                                split4 = strArr2;
                                                i18 = i10;
                                                str19 = str13;
                                            }
                                        }
                                        String str26 = str19;
                                        if (equalsIgnoreCase) {
                                            if (z2) {
                                                float f10 = f6;
                                                i7 = i13;
                                                str10 = str23;
                                                i9 = i5;
                                                c8 = c7;
                                                i = i6;
                                                str11 = str9;
                                                str12 = str26;
                                                iVar.onFindCpuTotalAgo(f10, f9, f5, f7, f8, f, f2, i13);
                                            } else {
                                                i7 = i13;
                                                str10 = str23;
                                                c8 = c7;
                                                i = i6;
                                                float f11 = f9;
                                                str11 = str9;
                                                str12 = str26;
                                                if (i5 == 1) {
                                                    i9 = i5;
                                                    iVar.onFindCpuTotalLater(f6, f11, f5, f7, f8, f, f2, i7);
                                                } else if (i5 == 2) {
                                                    i9 = i5;
                                                    iVar.onFindCpuTotalLater2(f6, f11, f5, f7, f8, f, f2, i7);
                                                } else {
                                                    i8 = i5;
                                                }
                                            }
                                            i8 = i9;
                                        } else {
                                            i7 = i13;
                                            str10 = str23;
                                            i8 = i5;
                                            c8 = c7;
                                            i = i6;
                                            float f12 = f9;
                                            str11 = str9;
                                            str12 = str26;
                                            if (z2) {
                                                iVar.onFindCpuAgo(str7, str8, f6, f12);
                                            } else if (i8 == 1) {
                                                if (z3) {
                                                    iVar.onFindCpuProcessLater(str7, str8, f6, f12);
                                                } else {
                                                    iVar.onFindCpuThreadLater(str7, str11, str8, f6, f12);
                                                }
                                            } else if (i8 == 2) {
                                                if (z3) {
                                                    iVar.onFindCpuProcessLater2(str7, str8, f6, f12);
                                                } else {
                                                    iVar.onFindCpuThreadLater2(str7, str11, str8, f6, f12);
                                                }
                                            }
                                        }
                                        i14 = i8;
                                        i13 = i7;
                                        str17 = str10;
                                        c3 = c8;
                                        f3 = f;
                                        f4 = f2;
                                        str19 = str12;
                                        str2 = str11;
                                    }
                                    i14 = i4;
                                    i13 = i3;
                                    str17 = str5;
                                    c3 = c2;
                                    f3 = f;
                                    f4 = f2;
                                    str19 = str4;
                                }
                            }
                        }
                        i = i15;
                        strArr = split;
                        i2 = length;
                        str3 = str15;
                        str4 = str19;
                        i3 = i13;
                        str5 = str17;
                        c2 = c11;
                        i4 = i14;
                        i14 = i4;
                        i13 = i3;
                        str17 = str5;
                        c3 = c2;
                        f3 = f;
                        f4 = f2;
                        str19 = str4;
                    } else {
                        str2 = str16;
                        i = i15;
                        strArr = split;
                        i2 = length;
                        str3 = str15;
                        str4 = str19;
                        c5 = 1;
                        c6 = 0;
                        i3 = i13;
                        c2 = c11;
                        i4 = i14;
                        trim = str20.trim();
                        if (trim.startsWith("Load:")) {
                            String[] split6 = trim.replace("Load:", "").trim().split(c.a.SEPARATOR);
                            if (3 == split6.length) {
                                for (int i20 = 0; i20 < split6.length; i20++) {
                                    fArr[i20] = Float.valueOf(split6[i20]).floatValue();
                                }
                                iVar.onFindLoad(fArr[c6], fArr[c5], fArr[2]);
                            }
                            i14 = i4;
                            i13 = i3;
                            f3 = f;
                            f4 = f2;
                            str19 = str4;
                            c4 = 4;
                            c3 = 3;
                            if (c3 >= c4) {
                            }
                        } else {
                            i14 = i4;
                            i13 = i3;
                            c3 = c2;
                            f3 = f;
                            f4 = f2;
                            str19 = str4;
                        }
                    }
                } else {
                    f = f3;
                    f2 = f4;
                    str2 = str16;
                    i = i15;
                    strArr = split;
                    i2 = length;
                    str3 = str15;
                    str4 = str19;
                    i3 = i13;
                    str5 = str17;
                    c2 = c11;
                    i4 = i14;
                    String trim4 = str20.trim();
                    if (trim4.startsWith("tag:")) {
                        String trim5 = trim4.replace("tag:", "").trim();
                        iVar.onFindTag(trim5);
                        str17 = trim5;
                        i14 = i4;
                        i13 = i3;
                        f3 = f;
                        f4 = f2;
                        str19 = str4;
                        c4 = 4;
                        c3 = 1;
                    } else {
                        String trim6 = trim4.trim();
                        if (trim6.startsWith("processName:")) {
                            i14 = i4;
                            i13 = i3;
                            str17 = str5;
                            c3 = c2;
                            f4 = f2;
                            c4 = 4;
                            str19 = trim6.replace("processName:", "").trim();
                            f3 = f;
                        }
                        i14 = i4;
                        i13 = i3;
                        str17 = str5;
                        c3 = c2;
                        f3 = f;
                        f4 = f2;
                        str19 = str4;
                    }
                    if (c3 >= c4) {
                    }
                }
                c4 = 4;
                if (c3 >= c4) {
                }
            }
            i15 = i + 1;
            str16 = str2;
            split = strArr;
            str15 = str3;
            length = i2;
        }
        iVar.endFindAnrInfo();
    }

    private static void a(String str) {
        Iterator<ICrashCallback> it = NpthCore.getCallCenter().getANRCrashCallbackMap().iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(CrashType.ANR, str, null);
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
    }

    private boolean e() {
        try {
            if (!com.bytedance.crash.util.b.isMainProcess(this.d) || System.currentTimeMillis() - NpthBus.getAppStartTime() <= 60000) {
                return false;
            }
            String curProcessName = com.bytedance.crash.util.b.getCurProcessName(this.d);
            File file = new File(this.d.getFilesDir(), "test9876" + curProcessName.hashCode());
            if (file.exists()) {
                return false;
            }
            file.getParentFile().mkdirs();
            file.createNewFile();
            f.testAnrInfo("test_once");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
