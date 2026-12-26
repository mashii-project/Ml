package com.bytedance.apm.block;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.apm.PerfConfig;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.utility.Logger;
import com.bytedance.crash.Constants;
import com.bytedance.librarian.c;
import com.bytedance.monitor.collector.i;
import com.bytedance.monitor.collector.o;
import com.bytedance.monitor.collector.q;
import com.bytedance.monitor.collector.s;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.MessengerShareContentUtility;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StackThread.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f651a = "StackThread";

    /* renamed from: b, reason: collision with root package name */
    private static final String f652b = "Invalid Stack\n";

    /* renamed from: c, reason: collision with root package name */
    private static final long f653c = 60000;
    private static final long d = 60;
    private static long i = 1000;
    private static boolean j = false;
    private static boolean k = false;
    private static final int n = 40;
    private static volatile k x;
    private com.bytedance.apm.thread.d e;
    private d r;
    private volatile boolean f = false;

    /* renamed from: g, reason: collision with root package name */
    private long f654g = com.bytedance.apm.constant.i.DEFAULT_BLOCK_INTERVAL_MS;
    private long h = 5000;
    private boolean l = false;
    private boolean m = true;
    private final StringBuilder p = new StringBuilder(1200);
    private final StringBuilder q = new StringBuilder(1200);
    private d s = null;
    private volatile boolean t = false;
    private volatile boolean u = false;
    private boolean v = true;
    private boolean w = true;
    private LinkedList<com.bytedance.apm.data.type.d> y = new LinkedList<>();
    private final Runnable z = new Runnable() { // from class: com.bytedance.apm.block.k.1
        private void a(StackTraceElement[] stackTraceElementArr) {
            if (stackTraceElementArr == null) {
                return;
            }
            TimeoutException timeoutException = new TimeoutException("main thread task execute more than " + k.this.f654g + "ms");
            timeoutException.setStackTrace(stackTraceElementArr);
            Logger.e(k.f651a, "block detected", timeoutException);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.r == null) {
                return;
            }
            try {
                k.this.r.b();
                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                if (stackTrace[0].getClassName().startsWith(k.this.o)) {
                    return;
                }
                k.this.r.n = System.currentTimeMillis();
                k.this.r.p = stackTrace;
                if (com.bytedance.apm.c.isDebugMode()) {
                    a(stackTrace);
                }
                k.this.p.setLength(0);
                for (StackTraceElement stackTraceElement : stackTrace) {
                    StringBuilder sb = k.this.p;
                    sb.append("\tat " + stackTraceElement.getClassName());
                    sb.append(c.a.DOT);
                    sb.append(stackTraceElement.getMethodName());
                    sb.append("(");
                    sb.append(stackTraceElement.getFileName());
                    sb.append(":");
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append(")\n");
                }
                k.this.r.r = k.this.p.toString();
            } catch (Throwable th) {
                com.bytedance.apm.l.getInstance().ensureNotReachHere(th, "block_deal_exception");
            }
        }
    };
    private final Runnable A = new Runnable() { // from class: com.bytedance.apm.block.k.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (k.this.r == null) {
                    return;
                }
                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                if (stackTrace[0].getClassName().startsWith(k.this.o)) {
                    return;
                }
                k.this.r.o = System.currentTimeMillis();
                k.this.r.q = stackTrace;
                k.this.r.v = com.bytedance.apm.perf.f.getInstance().getCpuInfo();
                k.this.r.w = k.this.e();
                k.this.r.j = true;
            } catch (Throwable th) {
                com.bytedance.apm.l.getInstance().ensureNotReachHere(th, "serious_block_deal_exception");
            }
        }
    };
    private final String o = k.class.getName();

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a() {
        if (x == null) {
            synchronized (k.class) {
                if (x == null) {
                    x = new k();
                }
            }
        }
        return x;
    }

    public void init() {
        this.e = com.bytedance.apm.block.trace.g.getMonitor().getThreadWithHandler();
    }

    public static void setEvilThresholdMs(long j2) {
        if (j2 < 70) {
            j2 = 1000;
        }
        i = j2;
    }

    public static void setIsSamplingStackEnable(boolean z) {
        j = z;
    }

    public void setEnableGfxMonitor(boolean z) {
        this.u = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            Context context = com.bytedance.apm.c.getContext();
            if (context != null) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                jSONObject.put("availMem", memoryInfo.availMem);
                jSONObject.put("lowMemory", memoryInfo.lowMemory);
                jSONObject.put("threshold", memoryInfo.threshold);
                jSONObject.put("totalMem", com.bytedance.common.util.g.getTotalMem(memoryInfo));
            }
            Runtime runtime = Runtime.getRuntime();
            jSONObject.put("max_memory", runtime.maxMemory());
            jSONObject.put("free_memory", runtime.freeMemory());
            jSONObject.put("total_memory", runtime.totalMemory());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void printStart(String str) {
        try {
            if (this.e.isReady()) {
                if (k && this.l) {
                    this.r.h = com.bytedance.monitor.collector.a.uptime;
                    if (this.r.h - this.r.f640g > this.f654g) {
                        this.r.k = true;
                        this.r.d = false;
                        this.r.f639c = this.t;
                        a(this.r.a());
                    }
                }
                if (this.s != null && com.bytedance.apm.block.trace.g.getMonitor().mainThreadInfo.isInputDelayed()) {
                    this.s.e = true;
                }
                d dVar = this.r;
                if (dVar == null) {
                    this.r = new d(com.bytedance.monitor.collector.a.uptime, str);
                } else {
                    dVar.a(com.bytedance.monitor.collector.a.uptime, str);
                }
                if (this.m && this.v) {
                    this.e.postDelayed(this.z, this.f654g);
                    if (this.f && this.w) {
                        this.e.postDelayed(this.A, this.h);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void printEnd(boolean z) {
        Message messageObject;
        try {
            if (this.e.isReady()) {
                d dVar = this.s;
                if (dVar != null) {
                    if (z) {
                        dVar.f = true;
                    }
                    b(this.s);
                    this.s = null;
                }
                d dVar2 = this.r;
                if (dVar2 != null && dVar2.f640g >= 0 && this.r.h == -1) {
                    this.r.h = com.bytedance.monitor.collector.a.uptime;
                    if (this.m) {
                        this.e.removeCallbacks(this.z);
                        this.e.removeCallbacks(this.A);
                    }
                    if (this.r.h - this.r.f640g > this.f654g) {
                        d(this.r);
                        this.r.i = System.currentTimeMillis();
                        if (!this.m) {
                            this.r.m = true;
                        }
                        this.r.d = z;
                        this.r.f639c = this.t;
                        a(this.r.a());
                        if (this.r.h - this.r.f640g > this.h && z && this.u) {
                            i.getDisplayList();
                        }
                    }
                    if (j && this.r.h - this.r.f640g > i) {
                        if (TextUtils.isEmpty(this.r.t)) {
                            d(this.r);
                        }
                        if (this.r.i == 0) {
                            this.r.i = System.currentTimeMillis();
                        }
                        a(z, this.r.a());
                    }
                    if (!k || (messageObject = com.bytedance.monitor.collector.l.getMessageObject(com.bytedance.monitor.collector.l.getMainMessageQueue())) == null) {
                        return;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (messageObject.getTarget() == null || messageObject.getWhen() >= uptimeMillis) {
                        return;
                    }
                    this.l = true;
                    this.r.a(uptimeMillis, null);
                    this.e.postDelayed(this.z, this.f654g);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void setNeedMonitorBlock(boolean z) {
        this.v = z;
    }

    public void setNeedMonitorSeriousBlock(boolean z) {
        this.w = z;
    }

    public void setBlockInterval(long j2) {
        if (j2 < 70) {
            j2 = com.bytedance.apm.constant.i.DEFAULT_BLOCK_INTERVAL_MS;
        }
        this.f654g = j2;
        f();
    }

    public void setSeriousBlockInterval(long j2) {
        if (j2 < this.f654g) {
            j2 = 5000;
        }
        this.h = j2;
        f();
    }

    public void setEnableDumpStack(boolean z) {
        this.m = z;
    }

    private void f() {
        long j2 = this.h;
        long j3 = this.f654g;
        if (j2 < j3) {
            this.h = j3 + 50;
        }
    }

    public void setWithSeriousBlock(boolean z) {
        this.f = z;
    }

    private StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        return stackTraceElementArr != null ? stackTraceElementArr : new StackTraceElement[]{new StackTraceElement(f652b, "a", "a.java", 1)};
    }

    private void a(d dVar) {
        if (dVar == null) {
            return;
        }
        if (!dVar.f637a) {
            dVar.b();
        }
        dVar.j = dVar.h - dVar.f640g >= this.h;
        i.e lastMessageItem = o.getInstance().getLastMessageItem();
        if (lastMessageItem != null) {
            lastMessageItem.updateBlockInfo(Constants.EventKey.UUID, a(dVar.p), dVar.j ? a(dVar.q) : null, null);
        }
        if (dVar.k) {
            b(dVar);
        } else {
            this.s = dVar;
        }
    }

    private void b(final d dVar) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.k.3
            @Override // java.lang.Runnable
            public void run() {
                if (dVar.h - dVar.f640g > k.this.h && com.bytedance.apm.samplers.c.getPerfSecondStageSwitch("serious_block_monitor")) {
                    k.this.r.x = o.getInstance().dumpInfos(dVar.f640g, dVar.h);
                }
                boolean z = false;
                if (dVar.l || dVar.r == null || dVar.m) {
                    dVar.r = k.f652b;
                }
                if (dVar.h - dVar.f640g > k.this.h && !dVar.j && k.this.m) {
                    dVar.w = k.this.e();
                    dVar.v = com.bytedance.apm.perf.f.getInstance().getCpuInfo();
                    dVar.j = true;
                    z = true;
                }
                try {
                    String parseMessageKey = s.parseMessageKey(dVar.f638b);
                    k.this.a(dVar.d, dVar, parseMessageKey);
                    if (dVar.j && k.this.f && k.this.m) {
                        k.this.a(dVar, parseMessageKey, z);
                    }
                    k.this.a(dVar, parseMessageKey);
                } catch (Exception unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, d dVar, String str) {
        if (this.v) {
            JSONObject c2 = c(dVar);
            c2.put("stack", dVar.r);
            c2.put("message", str);
            c2.put("ignore_stack", this.r.m);
            c2.put("event_type", "lag");
            c2.put("filters", b(z, dVar, str));
            com.bytedance.apm.data.type.d dVar2 = new com.bytedance.apm.data.type.d("block_monitor", c2, dVar.f640g);
            a(dVar2);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(dVar2);
        }
    }

    private void a(com.bytedance.apm.data.type.d dVar) {
        while (this.y.size() != 0) {
            if (dVar.crashTime() - this.y.getFirst().crashTime() >= 0 && dVar.crashTime() - this.y.getFirst().crashTime() <= 60000) {
                if (this.y.size() <= 60) {
                    break;
                } else {
                    this.y.removeFirst();
                }
            } else {
                this.y.removeFirst();
            }
        }
        this.y.addLast(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, String str, boolean z) {
        if (this.w) {
            JSONObject b2 = b(dVar.d, dVar, str);
            b2.put("sbuuid", "empty");
            JSONObject c2 = c(dVar);
            c2.put("message", str);
            if (dVar.p != null && dVar.q != null) {
                int length = dVar.p.length;
                int length2 = dVar.q.length;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= Math.min(length, length2)) {
                        break;
                    }
                    int i4 = (length - i2) - 1;
                    int i5 = (length2 - i2) - 1;
                    if (dVar.p[i4].equals(dVar.q[i5])) {
                        i3++;
                        i2++;
                    } else if (a(dVar.p[i4], dVar.q[i5])) {
                        i3++;
                    }
                }
                if (i3 == 0) {
                    b2.put(com.bytedance.apm.constant.c.KEY_SERIOUS_STACK_COINCIDE, IntegrityManager.INTEGRITY_TYPE_NONE);
                } else if (i3 == length && i3 == length2) {
                    b2.put(com.bytedance.apm.constant.c.KEY_SERIOUS_STACK_COINCIDE, MessengerShareContentUtility.WEBVIEW_RATIO_FULL);
                } else {
                    b2.put(com.bytedance.apm.constant.c.KEY_SERIOUS_STACK_COINCIDE, "part");
                    this.q.setLength(0);
                    for (int i6 = 0; i6 <= length - i3; i6++) {
                        StringBuilder sb = this.q;
                        sb.append("\tat ");
                        sb.append(dVar.p[i6].getClassName());
                        sb.append(c.a.DOT);
                        sb.append(dVar.p[i6].getMethodName());
                        sb.append("(");
                        sb.append(dVar.p[i6].getFileName());
                        sb.append(":");
                        sb.append(dVar.p[i6].getLineNumber());
                        sb.append(")\n");
                    }
                    c2.put(com.bytedance.apm.constant.c.KEY_STACK1, this.q.toString());
                    this.q.setLength(0);
                    for (int i7 = 0; i7 <= length2 - i3; i7++) {
                        StringBuilder sb2 = this.q;
                        sb2.append("\tat ");
                        sb2.append(dVar.q[i7].getClassName());
                        sb2.append(c.a.DOT);
                        sb2.append(dVar.q[i7].getMethodName());
                        sb2.append("(");
                        sb2.append(dVar.q[i7].getFileName());
                        sb2.append(":");
                        sb2.append(dVar.q[i7].getLineNumber());
                        sb2.append(")\n");
                    }
                    c2.put(com.bytedance.apm.constant.c.KEY_STACK2, this.q.toString());
                }
                this.q.setLength(0);
                while (i3 > 0) {
                    StringBuilder sb3 = this.q;
                    sb3.append("\tat ");
                    int i8 = length - i3;
                    sb3.append(dVar.p[i8].getClassName());
                    sb3.append(c.a.DOT);
                    sb3.append(dVar.p[i8].getMethodName());
                    sb3.append("(");
                    sb3.append(dVar.p[i8].getFileName());
                    sb3.append(":");
                    sb3.append(dVar.p[i8].getLineNumber());
                    sb3.append(")\n");
                    i3--;
                }
                c2.put("stack", this.q.length() == 0 ? dVar.r : this.q.toString());
                b2.put("sbuuid", dVar.s);
            }
            c2.put(com.bytedance.apm.constant.c.KEY_STACK_COST, dVar.o - dVar.n);
            c2.put("filters", b2);
            c2.put("event_type", com.bytedance.apm.constant.f.EXCEPTION_EVENT_TYPE_SERIOUS_LAG);
            c2.put("block_looper_info", dVar.u);
            c2.put(com.bytedance.apm.constant.c.KEY_BLOCK_CPU_INFO, dVar.v);
            c2.put(com.bytedance.apm.constant.c.KEY_BLOCK_MEMORY_INFO, dVar.w);
            c2.put("custom", dVar.x);
            c2.put(com.bytedance.apm.constant.c.KEY_BLOCK_ERROR_INFO, z);
            com.bytedance.apm.data.type.d dVar2 = new com.bytedance.apm.data.type.d("serious_block_monitor", c2, dVar.f640g);
            a(dVar2);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(dVar2);
        }
    }

    private void a(final boolean z, final d dVar) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.k.4
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                String dumpStackTrace = o.getInstance().dumpStackTrace(dVar.f640g, dVar.h);
                StringBuilder sb = new StringBuilder();
                long j2 = dVar.h - dVar.f640g;
                if (TextUtils.isEmpty(dumpStackTrace)) {
                    return;
                }
                String trimStack = q.trimStack(dumpStackTrace, sb, 1000, j2);
                if (com.bytedance.apm.c.isDebugMode()) {
                    com.bytedance.apm.logging.g.w(k.f651a, "%s", dumpStackTrace);
                }
                try {
                    jSONObject.put("stack", sb.toString());
                    jSONObject.put("stack_key", trimStack);
                    jSONObject.put("scene", dVar.t);
                    jSONObject.put("cost_time", j2);
                    jSONObject.put("method_time", j2);
                    jSONObject.put("monitor_type", "sampling");
                    jSONObject.put("message", s.parseMessageKey(dVar.f638b));
                    jSONObject.put("event_type", "lag_drop_frame");
                    JSONObject perfFiltersJson = com.bytedance.apm6.perf.base.e.getInstance().getPerfFiltersJson(true);
                    perfFiltersJson.put("crash_section", com.bytedance.apm.c.getTimeRange(k.this.r.i));
                    perfFiltersJson.put("belong_frame", String.valueOf(z));
                    perfFiltersJson.put("monitor_type", "sample");
                    jSONObject.put("filters", perfFiltersJson);
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("drop_frame_stack", jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, String str) {
        if (PerfConfig.isReportMessage()) {
            JSONObject c2 = c(dVar);
            JSONObject perfFiltersJson = com.bytedance.apm6.perf.base.e.getInstance().getPerfFiltersJson(true);
            perfFiltersJson.put("crash_section", com.bytedance.apm.c.getTimeRange(dVar.i));
            perfFiltersJson.put("belong_frame", String.valueOf(dVar.d));
            perfFiltersJson.put("belong_dump", String.valueOf(dVar.f639c));
            perfFiltersJson.put("block_stack_type", "messageKey");
            c2.put("filters", perfFiltersJson);
            c2.put("event_type", "lag");
            c2.put("stack", "at " + str + ".*(a.java:-1)");
            com.bytedance.apm.data.type.d dVar2 = new com.bytedance.apm.data.type.d("block_monitor", c2);
            dVar2.forceSample();
            com.bytedance.apm.data.pipeline.a.getInstance().handle(dVar2);
        }
    }

    private JSONObject b(boolean z, d dVar, String str) {
        JSONObject perfFiltersJson = com.bytedance.apm6.perf.base.e.getInstance().getPerfFiltersJson(true);
        perfFiltersJson.put("crash_section", com.bytedance.apm.c.getTimeRange(dVar.i));
        perfFiltersJson.put("belong_frame", String.valueOf(z));
        perfFiltersJson.put("belong_dump", String.valueOf(dVar.f639c));
        perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_BLOCK_INPUT, String.valueOf(dVar.e));
        perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_BLOCK_FRAME, String.valueOf(dVar.f));
        perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_BLOCK_MESSAGE, str);
        perfFiltersJson.put("block_stack_type", "stack");
        perfFiltersJson.put("buuid", dVar.s);
        perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_BELONG_POLL_ONCE, String.valueOf(dVar.k));
        return perfFiltersJson;
    }

    private JSONObject c(d dVar) {
        long j2 = dVar.h - dVar.f640g;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", dVar.i);
            jSONObject.put("crash_time", dVar.i);
            jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
            jSONObject.put("process_name", com.bytedance.apm.c.getCurrentProcessName());
            jSONObject.put("block_duration", j2);
            jSONObject.put("last_scene", dVar.t);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private void d(d dVar) {
        String injectScene = FpsTracer.getInjectScene();
        if (TextUtils.isEmpty(injectScene)) {
            dVar.t = ActivityLifeObserver.getInstance().getTopActivityClassName();
            return;
        }
        dVar.t = injectScene + "," + ActivityLifeObserver.getInstance().getTopActivityClassName();
    }

    static boolean a(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        if (stackTraceElement == stackTraceElement2) {
            return true;
        }
        return stackTraceElement != null && stackTraceElement2 != null && stackTraceElement.getClassName().equals(stackTraceElement2.getClassName()) && a(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && a(stackTraceElement.getFileName(), stackTraceElement2.getFileName());
    }

    static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        final long uptimeMillis = SystemClock.uptimeMillis();
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.k.5
            @Override // java.lang.Runnable
            public void run() {
                k.this.a(uptimeMillis);
                Iterator it = k.this.y.iterator();
                while (it.hasNext()) {
                    com.bytedance.apm.data.type.d dVar = (com.bytedance.apm.data.type.d) it.next();
                    try {
                        dVar.getLogJson().getJSONObject("filters").put(com.bytedance.apm.constant.c.KEY_BEFORE_ANR, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
                        dVar.forceSample();
                    } catch (Throwable unused) {
                    }
                    com.bytedance.apm.data.pipeline.a.getInstance().handle(dVar);
                }
                k.this.y.clear();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.k.6
            @Override // java.lang.Runnable
            public void run() {
                k.this.t = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.k.7
            @Override // java.lang.Runnable
            public void run() {
                k.this.t = false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2) {
        try {
            String evilMethod = com.bytedance.apm.block.trace.h.getInstance().getEvilMethod(0L, j2);
            if (TextUtils.isEmpty(evilMethod)) {
                return;
            }
            JSONObject dumpInfos = o.getInstance().dumpInfos();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_main_process", com.bytedance.apm.c.isMainProcess());
            jSONObject.put("block_duration", 5000L);
            jSONObject.put("stack", evilMethod);
            jSONObject.put("stack_key", "1048574\n");
            jSONObject.put("scene", "anr");
            jSONObject.put("cost_time", 5000L);
            jSONObject.put("method_time", 5000L);
            jSONObject.put("message", "anr");
            jSONObject.put("event_type", "lag_drop_frame");
            JSONObject perfFiltersJson = com.bytedance.apm6.perf.base.e.getInstance().getPerfFiltersJson(true);
            perfFiltersJson.put("crash_section", com.bytedance.apm.c.getTimeRange(System.currentTimeMillis()));
            perfFiltersJson.put(com.bytedance.apm.constant.c.KEY_TRACE_TYPE, "ANR");
            jSONObject.put("custom", dumpInfos);
            jSONObject.put("filters", perfFiltersJson);
            com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.d("drop_frame_stack", jSONObject));
        } catch (Throwable unused) {
        }
    }
}
