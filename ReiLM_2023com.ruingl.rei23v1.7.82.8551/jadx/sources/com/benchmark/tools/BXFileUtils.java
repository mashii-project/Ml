package com.benchmark.tools;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes.dex */
public class BXFileUtils {
    public static void setPermissions(String str, int i) {
        BXJavaCalls.callStaticMethod("android.os.FileUtils", "setPermissions", str, Integer.valueOf(i), -1, -1);
    }

    public static void close(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }
}
