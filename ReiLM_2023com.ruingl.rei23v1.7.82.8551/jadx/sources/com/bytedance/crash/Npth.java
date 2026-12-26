package com.bytedance.crash;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.bytedance.crash.NpthApi;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.alog.e;
import com.bytedance.crash.game.a;
import com.bytedance.crash.gwpasan.GwpAsan;
import com.bytedance.crash.nativecrash.NativeCrashCollector;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.nativecrash.i;
import com.bytedance.crash.runtime.ConfigManager;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.runtime.r;
import com.bytedance.crash.upload.d;
import com.bytedance.crash.upload.k;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.b;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.w;
import com.bytedance.crash.util.y;
import com.bytedance.crash.util.z;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class Npth {
    private static final boolean DEBUG = true;
    private static boolean sInit;

    public static void setAlogWriteAddr(long j) {
    }

    public static boolean isJavaCrashEnable() {
        return NpthCore.isJavaCrashEnable();
    }

    public static boolean isANREnable() {
        return NpthCore.isANREnable();
    }

    public static boolean isNativeCrashEnable() {
        return NpthCore.isNativeCrashEnable();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static void openJavaCrashMonitor() {
        NpthCore.openJavaCrashMonitor();
    }

    public static void openANRMonitor() {
        NpthCore.openANRMonitor();
    }

    public static boolean openNativeCrashMonitor() {
        return NpthCore.openNativeCrashMonitor();
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            NpthBus.a(true);
            init(context, iCommonParams, true, false, true, true);
        }
    }

    public static synchronized void initMiniApp(Context context, ICommonParams iCommonParams, int i, String str) {
        synchronized (Npth.class) {
            NpthBus.a(true);
            NpthBus.b(i, str);
            init(context, iCommonParams, true, true, true, true);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams) {
        synchronized (Npth.class) {
            init(context, iCommonParams, true, false, false);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z, z2, z3);
        }
    }

    public static void setCurProcessName(String str) {
        b.setCurProcessName(str);
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4) {
        synchronized (Npth.class) {
            init(context, iCommonParams, z, z2, z3, z4, 0L);
        }
    }

    public static synchronized void init(Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        Application application;
        Context context2 = context;
        synchronized (Npth.class) {
            if (NpthBus.getApplication() != null) {
                application = NpthBus.getApplication();
            } else if (context2 instanceof Application) {
                application = (Application) context2;
                if (application.getBaseContext() == null) {
                    throw new IllegalArgumentException("Param 'application' have not called 'super.attachBaseContext()', please using 'baseContext' param and invoking 'Npth.setApplication(Application)' before init");
                }
            } else {
                application = (Application) context.getApplicationContext();
                if (application == null) {
                    throw new IllegalArgumentException("Couldn't obtain Application instance before 'super.attachBaseContext()', please invoking 'Npth.setApplication(Application)' before init.");
                }
                if (application.getBaseContext() != null) {
                    context2 = application.getBaseContext();
                }
            }
            init(application, context2, iCommonParams, z, z2, z3, z4, j);
        }
    }

    public static void setApplication(Application application) {
        NpthBus.setApplication(application);
    }

    public static synchronized void init(Application application, final Context context, ICommonParams iCommonParams, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        synchronized (Npth.class) {
            SystemClock.uptimeMillis();
            if (sInit) {
                return;
            }
            sInit = true;
            NpthBus.a(application, context, iCommonParams);
            new NpthApi() { // from class: com.bytedance.crash.Npth.1
                @Override // com.bytedance.crash.NpthApi
                protected void a(final NpthApi.CustomDataCallback customDataCallback) {
                    Npth.addAttachUserData(new AttachUserData() { // from class: com.bytedance.crash.Npth.1.1
                        @Override // com.bytedance.crash.AttachUserData
                        public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                            return customDataCallback.getData();
                        }
                    }, CrashType.ALL);
                }

                @Override // com.bytedance.crash.NpthApi
                protected void a(Map<String, String> map) {
                    Npth.addTags(map);
                }

                @Override // com.bytedance.crash.NpthApi
                protected void a() {
                    w.start();
                }

                @Override // com.bytedance.crash.NpthApi
                protected String b() {
                    return NpthBus.getByTraceId();
                }

                @Override // com.bytedance.crash.NpthApi
                protected void c() {
                    i.forceUploadAll();
                }

                @Override // com.bytedance.crash.NpthApi
                protected void a(String str, String str2) {
                    Npth.registerSdk(str, str2);
                }

                @Override // com.bytedance.crash.NpthApi
                protected void a(String str) {
                    NativeImpl.checkSoFile(str, NpthBuildConfig.VERSION_NAME);
                }

                @Override // com.bytedance.crash.NpthApi
                protected void b(String str, String str2) {
                    NativeImpl.checkSoFile(str, str2);
                }
            };
            NpthCore.init(application, context, z, z2, z3, z4, j);
            n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.Npth.2
                @Override // java.lang.Runnable
                public void run() {
                    Map<String, Object> paramsMap = NpthBus.getCommonParams().getParamsMap();
                    MonitorCrash init = MonitorCrash.init(context, String.valueOf(z.parseInt(paramsMap.get("aid"), r.AID_DEFAULT)), z.parseInt(paramsMap.get("update_version_code"), 0), String.valueOf(paramsMap.get("app_version")));
                    if (init != null) {
                        init.config().setDeviceId(NpthBus.getCommonParams().getDeviceId()).setChannel(String.valueOf(paramsMap.get("channel")));
                    }
                }
            });
            NpthCore.setNativeHeapTrackImpl(new NpthCore.NativeHeapTrackerImpl() { // from class: com.bytedance.crash.Npth.3
                @Override // com.bytedance.crash.NpthCore.NativeHeapTrackerImpl
                void a() {
                    com.bytedance.crash.heaptracker.b.uploadAll();
                }

                @Override // com.bytedance.crash.NpthCore.NativeHeapTrackerImpl
                void a(JSONArray jSONArray) {
                    Npth.startNativeHeapTracker(jSONArray);
                }
            });
            NpthCore.setGwpAsanImpl(new NpthCore.GwpAsanImpl() { // from class: com.bytedance.crash.Npth.4
                @Override // com.bytedance.crash.NpthCore.GwpAsanImpl
                void a(String str) {
                    GwpAsan.uploadReport(str);
                }

                @Override // com.bytedance.crash.NpthCore.GwpAsanImpl
                void a(boolean z5) {
                    Npth.startGwpAsan(z5);
                }
            });
        }
    }

    public static void setAnrInfoFileObserver(String str, IFileContentGetter iFileContentGetter) {
        NpthCore.setAnrInfoFileObserver(str, iFileContentGetter);
    }

    public static void setLogcatImpl(com.bytedance.crash.runtime.i iVar) {
        NpthCore.setLogcatImpl(iVar);
    }

    public static boolean isRunning() {
        return NpthCore.isRunning();
    }

    public static void reportDartError(String str) {
        NpthCore.reportDartError(str);
    }

    public static void reportDartError(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, IUploadCallback iUploadCallback) {
        NpthCore.reportDartError(str, map, map2, iUploadCallback);
    }

    public static void reportGameException(String str, String str2, String str3) {
        a.reportError(str, str2, str3);
    }

    @Deprecated
    public static void reportError(Throwable th) {
        NpthCore.reportError(th);
    }

    @Deprecated
    public static void reportError(String str) {
        NpthCore.reportError(str);
    }

    public static ConfigManager getConfigManager() {
        return NpthBus.getConfigManager();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        NpthCore.registerCrashCallback(iCrashCallback, crashType);
    }

    public static void registerCrashInfoCallback(CrashInfoCallback crashInfoCallback, CrashType crashType) {
        NpthCore.registerCrashInfoCallback(crashInfoCallback, crashType);
    }

    public static void registerCrashCallbackEx(CrashCallbackEx crashCallbackEx, CrashType crashType) {
        NpthCore.b(crashCallbackEx, crashType);
    }

    public static void scanNativeCrash(Context context, CrashCallbackEx crashCallbackEx, String[] strArr) {
        d.a(context, crashCallbackEx, strArr);
    }

    public static void registerCrashCallbackOnDrop(CrashCallbackEx crashCallbackEx, CrashType crashType) {
        NpthCore.a(crashCallbackEx, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        NpthCore.registerOOMCallback(iOOMCallback);
    }

    public static void registerHprofCallback(IOOMCallback iOOMCallback) {
        NpthCore.registerHprofCallback(iOOMCallback);
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        NpthCore.unregisterCrashCallback(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        NpthCore.unregisterOOMCallback(iOOMCallback, crashType);
    }

    public static void unregisterHprofCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        NpthCore.removeHprofCallback(iOOMCallback);
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        NpthBus.getCallCenter().a(iCrashFilter);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            NpthBus.getCallCenter().a(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            NpthBus.getCallCenter().a(attachUserData, crashType);
        }
    }

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            NpthBus.getCallCenter().a(attachUserData, crashType);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            NpthBus.getCallCenter().a(crashType, attachUserData);
        }
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            NpthBus.getCallCenter().a(crashType, attachUserData);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            NpthBus.a(str);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        NpthBus.getCallCenter().a(map);
    }

    public static void addTag(String str, String str2) {
        NpthBus.getCallCenter().a(str, str2);
    }

    public static void removeTag(String str) {
        NpthBus.getCallCenter().a(str, (String) null);
    }

    public static void setScriptStackCallback(IScriptCallback iScriptCallback) {
        NativeCrashCollector.setScriptStackCallback(iScriptCallback);
    }

    public static void stopAnr() {
        NpthCore.stopAnr();
    }

    public static void setRequestIntercept(k kVar) {
        NpthCore.setRequestIntercept(kVar);
    }

    public static void setRequestPermission(com.bytedance.crash.upload.r rVar) {
        NpthCore.a(rVar);
    }

    public static void enableALogCollector(String str, com.bytedance.crash.alog.d dVar, e eVar) {
        NpthCore.enableALogCollector(str, dVar, eVar);
    }

    public static void registerSdk(int i, String str) {
        NpthBus.a(i, str);
    }

    public static void registerSdk(String str, String str2) {
        NpthBus.registerSdk(str, str2);
    }

    public static void setAlogFlushAddr(long j) {
        NpthCore.setAlogFlushAddr(j);
    }

    public static void setAlogFlushV2Addr(long j) {
        NpthCore.setAlogFlushV2Addr(j);
    }

    public static void setAlogLogDirAddr(long j) {
        NpthCore.setAlogLogDirAddr(j);
    }

    public static boolean hasCrash() {
        return NpthCore.hasCrash();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return NpthCore.hasCrashWhenJavaCrash();
    }

    public static void startNativeHeapTracker(JSONArray jSONArray) {
        Context applicationContext = NpthBus.getApplicationContext();
        new com.bytedance.crash.heaptracker.b(jSONArray, b.getCurProcessName(applicationContext), u.getNativeHeapTrackerPath(applicationContext), applicationContext).execute();
    }

    public static void enableGwpAsan(boolean z) {
        if (!NativeTools.get().is64BitRuntime()) {
            y.d("[XAsan]is 32 app.");
            return;
        }
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 29) {
            return;
        }
        if ((z || NpthBus.isLocalTest() || com.bytedance.crash.entity.e.getBytestGwpAsanFlag()) && !com.bytedance.crash.runtime.b.enableNativeHeapTrack()) {
            startGwpAsan(true);
        }
    }

    public static void startGwpAsan(boolean z) {
        Context applicationContext = NpthBus.getApplicationContext();
        new GwpAsan(z, applicationContext, u.getGwpAsanLogPath(applicationContext), com.bytedance.crash.runtime.b.getGwpAsanInitParam()).gwpAsanExecute();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return NpthCore.hasCrashWhenNativeCrash();
    }

    public static void dumpHprof(String str) {
        NpthCore.dumpHprof(str);
    }

    public static long getFolderSize(String str) {
        return NativeTools.get().getFolderSize(str);
    }

    public static long getFileSize(String str) {
        return NativeTools.get().getFileSize(str);
    }

    public static void setEncryptImpl(IEncrypt iEncrypt) {
        NpthCore.setEncryptImpl(iEncrypt);
    }

    public static boolean isStopUpload() {
        return NpthCore.isStopUpload();
    }

    public static void stopUpload() {
        NpthCore.stopUpload();
    }

    public static void stopEnsure() {
        NpthCore.stopEnsure();
    }

    public static void customActivityName(com.bytedance.crash.outer.a aVar) {
        com.bytedance.crash.runtime.assembly.a.getInstance().setCustomActivity(aVar);
    }

    public static void setNpthStartEventDelayTime(long j) {
        NpthBus.a(j);
    }

    public static void setNativeLibraryDir(String str) {
        NativeImpl.a(str);
        NativeTools.setAppLibDir(str);
    }

    public static void registerLibUuid(String str, String str2) {
        NativeTools.a(str, str2);
    }

    public static void setOpenNewAnrMonitor(boolean z) {
        NpthBus.b(z);
    }

    public static void setANRCheckEnable(boolean z) {
        NpthBus.c(z);
    }
}
