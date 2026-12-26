package com.bytedance.crash.util;

/* compiled from: ThreadExecutor.java */
/* loaded from: classes.dex */
public final class ag {
    public static Thread start(Runnable runnable, String str) {
        Thread thread;
        if (runnable == null) {
            return null;
        }
        if (str == null) {
            thread = new Thread(runnable);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.start();
        return thread;
    }

    public static Thread start(Runnable runnable) {
        return start(runnable, null);
    }
}
