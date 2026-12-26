package com.bytedance.crash.util;

import android.os.Build;
import android.os.Debug;

/* compiled from: DebugMemInfoCompat.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final a f2239a;

    /* compiled from: DebugMemInfoCompat.java */
    /* loaded from: classes.dex */
    private static class a {
        int getTotalPrivateClean(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        int getTotalSharedClean(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        int getTotalSwappablePss(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        private a() {
        }
    }

    /* compiled from: DebugMemInfoCompat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.crash.util.f.a
        public int getTotalPrivateClean(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }

        @Override // com.bytedance.crash.util.f.a
        public int getTotalSharedClean(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.bytedance.crash.util.f.a
        public int getTotalSwappablePss(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f2239a = new b();
        } else {
            f2239a = new a();
        }
    }

    public static int getTotalPrivateClean(Debug.MemoryInfo memoryInfo) {
        return f2239a.getTotalPrivateClean(memoryInfo);
    }

    public static int getTotalSharedClean(Debug.MemoryInfo memoryInfo) {
        return f2239a.getTotalSharedClean(memoryInfo);
    }

    public static int getTotalSwappablePss(Debug.MemoryInfo memoryInfo) {
        return f2239a.getTotalSwappablePss(memoryInfo);
    }
}
