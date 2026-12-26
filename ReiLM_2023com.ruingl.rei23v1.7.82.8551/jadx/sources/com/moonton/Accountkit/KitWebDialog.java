package com.moonton.Accountkit;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.share.internal.MessengerShareContentUtility;
import com.just.agentweb.DefaultWebClient;
import java.util.List;

/* loaded from: classes2.dex */
public class KitWebDialog extends Dialog {
    private ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private boolean m_bIsEnumlator;
    private boolean m_bIsKeybarodHide;
    private boolean m_bIsLoadURL;
    private int m_iBottom;
    private int m_iCurrentKeybaordIndex;
    private int m_iCurrentKeyboardHeight;
    private int m_iLeft;
    private int m_iRight;
    private int m_iTop;
    private FrameLayout m_kContent;
    private FrameLayout m_kFrameLayout;
    private KitUnityJavaScriptNative m_kKitUnityJavaScriptNative;
    private WebView m_kWebView;
    private String m_sGameObjectName;
    private String m_sHideKeyboardCommand;
    private String m_sLang;
    private String m_sParams;
    private String m_sPlayerDeviceID;
    private String m_sPlayerID;
    private String m_sURL;

    public void HideSystemUI() {
    }

    public KitWebDialog(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        super(context, R.style.Theme.Holo.NoActionBar);
        this.m_kContent = null;
        this.m_iTop = 0;
        this.m_iLeft = 0;
        this.m_iBottom = 0;
        this.m_iRight = 0;
        this.m_kWebView = null;
        this.m_kFrameLayout = null;
        this.m_iCurrentKeyboardHeight = 0;
        this.m_sGameObjectName = "";
        this.m_sURL = "";
        this.m_sParams = "";
        this.m_sLang = "";
        this.m_sPlayerID = "";
        this.m_sPlayerDeviceID = "";
        this.m_bIsLoadURL = false;
        this.m_bIsEnumlator = false;
        this.m_sHideKeyboardCommand = "javascript:KeyboardNotify(false,0)";
        this.m_bIsKeybarodHide = true;
        this.m_iCurrentKeybaordIndex = 0;
        this.m_sGameObjectName = str;
        this.m_sURL = str2;
        this.m_sParams = str3;
        this.m_sLang = str4;
        this.m_sPlayerID = str5;
        this.m_sPlayerDeviceID = str6;
        this.m_bIsEnumlator = CheckQEmuDriverFile().booleanValue();
        InitWebDialog();
        createWebview();
    }

    public String GetNativeLanguage() {
        return this.m_sLang;
    }

    public void ReleaseResources() {
        WebView webView = this.m_kWebView;
        if (webView != null) {
            webView.removeAllViews();
            this.m_kWebView.destroy();
            this.m_kWebView = null;
        }
    }

    public String GetGameObjectName() {
        return this.m_sGameObjectName;
    }

    /* loaded from: classes2.dex */
    class DelayHideKeybarod implements Runnable {
        private int m_iKeybaordIndex;

        public DelayHideKeybarod(int i) {
            this.m_iKeybaordIndex = 0;
            this.m_iKeybaordIndex = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KitWebDialog.this.m_kWebView == null || this.m_iKeybaordIndex != KitWebDialog.this.m_iCurrentKeybaordIndex || !KitWebDialog.this.m_bIsKeybarodHide || KitWebDialog.this.m_bIsEnumlator) {
                return;
            }
            KitWebDialog.this.m_kWebView.loadUrl(KitWebDialog.this.m_sHideKeyboardCommand);
            Log.d(EntryPoint.TAG, "Hide keyboard");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class WindowInsetsAnimationCallback extends WindowInsetsAnimation.Callback {
        @Override // android.view.WindowInsetsAnimation.Callback
        public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
            return windowInsets;
        }

        public WindowInsetsAnimationCallback() {
            super(1);
        }

