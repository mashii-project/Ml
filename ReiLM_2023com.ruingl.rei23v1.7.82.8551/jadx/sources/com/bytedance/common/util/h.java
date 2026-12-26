package com.bytedance.common.util;

import android.os.Build;
import android.webkit.WebView;

/* compiled from: KitKatV19Compat.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static a f1680a;

    /* compiled from: KitKatV19Compat.java */
    /* loaded from: classes.dex */
    private static class a {
        public void setWebContentsDebuggingEnabled(boolean z) {
        }

        private a() {
        }
    }

    /* compiled from: KitKatV19Compat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.common.util.h.a
        public void setWebContentsDebuggingEnabled(boolean z) {
            try {
                WebView.setWebContentsDebuggingEnabled(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f1680a = new b();
        } else {
            f1680a = new a();
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        f1680a.setWebContentsDebuggingEnabled(z);
    }
}
