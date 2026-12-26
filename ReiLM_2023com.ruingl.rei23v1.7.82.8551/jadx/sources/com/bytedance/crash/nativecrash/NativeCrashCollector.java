package com.bytedance.crash.nativecrash;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.crash.CrashCallbackEx;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IScriptCallback;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.anr.m;
import com.bytedance.crash.runtime.assembly.b;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NativeCrashCollector {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1942a = 6;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1943b;

    /* renamed from: c, reason: collision with root package name */
    private static IScriptCallback f1944c;

    public static int priorCount() {
        return 6;
    }

    public static void onNativeCrash(final String str) {
        String crashContent;
        long appStartTime;
        long currentTimeMillis;
        String nativeUUID;
        String processName;
        JSONObject json;
        com.bytedance.crash.entity.b assemblyCrash;
        y.i("[onNativeCrash] enter");
        File file = new File(u.getNativeCrashDirectory(), NpthBus.getNativeUUID());
        com.bytedance.crash.util.i.c(file);
        com.bytedance.crash.util.i.dumpGfxInfo(u.getExternalFilePath(NpthBus.getApplicationContext()));
        com.bytedance.crash.util.i.dumpViewTree(u.getExternalFilePath(NpthBus.getApplicationContext()));
        com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
        try {
            com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
            final File nativeCrashCallbackFile = u.getNativeCrashCallbackFile(file);
            assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(CrashType.NATIVE, null, new b.a() { // from class: com.bytedance.crash.nativecrash.NativeCrashCollector.1
                @Override // com.bytedance.crash.runtime.assembly.b.a
                public void onException(Throwable th) {
                }

                @Override // com.bytedance.crash.runtime.assembly.b.a
                public com.bytedance.crash.entity.b beforeAssembly(int i, com.bytedance.crash.entity.b bVar2) {
                    String str2;
                    String str3 = ServerProtocol.DIALOG_RETURN_SCOPES_TRUE;
                    if (i == 1) {
                        String str4 = str;
                        if (str4 != null && !str4.isEmpty()) {
                            bVar2.put(com.bytedance.crash.entity.b.KEY_JAVA_DATA, NativeCrashCollector.b(str));
                        }
                        if (!NpthCore.hasCrashWhenNativeCrash()) {
                            str3 = "false";
                        }
                        bVar2.addFilter(com.bytedance.crash.entity.b.HAS_CRASH_BEFORE, str3);
                        if (NativeCrashCollector.f1944c != null) {
                            try {
                                str2 = NativeCrashCollector.f1944c.getScriptStackWhenCrash();
                            } catch (Throwable th) {
                                try {
                                    str2 = ae.getExceptionStack(th);
                                } catch (Throwable unused) {
                                    str2 = th.getClass().getName() + ":" + th.getMessage();
                                }
                            }
                            bVar2.put("game_script_stack", str2);
                        }
                        com.bytedance.crash.runtime.f.onCrash(u.getExternalFilePath(NpthBus.getApplicationContext()), CrashType.NATIVE);
                    } else if (i == 2) {
                        JSONArray dumpMsgAsJson = m.dumpMsgAsJson();
                        long uptimeMillis = SystemClock.uptimeMillis();
                        JSONObject dumpDispatchingMessageAsJson = m.dumpDispatchingMessageAsJson();
                        JSONArray dumpPendingMessagesAsJson = m.dumpPendingMessagesAsJson(100, uptimeMillis);
                        bVar2.put(com.bytedance.crash.anr.c.HISTORY_MESSAGE, dumpMsgAsJson);
                        bVar2.put(com.bytedance.crash.anr.c.CURRENT_MESSAGE, dumpDispatchingMessageAsJson);
                        bVar2.put(com.bytedance.crash.anr.c.PENDING_MESSAGES, dumpPendingMessagesAsJson);
                        bVar2.addFilter("disable_looper_monitor", String.valueOf(com.bytedance.crash.runtime.b.disableLooperMonitor()));
                        bVar2.put(com.bytedance.crash.entity.b.ALIVE_PIDS, i.getAlivePids());
                    } else if (i != 3) {
                        if (i == 4) {
                            com.bytedance.crash.util.b.getMemoryInfo(NpthBus.getApplicationContext(), bVar2.getJson());
                        }
                    } else if (com.bytedance.crash.runtime.b.enableAllThreadStackNative()) {
                        bVar2.put(com.bytedance.crash.entity.b.ALL_THREAD_STACKS, ae.getAllStackTraces(str));
                        bVar2.addFilter("has_all_thread_stack", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                    }
                    return bVar2;
                }

                @Override // com.bytedance.crash.runtime.assembly.b.a
                public com.bytedance.crash.entity.b afterAssembly(int i, com.bytedance.crash.entity.b bVar2, boolean z) {
                    com.bytedance.crash.util.m.writeFile(new File(nativeCrashCallbackFile.getAbsolutePath() + '.' + i), bVar2.getJson(), false);
                    if (i == 0) {
                        com.bytedance.crash.alog.a.getInstance().flushData();
                    }
                    return bVar2;
                }
            }, true);
        } catch (Throwable th) {
            try {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                if (f1943b || NpthBus.getConfigManager().isEngMode()) {
                    j jVar = new j(file);
                    jVar.rebuildText(file);
                    crashContent = jVar.getCrashContent();
                    a(crashContent, null);
                    appStartTime = NpthBus.getAppStartTime();
                    currentTimeMillis = System.currentTimeMillis();
                    nativeUUID = NpthBus.getNativeUUID();
                    processName = jVar.getProcessName();
                    json = bVar.getJson();
                }
            } catch (Throwable th2) {
                if (f1943b || NpthBus.getConfigManager().isEngMode()) {
                    j jVar2 = new j(file);
                    jVar2.rebuildText(file);
                    String crashContent2 = jVar2.getCrashContent();
                    a(crashContent2, null);
                    a(NpthBus.getNativeUUID(), NpthBus.getAppStartTime(), System.currentTimeMillis(), jVar2.getProcessName(), crashContent2, bVar.getJson(), u.getExternalFilePath(NpthBus.getApplicationContext()), file);
                } else {
                    a("", null);
                }
                throw th2;
            }
        }
        if (f1943b || NpthBus.getConfigManager().isEngMode()) {
            j jVar3 = new j(file);
            jVar3.rebuildText(file);
            crashContent = jVar3.getCrashContent();
            a(crashContent, null);
            appStartTime = NpthBus.getAppStartTime();
            currentTimeMillis = System.currentTimeMillis();
            nativeUUID = NpthBus.getNativeUUID();
            processName = jVar3.getProcessName();
            json = assemblyCrash.getJson();
            a(nativeUUID, appStartTime, currentTimeMillis, processName, crashContent, json, u.getExternalFilePath(NpthBus.getApplicationContext()), file);
            return;
        }
        a("", null);
    }

    public static void enableCallbackStack() {
        f1943b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if ("main".equalsIgnoreCase(str)) {
            return ae.getStackInfo(Looper.getMainLooper().getThread().getStackTrace());
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int enumerate = threadGroup.enumerate(threadArr);
        for (int i = 0; i < enumerate; i++) {
            String name = threadArr[i].getName();
            if (!TextUtils.isEmpty(name) && (name.equals(str) || name.startsWith(str) || name.endsWith(str))) {
                return ae.getStackInfo(threadArr[i].getStackTrace());
            }
        }
        return "";
    }

    private static void a(String str, Thread thread) {
        Iterator<ICrashCallback> it = NpthCore.getCallCenter().getNativeCrashCallbackMap().iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(CrashType.NATIVE, str, thread);
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
    }

    private static void a(String str, long j, long j2, String str2, String str3, JSONObject jSONObject, File file, File file2) {
        List<String> list;
        try {
            JSONObject jSONObject2 = null;
            if (NpthBus.getConfigManager().isEngMode()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(file.getAbsolutePath());
                arrayList.add(file2.getAbsolutePath());
                arrayList.add(u.getCoreDumpFile(str).getAbsolutePath());
                list = com.bytedance.crash.util.m.a(arrayList);
                jSONObject2 = jSONObject;
            } else {
                list = null;
            }
            List<CrashCallbackEx> a2 = NpthCore.getCallCenter().a(CrashType.NATIVE);
            y.d("notifyNativeCrashEx: enter");
            for (CrashCallbackEx crashCallbackEx : a2) {
                try {
                    y.d("notifyNativeCrashEx: begin");
                    crashCallbackEx.a(0, str, CrashType.NATIVE, j, j2, str2, str3, jSONObject2, list);
                    y.d("notifyNativeCrashEx: end");
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
            if (NpthBus.getConfigManager().isEngMode()) {
                y.d("notifyNativeCrashEx: sleep time = " + NpthBus.getConfigManager().getDelayTime());
                Thread.sleep(NpthBus.getConfigManager().getDelayTime());
                y.d("notifyNativeCrashEx: sleep end");
            }
        } catch (Throwable th2) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
        }
    }

    public static void setScriptStackCallback(IScriptCallback iScriptCallback) {
        f1944c = iScriptCallback;
    }
}
