package com.bytedance.monitor.collector;

/* compiled from: AbsLooperDispatchListener.java */
/* loaded from: classes.dex */
public abstract class a {
    public static long cpuTime;
    public static long uptime;
    public volatile boolean isHasDispatchStart = false;

    public boolean isValid() {
        return false;
    }

    public void dispatchStart(String str) {
        this.isHasDispatchStart = true;
    }

    public void dispatchEnd(String str) {
        this.isHasDispatchStart = false;
    }
}
