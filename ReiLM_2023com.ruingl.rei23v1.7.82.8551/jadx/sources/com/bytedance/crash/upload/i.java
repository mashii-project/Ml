package com.bytedance.crash.upload;

import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.y;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: EnsureReporter.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static int f2154a = 0;

    /* renamed from: b, reason: collision with root package name */
    private static final int f2155b = 3;

    /* renamed from: c, reason: collision with root package name */
    private static int f2156c;

    public static void reportException(Throwable th, String str, boolean z) {
        reportException(th, str, z, "core_exception_monitor");
    }

    public static void reportNativeException(Object obj, String str, String str2, String str3, String str4, Map<String, String> map) {
        try {
            a(obj, null, null, 0, str4, true, map, str3, str, str2, Ensure.ENSURE_NOT_REACH_HERE, null);
        } catch (Throwable unused) {
        }
    }

    public static void reportException(Throwable th, String str, boolean z, String str2) {
        reportException(th, str, z, null, str2);
    }

    public static void reportException(Throwable th, String str, boolean z, Map<String, String> map, String str2) {
        try {
            a(null, th, null, 0, str, z, map, Thread.currentThread(), Ensure.ENSURE_NOT_REACH_HERE, str2);
        } catch (Throwable unused) {
        }
    }

    public static void reportException(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, String str3) {
        try {
            a(obj, th, null, 0, str, z, map, Thread.currentThread(), str2, str3);
        } catch (Throwable unused) {
        }
    }

    public static void a(Thread thread, Throwable th) {
        if (!NpthCore.isInit()) {
            y.d("reportJavaCrash: npth is not init, dispose");
            return;
        }
        if (NpthCore.isStopUpload()) {
            y.d("reportJavaCrash: stop upload, dispose");
            return;
        }
        if (f2156c >= 3) {
            y.d("reportJavaCrash: > 3 times, dispose");
        } else if (!com.bytedance.crash.runtime.b.h()) {
            y.d("reportJavaCrash: not sample, dispose");
        } else {
            f2156c++;
            com.bytedance.crash.java.a.getInstance().d(thread, th);
        }
    }

    private static void a(Object obj, Throwable th, StackTraceElement[] stackTraceElementArr, int i, String str, boolean z, Map<String, String> map, Thread thread, String str2, String str3) {
        a(obj, th, stackTraceElementArr, i, str, z, map, thread.getName(), null, null, str2, str3);
    }

    private static void a(final Object obj, final Throwable th, final StackTraceElement[] stackTraceElementArr, final int i, final String str, final boolean z, final Map<String, String> map, final String str2, final String str3, final String str4, final String str5, String str6) {
        final String str7 = TextUtils.isEmpty(str6) ? "core_exception_monitor" : str6;
        if (!NpthCore.isInit() && f2154a >= 100) {
            y.i("exception has been discard due to exceed limit before Npth.init: " + str7);
            return;
        }
        f2154a++;
        if (com.bytedance.crash.runtime.config.a.isInited(com.bytedance.crash.entity.c.getAidByToken(obj))) {
            if (!com.bytedance.crash.runtime.b.getLogTypeSwitchToken(obj, str7)) {
                y.i("exception has been discard due to not sampled: " + str7);
                return;
            }
            if (!com.bytedance.crash.runtime.b.getExceptionMessageSwitchToken(obj, str)) {
                y.i("exception has been discard due to not sampled message: " + str);
                return;
            }
        }
        if (NpthCore.isInit() && !com.bytedance.crash.runtime.g.get().checkEnableExceptionBeforeEnqueue()) {
            y.w("exception has been discard due to exceed limit: " + str7 + " msg: " + str);
            return;
        }
        com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.upload.i.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.crash.entity.d wrapEnsure;
                StackTraceElement[] stackTraceElementArr2;
                if (!NpthCore.isInit()) {
                    com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(this, 500L);
                    return;
                }
                try {
                    String str8 = str3;
                    if (str8 != null) {
                        wrapEnsure = com.bytedance.crash.entity.d.wrapNativeEnsure(str4, str8, str, str2, str7);
                    } else {
                        Throwable th2 = th;
                        if (th2 == null && ((stackTraceElementArr2 = stackTraceElementArr) == null || stackTraceElementArr2.length <= i + 1)) {
                            return;
                        }
                        StackTraceElement[] stackTraceElementArr3 = stackTraceElementArr;
                        if (stackTraceElementArr3 == null) {
                            stackTraceElementArr3 = th2.getStackTrace();
                        }
                        int i2 = i;
                        StackTraceElement stackTraceElement = stackTraceElementArr3[i2];
                        if (stackTraceElement == null) {
                            return;
                        }
                        Throwable th3 = th;
                        String exceptionStack = th3 != null ? ae.getExceptionStack(th3) : i.b(stackTraceElementArr3, i2);
                        if (TextUtils.isEmpty(exceptionStack)) {
                            return;
                        }
                        wrapEnsure = com.bytedance.crash.entity.d.wrapEnsure(stackTraceElement, exceptionStack, str, str2, z, str5, str7);
                        Object obj2 = obj;
                        if (obj2 != null) {
                            wrapEnsure.put("exception_line_num", com.bytedance.crash.entity.c.getLineNumByToken(obj2, th, stackTraceElementArr3));
                        }
                    }
                    i.b((Map<String, String>) map, wrapEnsure);
                    com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(CrashType.ENSURE, wrapEnsure);
                    j.enqueue(obj, wrapEnsure);
                    y.d("[reportException] " + str);
                } catch (Throwable th4) {
                    y.w(th4);
                }
            }
        });
    }

    public static void report(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, Map<String, String> map) {
        a(stackTraceElementArr, i, str, str2, "core_exception_monitor", map);
    }

    private static void a(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, String str3, Map<String, String> map) {
        a(null, null, stackTraceElementArr, i, str, true, map, Thread.currentThread(), str2, str3);
    }

    public static void reportForce(StackTraceElement[] stackTraceElementArr, Throwable th, String str, String str2, int i) {
        a(stackTraceElementArr, th, str, str2, i);
    }

    private static void a(StackTraceElement[] stackTraceElementArr, Throwable th, String str, String str2, int i) {
        a(null, th, stackTraceElementArr, i, str, true, null, Thread.currentThread(), str2, null);
    }

    public static void reportForceDelay(StackTraceElement[] stackTraceElementArr, Throwable th, String str, String str2, String str3, int i) {
        a(stackTraceElementArr, th, str, str2, str3, i);
    }

    private static void a(StackTraceElement[] stackTraceElementArr, Throwable th, String str, String str2, String str3, int i) {
        a(null, th, stackTraceElementArr, i, str, true, null, Thread.currentThread(), str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Map<String, String> map, com.bytedance.crash.entity.d dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
                dVar.put("custom", jSONObject);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(StackTraceElement[] stackTraceElementArr, int i) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i < stackTraceElementArr.length) {
            ae.getStackTraceElementInfo(stackTraceElementArr[i], sb);
            i++;
        }
        return sb.toString();
    }

    private static void a(com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.entity.b assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(Collections.singletonList(bVar));
        if (assemblyCrash != null) {
            f.getInstance().uploadEvent(g.getCommonParamsUrl(NpthBus.getConfigManager().getExceptionUploadUrl(), assemblyCrash.getHeaderJson()), assemblyCrash.getJson());
        }
    }
}
