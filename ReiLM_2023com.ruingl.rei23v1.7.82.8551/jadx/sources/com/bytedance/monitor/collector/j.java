package com.bytedance.monitor.collector;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LooperMonitor.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static final char f2525a = '>';

    /* renamed from: b, reason: collision with root package name */
    private static final char f2526b = '<';

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f2527c;
    private static Printer d;
    private static com.bytedance.monitor.collector.a f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile a f2528g;
    private static final CopyOnWriteArrayList<com.bytedance.monitor.collector.a> e = new CopyOnWriteArrayList<>();
    private static volatile boolean h = false;
    private static long i = 0;
    private static int j = 0;

    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public interface a {
        void reportCost(long j);
    }

    public static void enableLooperCostMonitor(boolean z) {
        h = z;
    }

    public static void setReporter(a aVar) {
        f2528g = aVar;
    }

    public static void init() {
        if (s.enable || f2527c) {
            return;
        }
        f2527c = true;
        d = new Printer() { // from class: com.bytedance.monitor.collector.j.1
            @Override // android.util.Printer
            public void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (str.charAt(0) == '>') {
                    j.dispatch(true, str);
                } else if (str.charAt(0) == '<') {
                    j.dispatch(false, str);
                }
            }
        };
        com.bytedance.common.utility.j.init();
        com.bytedance.common.utility.j.addMessageLogging(d);
    }

    public static void setFirstListener(com.bytedance.monitor.collector.a aVar) {
        f = aVar;
    }

    public static void destroy() {
        if (f2527c) {
            com.bytedance.common.utility.j.removeMessageLogging(d);
        }
    }

    public static void register(com.bytedance.monitor.collector.a aVar) {
        CopyOnWriteArrayList<com.bytedance.monitor.collector.a> copyOnWriteArrayList = e;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(aVar);
        }
    }

    public static void unregister(com.bytedance.monitor.collector.a aVar) {
        if (aVar == null) {
            return;
        }
        CopyOnWriteArrayList<com.bytedance.monitor.collector.a> copyOnWriteArrayList = e;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.remove(aVar);
        }
    }

    public static void dispatch(boolean z, String str) {
        com.bytedance.monitor.collector.a aVar;
        com.bytedance.monitor.collector.a aVar2;
        long nanoTime = System.nanoTime();
        com.bytedance.monitor.collector.a.uptime = nanoTime / 1000000;
        com.bytedance.monitor.collector.a.cpuTime = SystemClock.currentThreadTimeMillis();
        if (z && (aVar2 = f) != null && aVar2.isValid()) {
            f.dispatchStart(str);
        }
        CopyOnWriteArrayList<com.bytedance.monitor.collector.a> copyOnWriteArrayList = e;
        for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
            com.bytedance.monitor.collector.a aVar3 = copyOnWriteArrayList.get(i2);
            if (aVar3 == null || !aVar3.isValid()) {
                if (!z && aVar3.isHasDispatchStart) {
                    aVar3.dispatchEnd("");
                }
            } else if (z) {
                if (!aVar3.isHasDispatchStart) {
                    aVar3.dispatchStart(str);
                }
            } else if (aVar3.isHasDispatchStart) {
                aVar3.dispatchEnd(str);
            }
        }
        if (!z && (aVar = f) != null && aVar.isValid()) {
            f.dispatchEnd("");
        }
        if (h) {
            i += System.nanoTime() - nanoTime;
            int i3 = j;
            j = i3 + 1;
            if (i3 >= 1000) {
                if (f2528g != null) {
                    f2528g.reportCost(i);
                }
                j = 0;
                i = 0L;
                h = false;
            }
        }
    }
}