        @Override // android.view.WindowInsetsAnimation.Callback
        public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
            super.onEnd(windowInsetsAnimation);
            if (KitWebDialog.this.m_kWebView == null || KitWebDialog.this.m_kWebView.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
                return;
            }
            KitWebDialog.this.m_kWebView.loadUrl(KitWebDialog.this.m_sHideKeyboardCommand);
            Log.d(EntryPoint.TAG, "Hide keyboard");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class GlobalLayoutListener implements ViewTreeObserver.OnGlobalLayoutListener {
        private GlobalLayoutListener() {
        }

        /* synthetic */ GlobalLayoutListener(KitWebDialog kitWebDialog, GlobalLayoutListener globalLayoutListener) {
            this();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            KitWebDialog.this.m_kContent.getWindowVisibleDisplayFrame(rect);
            boolean z = Math.abs(rect.height() - KitWebDialog.this.m_kContent.getHeight()) > 0;
            int height = KitWebDialog.this.displaySize().y - rect.height();
            if (KitWebDialog.this.m_bIsLoadURL) {
                if (KitWebDialog.this.m_iCurrentKeyboardHeight != height || height == 0) {
                    if (z) {
                        KitWebDialog.this.m_bIsKeybarodHide = false;
                        KitWebDialog.this.m_iCurrentKeybaordIndex++;
                    } else {
                        KitWebDialog.this.m_bIsKeybarodHide = true;
                        KitWebDialog.this.m_iCurrentKeybaordIndex++;
                        Handler handler = new Handler();
                        KitWebDialog kitWebDialog = KitWebDialog.this;
                        handler.postDelayed(new DelayHideKeybarod(kitWebDialog.m_iCurrentKeybaordIndex), 200L);
                    }
                    KitWebDialog.this.m_iCurrentKeyboardHeight = height;
                }
                if (z) {
                    KitWebDialog.this.HideSystemUI();
                }
            }
        }
    }

