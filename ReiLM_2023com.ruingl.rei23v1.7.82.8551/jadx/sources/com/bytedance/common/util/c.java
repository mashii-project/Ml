package com.bytedance.common.util;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.Method;

/* compiled from: HoneyCombV11Compat.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    static Method f1669a;

    /* renamed from: b, reason: collision with root package name */
    static Method f1670b;

    /* renamed from: c, reason: collision with root package name */
    static boolean f1671c;

    /* compiled from: HoneyCombV11Compat.java */
    /* loaded from: classes.dex */
    static class a {
        a() {
        }

        public static Context getContext(AlertDialog.Builder builder) {
            return builder.getContext();
        }

        public static int getLargeMemoryClass(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }

        public static void setDisplayZoomControl(WebSettings webSettings, boolean z) {
            webSettings.setDisplayZoomControls(z);
        }

        public static void pauseWebView(WebView webView) {
            webView.onPause();
        }

        public static void resumeWebView(WebView webView) {
            webView.onResume();
        }
    }

    public static Context getContext(Context context, AlertDialog.Builder builder) {
        return Build.VERSION.SDK_INT >= 11 ? a.getContext(builder) : context;
    }

    public static void setDisplayZoomControl(WebSettings webSettings, boolean z) {
        if (Build.VERSION.SDK_INT >= 11) {
            a.setDisplayZoomControl(webSettings, z);
        }
    }

    public static void pauseWebView(WebView webView) {
        if (webView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            a.pauseWebView(webView);
            return;
        }
        a();
        Method method = f1669a;
        if (method != null) {
            try {
                method.invoke(webView, (Object[]) null);
            } catch (Exception unused) {
            }
        }
    }

    public static void resumeWebView(WebView webView) {
        if (webView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 11) {
            a.resumeWebView(webView);
            return;
        }
        a();
        Method method = f1670b;
        if (method != null) {
            try {
                method.invoke(webView, (Object[]) null);
            } catch (Exception unused) {
            }
        }
    }

    private static void a() {
        if (f1671c) {
            return;
        }
        f1671c = true;
        try {
            f1669a = WebView.class.getMethod("onPause", (Class[]) null);
            f1670b = WebView.class.getMethod("onResume", (Class[]) null);
        } catch (Exception unused) {
        }
    }

    public static int getLargeMemoryClass(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 11) {
            try {
                return a.getLargeMemoryClass(activityManager);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }
}
