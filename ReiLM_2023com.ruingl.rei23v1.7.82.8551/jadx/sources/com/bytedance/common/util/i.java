package com.bytedance.common.util;

import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* compiled from: LollipopV21Compat.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static a f1681a;

    /* compiled from: LollipopV21Compat.java */
    /* loaded from: classes.dex */
    private static class a {
        public void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        }

        public void setMixedContentMode(WebSettings webSettings, int i) {
        }

        private a() {
        }
    }

    /* compiled from: LollipopV21Compat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.common.util.i.a
        public void setMixedContentMode(WebSettings webSettings, int i) {
            if (webSettings != null) {
                try {
                    webSettings.setMixedContentMode(i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.bytedance.common.util.i.a
        public void setAcceptThirdPartyCookies(WebView webView, boolean z) {
            if (webView != null) {
                try {
                    CookieManager.getInstance().setAcceptThirdPartyCookies(webView, z);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f1681a = new b();
        } else {
            f1681a = new a();
        }
    }

    public static void setMixedContentMode(WebSettings webSettings, int i) {
        f1681a.setMixedContentMode(webSettings, i);
    }

    public static void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        f1681a.setAcceptThirdPartyCookies(webView, z);
    }
}
