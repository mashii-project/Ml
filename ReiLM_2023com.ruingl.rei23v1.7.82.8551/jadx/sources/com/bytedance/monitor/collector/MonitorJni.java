package com.bytedance.monitor.collector;

/* loaded from: classes.dex */
public class MonitorJni {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void disableBinderHook();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doCloseLockStackTrace();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doCollect();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doDestroy();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doDisableAtrace();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String doDumpAtrace();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String doDumpAtraceRange(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doDumpAtraceRangeToALog(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doEnableAtrace(int i, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doEnableLock();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long doGetCpuTime(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String doGetSchedInfo(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doInit();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doOpenLockStackTrace();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doStart();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void doStop();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void dumpProcInfoTimeRangeToALog(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void enableBinderHook();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String getProcInfoTimeRange(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String getProcInfos();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void keepProcHyperOpen(boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setAlogInstance(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setBufferSize(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void startHyperMonitor();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void stopHyperMonitor();
}
