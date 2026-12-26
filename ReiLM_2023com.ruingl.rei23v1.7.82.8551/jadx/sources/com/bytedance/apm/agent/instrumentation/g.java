package com.bytedance.apm.agent.instrumentation;

import com.bytedance.apm.util.ai;

/* compiled from: ThreadMonitor.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f387a = "ThreadMonitor";

    public static void sleepMonitor(long j) {
        if (ai.isMainThread() && j > 10 && !a()) {
            b();
        }
        Thread.sleep(j);
    }

    private static boolean a() {
        return com.bytedance.apm.util.b.isDebug(com.bytedance.apm.c.getContext());
    }

    private static boolean b() {
        return com.bytedance.apm.c.isLocalChannel();
    }
}
