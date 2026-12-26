package com.bytedance.crash.util;

import android.app.ActivityManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* compiled from: JellyBeanV16Compat.java */
/* loaded from: classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private static final a f2255a;

    /* compiled from: JellyBeanV16Compat.java */
    /* loaded from: classes.dex */
    private static class a {
        long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }

        private a() {
        }

        void setViewBackground(View view, Drawable drawable) {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* compiled from: JellyBeanV16Compat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.crash.util.s.a
        public void setViewBackground(View view, Drawable drawable) {
            try {
                view.setBackground(drawable);
            } catch (Throwable unused) {
                view.setBackgroundDrawable(drawable);
            }
        }

        @Override // com.bytedance.crash.util.s.a
        public long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 16) {
            f2255a = new b();
        } else {
            f2255a = new a();
        }
    }

    public static void setViewBackground(View view, Drawable drawable) {
        f2255a.setViewBackground(view, drawable);
    }

    public static long getTotalMem(ActivityManager.MemoryInfo memoryInfo) {
        return f2255a.getTotalMem(memoryInfo);
    }
}
