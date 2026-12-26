package com.bytedance.common.util;

import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* compiled from: JellyBeanMR1V17Compat.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    static final boolean f1676a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final long f1677b = 1000000;

    /* renamed from: c, reason: collision with root package name */
    private static a f1678c;

    /* compiled from: JellyBeanMR1V17Compat.java */
    /* loaded from: classes.dex */
    private static class a {
        public String getWebViewDefaultUserAgent(Context context) {
            return null;
        }

        public void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
        }

        private a() {
        }

        public float getWebViewScale(WebView webView) {
            if (webView == null) {
                return 1.0f;
            }
            try {
                return webView.getScale();
            } catch (Exception e) {
                e.printStackTrace();
                return 1.0f;
            }
        }
    }

    /* compiled from: JellyBeanMR1V17Compat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.common.util.f.a
        public void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
            try {
                webSettings.setMediaPlaybackRequiresUserGesture(z);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.bytedance.common.util.f.a
        public float getWebViewScale(WebView webView) {
            if (webView == null) {
                return 1.0f;
            }
            try {
                return webView.getScale();
            } catch (Exception e) {
                e.printStackTrace();
                return 1.0f;
            }
        }

        @Override // com.bytedance.common.util.f.a
        public String getWebViewDefaultUserAgent(Context context) {
            try {
                return WebSettings.getDefaultUserAgent(context);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            f1678c = new b();
        } else {
            f1678c = new a();
        }
    }

    public static void setMediaPlaybackRequiresUserGesture(WebSettings webSettings, boolean z) {
        f1678c.setMediaPlaybackRequiresUserGesture(webSettings, z);
    }

    public static float getWebViewScale(WebView webView) {
        return f1678c.getWebViewScale(webView);
    }

    public static String getWebViewDefaultUserAgent(Context context) {
        return f1678c.getWebViewDefaultUserAgent(context);
    }
}
