package com.bytedance.common.util;

import android.os.Build;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* compiled from: IceCreamSandwichV14Compat.java */
/* loaded from: classes.dex */
public class d {
    public static final int FONT_SIZE_BIG = 3;
    public static final int FONT_SIZE_LARGE = 4;
    public static final int FONT_SIZE_NORMAL = 2;
    public static final int FONT_SIZE_SMALL = 1;
    public static final int UIOPTION_SPLIT_ACTION_BAR_WHEN_NARROW = 1;

    /* renamed from: a, reason: collision with root package name */
    static final a f1672a;

    /* renamed from: b, reason: collision with root package name */
    private static final int f1673b = 100;

    /* renamed from: c, reason: collision with root package name */
    private static final int f1674c = 75;
    private static final int d = 125;
    private static final int e = 150;

    /* compiled from: IceCreamSandwichV14Compat.java */
    /* loaded from: classes.dex */
    private static class a {
        public void setUiOptions(Window window, int i) {
        }

        public void setUiOptions(Window window, int i, int i2) {
        }

        private a() {
        }

        public void setWebViewTextSize(WebView webView, int i) {
            WebSettings.TextSize textSize = WebSettings.TextSize.NORMAL;
            if (i == 3) {
                textSize = WebSettings.TextSize.LARGER;
            } else if (i == 1) {
                textSize = WebSettings.TextSize.SMALLER;
            } else if (i == 4) {
                textSize = WebSettings.TextSize.LARGEST;
            }
            webView.getSettings().setTextSize(textSize);
        }
    }

    /* compiled from: IceCreamSandwichV14Compat.java */
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super();
        }

        @Override // com.bytedance.common.util.d.a
        public void setWebViewTextSize(WebView webView, int i) {
            int i2 = i == 1 ? 75 : 100;
            if (i == 3) {
                i2 = 125;
            }
            if (i == 4) {
                i2 = d.e;
            }
            webView.getSettings().setTextZoom(i2);
        }

        @Override // com.bytedance.common.util.d.a
        public void setUiOptions(Window window, int i) {
            window.setUiOptions(i);
        }

        @Override // com.bytedance.common.util.d.a
        public void setUiOptions(Window window, int i, int i2) {
            window.setUiOptions(i, i2);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f1672a = new b();
        } else {
            f1672a = new a();
        }
    }

    public static void setWebViewTextSize(WebView webView, int i) {
        f1672a.setWebViewTextSize(webView, i);
    }

    public static void setUiOptions(Window window, int i, int i2) {
        f1672a.setUiOptions(window, i, i2);
    }

    public static void setUiOptions(Window window, int i) {
        f1672a.setUiOptions(window, i);
    }
}
