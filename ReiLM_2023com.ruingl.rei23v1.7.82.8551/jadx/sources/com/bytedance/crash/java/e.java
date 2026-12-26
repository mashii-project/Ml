package com.bytedance.crash.java;

import android.os.Process;
import android.os.SystemClock;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.anr.k;
import com.bytedance.crash.anr.m;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.nativecrash.i;
import com.bytedance.crash.runtime.assembly.b;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.z;
import com.bytedance.librarian.c;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: JavaCrashBaseCallback.java */
/* loaded from: classes.dex */
class e implements b.a {

    /* renamed from: a, reason: collision with root package name */
    boolean f1924a;

    /* renamed from: b, reason: collision with root package name */
    Throwable f1925b;

    /* renamed from: c, reason: collision with root package name */
    long f1926c;
    String d;
    boolean e;
    Thread f;

    /* renamed from: g, reason: collision with root package name */
    String f1927g;
    boolean h;
    File i;
    boolean j;

    @Override // com.bytedance.crash.runtime.assembly.b.a
    public void onException(Throwable th) {
    }

    public e(boolean z, Throwable th, long j, String str, boolean z2, Thread thread, String str2, File file, boolean z3, boolean z4) {
        this.f1924a = z;
        this.f = thread;
        this.f1925b = th;
        this.f1926c = j;
        this.d = str;
        this.e = z2;
        this.f1927g = str2;
        this.i = file;
        this.h = z3;
        this.j = z4;
    }

    @Override // com.bytedance.crash.runtime.assembly.b.a
    public com.bytedance.crash.entity.b beforeAssembly(int i, com.bytedance.crash.entity.b bVar) {
        JSONObject allStackTraces;
        JSONArray jSONArray;
        if (i == 0) {
            bVar.put("data", ae.getExceptionStack(this.f1925b));
            bVar.put(com.bytedance.crash.entity.b.IS_OOM, Boolean.valueOf(this.f1924a));
            if (this.h) {
                bVar.put("event_type", com.bytedance.crash.entity.b.START_CRASH);
            } else {
                bVar.put(com.bytedance.crash.entity.b.IS_JAVA, 1);
            }
            bVar.put("crash_time", Long.valueOf(this.f1926c));
            bVar.put("launch_mode", Integer.valueOf(com.bytedance.crash.runtime.assembly.a.getLaunchMode()));
            bVar.put(com.bytedance.crash.entity.b.LAUNCH_TIME, Long.valueOf(com.bytedance.crash.runtime.assembly.a.getLaunchTime()));
            bVar.addFilter(com.bytedance.crash.entity.b.w, this.j ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
            String str = this.d;
            if (str != null) {
                bVar.put(com.bytedance.crash.entity.b.STACK_MD5, str);
                bVar.addFilter(com.bytedance.crash.entity.b.STACK_MD5, this.d);
                boolean z = this.e;
                if (z) {
                    bVar.addFilter("has_ignore", String.valueOf(z));
                }
            }
        } else if (i == 1) {
            if (this.h) {
                bVar.put("timestamp", Long.valueOf(this.f1926c));
                bVar.put("main_process", Boolean.valueOf(com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())));
                bVar.put("crash_type", CrashType.JAVA);
            }
            Thread thread = this.f;
            bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, thread != null ? thread.getName() : "");
            bVar.put(com.bytedance.crash.entity.b.TID, Integer.valueOf(Process.myTid()));
            bVar.addFilter(com.bytedance.crash.entity.b.HAS_CRASH_BEFORE, NpthCore.hasCrashWhenJavaCrash() ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
            bVar.addFilter(com.bytedance.crash.entity.b.HAS_NATIVE_BEFORE, NativeImpl.duringNativeCrash() ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
            a.getInstance().exceptionCallback(this.f, this.f1925b, this.h, bVar);
            com.bytedance.crash.runtime.f.onCrash(u.getExternalFilePath(NpthBus.getApplicationContext()), this.h ? CrashType.LAUNCH : CrashType.JAVA);
        } else if (i == 2) {
            if (this.f1924a) {
                com.bytedance.crash.util.b.getMemoryInfo(NpthBus.getApplicationContext(), bVar.getJson());
            }
            if (this.h) {
                bVar.put("launch_did", com.bytedance.crash.launch.a.getDeviceId(NpthBus.getApplicationContext()));
            }
            JSONArray dumpMsgAsJson = m.dumpMsgAsJson();
            long uptimeMillis = SystemClock.uptimeMillis();
            JSONObject dumpDispatchingMessageAsJson = m.dumpDispatchingMessageAsJson();
            JSONArray dumpPendingMessagesAsJson = m.dumpPendingMessagesAsJson(100, uptimeMillis);
            bVar.put(com.bytedance.crash.anr.c.HISTORY_MESSAGE, dumpMsgAsJson);
            bVar.put(com.bytedance.crash.anr.c.CURRENT_MESSAGE, dumpDispatchingMessageAsJson);
            bVar.put(com.bytedance.crash.anr.c.PENDING_MESSAGES, dumpPendingMessagesAsJson);
            bVar.addFilter("disable_looper_monitor", String.valueOf(com.bytedance.crash.runtime.b.disableLooperMonitor()));
            if (!this.f1924a && com.bytedance.crash.runtime.b.enableHprofAllCrash()) {
                bVar.addFilter("may_have_hprof", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                a.hprofCallback(this.f, this.f1925b, this.h, this.f1926c);
            }
            bVar.put(com.bytedance.crash.entity.b.ALIVE_PIDS, i.getAlivePids());
        } else if (i == 3) {
            File file = new File(u.getExternalFilePath(NpthBus.getApplicationContext(), NpthBus.getNativeUUID()), k.TRACE_TXT);
            if (NativeTools.supportAnrDump() && com.bytedance.crash.runtime.b.enableAnrDumpForJavaCrash()) {
                NativeTools.get().anrDump(file.getAbsolutePath());
                try {
                    jSONArray = com.bytedance.crash.util.m.readFileArray(file.getAbsolutePath());
                } catch (Throwable unused) {
                    jSONArray = null;
                }
                allStackTraces = (JSONObject) com.bytedance.crash.anr.c.parseTraceInfo(jSONArray, null, false).second;
            } else {
                allStackTraces = ae.getAllStackTraces(Thread.currentThread().getName());
            }
            if (allStackTraces != null) {
                bVar.put(com.bytedance.crash.entity.b.ALL_THREAD_STACKS, allStackTraces);
            }
        } else if (i != 4) {
            if (i == 5) {
                bVar.put(com.bytedance.crash.entity.b.CRASH_UUID, this.f1927g);
            }
        } else if (!this.f1924a) {
            com.bytedance.crash.util.b.getMemoryInfo(NpthBus.getApplicationContext(), bVar.getJson());
        }
        return bVar;
    }

    @Override // com.bytedance.crash.runtime.assembly.b.a
    public com.bytedance.crash.entity.b afterAssembly(int i, com.bytedance.crash.entity.b bVar, boolean z) {
        if (z.shouldReturn(z.stepTag(i))) {
            return bVar;
        }
        try {
            com.bytedance.crash.util.m.writeFile(new File(this.i, this.i.getName() + c.a.DOT + i), bVar.getJson(), false);
        } catch (Throwable unused) {
        }
        return bVar;
    }
}
