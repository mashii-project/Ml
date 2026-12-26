package com.bytedance.crash.util;

import android.os.Process;
import java.io.File;
import java.util.List;

/* compiled from: FdCollector.java */
/* loaded from: classes.dex */
public final class l {
    public static List<String> collect() {
        return NativeTools.get().getFdListForAPM();
    }

    public static int fdCount() {
        try {
            return new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