    protected void InitWebDialog() {
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(Color.argb(0, 0, 0, 0)));
        window.addFlags(32);
        window.setSoftInputMode(16);
        if (Build.VERSION.SDK_INT < 16) {
            window.addFlags(1024);
        } else {
            HideSystemUI();
        }
        window.setFlags(1024, 1024);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.m_kContent = frameLayout;
        frameLayout.setVisibility(0);
        addContentView(this.m_kContent, new ViewGroup.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT < 31) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.m_kContent.setWindowInsetsAnimationCallback(new WindowInsetsAnimationCallback());
            } else {
                this.globalLayoutListener = new GlobalLayoutListener(this, null);
                this.m_kContent.getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
            }
        }
        updateContentSize();
        showDialog();
        HideSystemUI();
    }

    @Override // android.app.Dialog
    protected void onStop() {
        if (this.m_kContent != null && this.globalLayoutListener != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.m_kContent.getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
            } else {
                this.m_kContent.getViewTreeObserver().removeGlobalOnLayoutListener(this.globalLayoutListener);
            }
        }
        super.onStop();
    }

    Point displaySize() {
        Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 19) {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            return point;
        }
        if (Build.VERSION.SDK_INT >= 13) {
            Point point2 = new Point();
            defaultDisplay.getSize(point2);
            return point2;
        }
        return new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
    }

    public void updateContentSize() {
        Window window = getWindow();
        Point displaySize = displaySize();
        int max = Math.max(0, (displaySize.x - this.m_iLeft) - this.m_iRight);
        int max2 = Math.max(0, (displaySize.y - this.m_iTop) - this.m_iBottom);
        if (max == 0 || max2 == 0) {
            Log.w(EntryPoint.TAG, "The inset is lager then screen size. Webview will not show. Please check your insets setting.");
            return;
        }
        window.setLayout(max, max2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 51;
        attributes.x = this.m_iLeft;
        attributes.y = this.m_iTop;
        window.setAttributes(attributes);
    }

    private void showDialog() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Window window = getWindow();
                try {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                } catch (Throwable th) {
                    Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th.toString());
                }
                try {
                    window.getDecorView().setSystemUiVisibility(1542);
                } catch (Throwable th2) {
                    Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th2.toString());
                }
                try {
                    window.setFlags(1024, 1024);
                } catch (Throwable th3) {
                    Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th3.toString());
                }
                try {
                    window.addFlags(134217728);
                } catch (Throwable th4) {
                    Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th4.toString());
                }
                show();
                window.clearFlags(8);
                return;
            } catch (Throwable th5) {
                Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th5.toString());
            }
        }
        if (Build.VERSION.SDK_INT >= 19) {
            Window window2 = getWindow();
            try {
                window2.setFlags(8, 8);
            } catch (Throwable th6) {
                Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th6.toString());
            }
            try {
                window2.getDecorView().setSystemUiVisibility(1542);
            } catch (Throwable th7) {
                Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th7.toString());
            }
            try {
                window2.setFlags(1024, 1024);
            } catch (Throwable th8) {
                Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th8.toString());
            }
            try {
                window2.addFlags(134217728);
            } catch (Throwable th9) {
                Log.e(EntryPoint.TAG, "showDialog, Throwable: " + th9.toString());
            }
            show();
            window2.clearFlags(8);
            return;
        }
        show();
    }

    public static Boolean CheckQEmuDriverFile() {
        if (Build.BOARD.toLowerCase().contains("droid4x")) {
            return true;
        }
        String str = Build.BOARD;
        String str2 = Build.BRAND;
        String str3 = Build.DEVICE;
        String str4 = Build.HARDWARE;
        String str5 = Build.MODEL;
        String str6 = Build.PRODUCT;
        if (str.compareTo("unknown") == 0 || str2.compareTo(MessengerShareContentUtility.TEMPLATE_GENERIC_TYPE) == 0 || str3.compareTo(MessengerShareContentUtility.TEMPLATE_GENERIC_TYPE) == 0 || str5.compareTo("sdk") == 0 || str6.compareTo("sdk") == 0 || str4.compareTo("goldfish") == 0) {
            return true;
        }
        return false;
    }

    void createWebview() {
        WebView webView = new WebView(getContext());
        this.m_kWebView = webView;
        webView.setVisibility(0);
        this.m_kWebView.setFocusable(true);
        this.m_kWebView.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.m_kWebView, true);
        }
        this.m_kWebView.setWebChromeClient(new WebChromeClient());
        this.m_kWebView.setWebViewClient(new WebViewClient() { // from class: com.moonton.Accountkit.KitWebDialog.1
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i, String str, String str2) {
                KitWebDialog.this.m_kWebView.loadUrl("about:blank");
                KitWebDialog.this.m_kWebView.canGoBack();
                KitWebDialog.this.m_kWebView.canGoForward();
                if (KitWebDialog.this.m_kKitUnityJavaScriptNative != null) {
                    KitWebDialog.this.m_kKitUnityJavaScriptNative.SendErrorMessageToUnity(str);
                    KitWebDialog.this.m_kKitUnityJavaScriptNative.OnClose();
                    KitWebDialog.this.ReleaseResources();
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, final SslErrorHandler sslErrorHandler, SslError sslError) {
                try {
                    AlertDialog.Builder builder = new AlertDialog.Builder(KitWebDialog.this.getContext());
                    builder.setMessage("do u want to view the web?");
                    builder.setPositiveButton("continue", new DialogInterface.OnClickListener() { // from class: com.moonton.Accountkit.KitWebDialog.1.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            sslErrorHandler.proceed();
                        }
                    });
                    builder.setNegativeButton("cancel", new DialogInterface.OnClickListener() { // from class: com.moonton.Accountkit.KitWebDialog.1.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i) {
                            sslErrorHandler.cancel();
                        }
                    });
                    builder.create().show();
                } catch (Throwable th) {
                    if (KitWebDialog.this.m_kKitUnityJavaScriptNative != null) {
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.SendErrorMessageToUnity(th.toString());
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.OnClose();
                        KitWebDialog.this.ReleaseResources();
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                KitWebDialog.this.m_kWebView.canGoBack();
                KitWebDialog.this.m_kWebView.canGoForward();
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                String str2;
                try {
                    KitWebDialog.this.m_kWebView.canGoBack();
                    KitWebDialog.this.m_kWebView.canGoForward();
                    if (!KitWebDialog.this.m_bIsLoadURL) {
                        if (KitWebDialog.this.m_bIsEnumlator) {
                            str2 = "javascript:LoadPage(\"" + KitWebDialog.this.m_sParams + "\",\"" + KitWebDialog.this.m_sLang + "\",\"" + KitWebDialog.this.m_sPlayerID + "\",\"" + KitWebDialog.this.m_sPlayerDeviceID + "\",true);";
                        } else {
                            str2 = "javascript:LoadPage(\"" + KitWebDialog.this.m_sParams + "\",\"" + KitWebDialog.this.m_sLang + "\",\"" + KitWebDialog.this.m_sPlayerID + "\",\"" + KitWebDialog.this.m_sPlayerDeviceID + "\");";
                        }
                        webView2.loadUrl(str2);
                    }
                    KitWebDialog.this.m_bIsLoadURL = true;
                } catch (Throwable th) {
                    if (KitWebDialog.this.m_kKitUnityJavaScriptNative != null) {
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.SendErrorMessageToUnity(th.toString());
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.OnClose();
                        KitWebDialog.this.ReleaseResources();
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView webView2, String str) {
                KitWebDialog.this.m_kWebView.canGoBack();
                KitWebDialog.this.m_kWebView.canGoForward();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                try {
                    KitWebDialog.this.m_kWebView.canGoBack();
                    KitWebDialog.this.m_kWebView.canGoForward();
                    if (!str.startsWith(DefaultWebClient.HTTP_SCHEME) && !str.startsWith("https://") && !str.startsWith("file://") && !str.startsWith("javascript:")) {
                        webView2.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    if (KitWebDialog.this.m_kKitUnityJavaScriptNative != null) {
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.SendErrorMessageToUnity(th.toString());
                        KitWebDialog.this.m_kKitUnityJavaScriptNative.OnClose();
                        KitWebDialog.this.ReleaseResources();
                    }
                    return false;
                }
            }
        });
        try {
            WebSettings settings = this.m_kWebView.getSettings();
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setJavaScriptEnabled(true);
            if (Build.VERSION.SDK_INT >= 16) {
                settings.setAllowUniversalAccessFromFileURLs(true);
            }
            settings.setDatabaseEnabled(true);
            settings.setDomStorageEnabled(true);
            this.m_kWebView.setBackgroundColor(0);
            if (this.m_kFrameLayout == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.m_kFrameLayout = frameLayout;
                addContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                this.m_kFrameLayout.setFocusable(true);
                this.m_kFrameLayout.setFocusableInTouchMode(true);
            }
            this.m_kFrameLayout.addView(this.m_kWebView, new FrameLayout.LayoutParams(-1, -1, 0));
            this.m_kWebView.setClickable(true);
            this.m_kWebView.setFocusable(true);
            this.m_kWebView.setLayerType(1, null);
            Log.d(EntryPoint.TAG, "Webview, loadUrl: " + this.m_sURL);
            this.m_kWebView.clearCache(true);
            this.m_kWebView.loadUrl(this.m_sURL);
            KitUnityJavaScriptNative kitUnityJavaScriptNative = new KitUnityJavaScriptNative(this);
            this.m_kKitUnityJavaScriptNative = kitUnityJavaScriptNative;
            this.m_kWebView.addJavascriptInterface(kitUnityJavaScriptNative, "UnityNative");
        } catch (Throwable th) {
            KitUnityJavaScriptNative kitUnityJavaScriptNative2 = this.m_kKitUnityJavaScriptNative;
            if (kitUnityJavaScriptNative2 != null) {
                kitUnityJavaScriptNative2.SendErrorMessageToUnity(th.toString());
                this.m_kKitUnityJavaScriptNative.OnClose();
                ReleaseResources();
            }
        }
    }
}
