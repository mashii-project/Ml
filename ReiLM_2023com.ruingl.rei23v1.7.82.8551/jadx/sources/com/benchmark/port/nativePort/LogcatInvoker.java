package com.benchmark.port.nativePort;

import com.benchmark.tools.BXByteBenchLibsLoader;

/* loaded from: classes.dex */
public class LogcatInvoker {
    public static void Log(byte b2, String str, String str2) {
    }

    private static native void nativeSetLogLevel(byte b2);

    static {
        BXByteBenchLibsLoader.loadLibs();
        if (BXByteBenchLibsLoader.isLibsLoaded()) {
            return;
        }
        BXByteBenchLibsLoader.loadLibs();
    }

    public static void setLogLevel(byte b2) {
        if (BXByteBenchLibsLoader.isLibsLoaded()) {
            nativeSetLogLevel(b2);
        }
    }
}
