package com.bytedance.crash.anr;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.runtime.b;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.util.NativeTools;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LooperMonitor.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1868a = "LooperMonitor";

    /* renamed from: b, reason: collision with root package name */
    private static boolean f1869b = false;

    /* renamed from: c, reason: collision with root package name */
    private static int f1870c = 0;
    private static List<com.bytedance.crash.entity.f> d = null;
    private static volatile long e = -1;
    private static long f = 100;

    /* renamed from: g, reason: collision with root package name */
    private static long f1871g = 0;
    private static long h = 0;
    private static long i = 0;
    private static int j = 0;
    private static boolean k = false;
    private static volatile String l = null;
    private static volatile boolean m = false;
    private static int n = -1;
    private static volatile long o = 0;
    private static long p = -1;
    private static long q = -1;
    private static int r = -1;
    private static MessageQueue s;
    private static Field t;
    private static Field u;

    static /* synthetic */ int f() {
        int i2 = j;
        j = i2 + 1;
        return i2;
    }

    static /* synthetic */ long h() {
        return t();
    }

    static /* synthetic */ com.bytedance.crash.entity.f j() {
        return q();
    }

    static /* synthetic */ long m() {
        return s();
    }

    static /* synthetic */ long p() {
        long j2 = e;
        e = j2 - 1;
        return j2;
    }

    public static boolean isValidState() {
        long dumpDispatchingMessageDuration = dumpDispatchingMessageDuration();
        long t2 = t() - h;
        return f1869b && k && e >= 0 && t2 >= 0 && dumpDispatchingMessageDuration >= 0;
    }

    public static void startMainLooperMonitor(int i2, int i3) {
        if (f1869b) {
            return;
        }
        f1869b = true;
        if (i2 > 10) {
            f1870c = i2;
        }
        if (i3 > 10) {
            f = i3;
        }
        d = new ArrayList();
        com.bytedance.crash.runtime.b.registerConfigRefreshListener(new b.a() { // from class: com.bytedance.crash.anr.m.1
            @Override // com.bytedance.crash.runtime.b.a
            public void configFresh() {
            }

            @Override // com.bytedance.crash.runtime.b.a
            public void configInit() {
                m.setMessageLogging();
                if (com.bytedance.crash.runtime.config.c.c() && com.bytedance.crash.runtime.config.c.d()) {
                    if (com.bytedance.crash.runtime.b.enablePthreadKeyMonitor()) {
                        try {
                            int init = ByteHook.init();
                            Log.i(m.f1868a, "NPTH_KEY init,status_code: " + init);
                            if (init != 0) {
                                Log.i(m.f1868a, "NPTH_KEY init FAILED, status_code: " + init);
                            }
                            NativeImpl.pthreadKeyMonitorInit(Build.VERSION.SDK_INT);
                        } catch (Throwable unused) {
                        }
                    }
                    if (com.bytedance.crash.runtime.b.enableEnvMonitor() && Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 31) {
                        NativeTools.get().EnvMonitor(com.bytedance.crash.runtime.b.enableDebug(), Build.VERSION.SDK_INT);
                    }
                    if (NativeTools.get().is64BitRuntime() && ((com.bytedance.crash.runtime.b.enableGwpASAN() || NpthBus.isLocalTest() || com.bytedance.crash.entity.e.getBytestGwpAsanFlag()) && !com.bytedance.crash.runtime.b.enableNativeHeapTrack() && Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 30)) {
                        Log.i(m.f1868a, "[xasan] enable. ");
                        NpthCore.startGwpAsan(false);
                    }
                    if (com.bytedance.crash.runtime.b.enableNativeHeapTrack()) {
                        Log.i(m.f1868a, "NativeHeapTracker enable.");
                        NpthCore.a(com.bytedance.crash.runtime.b.g());
                    }
                }
            }
        });
        a(getMainMessageQueue());
    }

    public static void restartLooperMonitor() {
        if (f1869b) {
            return;
        }
        f1869b = true;
    }

    public static void stopMainLooperMonitor() {
        if (f1869b) {
            f1869b = false;
        }
    }

    public static void setMessageLogging() {
        if (com.bytedance.crash.runtime.b.disableLooperMonitor() || com.bytedance.apm.k.getLooperMonitorImpl() != null) {
            return;
        }
        com.bytedance.crash.runtime.k.getInstance().start();
        com.bytedance.crash.runtime.k.getInstance().registerSyncStartPrinter(new Printer() { // from class: com.bytedance.crash.anr.m.2
            @Override // android.util.Printer
            public void println(String str) {
                int i2;
                if (m.f1869b) {
                    String unused = m.l = str;
                    if (!m.k) {
                        boolean unused2 = m.k = true;
                        int unused3 = m.n = Process.myTid();
                        m.r();
                    }
                    if (m.p == -1) {
                        long unused4 = m.p = 0L;
                        long unused5 = m.q = 0L;
                        return;
                    }
                    long j2 = m.e;
                    long unused6 = m.q = j2;
                    long j3 = j2 - m.p;
                    if (j3 <= 0) {
                        m.f();
                        return;
                    }
                    if (j3 == 1) {
                        if (m.j > 1) {
                            i2 = 7;
                        } else {
                            i2 = m.j == 1 ? 3 : 0;
                        }
                    } else if (m.j > 1) {
                        i2 = 5;
                    } else {
                        i2 = m.j == 1 ? 6 : 1;
                    }
                    long h2 = m.h();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!m.m) {
                        m.b(m.j(), h2 - m.h, uptimeMillis - m.i, j3, i2, m.j, null);
                    }
                    long unused7 = m.h = h2;
                    long unused8 = m.i = uptimeMillis;
                    int unused9 = m.j = 1;
                    long unused10 = m.p = j2;
                }
            }
        });
        com.bytedance.crash.runtime.k.getInstance().registerSyncEndPrinter(new Printer() { // from class: com.bytedance.crash.anr.m.3
            @Override // android.util.Printer
            public void println(String str) {
                int i2;
                if (m.f1869b && m.p >= 0) {
                    long j2 = m.e;
                    String unused = m.l = com.bytedance.monitor.collector.i.NO_MESSAGE_RUNNING;
                    long j3 = j2 - m.p;
                    if (j3 <= 0) {
                        return;
                    }
                    long h2 = m.h();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (j3 == 1 && m.j > 1) {
                        i2 = 9;
                    } else if (j3 == 1 && m.j == 1) {
                        i2 = 2;
                    } else if (j3 <= 1 || m.j <= 1) {
                        i2 = (j3 <= 1 || m.j != 1) ? 0 : 8;
                    } else {
                        i2 = 4;
                    }
                    if (!m.m) {
                        m.b(m.j(), h2 - m.h, uptimeMillis - m.i, j3, i2, m.j, str);
                    }
                    long unused2 = m.h = h2;
                    long unused3 = m.i = uptimeMillis;
                    int unused4 = m.j = 0;
                    long unused5 = m.p = j2;
                }
            }
        });
        h = t();
        i = SystemClock.uptimeMillis();
    }

    private static com.bytedance.crash.entity.f q() {
        int size = d.size();
        int i2 = f1870c;
        if (size == i2) {
            int i3 = (r + 1) % i2;
            r = i3;
            return d.get(i3);
        }
        com.bytedance.crash.entity.f fVar = new com.bytedance.crash.entity.f();
        d.add(fVar);
        r++;
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.bytedance.crash.entity.f fVar, long j2, long j3, long j4, int i2, int i3, String str) {
        fVar.mDurationCpuTime = j2;
        fVar.mDurationTick = j4;
        fVar.mDuration = j3;
        fVar.mIncluseIdle = false;
        fVar.mMsgs = i3;
        if (str != null) {
            fVar.mScheduleMsg = str;
        }
        fVar.mType = i2;
    }

    public static JSONArray dumpMsgAsJson() {
        List<com.bytedance.crash.entity.f> dumpMainLooperHistoryMsg;
        JSONArray jSONArray = new JSONArray();
        try {
            dumpMainLooperHistoryMsg = dumpMainLooperHistoryMsg();
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        if (dumpMainLooperHistoryMsg == null) {
            return jSONArray;
        }
        for (com.bytedance.crash.entity.f fVar : dumpMainLooperHistoryMsg) {
            if (fVar != null) {
                jSONArray.put(fVar.toJson());
            }
        }
        return jSONArray;
    }

    public static List<com.bytedance.crash.entity.f> dumpMainLooperHistoryMsg() {
        if (com.bytedance.apm.k.getLooperMonitorImpl() != null) {
            try {
                return com.bytedance.apm.k.getLooperMonitorImpl().dumpMainLooperHistoryMsg();
            } catch (Throwable unused) {
            }
        }
        if (d == null) {
            return null;
        }
        m = true;
        ArrayList arrayList = new ArrayList();
        if (d.size() == f1870c) {
            for (int i2 = r; i2 < d.size(); i2++) {
                arrayList.add(d.get(i2));
            }
            for (int i3 = 0; i3 < r; i3++) {
                arrayList.add(d.get(i3));
            }
        } else {
            arrayList.addAll(d);
        }
        m = false;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r() {
        HandlerThread defaultHandlerThread = n.getDefaultHandlerThread();
        f1871g = SystemClock.uptimeMillis();
        new Handler(defaultHandlerThread.getLooper()).postDelayed(new Runnable() { // from class: com.bytedance.crash.anr.m.4
            /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.crash.anr.m$4$1] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    new Thread("npth-tick") { // from class: com.bytedance.crash.anr.m.4.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            long j2;
                            super.run();
                            while (m.f1869b) {
                                try {
                                    long uptimeMillis = SystemClock.uptimeMillis();
                                    if (!d.noRun()) {
                                        long unused = m.o = m.m();
                                    }
                                    long unused2 = m.e = (uptimeMillis - m.f1871g) / m.f;
                                    long j3 = (uptimeMillis - m.f1871g) % m.f;
                                    if (j3 < 95) {
                                        j2 = m.f;
                                    } else {
                                        m.p();
                                        j2 = m.f << 1;
                                    }
                                    SystemClock.sleep(j2 - j3);
                                } catch (Throwable unused3) {
                                }
                            }
                            boolean unused4 = m.k = false;
                        }
                    }.start();
                } catch (Throwable unused) {
                }
            }
        }, f);
    }

    public static MessageQueue getMainMessageQueue() {
        if (s == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                s = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                s = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    s = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return s;
    }

    private static Message a(MessageQueue messageQueue) {
        Field field = t;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
                t = declaredField;
                declaredField.setAccessible(true);
                return (Message) t.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(messageQueue);
        } catch (Exception unused2) {
            return null;
        }
    }

    public static List<Message> dumpPendingMessages(int i2) {
        MessageQueue mainMessageQueue = getMainMessageQueue();
        if (mainMessageQueue == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        synchronized (mainMessageQueue) {
            Message a2 = a(mainMessageQueue);
            if (a2 == null) {
                return null;
            }
            while (a2 != null) {
                int i4 = i3 + 1;
                if (i3 >= i2) {
                    break;
                }
                arrayList.add(a2);
                a2 = a(a2);
                i3 = i4;
            }
            return arrayList;
        }
    }

    public static JSONArray dumpPendingMessagesAsJson(int i2, long j2) {
        MessageQueue mainMessageQueue = getMainMessageQueue();
        JSONArray jSONArray = new JSONArray();
        if (mainMessageQueue == null) {
            return jSONArray;
        }
        try {
            synchronized (mainMessageQueue) {
                Message a2 = a(mainMessageQueue);
                if (a2 == null) {
                    return jSONArray;
                }
                int i3 = 0;
                int i4 = 0;
                while (a2 != null && i3 < 300) {
                    i3++;
                    i4++;
                    JSONObject a3 = a(a2, j2);
                    try {
                        a3.put("id", i4);
                    } catch (JSONException unused) {
                    }
                    jSONArray.put(a3);
                    if (a2.getWhen() - j2 > 0 && i3 > i2) {
                        break;
                    }
                    a2 = a(a2);
                }
                return jSONArray;
            }
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return jSONArray;
        }
    }

    private static long s() {
        if (n < 0) {
            return 0L;
        }
        try {
            return NativeTools.get().getThreadCpuTimeMills(n);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static long t() {
        return o;
    }

    public static JSONObject dumpDispatchingMessageAsJson() {
        com.bytedance.crash.entity.f dispatchingMsg = getDispatchingMsg();
        JSONObject json = dispatchingMsg.toJson();
        try {
            json.put("message", dispatchingMsg.mScheduleMsg);
            json.put("currentMessageCost", dispatchingMsg.mDuration);
            json.put("currentMessageCpu", dispatchingMsg.mDurationCpuTime);
            json.put("currentTick", e);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        return json;
    }

    private static JSONObject a(Message message, long j2) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j2);
            if (message.getCallback() != null) {
                jSONObject.put("callback", String.valueOf(message.getCallback()));
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", String.valueOf(message.getTarget()));
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public static com.bytedance.crash.entity.f getDispatchingMsg() {
        if (com.bytedance.apm.k.getLooperMonitorImpl() != null) {
            try {
                return com.bytedance.apm.k.getLooperMonitorImpl().getDispatchingMsg();
            } catch (Throwable unused) {
            }
        }
        com.bytedance.crash.entity.f fVar = new com.bytedance.crash.entity.f();
        fVar.mScheduleMsg = l;
        fVar.mDuration = dumpDispatchingMessageDuration();
        fVar.mDurationCpuTime = t() - h;
        return fVar;
    }

    public static Message dumpDispatchingMessage() {
        Message a2;
        MessageQueue mainMessageQueue = getMainMessageQueue();
        if (mainMessageQueue == null) {
            return null;
        }
        synchronized (mainMessageQueue) {
            a2 = a(mainMessageQueue);
        }
        return a2;
    }

    public static long dumpDispatchingMessageDuration() {
        long j2 = e - q;
        if (j2 <= 0) {
            j2 = 1;
        }
        return j2 * f;
    }

    private static Message a(Message message) {
        Field field = u;
        if (field == null) {
            try {
                Field declaredField = Class.forName("android.os.Message").getDeclaredField("next");
                u = declaredField;
                declaredField.setAccessible(true);
                return (Message) u.get(message);
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return (Message) field.get(message);
        } catch (Exception unused2) {
            return null;
        }
    }
}
