package com.bytedance.apm.block;

/* compiled from: NpthApmBlockApi.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static Runnable f648a;

    /* renamed from: b, reason: collision with root package name */
    private static Runnable f649b;

    /* renamed from: c, reason: collision with root package name */
    private static Runnable f650c;

    public static void notifyANR() {
    }

    public static void notifySigQuit() {
    }

    public static void notifySigQuitEnd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable) {
        f648a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Runnable runnable) {
        f649b = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Runnable runnable) {
        f650c = runnable;
    }
}
