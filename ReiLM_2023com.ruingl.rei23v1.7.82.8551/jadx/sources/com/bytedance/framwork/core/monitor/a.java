package com.bytedance.framwork.core.monitor;

/* compiled from: FpsMonitor.java */
@Deprecated
/* loaded from: classes.dex */
public class a {

    /* compiled from: FpsMonitor.java */
    /* renamed from: com.bytedance.framwork.core.monitor.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0087a {
        void fpsCallBack(String str, double d);
    }

    /* compiled from: FpsMonitor.java */
    /* loaded from: classes.dex */
    public interface b {
        void onFrame(String str, long j);
    }

    public static void start(String str) {
    }

    public static void stop() {
    }

    public boolean getMonitorFPSStatus(String str) {
        return false;
    }

    public void setIFPSCallBack(InterfaceC0087a interfaceC0087a) {
    }

    public void setIFrameCallBack(b bVar) {
    }
}
