package com.bytedance.crash.nativecrash.hook;

import android.content.Context;
import com.bytedance.crash.jni.b;

/* loaded from: classes.dex */
public class Hook {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f1983a;

    private static native long doGetAddr_GOTHook_refresh();

    private static native long doGetAddr_GOTHook_register();

    public static void init(Context context) {
        if (f1983a) {
            return;
        }
        f1983a = b.loadLibrary(context, "hook");
    }

    public static long getAddr_GOTHook_register() {
        if (f1983a) {
            return doGetAddr_GOTHook_register();
        }
        return 0L;
    }

    public static long getAddr_GOTHook_refresh() {
        if (f1983a) {
            return doGetAddr_GOTHook_refresh();
        }
        return 0L;
    }
}
