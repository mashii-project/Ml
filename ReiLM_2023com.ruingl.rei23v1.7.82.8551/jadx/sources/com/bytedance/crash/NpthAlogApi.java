package com.bytedance.crash;

import java.util.List;

/* loaded from: classes.dex */
public class NpthAlogApi {

    /* renamed from: a, reason: collision with root package name */
    private static Runnable f1806a;

    /* renamed from: b, reason: collision with root package name */
    private static AlogGetFilesInterface f1807b;

    /* renamed from: c, reason: collision with root package name */
    private static AlogInitInterface f1808c;

    /* loaded from: classes.dex */
    interface AlogGetFilesInterface {
        List<String> getFiles(long j, String str);
    }

    /* loaded from: classes.dex */
    interface AlogInitInterface {
        boolean isInited();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable) {
        f1806a = runnable;
    }

    public static boolean sAlogFlushInit() {
        return f1806a != null;
    }

    public static void flushAlogSync() {
        Runnable runnable = f1806a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(AlogGetFilesInterface alogGetFilesInterface) {
        f1807b = alogGetFilesInterface;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(AlogInitInterface alogInitInterface) {
        f1808c = alogInitInterface;
    }

    public static boolean getAlogFilesInit() {
        return f1807b != null;
    }

    public static boolean isAlogInit() {
        AlogInitInterface alogInitInterface = f1808c;
        return alogInitInterface != null && alogInitInterface.isInited();
    }

    public static List<String> getAlogFiles(long j, String str) {
        AlogGetFilesInterface alogGetFilesInterface = f1807b;
        if (alogGetFilesInterface == null) {
            return null;
        }
        return alogGetFilesInterface.getFiles(j, str);
    }
}
