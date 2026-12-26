package com.bytedance.crash.upload;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.crash.CrashCallbackEx;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBuildConfig;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.nativecrash.g;
import com.bytedance.crash.runtime.o;
import com.bytedance.crash.upload.CrashUploadHandler;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ab;
import com.bytedance.crash.util.af;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.x;
import com.bytedance.crash.util.y;
import com.bytedance.crash.util.z;
import com.facebook.internal.ServerProtocol;
import com.ss.android.common.applog.EventVerify;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CrashFileCollector.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    private static volatile d f2127c = null;
    private static final int f = 0;

    /* renamed from: g, reason: collision with root package name */
    private static final String f2128g = "upload_crash_crash";
    private static File m;

    /* renamed from: b, reason: collision with root package name */
    private final Context f2130b;
    private HashMap<String, b> h;
    private volatile boolean i;
    private boolean n;
    private final List<File> d = new ArrayList();
    private int e = -1;

    /* renamed from: a, reason: collision with root package name */
    private int f2129a = 0;
    private final Runnable j = new Runnable() { // from class: com.bytedance.crash.upload.d.1
        @Override // java.lang.Runnable
        public void run() {
            d.this.d();
        }
    };
    private final Runnable k = new Runnable() { // from class: com.bytedance.crash.upload.d.2
        @Override // java.lang.Runnable
        public void run() {
            d.this.b();
        }
    };
    private final Runnable l = new Runnable() { // from class: com.bytedance.crash.upload.d.3

        /* renamed from: b, reason: collision with root package name */
        private int f2134b = 100;

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.crash.alog.a.getInstance().isInit() && x.isNetworkAvailable(d.this.f2130b)) {
                for (b bVar : d.this.h.values()) {
                    bVar.b();
                    d.this.a(bVar);
                }
                d.this.h = null;
                return;
            }
            int i = this.f2134b - 1;
            this.f2134b = i;
            if (i > 0) {
                com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(this, 1000L);
            }
        }
    };

    private d(Context context) {
        this.f2130b = context;
    }

    public static d getInst() {
        if (f2127c == null) {
            synchronized (d.class) {
                if (f2127c == null) {
                    f2127c = new d(NpthBus.getApplicationContext());
                }
            }
        }
        return f2127c;
    }

    /* compiled from: CrashFileCollector.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f2138a;

        /* renamed from: b, reason: collision with root package name */
        a f2139b;

        /* renamed from: c, reason: collision with root package name */
        a f2140c;
        boolean d;
        int e;

        /* renamed from: g, reason: collision with root package name */
        ArrayList<String> f2141g;
        String h;
        boolean i;
        g.c l;
        String m;
        public int mPid;
        public long mStartTime;
        String q;
        String r;
        public List<a> mJavaCrashFiles = new ArrayList();
        public List<a> mNativeCrashFile = new ArrayList();
        int f = 0;
        boolean j = false;
        boolean k = false;
        Long s = 0L;
        int t = -1;
        long n = 0;
        long o = 0;
        boolean p = false;

        b(String str) {
            this.mStartTime = -1L;
            this.mPid = -1;
            this.f2138a = str;
            String[] split = str.substring(0, str.length() - 1).split("-");
            if (split.length >= 2) {
                try {
                    this.mStartTime = Long.decode(split[1]).longValue();
                } catch (Throwable unused) {
                }
            }
            if (split.length >= 3) {
                try {
                    this.mPid = Integer.decode(split[2]).intValue();
                } catch (Throwable unused2) {
                }
            }
        }

        void a() {
            if (com.bytedance.crash.util.u.getExternalFilePath(NpthBus.getApplicationContext(), this.f2138a).exists()) {
                return;
            }
            this.k = true;
        }

        void b() {
            String valueOf;
            this.j = true;
            if (this.f2141g != null || this.mStartTime == -1 || this.i || this.p) {
                return;
            }
            if ((this.mJavaCrashFiles.isEmpty() && this.mNativeCrashFile.isEmpty()) || this.k) {
                return;
            }
            this.f2141g = new ArrayList<>();
            String str = "null";
            for (a aVar : this.mJavaCrashFiles) {
                if (!aVar.f2137c && !aVar.f) {
                    List<String> collectAlog = com.bytedance.crash.alog.a.getInstance().collectAlog(aVar.f2135a, this.h);
                    if (collectAlog != null) {
                        this.f2141g.addAll(collectAlog);
                    }
                    if (!CrashType.LAUNCH.getName().equals(str)) {
                        str = aVar.mCrashType.getName();
                    }
                }
            }
            for (a aVar2 : this.mNativeCrashFile) {
                if (!aVar2.f2137c && !aVar2.f) {
                    List<String> collectAlog2 = com.bytedance.crash.alog.a.getInstance().collectAlog(aVar2.f2135a, this.h);
                    if (collectAlog2 != null) {
                        this.f2141g.addAll(collectAlog2);
                    }
                    if (!CrashType.LAUNCH.getName().equals(str)) {
                        str = aVar2.mCrashType.getName();
                    }
                }
            }
            if (this.k || this.f2141g.isEmpty() || !this.j) {
                return;
            }
            String uploadAlog = com.bytedance.crash.alog.a.uploadAlog(this.f2141g, this.h);
            String[] strArr = new String[6];
            strArr[0] = "check_result";
            strArr[1] = uploadAlog;
            strArr[2] = "crash_type";
            strArr[3] = str;
            strArr[4] = com.bytedance.crash.entity.b.ALOG_INITED;
            int i = this.f;
            if (i == 0) {
                valueOf = "uncertain";
            } else {
                valueOf = String.valueOf(i == 1);
            }
            strArr[5] = valueOf;
            com.bytedance.crash.runtime.m.reportCategories("alog_check", strArr);
        }

        public void parseNativeFiles() {
            if (this.f2138a.startsWith("anr")) {
                return;
            }
            g.c parseAll = com.bytedance.crash.nativecrash.g.parseAll(this.f2138a, this.mNativeCrashFile.isEmpty() ? null : this.mNativeCrashFile.get(0).mCrashFile.getAbsolutePath());
            this.l = parseAll;
            this.e = parseAll.mLeakThreadCount;
        }

        public void parseExternalFiles() {
            if (this.f2138a.startsWith("anr")) {
                return;
            }
            com.bytedance.crash.runtime.f.onUpload(com.bytedance.crash.util.u.getExternalFilePath(NpthBus.getApplicationContext(), this.f2138a));
        }

        public void filterBody(JSONObject jSONObject) {
            g.c cVar = this.l;
            if (cVar == null) {
                return;
            }
            cVar.filterCrashBody(jSONObject);
        }
    }

    /* compiled from: CrashFileCollector.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f2135a;

        /* renamed from: b, reason: collision with root package name */
        long f2136b;

        /* renamed from: c, reason: collision with root package name */
        boolean f2137c;
        String d;
        boolean e;
        boolean f;
        public File mCrashFile;
        public CrashType mCrashType;

        a(File file, CrashType crashType) {
            this.f2135a = -1L;
            this.f2136b = -1L;
            this.f2137c = false;
            this.e = false;
            this.f = false;
            this.mCrashFile = file;
            this.mCrashType = crashType;
            this.d = file.getName();
            this.f = com.bytedance.crash.util.m.d(this.mCrashFile);
        }

        a(File file, long j, CrashType crashType) {
            this.f2135a = -1L;
            this.f2136b = -1L;
            this.f2137c = false;
            this.e = false;
            this.f = false;
            this.mCrashFile = file;
            this.f2135a = j;
            this.mCrashType = crashType;
            this.d = file.getName();
            this.f = com.bytedance.crash.util.m.d(this.mCrashFile);
        }
    }

    public void collect(boolean z) {
        a();
        i();
        if (NpthCore.isStopUpload()) {
            return;
        }
        if (z) {
            h();
            g();
            a(true);
            return;
        }
        a(false);
    }

    private static void a(File file, int i) {
        String[] list = file.list();
        if (list == null || list.length <= i) {
            return;
        }
        try {
            Arrays.sort(list);
            int i2 = 0;
            for (String str : list) {
                i2++;
                if (i2 > i) {
                    com.bytedance.crash.util.m.deleteFile(new File(file, str));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void doCleanFirst() {
        a(com.bytedance.crash.util.u.getExternalFileDir(this.f2130b), 10);
        a(com.bytedance.crash.util.u.getJavaCrashLogPath(this.f2130b), 10);
        a(com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b), 10);
    }

    private void a() {
        if (this.h != null) {
            return;
        }
        HashMap<String, b> hashMap = new HashMap<>();
        this.h = hashMap;
        try {
            b(hashMap);
            a(this.h);
            scanJavaCrashlog(this.h);
            c(this.h);
            scanNativeCrashlog(this.h);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    private void h() {
        try {
            com.bytedance.crash.anr.k.a(1);
            NpthCore.GwpAsanUploadReport(com.bytedance.crash.runtime.b.getGwpHookMonitorPath());
            NpthCore.nativeHeapUploadAll();
            com.bytedance.crash.nativecrash.i.uploadAll(false);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        if (this.h.isEmpty()) {
            c();
        } else {
            d();
        }
    }

    public void forceUploadWhenCrash() {
        try {
            if (!this.i && com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())) {
                com.bytedance.crash.runtime.n.getDefaultHandler().post(this.k);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean isUploadEnd() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.i || this.h == null || NpthCore.isStopUpload()) {
            return;
        }
        if (!x.isNetworkAvailable(this.f2130b)) {
            c();
        }
        boolean f2 = f();
        for (b bVar : this.h.values()) {
            bVar.parseNativeFiles();
            bVar.parseExternalFiles();
        }
        this.f2129a = 0;
        com.bytedance.crash.runtime.g gVar = com.bytedance.crash.runtime.g.get();
        Iterator<b> it = this.h.values().iterator();
        while (it.hasNext()) {
            b(it.next(), f2, gVar);
        }
        this.f2129a = 0;
        Iterator<b> it2 = this.h.values().iterator();
        while (it2.hasNext()) {
            a(it2.next(), f2, gVar);
        }
        this.f2129a = 0;
        gVar.writeCrashTimesFile();
        c();
        this.l.run();
    }

    private void c() {
        this.i = true;
        NativeImpl.setUploadEnd();
        CrashUploadHandler.afterUploadEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.i || NpthCore.isStopUpload()) {
            return;
        }
        if (x.isNetworkAvailable(this.f2130b)) {
            b();
        } else {
            com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(this.j, 5000L);
        }
    }

    private void i() {
        if (this.n || this.h == null) {
            return;
        }
        List<CrashCallbackEx> a2 = NpthCore.getCallCenter().a(CrashType.NATIVE);
        if (a2 != null && a2.size() > 0) {
            for (b bVar : this.h.values()) {
                if (bVar != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    c(bVar);
                    bVar.o = SystemClock.uptimeMillis() - uptimeMillis;
                }
            }
        }
        List<CrashCallbackEx> a3 = NpthCore.getCallCenter().a(CrashType.LAUNCH);
        List<CrashCallbackEx> a4 = NpthCore.getCallCenter().a(CrashType.JAVA);
        if ((a3 != null && a3.size() > 0) || (a4 != null && a4.size() > 0)) {
            for (b bVar2 : this.h.values()) {
                if (bVar2 != null) {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    b(bVar2);
                    bVar2.n = SystemClock.uptimeMillis() - uptimeMillis2;
                }
            }
        }
        this.n = true;
    }

    private void a(HashMap<String, b> hashMap) {
        File[] listFiles = new File(com.bytedance.crash.util.u.getExternalFileDir(this.f2130b), com.bytedance.crash.util.u.CORE_DUMP_LOG_DIR).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                if (!file.isDirectory()) {
                    com.bytedance.crash.util.m.deleteFile(file);
                } else if (file.getName().endsWith(NpthBus.UUID_SUFIX_3_1_3)) {
                    String name = file.getName();
                    if (hashMap.get(name) == null) {
                        hashMap.put(name, new b(name));
                    }
                } else {
                    com.bytedance.crash.util.m.deleteFile(file);
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                com.bytedance.crash.util.m.deleteFile(file);
            }
        }
    }

    private void b(HashMap<String, b> hashMap) {
        File[] listFiles = com.bytedance.crash.util.u.getExternalFileDir(this.f2130b).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                if (!file.getName().equals(com.bytedance.crash.util.u.CORE_DUMP_LOG_DIR)) {
                    if (!file.isDirectory()) {
                        com.bytedance.crash.util.m.deleteFile(file);
                    } else if (file.getName().endsWith(NpthBus.UUID_SUFIX_3_1_3)) {
                        String name = file.getName();
                        if (hashMap.get(name) == null) {
                            hashMap.put(name, new b(name));
                        }
                    } else {
                        com.bytedance.crash.util.m.deleteFile(file);
                    }
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                com.bytedance.crash.util.m.deleteFile(file);
            }
        }
    }

    public static void scanNativeCrashlog(HashMap<String, b> hashMap) {
        scanNativeCrashlog(hashMap, null);
    }

    public static void a(Context context, CrashCallbackEx crashCallbackEx, String[] strArr) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            File[] listFiles = new File(com.bytedance.crash.util.u.getRootDirectory(context), com.bytedance.crash.constants.a.NATIVE_CRASH_LOG_DIR).listFiles();
            y.i("scanNativeCrash begin");
            if (listFiles != null && listFiles.length != 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < listFiles.length && i < 50; i++) {
                    File file = listFiles[i];
                    y.i("dir:" + file.getAbsolutePath());
                    if (file.isDirectory() && !com.bytedance.crash.runtime.g.isDuplicated(file)) {
                        if (file.getName().endsWith(NpthBus.UUID_SUFIX_3_1_3)) {
                            String name = file.getName();
                            if (strArr != null && new HashSet(Arrays.asList(strArr)).contains(name)) {
                                y.i("drop uuid:" + name);
                            } else {
                                y.i("create CrashOneStart uuid:" + name);
                                b bVar = new b(name);
                                arrayList.add(bVar);
                                bVar.mNativeCrashFile.add(new a(file, CrashType.NATIVE));
                            }
                        }
                    }
                    y.i("duplicated");
                }
                int size = arrayList.size();
                b[] bVarArr = new b[size];
                arrayList.toArray(bVarArr);
                Arrays.sort(bVarArr, new Comparator<b>() { // from class: com.bytedance.crash.upload.d.4
                    @Override // java.util.Comparator
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(b bVar2, b bVar3) {
                        if (bVar2.mStartTime > bVar3.mStartTime) {
                            return -1;
                        }
                        return bVar2.mStartTime == bVar3.mStartTime ? 0 : 1;
                    }
                });
                NativeImpl.loadLibrary();
                com.bytedance.crash.nativecrash.e eVar = new com.bytedance.crash.nativecrash.e(context);
                for (int i2 = 0; i2 < size && i2 < 5; i2++) {
                    for (a aVar : bVarArr[i2].mNativeCrashFile) {
                        File file2 = aVar.mCrashFile;
                        y.i("parse CrashInfo dir=" + file2.getAbsolutePath());
                        eVar.setCurrentCrashPath(file2);
                        String crashContent = eVar.getCrashContent();
                        long startTime = eVar.getStartTime();
                        long a2 = eVar.a();
                        String b2 = eVar.b();
                        if (crashCallbackEx != null) {
                            y.i("notifyNativeCrash: begin startTime=" + startTime);
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            crashCallbackEx.a(1, aVar.d, CrashType.NATIVE, startTime, a2, b2, crashContent, null, null);
                            y.i("notifyNativeCrash: end cost=" + (SystemClock.uptimeMillis() - uptimeMillis2));
                        }
                    }
                }
                y.d("scanNativeCrash cost:" + (SystemClock.uptimeMillis() - uptimeMillis) + "ms");
                return;
            }
            y.i("no native crash");
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    public static void scanNativeCrashlog(HashMap<String, b> hashMap, FilenameFilter filenameFilter) {
        File[] listFiles;
        if (filenameFilter == null) {
            listFiles = com.bytedance.crash.util.u.getNativeCrashDirectory(NpthBus.getApplicationContext()).listFiles();
        } else {
            listFiles = com.bytedance.crash.util.u.getNativeCrashDirectory(NpthBus.getApplicationContext()).listFiles(filenameFilter);
        }
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            try {
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                com.bytedance.crash.util.m.deleteFile(file);
            }
            if (file.isDirectory() && !com.bytedance.crash.runtime.g.isDuplicated(file)) {
                if (file.getName().endsWith(NpthBus.UUID_SUFIX_3_1_3)) {
                    String name = file.getName();
                    b bVar = hashMap.get(name);
                    if (bVar == null) {
                        bVar = new b(name);
                        hashMap.put(name, bVar);
                    }
                    bVar.mNativeCrashFile.add(new a(file, CrashType.NATIVE));
                } else {
                    com.bytedance.crash.util.m.deleteFile(file);
                }
            }
            com.bytedance.crash.util.m.deleteFile(file);
        }
    }

    public static void scanJavaCrashlog(HashMap<String, b> hashMap) {
        scanJavaCrashlog(hashMap, null);
    }

    public static void scanJavaCrashlog(HashMap<String, b> hashMap, FilenameFilter filenameFilter) {
        File[] listFiles;
        if (filenameFilter == null) {
            listFiles = com.bytedance.crash.util.u.getJavaCrashLogPath(NpthBus.getApplicationContext()).listFiles();
        } else {
            listFiles = com.bytedance.crash.util.u.getJavaCrashLogPath(NpthBus.getApplicationContext()).listFiles(filenameFilter);
        }
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            try {
                if (com.bytedance.crash.runtime.g.isDuplicated(file)) {
                    com.bytedance.crash.util.m.deleteFile(file);
                } else if (!com.bytedance.crash.util.m.hasLock(file) && !com.bytedance.crash.java.a.getInstance().isCurrentCrash(file.getName())) {
                    if (file.isFile()) {
                        com.bytedance.crash.util.m.deleteFile(file);
                    } else {
                        a(hashMap, file, file.getName());
                    }
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0049, code lost:
    
        if (r0.equals("java") == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(HashMap<String, b> hashMap, File file, String str) {
        boolean z = false;
        if (str.endsWith(NpthBus.UUID_SUFIX_3_1_3)) {
            String[] split = str.split("_");
            if (split.length < 5) {
                com.bytedance.crash.util.m.deleteFile(file);
                return false;
            }
            try {
                long parseLong = Long.parseLong(split[0]);
                long parseLong2 = Long.parseLong(split[4]);
                CrashType crashType = null;
                char c2 = 2;
                String str2 = split[2];
                String str3 = split[1];
                str3.hashCode();
                switch (str3.hashCode()) {
                    case -1109843021:
                        if (str3.equals(EventVerify.TYPE_LAUNCH)) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 96741:
                        if (str3.equals("anr")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3254818:
                        break;
                    case 94683397:
                        if (str3.equals("cjava")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        crashType = CrashType.LAUNCH;
                        break;
                    case 1:
                        crashType = CrashType.ANR;
                        break;
                    case 2:
                        crashType = CrashType.JAVA;
                        break;
                    case 3:
                        crashType = CrashType.JAVA;
                        z = true;
                        break;
                }
                b bVar = hashMap.get(str2);
                if (bVar == null) {
                    bVar = new b(str2);
                    hashMap.put(str2, bVar);
                }
                a aVar = new a(file, parseLong, crashType);
                aVar.f2136b = parseLong2;
                aVar.e = z;
                if ((bVar.f2139b == null || bVar.f2139b.f2135a > aVar.f2135a) && crashType != null && crashType != CrashType.ANR && !z && !str.contains("ignore")) {
                    bVar.f2139b = aVar;
                }
                bVar.mJavaCrashFiles.add(aVar);
                return true;
            } catch (Throwable unused) {
                com.bytedance.crash.util.m.deleteFile(file);
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, new RuntimeException("err format crashTime:" + str));
                return false;
            }
        }
        com.bytedance.crash.util.m.deleteFile(file);
        return false;
    }

    private void c(HashMap<String, b> hashMap) {
        com.bytedance.crash.util.m.deleteFile(com.bytedance.crash.util.u.getSimpleCrashPath(this.f2130b));
    }

    private JSONObject a(com.bytedance.crash.nativecrash.e eVar) {
        if (!eVar.isUsable()) {
            eVar.remove();
            return null;
        }
        if (!eVar.checkCrashFilter()) {
            eVar.remove();
            return null;
        }
        return eVar.repackIncompleteNativeCrash();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(b bVar) {
        if (bVar.i || bVar.p) {
            return;
        }
        com.bytedance.crash.util.m.deleteFile(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a));
        com.bytedance.crash.util.m.deleteFile(com.bytedance.crash.util.u.getCoreDumpFile(bVar.f2138a));
    }

    private void a(int i, String str, CrashType crashType, long j, long j2, String str2, String str3) {
        try {
            List<CrashCallbackEx> b2 = NpthCore.getCallCenter().b(crashType);
            if (b2 != null && b2.size() > 0) {
                Iterator<CrashCallbackEx> it = b2.iterator();
                while (it.hasNext()) {
                    it.next().a(1, str, crashType, j, j2, str2, str3, null, null);
                }
            }
            t.a(crashType, i);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008c A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:11:0x0036, B:14:0x004a, B:17:0x0051, B:20:0x005a, B:23:0x0060, B:26:0x0069, B:27:0x007f, B:29:0x008c, B:30:0x0095, B:51:0x00b2, B:34:0x00d0, B:35:0x00de, B:37:0x00e4, B:44:0x010a, B:57:0x0093, B:58:0x006e, B:39:0x00eb), top: B:10:0x0036, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4 A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #0 {all -> 0x0114, blocks: (B:11:0x0036, B:14:0x004a, B:17:0x0051, B:20:0x005a, B:23:0x0060, B:26:0x0069, B:27:0x007f, B:29:0x008c, B:30:0x0095, B:51:0x00b2, B:34:0x00d0, B:35:0x00de, B:37:0x00e4, B:44:0x010a, B:57:0x0093, B:58:0x006e, B:39:0x00eb), top: B:10:0x0036, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093 A[Catch: all -> 0x0114, TryCatch #0 {all -> 0x0114, blocks: (B:11:0x0036, B:14:0x004a, B:17:0x0051, B:20:0x005a, B:23:0x0060, B:26:0x0069, B:27:0x007f, B:29:0x008c, B:30:0x0095, B:51:0x00b2, B:34:0x00d0, B:35:0x00de, B:37:0x00e4, B:44:0x010a, B:57:0x0093, B:58:0x006e, B:39:0x00eb), top: B:10:0x0036, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(b bVar) {
        JSONObject uploadBody;
        String optString;
        String str;
        JSONObject jSONObject;
        ArrayList arrayList;
        if (bVar.mJavaCrashFiles.isEmpty()) {
            y.d("notifyJavaCrashOnStart: mJavaCrashFiles isEmpty mStartUUID=" + bVar.f2138a);
            return;
        }
        for (a aVar : bVar.mJavaCrashFiles) {
            try {
                File file = aVar.mCrashFile;
                CrashType crashType = aVar.mCrashType;
                com.bytedance.crash.entity.g a2 = a(file, crashType, bVar.f2138a, aVar.f2135a, aVar.f2136b);
                if (a2 != null && (uploadBody = a2.getUploadBody()) != null && uploadBody.optJSONObject("header") != null) {
                    if (crashType != CrashType.LAUNCH && !(uploadBody.opt("data") instanceof JSONArray)) {
                        optString = uploadBody.optString("data");
                        JSONObject jSONObject2 = uploadBody;
                        String str2 = optString;
                        if (!TextUtils.isEmpty(bVar.h)) {
                            str = jSONObject2.optString("process_name");
                        } else {
                            str = bVar.h;
                        }
                        String str3 = str;
                        if (NpthBus.getConfigManager().isEngMode()) {
                            jSONObject = null;
                            arrayList = null;
                        } else {
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(aVar.mCrashFile.getAbsolutePath());
                                arrayList2.add(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a).getAbsolutePath());
                                jSONObject = jSONObject2;
                                arrayList = arrayList2;
                            } catch (Throwable th) {
                                th = th;
                                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                            }
                        }
                        for (CrashCallbackEx crashCallbackEx : NpthCore.getCallCenter().a(aVar.mCrashType)) {
                            try {
                                y.d("notifyJavaCrashOnStart: begin");
                                crashCallbackEx.a(1, aVar.d, aVar.mCrashType, aVar.f2136b, aVar.f2135a, str3, str2, jSONObject, arrayList);
                                y.d("notifyJavaCrashOnStart: end");
                            } catch (Throwable th2) {
                                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
                            }
                        }
                    }
                    uploadBody = ((JSONArray) uploadBody.opt("data")).optJSONObject(0);
                    optString = uploadBody.optString("stack");
                    JSONObject jSONObject22 = uploadBody;
                    String str22 = optString;
                    if (!TextUtils.isEmpty(bVar.h)) {
                    }
                    String str32 = str;
                    if (NpthBus.getConfigManager().isEngMode()) {
                    }
                    while (r21.hasNext()) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:28|29|(3:34|35|(8:40|(2:42|(2:175|176)(24:44|45|(1:47)(1:174)|48|49|50|51|52|53|54|55|(1:57)(1:167)|58|(1:60)(1:166)|61|62|63|64|65|(1:67)|68|(2:70|(3:72|(1:74)(1:76)|75))|77|(26:91|92|93|94|(1:158)(24:100|101|102|103|(1:105)|147|148|149|109|110|(2:142|143)(1:112)|113|114|115|116|117|118|(1:120)(1:136)|121|(4:123|(1:125)|126|(3:128|129|130)(1:134))(1:135)|131|132|133|89)|106|(17:108|109|110|(0)(0)|113|114|115|116|117|118|(0)(0)|121|(0)(0)|131|132|133|89)|147|148|149|109|110|(0)(0)|113|114|115|116|117|118|(0)(0)|121|(0)(0)|131|132|133|89)(5:84|(1:86)|87|88|89)))(2:184|185)|177|178|180|181|182|89)(2:186|187))|191|35|(2:37|39)(1:190)|40|(0)(0)|177|178|180|181|182|89) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:91|(2:92|93)|94|(1:158)(24:100|101|102|103|(1:105)|147|148|149|109|110|(2:142|143)(1:112)|113|114|115|116|117|118|(1:120)(1:136)|121|(4:123|(1:125)|126|(3:128|129|130)(1:134))(1:135)|131|132|133|89)|106|(17:108|109|110|(0)(0)|113|114|115|116|117|118|(0)(0)|121|(0)(0)|131|132|133|89)|147|148|149|109|110|(0)(0)|113|114|115|116|117|118|(0)(0)|121|(0)(0)|131|132|133|89) */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x026c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x026d, code lost:
    
        r19 = r11;
        r23 = r23;
        r24 = r17;
        r30 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0261, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0266, code lost:
    
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0268, code lost:
    
        com.bytedance.crash.Ensure.getInstance().ensureNotReachHereForce(r9, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0400, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030a A[Catch: all -> 0x0383, TryCatch #4 {all -> 0x0383, blocks: (B:103:0x022c, B:106:0x0235, B:118:0x02b0, B:121:0x02e8, B:123:0x030a, B:125:0x0310, B:126:0x0313, B:128:0x0319, B:136:0x02db), top: B:102:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0358 A[Catch: all -> 0x0400, TryCatch #0 {all -> 0x0400, blocks: (B:178:0x03d5, B:130:0x0343, B:131:0x036b, B:135:0x0358), top: B:177:0x03d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02db A[Catch: all -> 0x0383, TryCatch #4 {all -> 0x0383, blocks: (B:103:0x022c, B:106:0x0235, B:118:0x02b0, B:121:0x02e8, B:123:0x030a, B:125:0x0310, B:126:0x0313, B:128:0x0319, B:136:0x02db), top: B:102:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0297 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8 A[Catch: all -> 0x0402, TryCatch #3 {all -> 0x0402, blocks: (B:22:0x0065, B:197:0x006b, B:24:0x007b, B:195:0x0081, B:26:0x0085, B:193:0x008d, B:28:0x0091, B:31:0x009a, B:34:0x00a3, B:37:0x00c0, B:187:0x00ce, B:40:0x00d4, B:42:0x00e8, B:45:0x00ff, B:47:0x0115, B:48:0x011c, B:191:0x00ab), top: B:21:0x0065 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(b bVar, boolean z, com.bytedance.crash.runtime.g gVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        a aVar;
        String str8;
        String str9;
        File file;
        CrashType crashType;
        String str10;
        String str11;
        String str12;
        String str13;
        com.bytedance.crash.entity.g a2;
        JSONObject optJSONObject;
        String optString;
        CrashType crashType2;
        File file2;
        boolean z2;
        String str14;
        String str15;
        String str16;
        String name;
        p uploadNativeCrashLog;
        String str17;
        JSONObject jSONObject;
        CrashType crashType3;
        d dVar = this;
        com.bytedance.crash.runtime.g gVar2 = gVar;
        String str18 = com.bytedance.crash.entity.b.UPLOAD_SCENE_START;
        String str19 = com.bytedance.crash.entity.b.UPLOAD_SCENE;
        String str20 = com.bytedance.crash.entity.b.CRASH_THREAD_NAME;
        String str21 = com.bytedance.crash.entity.b.HAS_EXIT_INFO;
        String str22 = "has_kill_info";
        String str23 = EnsureImpl.NPTH_CATCH;
        String str24 = "aid";
        String str25 = "filters";
        if (bVar.mJavaCrashFiles.isEmpty()) {
            return;
        }
        if (bVar.f2140c == null) {
            bVar.f2140c = bVar.f2139b;
        }
        for (a aVar2 : bVar.mJavaCrashFiles) {
            try {
                file = aVar2.mCrashFile;
                crashType = aVar2.mCrashType;
                str = str24;
                String str26 = str25;
                try {
                    str10 = str22;
                    String str27 = str23;
                    try {
                        str6 = str18;
                        aVar = aVar2;
                        str11 = str19;
                        str8 = str26;
                        str12 = str20;
                        str13 = str27;
                        try {
                            a2 = a(file, crashType, bVar.f2138a, aVar2.f2135a, aVar2.f2136b);
                        } catch (Throwable th) {
                            th = th;
                            str4 = str21;
                            str2 = str10;
                            str7 = str11;
                            str3 = str13;
                            str5 = str12;
                            str = str;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str5 = str20;
                        str6 = str18;
                        str7 = str19;
                        str8 = str26;
                        str2 = str10;
                        str3 = str27;
                        aVar = aVar2;
                        str4 = str21;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = str22;
                    str3 = str23;
                    str4 = str21;
                    str5 = str20;
                    str6 = str18;
                    str7 = str19;
                    str8 = str26;
                    aVar = aVar2;
                }
            } catch (Throwable th4) {
                th = th4;
                str = str24;
                str2 = str22;
                str3 = str23;
                str4 = str21;
                str5 = str20;
                str6 = str18;
                str7 = str19;
                aVar = aVar2;
                str8 = str25;
            }
            if (a2 == null) {
                com.bytedance.crash.util.m.deleteFile(file);
            } else {
                JSONObject uploadBody = a2.getUploadBody();
                if (uploadBody == null) {
                    com.bytedance.crash.util.m.deleteFile(file);
                } else {
                    JSONObject optJSONObject2 = uploadBody.optJSONObject("header");
                    if (optJSONObject2 == null) {
                        com.bytedance.crash.util.m.deleteFile(file);
                    } else {
                        if (crashType != CrashType.LAUNCH && !(uploadBody.opt("data") instanceof JSONArray)) {
                            optString = uploadBody.optString("data");
                            optJSONObject = uploadBody;
                            if (gVar2 == null && !gVar2.canUpload(optJSONObject.optString(com.bytedance.crash.entity.b.STACK_MD5, "default"))) {
                                com.bytedance.crash.util.m.deleteFile(file);
                                aVar.f2137c = true;
                            } else {
                                aVar.f2135a = optJSONObject.optLong("crash_time");
                                bVar.h = optJSONObject.optString("process_name");
                                if (aVar.f) {
                                    int i = dVar.f2129a;
                                    if (i >= 5) {
                                        crashType2 = crashType;
                                        str4 = str21;
                                        file2 = file;
                                        str7 = str11;
                                        str3 = str13;
                                        z2 = true;
                                        str2 = str10;
                                        str5 = str12;
                                        str = str;
                                    } else {
                                        dVar.f2129a = i + 1;
                                        bVar.a();
                                        File file3 = new File(file, str10);
                                        m.b bVar2 = null;
                                        String tryReadFile = file3.exists() ? com.bytedance.crash.util.m.tryReadFile(file3) : null;
                                        File file4 = new File(file, str21);
                                        com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, com.bytedance.crash.entity.b.START_UUID, bVar.f2138a);
                                        com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, "leak_threads_count", String.valueOf(bVar.e));
                                        try {
                                            com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str12, optJSONObject.optString(str12, "unknown"));
                                            try {
                                                com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str11, str6);
                                                com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, com.bytedance.crash.entity.b.IS_NO_SPACE, aVar.d.contains("nospace") ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
                                                com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str10, String.valueOf(!TextUtils.isEmpty(tryReadFile)));
                                                com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str21, String.valueOf(file4.exists()));
                                                bVar.filterBody(optJSONObject);
                                                NpthBus.getCallCenter().a(optJSONObject);
                                                str14 = str21;
                                                try {
                                                    String oneExitInfoStr = com.bytedance.crash.nativecrash.c.getOneExitInfoStr(bVar.mPid, aVar.f2135a);
                                                    if (oneExitInfoStr != null) {
                                                        com.bytedance.crash.entity.b.putInJson(optJSONObject, "custom", "exit_info", oneExitInfoStr);
                                                        com.bytedance.crash.util.c.filterExitReason(oneExitInfoStr, optJSONObject);
                                                    }
                                                    if (bVar.f >= 0) {
                                                        String optString2 = optJSONObject.optJSONObject(str8).optString(com.bytedance.crash.entity.b.ALOG_INITED);
                                                        if (!TextUtils.isEmpty(optString2)) {
                                                            bVar.f = ServerProtocol.DIALOG_RETURN_SCOPES_TRUE.equals(optString2) ? 1 : -1;
                                                        }
                                                    }
                                                    a2.getUploadBody().put(str11, str6);
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    str7 = str11;
                                                    str4 = str14;
                                                    str6 = str6;
                                                    str5 = str12;
                                                    str = str;
                                                    str3 = str13;
                                                    str2 = str10;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                str7 = str11;
                                                str4 = str21;
                                                str2 = str10;
                                                str6 = str6;
                                                str5 = str12;
                                                str = str;
                                                str3 = str13;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str4 = str21;
                                            str2 = str10;
                                            str7 = str11;
                                            str = str;
                                            str3 = str13;
                                            str5 = str12;
                                        }
                                        if (crashType == null && (new File(file, file.getName()).exists() || file.getName().split("_").length < 5)) {
                                            if (g.uploadJavaCrashLog(a2.getUploadUrl(), uploadBody.toString()).isSuccess()) {
                                                com.bytedance.crash.util.m.deleteFile(file);
                                            }
                                            str21 = str14;
                                            str18 = str6;
                                            str20 = str12;
                                            str24 = str;
                                            str23 = str13;
                                            str22 = str10;
                                            dVar = this;
                                            gVar2 = gVar;
                                            str19 = str11;
                                            str25 = str8;
                                        } else {
                                            try {
                                                new JSONArray(com.bytedance.crash.util.m.readFile(com.bytedance.crash.entity.c.getAllDataFile(file)));
                                            } catch (Throwable unused) {
                                            }
                                            if (z || bVar.f2140c == null || aVar.e) {
                                                str15 = str11;
                                            } else {
                                                str15 = str11;
                                                try {
                                                    if (bVar.f2140c.f2135a >= aVar.f2135a) {
                                                    }
                                                    str16 = str;
                                                    com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str16, String.valueOf(optJSONObject2.opt(str16)));
                                                    com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, "has_ignore", String.valueOf(aVar.d.contains("ignore")));
                                                    optJSONObject2.put(str16, 2010);
                                                    String str28 = str13;
                                                    com.bytedance.crash.entity.b.putInJson(optJSONObject, "custom", "notify_jc_cost", String.valueOf(bVar.n));
                                                    z.checkUploadJson(uploadBody, com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a));
                                                    if (crashType != null) {
                                                        try {
                                                            name = crashType.getName();
                                                        } catch (Throwable th8) {
                                                            th = th8;
                                                            str3 = str28;
                                                            str4 = str14;
                                                            str6 = str6;
                                                            str5 = str12;
                                                            str2 = str10;
                                                            str7 = str15;
                                                            str = str16;
                                                            str9 = str3;
                                                            Ensure.getInstance().ensureNotReachHereForce(str9, th);
                                                            com.bytedance.crash.util.m.deleteFile(aVar.mCrashFile);
                                                            dVar = this;
                                                            gVar2 = gVar;
                                                            str23 = str9;
                                                            str25 = str8;
                                                            str24 = str;
                                                            str21 = str4;
                                                            str19 = str7;
                                                            str22 = str2;
                                                            str18 = str6;
                                                            str20 = str5;
                                                        }
                                                    } else {
                                                        name = "unknown_java";
                                                    }
                                                    String uploadUrl = a2.getUploadUrl();
                                                    String jSONObject2 = uploadBody.toString();
                                                    m.b[] bVarArr = new m.b[6];
                                                    str13 = str28;
                                                    String str29 = str16;
                                                    bVarArr[0] = new m.b(file, true);
                                                    bVarArr[1] = new m.b(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a), true);
                                                    bVarArr[2] = new m.b(n.getConfigDir(), false);
                                                    if (!TextUtils.isEmpty(tryReadFile)) {
                                                        bVar2 = new m.b(new File(tryReadFile), false);
                                                    }
                                                    bVarArr[3] = bVar2;
                                                    bVarArr[4] = com.bytedance.crash.runtime.p.processTrackFiles(aVar.f2135a);
                                                    bVarArr[5] = com.bytedance.crash.nativecrash.i.getPidsFiles(uploadBody.optJSONArray(com.bytedance.crash.entity.b.ALIVE_PIDS));
                                                    uploadNativeCrashLog = g.uploadNativeCrashLog(name, uploadUrl, jSONObject2, bVarArr);
                                                    if (uploadNativeCrashLog.isSuccess()) {
                                                        if (!com.bytedance.crash.util.m.deleteFile(file)) {
                                                            com.bytedance.crash.runtime.g.markDuplicated(file);
                                                        }
                                                        if (uploadNativeCrashLog.a()) {
                                                            aVar.f = true;
                                                            str7 = str15;
                                                            str4 = str14;
                                                            str17 = str13;
                                                            jSONObject = uploadBody;
                                                            str6 = str6;
                                                            str5 = str12;
                                                            str = str29;
                                                            str2 = str10;
                                                            crashType3 = crashType;
                                                            a(0, aVar.d, crashType, aVar.f2136b, aVar.f2135a, bVar.h, optString);
                                                        } else {
                                                            str4 = str14;
                                                            str6 = str6;
                                                            str5 = str12;
                                                            str = str29;
                                                            str17 = str13;
                                                            str2 = str10;
                                                            str7 = str15;
                                                            jSONObject = uploadBody;
                                                            crashType3 = crashType;
                                                        }
                                                    } else {
                                                        str4 = str14;
                                                        str6 = str6;
                                                        str5 = str12;
                                                        str = str29;
                                                        str17 = str13;
                                                        str2 = str10;
                                                        str7 = str15;
                                                        jSONObject = uploadBody;
                                                        crashType3 = crashType;
                                                        bVar.p = true;
                                                    }
                                                    CrashUploadHandler.afterUploadOne(crashType3, jSONObject);
                                                    str9 = str17;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    str4 = str14;
                                                    str6 = str6;
                                                    str5 = str12;
                                                    str = str;
                                                    str3 = str13;
                                                    str2 = str10;
                                                    str7 = str15;
                                                    str9 = str3;
                                                    Ensure.getInstance().ensureNotReachHereForce(str9, th);
                                                    com.bytedance.crash.util.m.deleteFile(aVar.mCrashFile);
                                                    dVar = this;
                                                    gVar2 = gVar;
                                                    str23 = str9;
                                                    str25 = str8;
                                                    str24 = str;
                                                    str21 = str4;
                                                    str19 = str7;
                                                    str22 = str2;
                                                    str18 = str6;
                                                    str20 = str5;
                                                }
                                                dVar = this;
                                                gVar2 = gVar;
                                                str23 = str9;
                                                str25 = str8;
                                                str24 = str;
                                                str21 = str4;
                                                str19 = str7;
                                                str22 = str2;
                                                str18 = str6;
                                                str20 = str5;
                                            }
                                            if (!aVar.d.contains("ignore")) {
                                                str16 = str;
                                                String str282 = str13;
                                                com.bytedance.crash.entity.b.putInJson(optJSONObject, "custom", "notify_jc_cost", String.valueOf(bVar.n));
                                                z.checkUploadJson(uploadBody, com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a));
                                                if (crashType != null) {
                                                }
                                                String uploadUrl2 = a2.getUploadUrl();
                                                String jSONObject22 = uploadBody.toString();
                                                m.b[] bVarArr2 = new m.b[6];
                                                str13 = str282;
                                                String str292 = str16;
                                                bVarArr2[0] = new m.b(file, true);
                                                bVarArr2[1] = new m.b(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a), true);
                                                bVarArr2[2] = new m.b(n.getConfigDir(), false);
                                                if (!TextUtils.isEmpty(tryReadFile)) {
                                                }
                                                bVarArr2[3] = bVar2;
                                                bVarArr2[4] = com.bytedance.crash.runtime.p.processTrackFiles(aVar.f2135a);
                                                bVarArr2[5] = com.bytedance.crash.nativecrash.i.getPidsFiles(uploadBody.optJSONArray(com.bytedance.crash.entity.b.ALIVE_PIDS));
                                                uploadNativeCrashLog = g.uploadNativeCrashLog(name, uploadUrl2, jSONObject22, bVarArr2);
                                                if (uploadNativeCrashLog.isSuccess()) {
                                                }
                                                CrashUploadHandler.afterUploadOne(crashType3, jSONObject);
                                                str9 = str17;
                                                dVar = this;
                                                gVar2 = gVar;
                                                str23 = str9;
                                                str25 = str8;
                                                str24 = str;
                                                str21 = str4;
                                                str19 = str7;
                                                str22 = str2;
                                                str18 = str6;
                                                str20 = str5;
                                            }
                                            str16 = str;
                                            com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, str16, String.valueOf(optJSONObject2.opt(str16)));
                                            com.bytedance.crash.entity.b.putInJson(optJSONObject, str8, "has_ignore", String.valueOf(aVar.d.contains("ignore")));
                                            optJSONObject2.put(str16, 2010);
                                            String str2822 = str13;
                                            com.bytedance.crash.entity.b.putInJson(optJSONObject, "custom", "notify_jc_cost", String.valueOf(bVar.n));
                                            z.checkUploadJson(uploadBody, com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a));
                                            if (crashType != null) {
                                            }
                                            String uploadUrl22 = a2.getUploadUrl();
                                            String jSONObject222 = uploadBody.toString();
                                            m.b[] bVarArr22 = new m.b[6];
                                            str13 = str2822;
                                            String str2922 = str16;
                                            bVarArr22[0] = new m.b(file, true);
                                            bVarArr22[1] = new m.b(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a), true);
                                            bVarArr22[2] = new m.b(n.getConfigDir(), false);
                                            if (!TextUtils.isEmpty(tryReadFile)) {
                                            }
                                            bVarArr22[3] = bVar2;
                                            bVarArr22[4] = com.bytedance.crash.runtime.p.processTrackFiles(aVar.f2135a);
                                            bVarArr22[5] = com.bytedance.crash.nativecrash.i.getPidsFiles(uploadBody.optJSONArray(com.bytedance.crash.entity.b.ALIVE_PIDS));
                                            uploadNativeCrashLog = g.uploadNativeCrashLog(name, uploadUrl22, jSONObject222, bVarArr22);
                                            if (uploadNativeCrashLog.isSuccess()) {
                                            }
                                            CrashUploadHandler.afterUploadOne(crashType3, jSONObject);
                                            str9 = str17;
                                            dVar = this;
                                            gVar2 = gVar;
                                            str23 = str9;
                                            str25 = str8;
                                            str24 = str;
                                            str21 = str4;
                                            str19 = str7;
                                            str22 = str2;
                                            str18 = str6;
                                            str20 = str5;
                                        }
                                    }
                                } else {
                                    crashType2 = crashType;
                                    str4 = str21;
                                    file2 = file;
                                    str7 = str11;
                                    str3 = str13;
                                    str2 = str10;
                                    str5 = str12;
                                    str = str;
                                    z2 = true;
                                }
                                aVar.f = z2;
                                com.bytedance.crash.util.m.deleteFile(file2);
                                a(1, aVar.d, crashType2, aVar.f2136b, aVar.f2135a, bVar.h, optString);
                                dVar = this;
                                gVar2 = gVar;
                                str25 = str8;
                                str24 = str;
                                str21 = str4;
                                str19 = str7;
                                str22 = str2;
                                str18 = str6;
                                str20 = str5;
                                str23 = str3;
                            }
                        }
                        optJSONObject = ((JSONArray) uploadBody.opt("data")).optJSONObject(0);
                        optString = optJSONObject.optString("stack");
                        if (gVar2 == null) {
                        }
                        aVar.f2135a = optJSONObject.optLong("crash_time");
                        bVar.h = optJSONObject.optString("process_name");
                        if (aVar.f) {
                        }
                        aVar.f = z2;
                        com.bytedance.crash.util.m.deleteFile(file2);
                        a(1, aVar.d, crashType2, aVar.f2136b, aVar.f2135a, bVar.h, optString);
                        dVar = this;
                        gVar2 = gVar;
                        str25 = str8;
                        str24 = str;
                        str21 = str4;
                        str19 = str7;
                        str22 = str2;
                        str18 = str6;
                        str20 = str5;
                        str23 = str3;
                    }
                }
            }
            str22 = str10;
            str25 = str8;
            str20 = str12;
            str18 = str6;
            str19 = str11;
            str24 = str;
            str23 = str13;
        }
    }

    private static boolean a(File file, String str) {
        for (File file2 : file.listFiles()) {
            try {
                if (!file2.isDirectory() && file2.getName().startsWith(str) && file2.length() >= 0) {
                    m = file2.getAbsoluteFile();
                    return true;
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        return false;
    }

    private boolean a(String str) {
        try {
            File npthConfigDirectory = com.bytedance.crash.util.u.getNpthConfigDirectory(NpthBus.getApplicationContext());
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            if (!npthConfigDirectory.exists() || !npthConfigDirectory.isDirectory() || !a(npthConfigDirectory, str)) {
                return false;
            }
            long lastModified = m.lastModified() / 1000;
            if (currentTimeMillis < lastModified || currentTimeMillis - lastModified < 604800) {
                return false;
            }
            if (!"cfgclose".equals(str)) {
                return true;
            }
            com.bytedance.crash.util.m.deleteFile(m);
            return true;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return false;
        }
    }

    private static boolean e() {
        try {
            File gwpAsanLogPath = com.bytedance.crash.util.u.getGwpAsanLogPath(NpthBus.getApplicationContext());
            if (gwpAsanLogPath.exists() && gwpAsanLogPath.isDirectory()) {
                return a(gwpAsanLogPath, "gwpfile");
            }
            return false;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return false;
        }
    }

    private boolean d(b bVar) {
        String str = bVar.q;
        return false;
    }

    private void c(b bVar) {
        JSONObject jSONObject;
        List<String> list;
        if (bVar.mNativeCrashFile.isEmpty()) {
            y.d("notifyNativeCrashOnStart: mNativeCrashFile isEmpty, mStartUUID=" + bVar.f2138a);
            return;
        }
        com.bytedance.crash.nativecrash.e eVar = new com.bytedance.crash.nativecrash.e(this.f2130b);
        for (a aVar : bVar.mNativeCrashFile) {
            File file = aVar.mCrashFile;
            y.d("notifyNativeCrashOnStart: dir=" + file.getAbsolutePath());
            try {
                eVar.setCurrentCrashPath(file);
                String crashContent = eVar.getCrashContent();
                long startTime = eVar.getStartTime();
                long a2 = eVar.a();
                String b2 = eVar.b();
                if (NpthBus.getConfigManager().isEngMode()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar.mCrashFile.getAbsolutePath());
                    arrayList.add(com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, aVar.d).getAbsolutePath());
                    arrayList.add(com.bytedance.crash.util.u.getCoreDumpFile(aVar.d).getAbsolutePath());
                    JSONObject a3 = a(eVar);
                    list = com.bytedance.crash.util.m.a(arrayList);
                    jSONObject = a3;
                } else {
                    jSONObject = null;
                    list = null;
                }
                for (CrashCallbackEx crashCallbackEx : NpthCore.getCallCenter().a(CrashType.NATIVE)) {
                    try {
                        y.d("notifyNativeCrashOnStart: begin");
                        crashCallbackEx.a(1, aVar.d, CrashType.NATIVE, startTime, a2, b2, crashContent, jSONObject, list);
                        y.d("notifyNativeCrashOnStart: end");
                    } catch (Throwable th) {
                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                    }
                }
            } catch (Throwable th2) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
            }
        }
    }

    private void b(b bVar, boolean z, com.bytedance.crash.runtime.g gVar) {
        File file;
        com.bytedance.crash.nativecrash.e eVar;
        String str;
        String str2;
        String str3;
        JSONObject a2;
        int i;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        com.bytedance.crash.runtime.g gVar2 = gVar;
        String str4 = com.bytedance.crash.entity.b.CRASH_THREAD_NAME;
        String str5 = "has_kill_info";
        String str6 = "aid";
        boolean z2 = true;
        if (bVar.mNativeCrashFile.size() <= 1 && bVar.mNativeCrashFile.isEmpty()) {
            bVar.f2140c = bVar.f2139b;
            return;
        }
        boolean isNetworkAvailable = x.isNetworkAvailable(this.f2130b);
        bVar.m = x.getNetworkAccessType(this.f2130b);
        bVar.f2140c = bVar.f2139b;
        com.bytedance.crash.nativecrash.e eVar2 = new com.bytedance.crash.nativecrash.e(this.f2130b);
        for (a aVar : bVar.mNativeCrashFile) {
            File file2 = aVar.mCrashFile;
            try {
                eVar2.setCurrentCrashPath(file2);
                a2 = a(eVar2);
            } catch (Throwable th) {
                th = th;
                file = file2;
                eVar = eVar2;
                str = str6;
                str2 = str4;
            }
            if (a2 != null && a2.length() != 0) {
                if (a2.length() != 0) {
                    long optLong = a2.optLong("crash_time");
                    aVar.f2135a = optLong;
                    if (TextUtils.isEmpty(bVar.h)) {
                        bVar.h = a2.optString("process_name");
                    }
                    if (!z && (bVar.f2140c == null || (!bVar.d && optLong < bVar.f2140c.f2135a))) {
                        bVar.f2140c = aVar;
                    }
                    if (gVar2 != null && !gVar2.canUpload("default")) {
                        eVar2.remove();
                        aVar.f2137c = z2;
                    } else {
                        bVar.a();
                        bVar.d = z2;
                        StringBuilder sb = new StringBuilder();
                        sb.append(bVar.f2138a);
                        com.bytedance.crash.nativecrash.e eVar3 = eVar2;
                        try {
                            sb.append(System.currentTimeMillis());
                            bVar.q = sb.toString();
                        } catch (Throwable th2) {
                            th = th2;
                            file = file2;
                            str = str6;
                            str2 = str4;
                            eVar = eVar3;
                        }
                        if (com.bytedance.crash.nativecrash.e.checkIsForkCrash(a2) && !com.bytedance.crash.runtime.b.enableUploadForkCrash() && (optJSONObject = a2.optJSONObject("header")) != null) {
                            com.bytedance.crash.entity.b.putInJson(a2, "filters", str6, String.valueOf(optJSONObject.opt(str6)));
                            optJSONObject.put(str6, 2021212121);
                            bVar.d = false;
                            if (bVar.f2140c == aVar) {
                                bVar.f2140c = null;
                            }
                            if (!com.bytedance.crash.runtime.b.getServiceNameSwitchToken(com.bytedance.crash.runtime.m.get(), "enable_fork_crash")) {
                                com.bytedance.crash.util.m.deleteFile(file2);
                                eVar2 = eVar3;
                                z2 = true;
                            }
                        }
                        if (!aVar.f && (i = this.f2129a) < 5) {
                            this.f2129a = i + 1;
                            File file3 = new File(file2, str5);
                            String tryReadFile = file3.exists() ? com.bytedance.crash.util.m.tryReadFile(file3) : null;
                            File file4 = new File(file2, com.bytedance.crash.entity.b.HAS_EXIT_INFO);
                            String str7 = str6;
                            try {
                                com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.START_UUID, bVar.f2138a);
                                com.bytedance.crash.entity.b.putInJson(a2, "filters", str4, a2.optString(str4, "unknown"));
                                str2 = str4;
                                if (com.bytedance.crash.entity.e.getBytestCoreInfoFlag()) {
                                    try {
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_BYTEST, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        file = file2;
                                        str3 = str5;
                                        eVar = eVar3;
                                        str = str7;
                                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                                        com.bytedance.crash.util.m.deleteFile(file);
                                        gVar2 = gVar;
                                        str5 = str3;
                                        str6 = str;
                                        eVar2 = eVar;
                                        str4 = str2;
                                        z2 = true;
                                    }
                                } else {
                                    com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_BYTEST, "false");
                                }
                                com.bytedance.crash.entity.b.putInJson(a2, "filters", str5, String.valueOf(tryReadFile != null));
                                com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.HAS_EXIT_INFO, String.valueOf(file4.exists()));
                                bVar.filterBody(a2);
                                String oneExitInfoStr = com.bytedance.crash.nativecrash.c.getOneExitInfoStr(bVar.mPid, aVar.f2135a);
                                if (oneExitInfoStr != null) {
                                    com.bytedance.crash.entity.b.putInJson(a2, "custom", "exit_info", oneExitInfoStr);
                                    com.bytedance.crash.util.c.filterExitReason(oneExitInfoStr, a2);
                                }
                                if (bVar.f >= 0) {
                                    String optString = a2.optJSONObject("filters").optString(com.bytedance.crash.entity.b.ALOG_INITED);
                                    if (!TextUtils.isEmpty(optString)) {
                                        bVar.f = ServerProtocol.DIALOG_RETURN_SCOPES_TRUE.equals(optString) ? 1 : -1;
                                    }
                                }
                                String str8 = tryReadFile;
                                com.bytedance.crash.entity.b.putInJson(a2, "custom", "notify_ne_cost", String.valueOf(bVar.o));
                                if (isNetworkAvailable) {
                                    File file5 = new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.CONFIG_FILE);
                                    if (file5.exists()) {
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_CFG_VALID, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                                        int i2 = (file5.length() > 5000L ? 1 : (file5.length() == 5000L ? 0 : -1));
                                        com.bytedance.crash.upload.a.updateWhenCrash();
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_CFG_UPDATE, "upload config");
                                    } else {
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_CFG_UPDATE, "config not exist");
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.CORE_DUMP_CFG_VALID, "false");
                                        com.bytedance.crash.upload.a.updateWhenCrash();
                                    }
                                    try {
                                        eVar3.checkAndUpload(a2);
                                        CrashUploadHandler.CrashInfo crashInfo = new CrashUploadHandler.CrashInfo(a2, CrashType.NATIVE);
                                        com.bytedance.crash.runtime.q.getInstance().readAllData(crashInfo.getAppStartTime() == -1 ? System.currentTimeMillis() : crashInfo.getAppStartTime());
                                        File file6 = new File(file2, "minidump");
                                        com.bytedance.crash.entity.b.putInJson(a2, "filters", com.bytedance.crash.entity.b.v, String.valueOf(file6.exists()));
                                        p b2 = f.getInstance().b(a2, file6.exists() ? file6 : null, file2, com.bytedance.crash.util.u.getExternalFilePath(this.f2130b, bVar.f2138a), TextUtils.isEmpty(str8) ? null : new File(str8), optLong);
                                        if (b2.isSuccess()) {
                                            File file7 = new File(com.bytedance.crash.util.u.getExternalFileDir(NpthBus.getApplicationContext()).getAbsolutePath() + "/coredump.zip");
                                            if (file7.exists()) {
                                                com.bytedance.crash.util.m.deleteFile(file7);
                                            }
                                            if (!eVar3.remove()) {
                                                com.bytedance.crash.runtime.g.markDuplicated(file2);
                                            }
                                            if (b2.a()) {
                                                aVar.f = true;
                                                String crashContent = eVar3.getCrashContent();
                                                String str9 = aVar.d;
                                                CrashType crashType = CrashType.NATIVE;
                                                long j = bVar.mStartTime;
                                                long j2 = aVar.f2135a;
                                                file = file2;
                                                jSONObject = a2;
                                                eVar = eVar3;
                                                str = str7;
                                                str3 = str5;
                                                try {
                                                    a(0, str9, crashType, j, j2, bVar.h, crashContent);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                                                    com.bytedance.crash.util.m.deleteFile(file);
                                                    gVar2 = gVar;
                                                    str5 = str3;
                                                    str6 = str;
                                                    eVar2 = eVar;
                                                    str4 = str2;
                                                    z2 = true;
                                                }
                                            } else {
                                                file = file2;
                                                jSONObject = a2;
                                                eVar = eVar3;
                                                str3 = str5;
                                                str = str7;
                                            }
                                        } else {
                                            file = file2;
                                            jSONObject = a2;
                                            eVar = eVar3;
                                            str3 = str5;
                                            str = str7;
                                            try {
                                                bVar.p = true;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                                                com.bytedance.crash.util.m.deleteFile(file);
                                                gVar2 = gVar;
                                                str5 = str3;
                                                str6 = str;
                                                eVar2 = eVar;
                                                str4 = str2;
                                                z2 = true;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        file = file2;
                                        eVar = eVar3;
                                        str3 = str5;
                                        str = str7;
                                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                                        com.bytedance.crash.util.m.deleteFile(file);
                                        gVar2 = gVar;
                                        str5 = str3;
                                        str6 = str;
                                        eVar2 = eVar;
                                        str4 = str2;
                                        z2 = true;
                                    }
                                } else {
                                    file = file2;
                                    jSONObject = a2;
                                    str3 = str5;
                                    eVar = eVar3;
                                    str = str7;
                                    bVar.i = true;
                                }
                                CrashUploadHandler.afterUploadOne(CrashType.NATIVE, jSONObject);
                            } catch (Throwable th7) {
                                th = th7;
                                file = file2;
                                str2 = str4;
                                eVar = eVar3;
                                str = str7;
                                str3 = str5;
                                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                                com.bytedance.crash.util.m.deleteFile(file);
                                gVar2 = gVar;
                                str5 = str3;
                                str6 = str;
                                eVar2 = eVar;
                                str4 = str2;
                                z2 = true;
                            }
                        }
                        str = str6;
                        str2 = str4;
                        eVar = eVar3;
                        str3 = str5;
                        aVar.f = true;
                        com.bytedance.crash.util.m.deleteFile(aVar.mCrashFile);
                        a(1, aVar.d, CrashType.NATIVE, eVar.getStartTime(), aVar.f2135a, bVar.h, eVar.getCrashContent());
                    }
                } else {
                    eVar = eVar2;
                    str = str6;
                    str2 = str4;
                    str3 = str5;
                }
                gVar2 = gVar;
                str5 = str3;
                str6 = str;
                eVar2 = eVar;
                str4 = str2;
                z2 = true;
            }
            eVar = eVar2;
            str = str6;
            str2 = str4;
            str3 = str5;
            eVar.remove();
            gVar2 = gVar;
            str5 = str3;
            str6 = str;
            eVar2 = eVar;
            str4 = str2;
            z2 = true;
        }
    }

    private boolean f() {
        if (this.e == -1) {
            if (!com.bytedance.crash.runtime.b.isInited()) {
                this.e = 0;
            } else if (com.bytedance.crash.runtime.b.enableUploadCrashCrash()) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        }
        return this.e == 1;
    }

    public static JSONObject repackBodyFinally(JSONObject jSONObject, boolean z, String str, String str2) {
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        } else if (z) {
            jSONObject.remove("header");
        }
        String optString = optJSONObject.optString(Header.KEY_SDK_VERSION_NAME, null);
        if (optString == null) {
            optString = NpthBuildConfig.VERSION_NAME;
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "sdk_version", optString);
        if (com.bytedance.crash.util.m.isEmpty(jSONObject.optJSONArray(com.bytedance.crash.entity.b.LOGCAT))) {
            jSONObject.put(com.bytedance.crash.entity.b.LOGCAT, com.bytedance.crash.runtime.j.getLogcatFromNative(str));
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.HAS_DUMP, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_64_DEVICES, String.valueOf(Header.is64BitDevice()));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_64_RUNTIME, String.valueOf(NativeTools.get().is64BitRuntime()));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_X86_DEVICES, String.valueOf(Header.isX86Device()));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_ROOT, String.valueOf(com.bytedance.crash.nativecrash.e.checkRoot()));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", Header.IS_HM_OS, String.valueOf(ab.isHarmonyOs()));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", Header.KERNEL_VERSION, com.bytedance.crash.util.o.getKernelVersion());
        jSONObject.put("launch_did", com.bytedance.crash.launch.a.getDeviceId(NpthBus.getApplicationContext()));
        jSONObject.put(com.bytedance.crash.entity.b.CRASH_UUID, str2);
        jSONObject.put("jiffy", o.a.getJiffyMills());
        jSONObject.put(com.bytedance.crash.entity.b.HAS_DUMP, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        if (jSONObject.opt(com.bytedance.crash.entity.b.STORAGE) == null) {
            com.bytedance.crash.entity.b.setStorageInfo(jSONObject, af.getStorageData(NpthBus.getApplicationContext()));
        }
        if (Header.hasParamsErrInfo(optJSONObject)) {
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", Header.PARAMS_ERR, optJSONObject.optString(Header.PARAMS_ERR));
        }
        com.bytedance.crash.entity.e.expandFilter(jSONObject);
        if (z) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("event_type", com.bytedance.crash.entity.b.START_CRASH);
            Object remove = jSONObject.remove("data");
            if (remove != null) {
                jSONObject.put("stack", remove);
            }
            jSONObject2.put("data", new JSONArray().put(jSONObject));
            jSONObject2.put("header", optJSONObject);
            return jSONObject2;
        }
        jSONObject.put(com.bytedance.crash.entity.b.IS_JAVA, 1);
        return jSONObject;
    }

    private com.bytedance.crash.entity.g a(File file, CrashType crashType, String str, long j, long j2) {
        com.bytedance.crash.entity.g gVar = null;
        try {
            if (file.isFile()) {
                com.bytedance.crash.util.m.deleteFile(file);
            } else {
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType != null && !new File(file, file.getName()).exists() && crashType != CrashType.ANR) {
                    gVar = com.bytedance.crash.util.m.repackJavaCrashFile(file, crashType);
                    JSONObject uploadBody = gVar.getUploadBody();
                    if (uploadBody != null) {
                        uploadBody.put("crash_time", j);
                        uploadBody.put("app_start_time", j2);
                        try {
                            gVar.setUploadBody(repackBodyFinally(uploadBody, z, str, file.getName()));
                        } catch (Throwable unused) {
                        }
                    } else {
                        com.bytedance.crash.util.m.deleteFile(file);
                    }
                }
                return com.bytedance.crash.util.m.readCrashFile(new File(file, file.getName()).getAbsolutePath());
            }
        } catch (Throwable th) {
            com.bytedance.crash.util.m.deleteFile(file);
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        return gVar;
    }

    private void g() {
        com.bytedance.crash.util.m.deleteFile(com.bytedance.crash.util.u.getALogCrashFilePath(this.f2130b));
    }

    private void a(com.bytedance.crash.nativecrash.e eVar, File file, List<File> list) {
        File[] listFiles = file.listFiles();
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file2 = listFiles[i];
            try {
                if (file2.isDirectory()) {
                    a(eVar, file2, list);
                } else {
                    list.add(file2);
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                com.bytedance.crash.util.m.deleteFile(file2);
            }
        }
    }

    private void b(com.bytedance.crash.nativecrash.e eVar, File file, List<String> list) {
        File[] listFiles = file.listFiles();
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file2 = listFiles[i];
            try {
                if (file2.isDirectory()) {
                    b(eVar, file2, list);
                } else if (file2.getName().contains("asan_report.")) {
                    list.add(file2.getName());
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                com.bytedance.crash.util.m.deleteFile(file2);
            }
        }
    }

    private boolean a(com.bytedance.crash.nativecrash.e eVar, File file, File file2, boolean z) {
        if (!file.exists()) {
            return false;
        }
        if (!file2.exists()) {
            return true;
        }
        File file3 = new File(file2, NpthBus.getUUID());
        if (!file3.exists()) {
            file3.mkdir();
        }
        eVar.setCurrentAsanCrashPath(file.getPath());
        eVar.setCurrentCrashPath(file3);
        File[] listFiles = com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b).listFiles();
        if (listFiles == null && listFiles.length == 0) {
            return true;
        }
        com.bytedance.crash.util.m.copy(file, new File(file3, file.getName()));
        JSONObject packAsanNativeCrash = eVar.packAsanNativeCrash();
        if (packAsanNativeCrash == null || packAsanNativeCrash.length() == 0) {
            eVar.remove();
            return true;
        }
        if (!z || packAsanNativeCrash.length() == 0) {
            return true;
        }
        if (!f.getInstance().uploadAsanReportFile(packAsanNativeCrash, com.bytedance.crash.util.u.getNativeCrashDumpFile(file3), file3)) {
            return true;
        }
        com.bytedance.crash.util.m.deleteFile(file);
        if (eVar.remove()) {
            return true;
        }
        com.bytedance.crash.runtime.g.markDuplicated(file3);
        return true;
    }

    private void a(boolean z) {
        File[] listFiles = com.bytedance.crash.util.u.getAsanNativeCrashDirectory(this.f2130b).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        com.bytedance.crash.nativecrash.e eVar = new com.bytedance.crash.nativecrash.e(this.f2130b);
        ArrayList arrayList = new ArrayList();
        a(eVar, com.bytedance.crash.util.u.getAsanNativeCrashDirectory(this.f2130b), arrayList);
        File[] listFiles2 = com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b).listFiles();
        if (listFiles2.length != 0) {
            for (int i = 0; i < listFiles2.length && i < 5; i++) {
                this.d.addAll(arrayList);
                if (!this.d.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    b(eVar, com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b), arrayList2);
                    if (arrayList2.size() == 0) {
                        for (int i2 = 0; i2 < this.d.size(); i2++) {
                            a(eVar, this.d.get(i2), com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b), z);
                        }
                    } else if (arrayList2.size() > 0) {
                        for (int i3 = 0; i3 < this.d.size(); i3++) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (arrayList2.get(i4).equals(this.d.get(i3).getName())) {
                                    this.d.remove(i3);
                                }
                            }
                        }
                        if (this.d.size() > 0) {
                            for (int i5 = 0; i5 < this.d.size(); i5++) {
                                a(eVar, this.d.get(i5), com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b), z);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            a(eVar, arrayList.get(i6), com.bytedance.crash.util.u.getNativeCrashDirectory(this.f2130b), z);
        }
    }
}
