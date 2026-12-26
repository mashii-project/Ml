package com.bytedance.crash.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* compiled from: NpthHandlerThread.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2078a = "default_npth_thread";

    /* renamed from: b, reason: collision with root package name */
    private static volatile s f2079b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile Handler f2080c;

    public static HandlerThread getDefaultHandlerThread() {
        if (f2079b == null) {
            synchronized (n.class) {
                if (f2079b == null) {
                    f2079b = new s(f2078a);
                    f2079b.start();
                }
            }
        }
        return f2079b.getThread();
    }

    public static s getDefaultHandler() {
        if (f2079b == null) {
            getDefaultHandlerThread();
        }
        return f2079b;
    }

    public static void stopOtherTask() {
        k.getInstance().stop();
        com.bytedance.crash.anr.m.stopMainLooperMonitor();
    }

    public static Handler getMainThreadHandler() {
        if (f2080c == null) {
            f2080c = new Handler(Looper.getMainLooper());
        }
        return f2080c;
    }
}
