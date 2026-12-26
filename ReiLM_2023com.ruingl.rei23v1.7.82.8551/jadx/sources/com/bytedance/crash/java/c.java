package com.bytedance.crash.java;

import java.io.File;

/* compiled from: ICrashDisposer.java */
/* loaded from: classes.dex */
public interface c {
    void a(long j, Thread thread, Throwable th, String str, File file, String str2, boolean z, boolean z2);

    boolean needDisposeException(Throwable th);
}
