package com.bytedance.crash.nativecrash;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.IExitReasonCallback;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.anr.k;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.runtime.p;
import com.bytedance.crash.upload.d;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.t;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.bytedance.crash.util.z;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TerminateMonitor.java */
/* loaded from: classes.dex */
public class i {
    public static final String EXIT_INFO_PATH = "exit_info";
    public static final String FILE_APP_START_TIME = "app_start_time";
    public static final String HAS_JAVA_CRASH = "hasJavaCrash";
    public static final String HAS_KILL_INFO = "has_kill_info";
    public static final String HAS_NATIVE_CRASH = "hasNativeCrash";
    public static final String KILL_INFO_PATH = "kill_info";

    /* renamed from: a, reason: collision with root package name */
    static File f1984a = null;

    /* renamed from: b, reason: collision with root package name */
    static File f1985b = null;

    /* renamed from: c, reason: collision with root package name */
    static File f1986c = null;
    private static boolean d = false;
    private static final String e = "pid_tid";
    private static final int f = 5;

    /* renamed from: g, reason: collision with root package name */
    private static final int f1987g = 5;
    private static final int h = 1000;
    private static LinkedList<a> i = null;
    private static t<Integer, a> j = null;
    private static boolean k = false;
    private static boolean l = false;
    private static ConcurrentLinkedQueue<IExitReasonCallback> m = new ConcurrentLinkedQueue<>();
    private static volatile boolean n = false;
    private static boolean o = false;
    private static final Object p = new Object();
    public static final String q = "hashAnrCrash";

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        File file = new File(u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.KILL_HISTORY_DIR);
        f1985b = file;
        file.mkdirs();
        f1986c = new File(f1985b, KILL_INFO_PATH);
        File file2 = new File(f1985b, "proc/" + Process.myPid());
        f1984a = file2;
        file2.mkdirs();
        try {
            m.writeFile(new File(file2, "cmd"), com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()), false);
            m.writeFile(new File(file2, "app_start_time"), String.valueOf(NpthBus.getAppStartTime()), false);
        } catch (IOException e2) {
            y.e(e2);
        } catch (Throwable unused) {
        }
    }

    public static File getProcDir() {
        if (f1984a == null) {
            c();
        }
        return f1984a;
    }

    private static int a(String[] strArr) {
        int killHistoryLimit;
        if (strArr == null || strArr.length == 0 || strArr.length <= (killHistoryLimit = com.bytedance.crash.runtime.b.getKillHistoryLimit(5))) {
            return 0;
        }
        Arrays.sort(strArr);
        for (int i2 = 0; i2 < strArr.length - killHistoryLimit; i2++) {
            m.deleteFile(new File(f1986c, strArr[i2]));
        }
        return strArr.length - killHistoryLimit;
    }

    private static synchronized void d() {
        synchronized (i.class) {
            y.i("start child monitor");
            new Thread(new Runnable() { // from class: com.bytedance.crash.nativecrash.i.1
                @Override // java.lang.Runnable
                public void run() {
                    File file = i.f1985b;
                    file.mkdirs();
                    if (com.bytedance.crash.runtime.b.enableAllWorker()) {
                        i.beWorker();
                        boolean unused = i.o = true;
                    }
                    if ((!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.contains("aries")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.contains("yteDance"))) {
                        if (i.o) {
                            return;
                        }
                        i.beWorker();
                        boolean unused2 = i.o = true;
                        return;
                    }
                    NativeTools.get().terminateMonitorWait(System.currentTimeMillis(), file.getAbsolutePath(), new File(i.f1985b, i.e).getAbsolutePath());
                }
            }, "monitor-terminal").start();
        }
    }

    public static void startMonitor(Context context) {
        if (d) {
            return;
        }
        d = true;
        if (!com.bytedance.crash.runtime.b.disableKillHistory()) {
            c();
            d();
        }
        if (!com.bytedance.crash.anr.e.shouldEnableNewAnr() || com.bytedance.crash.runtime.b.disableKillHistory()) {
            return;
        }
        k.startAnrObserver(f1985b);
    }

    public static long decodeWithCatch(String str, long j2) {
        try {
            return Long.decode(str).longValue();
        } catch (Throwable unused) {
            return j2;
        }
    }

    /* compiled from: TerminateMonitor.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f1992a;

        /* renamed from: b, reason: collision with root package name */
        String f1993b;

        /* renamed from: c, reason: collision with root package name */
        ArrayList<C0084a> f1994c = new ArrayList<>();
        long d;
        long e;
        long f;

        /* renamed from: g, reason: collision with root package name */
        String f1995g;
        String h;
        File i;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: TerminateMonitor.java */
        /* renamed from: com.bytedance.crash.nativecrash.i$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0084a {

            /* renamed from: a, reason: collision with root package name */
            long f1996a;

            /* renamed from: b, reason: collision with root package name */
            long f1997b;

            /* renamed from: c, reason: collision with root package name */
            long f1998c;
            String d;

            private C0084a() {
            }
        }

        a(File file, File file2, long j) {
            this.f1993b = null;
            this.h = null;
            this.f1992a = j;
            this.i = file;
            JSONArray readFileArray = m.readFileArray(file2);
            for (int i = 0; i < readFileArray.length(); i++) {
                String optString = readFileArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    String[] split = optString.split("\\s+");
                    if (split.length == 4) {
                        C0084a c0084a = new C0084a();
                        this.f1994c.add(c0084a);
                        c0084a.f1996a = i.decodeWithCatch(split[0], -1L);
                        c0084a.f1997b = i.decodeWithCatch(split[1], -1L);
                        c0084a.f1998c = i.decodeWithCatch(split[2], -1L);
                        String str = split[3];
                        c0084a.d = str;
                        if (i == 0 || com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext(), str)) {
                            if (com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext(), str)) {
                                this.f1993b = str;
                            }
                            this.d = c0084a.f1996a;
                            this.e = c0084a.f1997b;
                            this.f = c0084a.f1998c;
                            this.f1995g = c0084a.d;
                        }
                    }
                }
            }
            if (file != null) {
                if (new File(file, i.HAS_JAVA_CRASH).exists()) {
                    this.h = "java";
                }
                if (new File(file, i.HAS_NATIVE_CRASH).exists()) {
                    this.h = this.h != null ? this.h + AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE : AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE;
                }
                if (new File(file, i.q).exists()) {
                    this.h = "anr";
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(a aVar, File file, long j2, File file2) {
        com.bytedance.crash.entity.d wrapEnsure = com.bytedance.crash.entity.d.wrapEnsure(new StackTraceElement("A", "a", "a", 1), ae.DIED_PROCESS_STACK, "PROCESS_DIED", "unknown", true, "PROCESS_DIED", "PROCESS_DIED");
        wrapEnsure.put("crash_time", Long.valueOf(j2));
        wrapEnsure.put("timestamp", Long.valueOf(j2));
        wrapEnsure.put("process_name", aVar.f1995g);
        wrapEnsure.put("app_start_time", Long.valueOf(aVar.e));
        wrapEnsure.put("last_alive_time", Long.valueOf(aVar.f));
        wrapEnsure.put("pid", Long.valueOf(aVar.d));
        StringBuilder sb = new StringBuilder();
        Iterator<a.C0084a> it = aVar.f1994c.iterator();
        while (it.hasNext()) {
            a.C0084a next = it.next();
            sb.append("pid:");
            sb.append(next.f1996a);
            sb.append(" alive_time:");
            sb.append(j2 - next.f1997b);
            sb.append(" process:");
            sb.append(next.d);
            sb.append(" last_alive_time:");
            sb.append(j2 - next.f1998c);
            sb.append('\n');
            String oneExitInfoStr = c.getOneExitInfoStr((int) next.f1996a, j2);
            if (oneExitInfoStr != null) {
                com.bytedance.crash.util.c.filterExitReason(oneExitInfoStr, wrapEnsure.getJson());
                sb.append("exitInfo:\n");
                sb.append(oneExitInfoStr);
                sb.append("\n");
            }
        }
        try {
            JSONArray readFileArray = m.readFileArray(new File(file, u.CRASH_LOGCAT_FILE));
            wrapEnsure.put(com.bytedance.crash.entity.b.LOGCAT, readFileArray);
            if (!q.isEmpty(readFileArray) && readFileArray.length() > 10) {
                wrapEnsure.addFilter(z.HAS_LOGCAT, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            }
        } catch (Throwable unused) {
        }
        String str = null;
        if (file2 != null) {
            try {
                str = m.readFile(new File(file2, p.PROC_HISTORY_PATH));
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            try {
                File processTrackFile = p.processTrackFile(aVar.f1995g, aVar.f1992a);
                long length = processTrackFile.length();
                str = m.readFile(processTrackFile, length > 30720 ? length - 30720 : -1L);
            } catch (Throwable unused3) {
            }
        }
        wrapEnsure.addCustom(com.bytedance.crash.entity.b.ACTIVITY_TRACK, str);
        if (!com.bytedance.crash.runtime.b.disableKillHistoryWithAlog()) {
            com.bytedance.crash.alog.a.uploadAlog(com.bytedance.crash.alog.a.getInstance().collectAlog(j2, aVar.f1993b), aVar.f1993b);
            wrapEnsure.addFilter("may_has_alog", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        }
        y.e("terminateMonitor", "upload " + ((Object) sb));
        wrapEnsure.addCustom("died_processes", sb.toString());
        try {
            com.bytedance.crash.upload.j.a(wrapEnsure, com.bytedance.crash.entity.c.DEFAULT_TOKEN, j2, file);
        } catch (Throwable unused4) {
        }
        m.deleteFile(file);
    }

    public static void forceUploadAll() {
        uploadAll(true);
    }

    private static a a(long j2, File file, String str) {
        try {
            long longValue = Long.decode(str).longValue();
            if (j2 - longValue < 1000) {
                return null;
            }
            try {
                return new a(file, new File(file, "info.txt"), longValue);
            } catch (Throwable unused) {
                m.deleteFile(file);
                return null;
            }
        } catch (Throwable unused2) {
            m.deleteFile(file);
            return null;
        }
    }

    private static LinkedList<a> e() {
        LinkedList<a> linkedList = i;
        if (linkedList != null) {
            return linkedList;
        }
        i = new LinkedList<>();
        j = new t<>();
        long currentTimeMillis = System.currentTimeMillis();
        File file = f1986c;
        if (!file.exists()) {
            return i;
        }
        String[] list = file.list();
        if (list == null || list.length == 0) {
            return i;
        }
        Arrays.sort(list);
        int a2 = a(list);
        for (int i2 = a2; i2 < list.length && i2 < a2 + 5; i2++) {
            String str = list[i2];
            File file2 = new File(file, str);
            a a3 = a(currentTimeMillis, file2, str);
            if (a3 == null) {
                m.deleteFile(file2);
            } else {
                i.add(a3);
                Iterator<a.C0084a> it = a3.f1994c.iterator();
                while (it.hasNext()) {
                    j.add(Integer.valueOf((int) it.next().f1996a), a3);
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File a(ApplicationExitInfo applicationExitInfo) {
        List list = (List) j.get(Integer.valueOf(applicationExitInfo.getPid()));
        if (list == null || list.isEmpty()) {
            File file = new File(f1986c, String.valueOf(applicationExitInfo.getTimestamp()));
            file.mkdirs();
            try {
                m.writeFile(new File(file, "info.txt"), applicationExitInfo.getPid() + " 0 0 " + applicationExitInfo.getProcessName(), false);
            } catch (IOException e2) {
                y.w(e2);
            }
            a a2 = a(System.currentTimeMillis(), file, file.getName());
            j.add(Integer.valueOf(applicationExitInfo.getPid()), a2);
            i.add(a2);
            return file;
        }
        return ((a) list.get(0)).i;
    }

    public static void uploadAll(final boolean z) {
        if (NpthCore.isStopUpload() || NpthCore.isStopEnsure()) {
            return;
        }
        if (!k || z) {
            k = true;
            final LinkedList<a> e2 = e();
            c.a();
            n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.nativecrash.i.2
                @Override // java.lang.Runnable
                public void run() {
                    i.c();
                    System.currentTimeMillis();
                    if (com.bytedance.crash.runtime.b.enableKillHistoryErr() || z) {
                        Iterator it = e2.iterator();
                        while (it.hasNext()) {
                            a aVar = (a) it.next();
                            i.b(aVar, aVar.i, aVar.f1992a, null);
                        }
                    }
                }
            });
        }
    }

    public static void beWorker() {
        if (l) {
            return;
        }
        l = true;
        if (!com.bytedance.crash.anr.e.shouldEnableNewAnr() || NpthBus.c()) {
            return;
        }
        k.startAnrInfoMonitor(f1985b);
    }

    private static void a(int i2, File file, a aVar, File file2) {
        HashMap hashMap = new HashMap();
        final String str = "-" + i2;
        com.bytedance.crash.upload.d.scanJavaCrashlog(hashMap, new FilenameFilter() { // from class: com.bytedance.crash.nativecrash.i.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file3, String str2) {
                return str2.contains(str);
            }
        });
        com.bytedance.crash.upload.d.scanNativeCrashlog(hashMap, new FilenameFilter() { // from class: com.bytedance.crash.nativecrash.i.4
            @Override // java.io.FilenameFilter
            public boolean accept(File file3, String str2) {
                return str2.contains(str);
            }
        });
        for (d.b bVar : hashMap.values()) {
            if (bVar.mPid == i2) {
                if (!bVar.mJavaCrashFiles.isEmpty()) {
                    m.tryCreateNewFile(new File(file, HAS_JAVA_CRASH));
                    if (aVar != null) {
                        m.tryCreateNewFile(new File(file2.getParent(), HAS_JAVA_CRASH));
                        Iterator<d.a> it = bVar.mJavaCrashFiles.iterator();
                        while (it.hasNext()) {
                            try {
                                m.writeFile(new File(it.next().mCrashFile, "has_kill_info"), file2.getParentFile().getAbsolutePath(), false);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                if (bVar.mNativeCrashFile.isEmpty()) {
                    return;
                }
                m.tryCreateNewFile(new File(file, HAS_NATIVE_CRASH));
                if (aVar != null) {
                    m.tryCreateNewFile(new File(file2.getParent(), HAS_NATIVE_CRASH));
                    Iterator<d.a> it2 = bVar.mNativeCrashFile.iterator();
                    while (it2.hasNext()) {
                        try {
                            m.writeFile(new File(it2.next().mCrashFile, "has_kill_info"), file2.getParentFile().getAbsolutePath(), false);
                        } catch (Throwable unused2) {
                        }
                    }
                    return;
                }
                return;
            }
        }
    }

    private static long a(File file) {
        try {
            return decodeWithCatch(m.readFile(new File(file, "app_start_time")), System.currentTimeMillis());
        } catch (IOException unused) {
            return System.currentTimeMillis();
        }
    }

    public static void registerExitReasonCallback(IExitReasonCallback iExitReasonCallback) {
        m.add(iExitReasonCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(ApplicationExitInfo applicationExitInfo) {
        try {
            Iterator<IExitReasonCallback> it = m.iterator();
            while (it.hasNext()) {
                try {
                    it.next().findOneExitReason(applicationExitInfo);
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(int i2, String str) {
        a aVar;
        Throwable th;
        y.i("TermianteMonitor", "process one died " + i2);
        File file = new File(f1985b, "proc/" + i2);
        long currentTimeMillis = System.currentTimeMillis();
        long a2 = a(file);
        a aVar2 = null;
        File file2 = str == null ? null : new File(str);
        if (str != null) {
            try {
                aVar = new a(null, file2, currentTimeMillis);
                try {
                    m.tryCreateNewFile(new File(file, "has_kill_info"));
                } catch (Throwable th2) {
                    th = th2;
                    y.w(th);
                    aVar2 = aVar;
                    a(i2, file, aVar2, file2);
                    boolean a3 = k.a(file);
                    p.addPidFile(file, a2);
                    if (str != null) {
                        b(aVar2, file2.getParentFile(), currentTimeMillis, file);
                    }
                    m.deleteFile(file);
                    return a3;
                }
            } catch (Throwable th3) {
                aVar = null;
                th = th3;
            }
            aVar2 = aVar;
        }
        a(i2, file, aVar2, file2);
        boolean a32 = k.a(file);
        p.addPidFile(file, a2);
        if (str != null && aVar2 != null && com.bytedance.crash.runtime.b.enableKillHistoryErr()) {
            b(aVar2, file2.getParentFile(), currentTimeMillis, file);
        }
        m.deleteFile(file);
        return a32;
    }

    private static File[] f() {
        return new File(f1985b, "proc/").listFiles();
    }

    public static boolean g() {
        if (n) {
            return false;
        }
        synchronized (p) {
            if (n) {
                return false;
            }
            n = true;
            y.i("TermianteMonitor", "processStart try clear all");
            File[] f2 = f();
            if (f2 == null) {
                return false;
            }
            boolean z = false;
            for (File file : f2) {
                long decodeWithCatch = decodeWithCatch(file.getName(), -1L);
                if (decodeWithCatch != -1 && decodeWithCatch != Process.myPid()) {
                    int i2 = (int) decodeWithCatch;
                    if (!NativeTools.get().pidExists(i2)) {
                        z |= a(i2, null);
                    }
                }
            }
            return z;
        }
    }

    public static boolean isWorker() {
        return l;
    }

    public static boolean isAllWorker() {
        return o;
    }

    public static JSONArray getAlivePids() {
        File[] f2 = f();
        if (f2 == null || f2.length == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (File file : f2) {
            long decodeWithCatch = decodeWithCatch(file.getName(), -1L);
            if (decodeWithCatch >= 0 && NativeTools.get().pidExists((int) decodeWithCatch)) {
                JSONObject jSONObject = new JSONObject();
                q.jsonPutWithCatch(jSONObject, "pid", Long.valueOf(decodeWithCatch));
                q.jsonPutWithCatch(jSONObject, "start_time", Long.valueOf(a(file)));
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static m.b getPidsFiles(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        g();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject != null) {
                int optInt = optJSONObject.optInt("pid");
                long optLong = optJSONObject.optLong("start_time");
                if (optInt > 0 && optLong > 0) {
                    File findPidFile = p.findPidFile(optInt, optLong);
                    if (findPidFile == null) {
                        findPidFile = new File(f1985b, "proc/" + optInt);
                        if (!findPidFile.exists()) {
                            findPidFile = null;
                        }
                    }
                    if (findPidFile != null) {
                        arrayList.add(findPidFile);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        File[] fileArr = new File[arrayList.size()];
        arrayList.toArray(fileArr);
        return new m.b(fileArr, false);
    }
}
