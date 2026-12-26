package com.bytedance.crash;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.crash.NpthApi;
import com.bytedance.crash.anr.e;
import com.bytedance.crash.anr.f;
import com.bytedance.crash.anr.k;
import com.bytedance.crash.anr.l;
import com.bytedance.crash.java.a;
import com.bytedance.crash.java.d;
import com.bytedance.crash.mira.c;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.runtime.c;
import com.bytedance.crash.runtime.i;
import com.bytedance.crash.runtime.j;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.runtime.p;
import com.bytedance.crash.runtime.q;
import com.bytedance.crash.runtime.u;
import com.bytedance.crash.upload.g;
import com.bytedance.crash.upload.r;
import com.bytedance.crash.upload.t;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ac;
import com.bytedance.crash.util.ag;
import com.bytedance.crash.util.b;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.c;
import com.bytedance.services.apm.api.IFdCheck;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NpthCore {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1817a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1818b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1819c;
    private static boolean d;
    private static boolean e;
    private static final c f = new c();

    /* renamed from: g, reason: collision with root package name */
    private static boolean f1820g;
    private static boolean h;
    private static boolean i;
    private static NativeHeapTrackerImpl j;
    private static GwpAsanImpl k;

    /* loaded from: classes.dex */
    public static class GwpAsanImpl {
        void a(String str) {
        }

        void a(boolean z) {
        }
    }

    /* loaded from: classes.dex */
    public static class NativeHeapTrackerImpl {
        void a() {
        }

        void a(JSONArray jSONArray) {
        }
    }

    public static void setAlogWriteAddr(long j2) {
    }

    public static c getCallCenter() {
        return f;
    }

    public static boolean isJavaCrashEnable() {
        return f1818b;
    }

    public static boolean isANREnable() {
        return f1819c;
    }

    public static boolean isNativeCrashEnable() {
        return d;
    }

    public static boolean isInit() {
        return f1817a;
    }

    public static void openJavaCrashMonitor() {
        if (!f1817a || f1818b) {
            return;
        }
        Context applicationContext = NpthBus.getApplicationContext();
        a aVar = a.getInstance();
        aVar.setLaunchCrashDisposer(new d(applicationContext, true));
        aVar.setJavaCrashDisposer(new d(applicationContext, false));
    }

    public static void openANRMonitor() {
        if (f1817a) {
            l.getInstance(NpthBus.getApplicationContext()).startAnrMonitor();
            f1819c = true;
        }
    }

    public static boolean openNativeCrashMonitor() {
        if (f1817a && !d) {
            boolean startMonitorNativeCrash = NativeImpl.startMonitorNativeCrash(NpthBus.getApplicationContext());
            d = startMonitorNativeCrash;
            if (!startMonitorNativeCrash) {
                e = true;
            }
        }
        return d;
    }

    public static void setCurProcessName(String str) {
        b.setCurProcessName(str);
    }

    public static synchronized void init(Context context, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        Application application;
        synchronized (NpthCore.class) {
            if (NpthBus.getApplication() != null) {
                application = NpthBus.getApplication();
            } else if (context instanceof Application) {
                application = (Application) context;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("Please slardar oncall. Application not be attached, please init use the param from attachBaseContext, and invoke Npth.setApplication(Application) before init.");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("Please slardar oncall. Please invoke Npth.setApplication(Application) before init.");
                }
                if (application.getBaseContext() != null) {
                    context = application.getBaseContext();
                }
            }
            init(application, context, z, z2, z3, z4, j2);
        }
    }

    public static void setApplication(Application application) {
        NpthBus.setApplication(application);
    }

    public static synchronized void init(Application application, Context context, boolean z, boolean z2, boolean z3, boolean z4, long j2) {
        synchronized (NpthCore.class) {
            if (f1817a) {
                return;
            }
            f1817a = true;
            com.bytedance.crash.runtime.l.onStartStep("start");
            if (context == null || application == null) {
                throw new IllegalArgumentException("context or Application must be not null.");
            }
            NpthBus.initGlobal(application, context);
            com.bytedance.crash.runtime.l.onStartStep("NpthBus_initGlobal");
            if (z || z2) {
                a aVar = a.getInstance();
                if (z2) {
                    aVar.setLaunchCrashDisposer(new d(context, true));
                }
                if (z) {
                    aVar.setJavaCrashDisposer(new d(context, false));
                }
                f1818b = true;
            }
            com.bytedance.crash.runtime.l.onStartStep("javaCrashInit");
            NativeImpl.loadLibrary();
            com.bytedance.crash.runtime.l.onStartStep("NativeImpl_loadLibrary");
            if (z3) {
                d = NativeImpl.startMonitorNativeCrash(context);
                com.bytedance.crash.runtime.l.onStartStep("NativeImpl_startMonitorNativeCrash");
                if (!d) {
                    e = true;
                }
            }
            com.bytedance.crash.runtime.assembly.a.getInstance();
            b(z4);
            com.bytedance.crash.runtime.l.onStartStep("startNpthDefaultThread");
            com.bytedance.crash.runtime.l.onStartEnd();
        }
    }

    public static void setAnrInfoFileObserver(final String str, final IFileContentGetter iFileContentGetter) {
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.NpthCore.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.isMainProcess(NpthBus.getApplicationContext())) {
                    f.registerObserverAnrInfo(str, iFileContentGetter);
                }
            }
        });
    }

    public static void setLogcatImpl(i iVar) {
        j.setLogcatImpl(iVar);
    }

    private static void b(final boolean z) {
        n.getDefaultHandler().postDelayed(new Runnable() { // from class: com.bytedance.crash.NpthCore.2
            @Override // java.lang.Runnable
            public void run() {
                NpthCore.c(z);
            }
        }, 0L);
    }

    public static boolean isRunning() {
        return e.isRunning();
    }

    public static void enableUnityResignal() {
        f1820g = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(boolean z) {
        com.bytedance.crash.upload.n.updateWhenInit();
        Context applicationContext = NpthBus.getApplicationContext();
        com.bytedance.crash.runtime.assembly.d.getInstance();
        if (f1820g) {
            NativeImpl.doStartReRegisterNative();
        }
        q.getInstance().checkIsUpdateStartUp();
        try {
            NpthApm.a();
        } catch (Throwable unused) {
        }
        try {
            NpthAlog.a();
        } catch (Throwable unused2) {
        }
        try {
            com.example.npth_morpheus.b.init();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.crash.mira.b.init();
        } catch (Throwable unused4) {
        }
        try {
            com.bytedance.crash.logcat.a.init();
        } catch (Throwable unused5) {
        }
        NpthTraceUtil.beginSection("Npth.initAsync-createCallbackThread");
        int createCallbackThread = NativeImpl.createCallbackThread();
        NpthTraceUtil.endSection();
        if (e) {
            Ensure.getInstance().ensureNotReachHere("NativeLibraryLoad faild " + createCallbackThread);
        } else if (createCallbackThread != 0) {
            Ensure.getInstance().ensureNotReachHere("createCallbackThread faild " + createCallbackThread);
        }
        NativeImpl.setAlogLogFilePathToNative();
        com.bytedance.crash.nativecrash.i.startMonitor(applicationContext);
        NpthTraceUtil.beginSection("Npth.initAsync-NpthDataManager");
        NpthTraceUtil.endSection();
        Ensure.getInstance();
        NpthTraceUtil.beginSection("Npth.initAsync-KeyEventRecorder");
        u.a();
        NpthTraceUtil.endSection();
        NpthTraceUtil.beginSection("Npth.initAsync-NetworkDisasterManager");
        t.a();
        NpthTraceUtil.endSection();
        NpthTraceUtil.beginSection("Npth.initAsync-LaunchScanner");
        com.bytedance.crash.upload.l.start(applicationContext);
        NpthTraceUtil.endSection();
        if (z) {
            NpthTraceUtil.beginSection("Npth.initAsync-CrashANRHandler");
            if (NpthBus.d()) {
                k.a();
            }
            l.getInstance(applicationContext).startAnrMonitor();
            ag.start(new Runnable() { // from class: com.bytedance.crash.NpthCore.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        NativeTools.get().enterAnrMonitorLooper();
                    } catch (Throwable th) {
                        try {
                            Ensure.ensureNotReachHere(th, "NPTH_ANR_MONITOR_ERROR");
                        } catch (Throwable unused6) {
                        }
                    }
                }
            }, "NPTH-AnrMonitor");
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.crash.NpthCore.4
                @Override // java.lang.Runnable
                public void run() {
                    NativeTools.get().initAnrMonitor();
                }
            });
            NpthTraceUtil.endSection();
            f1819c = z;
        }
        NpthTraceUtil.beginSection("Npth.initAsync-EventUploadQueue");
        com.bytedance.crash.upload.j.getInstance().start();
        NpthTraceUtil.endSection();
        NpthTraceUtil.beginSection("Npth.initAsync-BlockMonitor");
        NpthTraceUtil.endSection();
        NpthTraceUtil.endSection();
        NpthTraceUtil.endSection();
        try {
            com.bytedance.news.common.service.manager.e.registerService((Class<IFdCheck>) IFdCheck.class, new IFdCheck() { // from class: com.bytedance.crash.NpthCore.5
                @Override // com.bytedance.services.apm.api.IFdCheck
                public List<String> getFdList() {
                    return NativeTools.get().getFdListForAPM();
                }
            });
        } catch (Throwable unused6) {
        }
        try {
            File externalFilesDir = applicationContext.getExternalFilesDir("fastbot");
            if (b.isMainProcess(NpthBus.getApplicationContext()) && externalFilesDir != null && externalFilesDir.exists()) {
                f.registerObserverAnrInfo(externalFilesDir.getAbsolutePath(), new IFileContentGetter() { // from class: com.bytedance.crash.NpthCore.6
                    @Override // com.bytedance.crash.IFileContentGetter
                    public String get(String str, String str2) {
                        try {
                            if (!str2.startsWith("anr")) {
                                return null;
                            }
                            return m.readFile(str + c.a.SEPARATOR + str2, "\n");
                        } catch (Throwable unused7) {
                            return null;
                        }
                    }
                });
            }
        } catch (Throwable unused7) {
        }
        a();
        NativeTools.get().CheckCompatibility();
        NpthApi.setRetraceData(new NpthApi.RetraceDataCallback() { // from class: com.bytedance.crash.NpthCore.7
            @Override // com.bytedance.crash.NpthApi.RetraceDataCallback
            public JSONObject getData() {
                com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
                String releaseBuild = ac.getReleaseBuild();
                if (releaseBuild != null && releaseBuild.length() > 16) {
                    bVar.put("release_build", releaseBuild);
                }
                bVar.setPluginInfo(NpthBus.getCommonParams().getCommonParams());
                return bVar.getJson();
            }
        });
        com.bytedance.crash.mira.c.registerMiraCallback(new c.b() { // from class: com.bytedance.crash.NpthCore.8
            @Override // com.bytedance.crash.mira.c.b
            public void onPluginInstallResult(String str, boolean z2) {
                super.onPluginInstallResult(str, z2);
                com.bytedance.crash.runtime.task.b.updateWhenChange();
            }

            @Override // com.bytedance.crash.mira.c.b
            public void onPluginLoaded(String str) {
                super.onPluginLoaded(str);
                com.bytedance.crash.runtime.task.b.updateWhenChange();
            }
        });
        p.addEvent("afterNpthInit", "noValue");
        long b2 = NpthBus.b();
        y.i("afterNpthInit delay:" + b2);
        if (b2 > 0) {
            n.getDefaultHandler().postDelayed(new Runnable() { // from class: com.bytedance.crash.NpthCore.9
                @Override // java.lang.Runnable
                public void run() {
                    y.i("afterNpthInit delay timeout");
                    com.bytedance.crash.runtime.l.uploadStartEvent();
                }
            }, b2);
        } else {
            com.bytedance.crash.runtime.l.uploadStartEvent();
        }
    }

    public static void reportDartError(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.crash.dart.a.reportError(str);
    }

    private static void a() {
        long symbolAddress = NativeTools.get().getSymbolAddress("libc.so", "malloc_info", true);
        if (symbolAddress != 0) {
            NativeTools.get().setMallocInfoFunc(symbolAddress);
        }
    }

    public static void reportDartError(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, IUploadCallback iUploadCallback) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.crash.dart.a.reportError(str, map, map2, iUploadCallback);
    }

    @Deprecated
    public static void reportError(Throwable th) {
        if (NpthBus.getConfigManager().isReportErrorEnable()) {
            a.reportError(th);
        }
    }

    @Deprecated
    public static void reportError(String str) {
        if (NpthBus.getConfigManager().isReportErrorEnable()) {
            a.reportError(str);
        }
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        getCallCenter().addCrashCallback(iCrashCallback, crashType);
    }

    public static void registerCrashInfoCallback(CrashInfoCallback crashInfoCallback, CrashType crashType) {
        getCallCenter().addCrashInfoCallback(crashInfoCallback, crashType);
    }

    public static void a(CrashCallbackEx crashCallbackEx, CrashType crashType) {
        getCallCenter().b(crashCallbackEx, crashType);
    }

    public static void b(CrashCallbackEx crashCallbackEx, CrashType crashType) {
        getCallCenter().a(crashCallbackEx, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        getCallCenter().addOOMCallback(iOOMCallback);
    }

    public static void registerHprofCallback(IOOMCallback iOOMCallback) {
        getCallCenter().addHprofCallback(iOOMCallback);
    }

    public static void removeHprofCallback(IOOMCallback iOOMCallback) {
        getCallCenter().removeHprofCallback(iOOMCallback);
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        getCallCenter().removeCrashCallback(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        getCallCenter().removeOOMCallback(iOOMCallback);
    }

    public static void stopAnr() {
        if (f1817a) {
            l.getInstance(NpthBus.getApplicationContext()).stopMonitorANR();
            f1819c = false;
        }
    }

    public static void setRequestIntercept(com.bytedance.crash.upload.k kVar) {
        g.setRequestIntercept(kVar);
    }

    public static void a(r rVar) {
        g.a(rVar);
    }

    public static void enableALogCollector(String str, com.bytedance.crash.alog.d dVar, com.bytedance.crash.alog.e eVar) {
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return;
        }
        com.bytedance.crash.alog.a.getInstance().setUploadContextInfo(str, dVar, eVar);
    }

    public static void setAlogFlushAddr(long j2) {
        NativeImpl.setAlogFlushAddr(j2);
    }

    public static void setAlogFlushV2Addr(long j2) {
        NativeImpl.setAlogFlushV2Addr(j2);
    }

    public static void setAlogLogDirAddr(long j2) {
        NativeImpl.setAlogLogDirAddr(j2);
    }

    public static boolean hasCrash() {
        return a.hasCrash() || NativeImpl.duringNativeCrash();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return a.hasCrashBefore() || NativeImpl.duringNativeCrash();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return a.hasCrash();
    }

    public static void dumpHprof(String str) {
        NativeTools.get().dumpHprof(str);
    }

    public static void setEncryptImpl(IEncrypt iEncrypt) {
        NpthBus.getConfigManager().setEncryptImpl(iEncrypt);
    }

    public static boolean isStopUpload() {
        return h;
    }

    public static void stopUpload() {
        h = true;
    }

    public static void stopEnsure() {
        i = true;
    }

    public static boolean isStopEnsure() {
        return i;
    }

    public static void a(JSONArray jSONArray) {
        NativeHeapTrackerImpl nativeHeapTrackerImpl = j;
        if (nativeHeapTrackerImpl != null) {
            nativeHeapTrackerImpl.a(jSONArray);
        }
    }

    public static void nativeHeapUploadAll() {
        j.a();
    }

    public static void setNativeHeapTrackImpl(NativeHeapTrackerImpl nativeHeapTrackerImpl) {
        j = nativeHeapTrackerImpl;
    }

    public static void startGwpAsan(boolean z) {
        GwpAsanImpl gwpAsanImpl = k;
        if (gwpAsanImpl != null) {
            gwpAsanImpl.a(z);
        }
    }

    public static void GwpAsanUploadReport(String str) {
        GwpAsanImpl gwpAsanImpl = k;
        if (gwpAsanImpl != null) {
            gwpAsanImpl.a(str);
        }
    }

    public static void setGwpAsanImpl(GwpAsanImpl gwpAsanImpl) {
        k = gwpAsanImpl;
    }
}
