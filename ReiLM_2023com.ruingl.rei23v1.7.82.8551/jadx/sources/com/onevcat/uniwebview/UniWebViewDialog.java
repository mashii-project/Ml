package com.onevcat.uniwebview;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.onevcat.uniwebview.UniJavascriptInterface;
import com.onevcat.uniwebview.VideoEnabledWebChromeClient;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class UniWebViewDialog extends Dialog implements OnKeyboardVisibilityListener {
    static final int ANIMATION_EDGE_BOTTOM = 3;
    static final int ANIMATION_EDGE_LEFT = 2;
    static final int ANIMATION_EDGE_NONE = 0;
    static final int ANIMATION_EDGE_RIGHT = 4;
    static final int ANIMATION_EDGE_TOP = 1;
    static String defaultUserAgent = "";
    static HashMap<String, String> presetUserAgent;
    private boolean _blockNetworkImageWhenPageStarted;
    private boolean _loadsImagesAutomatically;
    private Activity activity;
    private boolean animating;
    private boolean backButtonEnabled;
    public boolean canjump;
    private UniWebViewChromeClient chromeClient;
    private HashMap<String, String> headers;
    private int height;
    private boolean immersiveMode;
    private boolean isLoading;
    DialogListener listener;
    private boolean loadingInterrupted;
    private UniJavascriptInterface mUniJavascriptInterface;
    private boolean openLinksInExternalBrowser;
    private HashSet<String> permissionTrustDomains;
    private HashSet<String> schemes;
    private boolean showHTTPAuthPopUpWindow;
    private boolean showSpinnerWhileLoading;
    private ProgressDialog spinner;
    private String spinnerText;
    private HashSet<String> sslExceptionDomains;
    boolean touchFromAnotherDialog;
    private UniWebView uniWebView;
    private String userAgent;
    FrameLayout videoContainer;
    private float webViewAlpha;
    FrameLayout webViewContainer;
    private boolean webViewShowing;
    private boolean webViewVisible;
    private int width;
    private int x;
    private int y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface DialogListener {
        void onAddJavaScriptFinished(UniWebViewDialog uniWebViewDialog, String str);

        void onAnimationFinished(UniWebViewDialog uniWebViewDialog, String str);

        void onDialogClose(UniWebViewDialog uniWebViewDialog);

        void onDialogClosedByBackButton(UniWebViewDialog uniWebViewDialog);

        void onDialogKeyDown(UniWebViewDialog uniWebViewDialog, int i);

        void onHideTransitionFinished(UniWebViewDialog uniWebViewDialog, String str);

        void onJavaScriptFinished(UniWebViewDialog uniWebViewDialog, String str);

        void onLoadResource(UniWebViewDialog uniWebViewDialog, String str);

        void onPageFinished(UniWebViewDialog uniWebViewDialog, int i, String str);

        void onPageStarted(UniWebViewDialog uniWebViewDialog, String str);

        void onProgressChanged(UniWebViewDialog uniWebViewDialog, int i);

        void onReceivedError(UniWebViewDialog uniWebViewDialog, int i, String str, String str2);

        void onSendMessageReceived(UniWebViewDialog uniWebViewDialog, String str);

        void onShowTransitionFinished(UniWebViewDialog uniWebViewDialog, String str);

        void onToggledFullscreen(UniWebViewDialog uniWebViewDialog, boolean z);

        boolean shouldOverrideUrlLoading(UniWebViewDialog uniWebViewDialog, String str);
    }

    void print() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getUserAgent(UniWebViewDialog uniWebViewDialog, String str) {
        if (uniWebViewDialog != null) {
            return uniWebViewDialog.getUserAgent();
        }
        HashMap<String, String> hashMap = presetUserAgent;
        String str2 = hashMap != null ? hashMap.get(str) : null;
        return str2 != null ? str2 : defaultUserAgent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setUserAgent(UniWebViewDialog uniWebViewDialog, String str, String str2) {
        if (uniWebViewDialog != null) {
            uniWebViewDialog.setUserAgent(str2);
            HashMap<String, String> hashMap = presetUserAgent;
            if (hashMap != null) {
                hashMap.remove(str);
                if (presetUserAgent.size() <= 0) {
                    presetUserAgent = null;
                    return;
                }
                return;
            }
            return;
        }
        if (presetUserAgent == null) {
            presetUserAgent = new HashMap<>();
        }
        presetUserAgent.put(str, str2);
    }

    private String getUserAgent() {
        return this.userAgent;
    }

    private void setUserAgent(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            getWebView().getSettings().setUserAgentString(str);
        }
        this.userAgent = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getUrl() {
        UniWebView uniWebView = this.uniWebView;
        return uniWebView != null ? uniWebView.getUrl() : "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isCanGoBack() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            return uniWebView.canGoBack();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isCanGoForward() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            return uniWebView.canGoForward();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UniWebViewDialog(Activity activity, DialogListener dialogListener) {
        super(activity, R.style.Theme.Holo.NoActionBar);
        this.immersiveMode = true;
        this.showHTTPAuthPopUpWindow = true;
        this.spinnerText = "Loading...";
        this.canjump = true;
        this.backButtonEnabled = true;
        this.webViewAlpha = 1.0f;
        this.webViewShowing = false;
        this.webViewVisible = false;
        this._blockNetworkImageWhenPageStarted = true;
        this._loadsImagesAutomatically = true;
        this.userAgent = defaultUserAgent;
        this.touchFromAnotherDialog = false;
        this.mUniJavascriptInterface = null;
        this.activity = activity;
        this.listener = dialogListener;
        HashSet<String> hashSet = new HashSet<>();
        this.schemes = hashSet;
        hashSet.add("uniwebview");
        this.permissionTrustDomains = new HashSet<>();
        this.sslExceptionDomains = new HashSet<>();
        this.headers = new HashMap<>();
        prepareWindow();
        hideSystemUI();
        addWebViewContent();
        setBouncesEnabled(false);
        setKeyboardVisibilityListener(this);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.touchFromAnotherDialog) {
            return (this.webViewContainer.getVisibility() == 0) && isEventInside(motionEvent);
        }
        return UniWebViewManager.getInstance().handleTouchEvent(this, this.activity, motionEvent);
    }

    private boolean isEventInside(MotionEvent motionEvent) {
        return isViewContains(this.uniWebView, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    private boolean isViewContains(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i >= i3 && i <= i3 + view.getWidth() && i2 >= i4 && i2 <= i4 + view.getHeight();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        DialogListener dialogListener;
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.backButtonEnabled && !goBack() && (dialogListener = this.listener) != null) {
            dialogListener.onDialogClosedByBackButton(this);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            DialogListener dialogListener = this.listener;
            if (dialogListener != null) {
                dialogListener.onDialogKeyDown(this, keyCode);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        DialogListener dialogListener = this.listener;
        if (dialogListener != null) {
            dialogListener.onDialogClose(this);
        }
        try {
            this.uniWebView.stopLoading();
        } catch (Throwable unused) {
        }
        removeJavascriptInterface();
        try {
            this.uniWebView.getSettings().setJavaScriptEnabled(false);
            this.uniWebView.clearHistory();
            this.uniWebView.clearView();
        } catch (Throwable unused2) {
        }
        try {
            this.uniWebView.removeAllViews();
        } catch (Throwable unused3) {
        }
        try {
            this.uniWebView.freeMemory();
        } catch (Throwable unused4) {
        }
        try {
            this.uniWebView.destroy();
        } catch (Throwable unused5) {
        }
        this.uniWebView = null;
        try {
            ProgressDialog progressDialog = this.spinner;
            if (progressDialog != null) {
                progressDialog.dismiss();
                this.spinner = null;
            }
        } catch (Throwable unused6) {
        }
        try {
            FrameLayout frameLayout = this.videoContainer;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
                this.videoContainer = null;
            }
        } catch (Throwable unused7) {
        }
        try {
            FrameLayout frameLayout2 = this.webViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.removeAllViews();
                this.webViewContainer = null;
            }
        } catch (Throwable unused8) {
        }
        this.activity = null;
        this.listener = null;
        this.schemes = null;
        this.permissionTrustDomains = null;
        this.sslExceptionDomains = null;
        this.headers = null;
    }

    boolean getAnimating() {
        return this.animating;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashSet<String> getSchemes() {
        return this.schemes;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFrame(int i, int i2, int i3, int i4) {
        setPosition(i, i2);
        setSize(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPosition(int i, int i2) {
        this.x = i;
        this.y = i2;
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 17 && getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
            window.getDecorView().setLayoutDirection(0);
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = BadgeDrawable.TOP_START;
        attributes.x = 0;
        attributes.y = 0;
        this.webViewContainer.setX(i);
        this.webViewContainer.setY(i2);
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSize(int i, int i2) {
        this.width = Math.max(0, i);
        this.height = Math.max(0, i2);
        Window window = getWindow();
        Point displaySize = displaySize();
        window.setLayout(displaySize.x, displaySize.y);
        FrameLayout frameLayout = this.webViewContainer;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = this.width;
            layoutParams.height = this.height;
            this.webViewContainer.setLayoutParams(layoutParams);
        }
    }

    void updateFrame() {
        setPosition(this.x, this.y);
        setSize(this.width, this.height);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setShow(final boolean z, boolean z2, int i, float f, final String str) {
        boolean z3 = this.webViewVisible;
        if (z3 && z) {
            return false;
        }
        if ((!z3 && !z) || this.animating) {
            return false;
        }
        if (this.webViewShowing) {
            if (z == (this.webViewContainer.getVisibility() == 0)) {
                return false;
            }
        }
        if (z) {
            this.webViewVisible = true;
            showDialog();
            UniWebViewManager.getInstance().addShowingDialog(this);
            if (this.showSpinnerWhileLoading && this.isLoading) {
                showSpinner();
            }
        } else {
            this.webViewVisible = false;
            ((InputMethodManager) this.activity.getSystemService("input_method")).hideSoftInputFromWindow(this.uniWebView.getWindowToken(), 0);
            hideSpinner();
        }
        if (!z2 && i == 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewDialog.1
                @Override // java.lang.Runnable
                public void run() {
                    UniWebViewDialog.this.finishShowDialog(z, str);
                }
            }, 1L);
        } else {
            animatedShow(z, z2, i, f, str);
        }
        return true;
    }

    private void animatedShow(final boolean z, boolean z2, int i, float f, final String str) {
        this.animating = true;
        int i2 = (int) (f * 1000.0f);
        if (this.webViewContainer != null) {
            AnimationSet animationSet = new AnimationSet(false);
            Animation fadeAnimation = fadeAnimation(z, z2, i2);
            if (fadeAnimation != null) {
                animationSet.addAnimation(fadeAnimation);
            }
            Animation moveAnimation = moveAnimation(z, i, i2);
            if (moveAnimation != null) {
                animationSet.addAnimation(moveAnimation);
            }
            this.webViewContainer.startAnimation(animationSet);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewDialog.2
            @Override // java.lang.Runnable
            public void run() {
                UniWebViewDialog.this.animating = false;
                if (UniWebViewDialog.this.webViewContainer != null) {
                    UniWebViewDialog.this.webViewContainer.clearAnimation();
                }
                UniWebViewDialog.this.finishShowDialog(z, str);
            }
        }, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishShowDialog(boolean z, String str) {
        if (z) {
            show();
            FrameLayout frameLayout = this.webViewContainer;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            DialogListener dialogListener = this.listener;
            if (dialogListener != null) {
                dialogListener.onShowTransitionFinished(this, str);
                return;
            }
            return;
        }
        DialogListener dialogListener2 = this.listener;
        if (dialogListener2 != null) {
            dialogListener2.onHideTransitionFinished(this, str);
        }
        FrameLayout frameLayout2 = this.webViewContainer;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        hide();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean animateTo(final int i, final int i2, final int i3, final int i4, float f, float f2, final String str) {
        if (this.animating) {
            return false;
        }
        this.animating = true;
        int i5 = (int) (f * 1000.0f);
        int i6 = (int) (1000.0f * f2);
        if (this.webViewContainer != null) {
            AnimationSet animationSet = new AnimationSet(false);
            animationSet.addAnimation(moveToAnimation(i, i2, i5, i6));
            animationSet.addAnimation(sizeToAnimation(i3, i4, i5, i6));
            this.webViewContainer.startAnimation(animationSet);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewDialog.3
            @Override // java.lang.Runnable
            public void run() {
                UniWebViewDialog.this.animating = false;
                UniWebViewDialog.this.setFrame(i, i2, i3, i4);
                if (UniWebViewDialog.this.webViewContainer != null) {
                    UniWebViewDialog.this.webViewContainer.clearAnimation();
                }
                if (UniWebViewDialog.this.listener != null) {
                    UniWebViewDialog.this.listener.onAnimationFinished(UniWebViewDialog.this, str);
                }
            }
        }, i5 + i6);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBlockNetworkImageWhenPageStarted(boolean z) {
        this._blockNetworkImageWhenPageStarted = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getBlockNetworkImageWhenPageStarted() {
        return this._blockNetworkImageWhenPageStarted;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getLoadsImagesAutomatically() {
        return this._loadsImagesAutomatically;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void load(String str) {
        if (shouldOverride(str, false)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this._loadsImagesAutomatically = this.uniWebView.getSettings().getLoadsImagesAutomatically();
            } catch (Throwable th) {
                Logger.getInstance().critical("load, Throwable: " + th.toString());
            }
        }
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            uniWebView.loadUrl(str, this.headers);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reload() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            uniWebView.reload();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            uniWebView.stopLoading();
            UniWebViewClient client = this.uniWebView.getClient();
            if (client != null) {
                client.setUserStopped(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean shouldOverride(String str, boolean z) {
        URLLoadingResponser uRLLoadingResponser = new URLLoadingResponser(this.activity, this, str);
        if (!this.canjump || uRLLoadingResponser.canResponseBuiltinScheme() || uRLLoadingResponser.handleWithIntent()) {
            return true;
        }
        if (!uRLLoadingResponser.canResponseDefinedScheme()) {
            return (z && openUrlExternal(str)) || uRLLoadingResponser.handleWithThirdPartyApp();
        }
        DialogListener dialogListener = this.listener;
        if (dialogListener != null) {
            dialogListener.onSendMessageReceived(this, str);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void loadHTMLString(String str, String str2) {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView != null) {
            uniWebView.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addJavaScript(String str, final String str2) {
        if (str == null) {
            Logger.getInstance().critical("Trying to add null as js string. Aborting...");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                UniWebView uniWebView = this.uniWebView;
                if (uniWebView != null) {
                    uniWebView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.onevcat.uniwebview.UniWebViewDialog.4
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str3) {
                            if (UniWebViewDialog.this.listener != null) {
                                if (str3.equalsIgnoreCase("null")) {
                                    UniWebViewDialog.this.listener.onAddJavaScriptFinished(UniWebViewDialog.this, new UniWebViewResultPayload(str2, "0", "").toString());
                                } else {
                                    UniWebViewDialog.this.listener.onAddJavaScriptFinished(UniWebViewDialog.this, new UniWebViewResultPayload(str2, "-1", str3).toString());
                                }
                            }
                        }
                    });
                }
            } else {
                load(String.format("javascript:%s", str));
            }
        } catch (Throwable th) {
            Logger.getInstance().critical("UniWebViewDialog, addJavaScript, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void evaluateJavaScript(String str, final String str2) {
        if (str == null) {
            Logger.getInstance().critical("Trying to evaluate null as js string. Aborting...");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                UniWebView uniWebView = this.uniWebView;
                if (uniWebView != null) {
                    uniWebView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.onevcat.uniwebview.UniWebViewDialog.5
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(String str3) {
                            if (UniWebViewDialog.this.listener != null) {
                                if (str3.equalsIgnoreCase("null")) {
                                    UniWebViewDialog.this.listener.onJavaScriptFinished(UniWebViewDialog.this, new UniWebViewResultPayload(str2, "0", "").toString());
                                } else {
                                    UniWebViewDialog.this.listener.onJavaScriptFinished(UniWebViewDialog.this, new UniWebViewResultPayload(str2, "0", UniWebViewDialog.this.removeUTFCharacters(str3.replaceAll("^\"|\"$", "")).toString()).toString());
                                }
                            }
                        }
                    });
                    return;
                }
                return;
            }
            try {
                String trim = str.trim();
                while (trim.endsWith(";") && trim.length() != 0) {
                    trim = trim.substring(0, trim.length() - 1);
                }
                load(String.format("javascript:android.onData(%s)", trim));
            } catch (Throwable th) {
                Logger.getInstance().critical("UniWebViewDialog, evaluateJavaScript, load, Throwable: " + th.toString());
            }
        } catch (Throwable th2) {
            Logger.getInstance().critical("UniWebViewDialog, evaluateJavaScript, Throwable: " + th2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean goBack() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView == null || !uniWebView.canGoBack()) {
            return false;
        }
        this.uniWebView.goBack();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean goForward() {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView == null || !uniWebView.canGoForward()) {
            return false;
        }
        this.uniWebView.goForward();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void destroy() {
        if (this.uniWebView != null && Build.VERSION.SDK_INT >= 18) {
            this.uniWebView.loadUrl("about:blank");
        }
        UniWebViewManager.getInstance().removeShowingDialog(this);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void goBackground() {
        if (this.isLoading) {
            this.loadingInterrupted = true;
            UniWebView uniWebView = this.uniWebView;
            if (uniWebView != null) {
                uniWebView.stopLoading();
            }
        }
        if (this.webViewShowing) {
            AlertDialog alertDialog = this.chromeClient.getAlertDialog();
            if (alertDialog != null) {
                alertDialog.hide();
            }
            hide();
            UniWebView uniWebView2 = this.uniWebView;
            if (uniWebView2 != null) {
                uniWebView2.onPause();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void goForeground() {
        if (this.loadingInterrupted) {
            UniWebView uniWebView = this.uniWebView;
            if (uniWebView != null) {
                uniWebView.reload();
            }
            this.loadingInterrupted = false;
        }
        if (this.webViewShowing) {
            show();
            AlertDialog alertDialog = this.chromeClient.getAlertDialog();
            if (alertDialog != null) {
                alertDialog.show();
            }
            UniWebView uniWebView2 = this.uniWebView;
            if (uniWebView2 != null) {
                uniWebView2.onResume();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSpinnerText(String str) {
        if (str != null) {
            this.spinnerText = str;
        } else {
            this.spinnerText = "Loading...";
        }
        ProgressDialog progressDialog = this.spinner;
        if (progressDialog != null) {
            progressDialog.setMessage(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void showSpinner() {
        try {
            if (this.immersiveMode) {
                immersiveShow(this.spinner, getWindow());
            } else {
                ProgressDialog progressDialog = this.spinner;
                if (progressDialog != null) {
                    progressDialog.show();
                }
            }
        } catch (Throwable th) {
            Logger.getInstance().critical("showSpinner, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void hideSpinner() {
        try {
            this.spinner.hide();
        } catch (Throwable th) {
            Logger.getInstance().critical("hideSpinner, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBackgroundColor(float f, float f2, float f3, float f4) {
        int argb = Color.argb((int) (f4 * 255.0f), (int) (f * 255.0f), (int) (f2 * 255.0f), (int) (f3 * 255.0f));
        if (Build.VERSION.SDK_INT >= 16) {
            this.webViewContainer.setBackground(new ColorDrawable(argb));
            this.videoContainer.setBackground(new ColorDrawable(argb));
        } else {
            this.webViewContainer.setBackgroundColor(argb);
            this.videoContainer.setBackgroundColor(argb);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOpenLinksInExternalBrowser(boolean z) {
        this.openLinksInExternalBrowser = z;
    }

    private void prepareWindow() {
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.addFlags(32);
        window.setSoftInputMode(48);
        if (Build.VERSION.SDK_INT < 16) {
            window.addFlags(1024);
        } else {
            hideSystemUI();
        }
        window.setFlags(1024, 1024);
        window.setFlags(16777216, 16777216);
        if (Build.VERSION.SDK_INT >= 28) {
            int i = this.activity.getWindow().getAttributes().layoutInDisplayCutoutMode;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = i;
            getWindow().setAttributes(attributes);
        }
    }

    private void addWebViewContent() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.webViewContainer = frameLayout;
        frameLayout.setVisibility(0);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.videoContainer = frameLayout2;
        frameLayout2.setVisibility(4);
        UniWebView uniWebView = new UniWebView(this.activity) { // from class: com.onevcat.uniwebview.UniWebViewDialog.6
            @Override // com.onevcat.uniwebview.UniWebView
            public HashMap<String, String> getCustomizeHeaders() {
                return UniWebViewDialog.this.getHeaders();
            }
        };
        this.uniWebView = uniWebView;
        uniWebView.setClient(new UniWebViewClient(this));
        UniWebViewChromeClient uniWebViewChromeClient = new UniWebViewChromeClient(this.activity, this.webViewContainer, this.videoContainer, null, this.uniWebView, this);
        this.chromeClient = uniWebViewChromeClient;
        uniWebViewChromeClient.setOnToggledFullscreen(new VideoEnabledWebChromeClient.ToggledFullscreenCallback() { // from class: com.onevcat.uniwebview.UniWebViewDialog.7
            @Override // com.onevcat.uniwebview.VideoEnabledWebChromeClient.ToggledFullscreenCallback
            public void toggledFullscreen(boolean z) {
                if (UniWebViewDialog.this.listener != null) {
                    UniWebViewDialog.this.listener.onToggledFullscreen(UniWebViewDialog.this, z);
                }
            }
        });
        this.chromeClient.setOnProgressChanged(new VideoEnabledWebChromeClient.ProgressChangedCallback() { // from class: com.onevcat.uniwebview.UniWebViewDialog.8
            @Override // com.onevcat.uniwebview.VideoEnabledWebChromeClient.ProgressChangedCallback
            public void progressChanged(int i) {
                if (UniWebViewDialog.this.listener != null) {
                    UniWebViewDialog.this.listener.onProgressChanged(UniWebViewDialog.this, i);
                }
            }
        });
        this.uniWebView.setWebChromeClient(this.chromeClient);
        this.uniWebView.setDownloadListener(new DownloadListener() { // from class: com.onevcat.uniwebview.UniWebViewDialog.9
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                UniWebViewDialog.this.activity.startActivity(intent);
            }
        });
        this.uniWebView.setVisibility(0);
        this.uniWebView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.spinner = progressDialog;
        progressDialog.setCanceledOnTouchOutside(true);
        this.spinner.requestWindowFeature(1);
        this.spinner.setMessage(this.spinnerText);
        addContentView(this.videoContainer, new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.width, this.height);
        this.webViewContainer.setX(this.x);
        this.webViewContainer.setY(this.y);
        addContentView(this.webViewContainer, layoutParams);
        this.webViewContainer.addView(this.uniWebView);
        setBackgroundColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.webViewContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.onevcat.uniwebview.UniWebViewDialog.10
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Rect rect = new Rect();
                UniWebViewDialog.this.webViewContainer.getWindowVisibleDisplayFrame(rect);
                if (Math.abs(rect.height() - UniWebViewDialog.this.webViewContainer.getHeight()) > 128) {
                    UniWebViewDialog.this.hideSystemUI();
                }
            }
        });
    }

    boolean openUrlExternal(String str) {
        UniWebView uniWebView = this.uniWebView;
        if (uniWebView == null || uniWebView.getHitTestResult() == null) {
            Logger.getInstance().critical("Failed to open url due to dialog or webview being null. Url: " + str);
            return false;
        }
        if (!this.openLinksInExternalBrowser || this.uniWebView.getHitTestResult().getType() == 0) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            getContext().startActivity(intent);
            return true;
        } catch (Throwable th) {
            Logger.getInstance().critical("openUrlExternal, Throwable: " + th.toString());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= 16) {
            final View decorView = getWindow().getDecorView();
            final int i = 4;
            decorView.setSystemUiVisibility((Build.VERSION.SDK_INT < 19 || !this.immersiveMode) ? 4 : 3846);
            if (Build.VERSION.SDK_INT >= 19 && this.immersiveMode) {
                i = 5894;
            }
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.onevcat.uniwebview.UniWebViewDialog.11
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public void onSystemUiVisibilityChange(int i2) {
                    decorView.setOnSystemUiVisibilityChangeListener(null);
                    decorView.setSystemUiVisibility(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setLoading(boolean z) {
        this.isLoading = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isShowSpinnerWhileLoading() {
        return this.showSpinnerWhileLoading;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShowSpinnerWhileLoading(boolean z) {
        this.showSpinnerWhileLoading = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UniWebView getWebView() {
        return this.uniWebView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashSet<String> getSslExceptionDomains() {
        return this.sslExceptionDomains;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashSet<String> getPermissionTrustDomains() {
        return this.permissionTrustDomains;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getImmersiveMode() {
        return this.immersiveMode;
    }

    private void setKeyboardVisibilityListener(final OnKeyboardVisibilityListener onKeyboardVisibilityListener) {
        final View childAt = ((ViewGroup) findViewById(R.id.content)).getChildAt(0);
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.onevcat.uniwebview.UniWebViewDialog.12
            private final int EstimatedKeyboardDP;
            private boolean alreadyOpen;
            private final int defaultKeyboardHeightDP = 100;
            private final Rect rect;

            {
                this.EstimatedKeyboardDP = (Build.VERSION.SDK_INT >= 21 ? 48 : 0) + 100;
                this.rect = new Rect();
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int applyDimension = (int) TypedValue.applyDimension(1, this.EstimatedKeyboardDP, childAt.getResources().getDisplayMetrics());
                childAt.getWindowVisibleDisplayFrame(this.rect);
                boolean z = childAt.getRootView().getHeight() - (this.rect.bottom - this.rect.top) >= applyDimension;
                if (z == this.alreadyOpen) {
                    return;
                }
                this.alreadyOpen = z;
                OnKeyboardVisibilityListener onKeyboardVisibilityListener2 = onKeyboardVisibilityListener;
                if (onKeyboardVisibilityListener2 != null) {
                    onKeyboardVisibilityListener2.onVisibilityChanged(z);
                }
            }
        });
    }

    @Override // com.onevcat.uniwebview.OnKeyboardVisibilityListener
    public void onVisibilityChanged(boolean z) {
        if (z) {
            return;
        }
        new Handler().post(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewDialog.13
            @Override // java.lang.Runnable
            public void run() {
                UniWebViewDialog.this.hideSystemUI();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImmersiveMode(boolean z) {
        this.immersiveMode = z;
        hideSystemUI();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBouncesEnabled(boolean z) {
        if (z) {
            this.uniWebView.setOverScrollMode(0);
        } else {
            this.uniWebView.setOverScrollMode(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCalloutEnabled(boolean z) {
        this.uniWebView.calloutEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBackButtonEnabled(boolean z) {
        this.backButtonEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setZoomEnabled(boolean z) {
        this.uniWebView.getSettings().setBuiltInZoomControls(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getWebViewAlpha() {
        return this.webViewAlpha;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setWebViewAlpha(float f, boolean z) {
        if (f > 1.0f) {
            f = 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        this.webViewAlpha = f;
        if (z) {
            this.webViewContainer.setAlpha(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setHeaderField(String str, String str2) {
        if (str == null || str.length() == 0) {
            Logger.getInstance().critical("Trying to set null or empty key for header field. Please check you have set correct key.");
            return;
        }
        try {
            if (str2 == null) {
                this.headers.remove(str);
            } else {
                this.headers.put(str, str2);
            }
        } catch (Throwable th) {
            Logger.getInstance().critical("setHeaderField, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearHttpAuthUsernamePassword(String str, String str2) {
        getWebView().setHttpAuthUsernamePassword(str, str2, null, null);
    }

    private void immersiveShow(Dialog dialog, Window window) {
        Window window2 = dialog.getWindow();
        window2.setFlags(8, 8);
        dialog.show();
        this.webViewContainer.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            View decorView = window2.getDecorView();
            if (window != null) {
                decorView.setSystemUiVisibility(window.getDecorView().getWindowSystemUiVisibility());
            } else {
                decorView.setSystemUiVisibility(decorView.getWindowSystemUiVisibility());
            }
        }
        window2.clearFlags(8);
    }

    private void showDialog() {
        if (this.webViewShowing) {
            show();
            this.webViewContainer.setVisibility(0);
            return;
        }
        this.webViewShowing = true;
        if (Build.VERSION.SDK_INT >= 19 && this.immersiveMode) {
            immersiveShow(this, this.activity.getWindow());
        } else {
            show();
            this.webViewContainer.setVisibility(0);
        }
    }

    private Point displaySize() {
        Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 19 && this.immersiveMode) {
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

    private Animation fadeAnimation(boolean z, boolean z2, int i) {
        if (!z2) {
            return null;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(z ? 0.0f : getWebViewAlpha(), z ? getWebViewAlpha() : 0.0f);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setDuration(i);
        return alphaAnimation;
    }

    private Animation moveAnimation(boolean z, int i, int i2) {
        int i3;
        int i4;
        TranslateAnimation translateAnimation = null;
        if (i == 0) {
            return null;
        }
        Point displaySize = displaySize();
        int i5 = 0;
        if (i == 1) {
            i4 = -displaySize.y;
        } else {
            if (i == 2) {
                i3 = -displaySize.x;
            } else {
                if (i != 3) {
                    if (i == 4) {
                        i3 = displaySize.x;
                    }
                    return translateAnimation;
                }
                i4 = displaySize.y;
            }
            i5 = i3;
            i4 = 0;
        }
        translateAnimation = new TranslateAnimation(z ? i5 : 0.0f, z ? 0.0f : i5, z ? i4 : 0.0f, z ? 0.0f : i4);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(i2);
        return translateAnimation;
    }

    private Animation moveToAnimation(int i, int i2, int i3, int i4) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, i - this.x, 0.0f, i2 - this.y);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(i3);
        translateAnimation.setStartOffset(i4);
        return translateAnimation;
    }

    private Animation sizeToAnimation(int i, int i2, int i3, int i4) {
        ResizeAnimation resizeAnimation = new ResizeAnimation(this.webViewContainer, this.width, i, this.height, i2);
        resizeAnimation.setFillAfter(true);
        resizeAnimation.setDuration(i3);
        resizeAnimation.setStartOffset(i4);
        return resizeAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StringBuffer removeUTFCharacters(String str) {
        Matcher matcher = Pattern.compile("\\\\u(\\p{XDigit}{4})").matcher(str);
        StringBuffer stringBuffer = new StringBuffer(str.length());
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(String.valueOf((char) Integer.parseInt(matcher.group(1), 16))));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer;
    }

    public boolean getShowHTTPAuthPopUpWindow() {
        return this.showHTTPAuthPopUpWindow;
    }

    public void setShowHTTPAuthPopUpWindow(boolean z) {
        this.showHTTPAuthPopUpWindow = z;
    }

    public void addJavascriptInterface(UniJavascriptInterface.JavascriptListener javascriptListener) {
        if (this.uniWebView == null || this.mUniJavascriptInterface != null) {
            return;
        }
        UniJavascriptInterface uniJavascriptInterface = new UniJavascriptInterface(javascriptListener);
        this.mUniJavascriptInterface = uniJavascriptInterface;
        this.uniWebView.addJavascriptInterface(uniJavascriptInterface, "UniWebViewNative");
    }

    public void removeJavascriptInterface() {
        UniJavascriptInterface uniJavascriptInterface = this.mUniJavascriptInterface;
        if (uniJavascriptInterface != null) {
            uniJavascriptInterface.clear();
            this.mUniJavascriptInterface = null;
        }
    }
}
