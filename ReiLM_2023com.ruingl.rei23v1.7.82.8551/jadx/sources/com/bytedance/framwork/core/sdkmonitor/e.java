package com.bytedance.framwork.core.sdkmonitor;

import java.io.Closeable;

/* compiled from: IoUtil.java */
/* loaded from: classes.dex */
public class e {
    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
