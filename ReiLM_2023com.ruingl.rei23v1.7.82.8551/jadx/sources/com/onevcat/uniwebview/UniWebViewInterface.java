package com.onevcat.uniwebview;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.moba.unityplugin.UnityBridge;
import com.onevcat.uniwebview.UniJavascriptInterface;
import com.onevcat.uniwebview.UniWebViewDialog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class UniWebViewInterface {
    private static String deviceInfo = null;
    static String mDebugLoadUrl = "";

    public static void print(String str) {
    }

    public static void setLogLevel(int i) {
    }

    static /* synthetic */ Activity access$100() {
        return _getUnityActivity();
    }

    public static void refreshDeviceInfo(String str) {
        deviceInfo = str;
    }

    public static void prepare() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Activity _getUnityActivity = _getUnityActivity();
        _getUnityActivity.runOnUiThread(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewInterface.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 17) {
                    try {
                        UniWebViewDialog.defaultUserAgent = WebSettings.getDefaultUserAgent(_getUnityActivity);
                    } catch (Throwable th) {
                        Logger.getInstance().critical("prepare, Throwable: " + th.toString());
                    }
                }
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void init(final String str, final int i, final int i2, final int i3, final int i4) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.2
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable, java.lang.Runnable
            public void run() {
                UniWebViewDialog uniWebViewDialog = new UniWebViewDialog(UniWebViewInterface.access$100(), new UniWebViewDialog.DialogListener() { // from class: com.onevcat.uniwebview.UniWebViewInterface.2.1
                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onLoadResource(UniWebViewDialog uniWebViewDialog2, String str2) {
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onPageStarted(UniWebViewDialog uniWebViewDialog2, String str2) {
                        boolean blockNetworkImageWhenPageStarted = uniWebViewDialog2.getBlockNetworkImageWhenPageStarted();
                        boolean loadsImagesAutomatically = uniWebViewDialog2.getLoadsImagesAutomatically();
                        if (blockNetworkImageWhenPageStarted && Build.VERSION.SDK_INT >= 19) {
                            try {
                                WebSettings settings = uniWebViewDialog2.getWebView().getSettings();
                                if (loadsImagesAutomatically) {
                                    settings.setLoadsImagesAutomatically(false);
                                }
                                settings.setBlockNetworkImage(true);
                            } catch (Throwable unused) {
                            }
                        }
                        UniWebViewInterface._sendMessage(str, "PageStarted", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onProgressChanged(UniWebViewDialog uniWebViewDialog2, int i5) {
                        UniWebViewInterface._sendMessage(str, "ProgressChanged", "" + i5);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onPageFinished(UniWebViewDialog uniWebViewDialog2, int i5, String str2) {
                        boolean blockNetworkImageWhenPageStarted = uniWebViewDialog2.getBlockNetworkImageWhenPageStarted();
                        boolean loadsImagesAutomatically = uniWebViewDialog2.getLoadsImagesAutomatically();
                        if (blockNetworkImageWhenPageStarted && Build.VERSION.SDK_INT >= 19) {
                            try {
                                WebSettings settings = uniWebViewDialog2.getWebView().getSettings();
                                if (loadsImagesAutomatically) {
                                    settings.setLoadsImagesAutomatically(true);
                                }
                                settings.setBlockNetworkImage(false);
                            } catch (Throwable unused) {
                            }
                        }
                        UniWebViewInterface._sendMessage(str, "PageFinished", new UniWebViewResultPayload("", Integer.toString(i5), str2).toString());
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onReceivedError(UniWebViewDialog uniWebViewDialog2, int i5, String str2, String str3) {
                        UniWebViewInterface._sendMessage(str, "PageErrorReceived", new UniWebViewResultPayload("", Integer.toString(i5), str2).toString());
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public boolean shouldOverrideUrlLoading(UniWebViewDialog uniWebViewDialog2, String str2) {
                        return uniWebViewDialog2.shouldOverride(str2, true);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onSendMessageReceived(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "MessageReceived", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onDialogClosedByBackButton(UniWebViewDialog uniWebViewDialog2) {
                        UniWebViewInterface._sendMessage(str, "WebViewDone", "");
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onDialogKeyDown(UniWebViewDialog uniWebViewDialog2, int i5) {
                        UniWebViewInterface._sendMessage(str, "WebViewKeyDown", Integer.toString(i5));
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onDialogClose(UniWebViewDialog uniWebViewDialog2) {
                        UniWebViewManager.getInstance().removeUniWebView(str);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onAddJavaScriptFinished(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "AddJavaScriptFinished", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onJavaScriptFinished(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "EvalJavaScriptFinished", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onAnimationFinished(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "AnimateToFinished", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onShowTransitionFinished(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "ShowTransitionFinished", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onHideTransitionFinished(UniWebViewDialog uniWebViewDialog2, String str2) {
                        UniWebViewInterface._sendMessage(str, "HideTransitionFinished", str2);
                    }

                    @Override // com.onevcat.uniwebview.UniWebViewDialog.DialogListener
                    public void onToggledFullscreen(UniWebViewDialog uniWebViewDialog2, boolean z) {
                        UniWebViewInterface._sendMessage(str, "ToggledFullscreen", "" + z);
                    }
                });
                uniWebViewDialog.setFrame(i, i2, i3, i4);
                UniWebViewManager.getInstance().setUniWebView(str, uniWebViewDialog);
            }
        });
    }

    public static void destroy(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.3
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.destroy();
            }
        });
    }

    public static void setBlockNetworkImageWhenPageStarted(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.4
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setBlockNetworkImageWhenPageStarted(z);
            }
        });
    }

    public static void load(String str, final String str2) {
        if (str == null || str.isEmpty() || str2 == null) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.5
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                if (UniWebViewInterface.mDebugLoadUrl != null && !UniWebViewInterface.mDebugLoadUrl.isEmpty() && !str2.contains("about:blank")) {
                    uniWebViewDialog.load(UniWebViewInterface.mDebugLoadUrl);
                } else {
                    uniWebViewDialog.load(str2);
                }
            }
        });
    }

    public static void loadHTMLString(String str, final String str2, final String str3) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.6
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.loadHTMLString(str2, str3);
            }
        });
    }

    public static void reload(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.7
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.reload();
            }
        });
    }

    public static void stop(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.8
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable, java.lang.Runnable
            public void run() {
                UniWebViewDialog uniWebViewDialog = UniWebViewManager.getInstance().getUniWebViewDialog(str);
                if (uniWebViewDialog != null) {
                    uniWebViewDialog.stop();
                }
            }
        });
    }

    public static String getUrl(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = {""};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.9
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                strArr[0] = uniWebViewDialog.getUrl();
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return strArr[0];
    }

    public static void setFrame(String str, final int i, final int i2, final int i3, final int i4) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.10
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setFrame(i, i2, i3, i4);
            }
        });
    }

    public static void setPosition(String str, final int i, final int i2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.11
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setPosition(i, i2);
            }
        });
    }

    public static void setSize(String str, final int i, final int i2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.12
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setSize(i, i2);
            }
        });
    }

    public static boolean show(String str, final boolean z, final int i, final float f, final String str2) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.13
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            public void runWith(UniWebViewDialog uniWebViewDialog) {
                zArr[0] = uniWebViewDialog.setShow(true, z, i, f, str2);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return zArr[0];
    }

    public static boolean hide(String str, final boolean z, final int i, final float f, final String str2) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.14
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                zArr[0] = uniWebViewDialog.setShow(false, z, i, f, str2);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return zArr[0];
    }

    public static boolean animateTo(String str, final int i, final int i2, final int i3, final int i4, final float f, final float f2, final String str2) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.15
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                zArr[0] = uniWebViewDialog.animateTo(i, i2, i3, i4, f, f2, str2);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
        }
        return zArr[0];
    }

    public static void addJavaScript(String str, final String str2, final String str3) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.16
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.addJavaScript(str2, str3);
            }
        });
    }

    public static void evaluateJavaScript(String str, final String str2, final String str3) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.17
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.evaluateJavaScript(str2, str3);
            }
        });
    }

    public static void addUrlScheme(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.18
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getSchemes().add(str2);
            }
        });
    }

    public static void removeUrlScheme(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.19
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getSchemes().remove(str2);
            }
        });
    }

    public static void setHeaderField(String str, final String str2, final String str3) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.20
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setHeaderField(str2, str3);
            }
        });
    }

    public static void setUserAgent(final String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.21
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                UniWebViewDialog.setUserAgent(uniWebViewDialog, str, str2);
            }
        });
    }

    public static String getUserAgent(String str) {
        return UniWebViewDialog.getUserAgent(UniWebViewManager.getInstance().getUniWebViewDialog(str), str);
    }

    public static void setAllowAutoPlay(boolean z) {
        UniWebView.setAllowAutoPlay(z);
    }

    public static void setAllowJavaScriptOpenWindow(boolean z) {
        UniWebView.setAllowJavaScriptOpenWindow(z);
    }

    public static void setJavaScriptEnabled(boolean z) {
        UniWebView.setJavaScriptEnabled(z);
    }

    public static void cleanCache(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.22
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getWebView().clearCache(true);
            }
        });
    }

    public static void clearCookies() {
        UniWebView.clearCookies();
    }

    public static void setCookie(String str, String str2) {
        UniWebView.setCookie(str, str2);
    }

    public static String getCookie(String str, String str2) {
        return UniWebView.getCookie(str, str2);
    }

    public static void clearHttpAuthUsernamePassword(final String str, final String str2) {
        final Activity _getUnityActivity = _getUnityActivity();
        _getUnityActivity.runOnUiThread(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewInterface.23
            @Override // java.lang.Runnable
            public void run() {
                new UniWebViewDialog(_getUnityActivity, null).clearHttpAuthUsernamePassword(str, str2);
            }
        });
    }

    public static void setBackgroundColor(String str, final float f, final float f2, final float f3, final float f4) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.24
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setBackgroundColor(f, f2, f3, f4);
            }
        });
    }

    public static void setWebViewAlpha(String str, final float f) {
        if (str == null || str.isEmpty()) {
            return;
        }
        UniWebViewDialog uniWebViewDialog = UniWebViewManager.getInstance().getUniWebViewDialog(str);
        if (uniWebViewDialog != null) {
            uniWebViewDialog.setWebViewAlpha(f, false);
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.25
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog2) {
                uniWebViewDialog2.setWebViewAlpha(f, true);
            }
        });
    }

    public static float getWebViewAlpha(String str) {
        UniWebViewDialog uniWebViewDialog;
        if (str == null || str.isEmpty() || (uniWebViewDialog = UniWebViewManager.getInstance().getUniWebViewDialog(str)) == null) {
            return 1.0f;
        }
        return uniWebViewDialog.getWebViewAlpha();
    }

    public static void setShowSpinnerWhileLoading(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.26
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setShowSpinnerWhileLoading(z);
            }
        });
    }

    public static void setSpinnerText(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.27
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setSpinnerText(str2);
            }
        });
    }

    public static boolean canGoBack(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.28
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                zArr[0] = uniWebViewDialog.isCanGoBack();
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return zArr[0];
    }

    public static boolean canGoForward(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.29
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                zArr[0] = uniWebViewDialog.isCanGoForward();
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return zArr[0];
    }

    public static void goBack(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.30
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.goBack();
            }
        });
    }

    public static void goForward(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.31
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.goForward();
            }
        });
    }

    public static void setOpenLinksInExternalBrowser(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.32
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setOpenLinksInExternalBrowser(z);
            }
        });
    }

    public static void setHorizontalScrollBarEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.33
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getWebView().setHorizontalScrollBarEnabled(z);
            }
        });
    }

    public static void setVerticalScrollBarEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.34
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getWebView().setVerticalScrollBarEnabled(z);
            }
        });
    }

    public static void setBouncesEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.35
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setBouncesEnabled(z);
            }
        });
    }

    public static void setZoomEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.36
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setZoomEnabled(z);
            }
        });
    }

    public static void addPermissionTrustDomain(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.37
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getPermissionTrustDomains().add(str2);
            }
        });
    }

    public static void removePermissionTrustDomain(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.38
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getPermissionTrustDomains().remove(str2);
            }
        });
    }

    public static void addSslExceptionDomain(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.39
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getSslExceptionDomains().add(str2);
            }
        });
    }

    public static void removeSslExceptionDomain(String str, final String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.40
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getSslExceptionDomains().remove(str2);
            }
        });
    }

    public static void setBackButtonEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.41
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setBackButtonEnabled(z);
            }
        });
    }

    public static void setUseWideViewPort(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.42
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getWebView().getSettings().setUseWideViewPort(z);
            }
        });
    }

    public static void setLoadWithOverviewMode(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.43
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.getWebView().getSettings().setLoadWithOverviewMode(z);
            }
        });
    }

    public static void setImmersiveModeEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.44
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setImmersiveMode(z);
            }
        });
    }

    public static void setWebContentsDebuggingEnabled(final boolean z) {
        runSafelyOnUiThread(new DialogRunnable(null) { // from class: com.onevcat.uniwebview.UniWebViewInterface.45
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable, java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 19) {
                    WebView.setWebContentsDebuggingEnabled(z);
                }
            }
        });
    }

    public static void setAllowHTTPAuthPopUpWindow(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.46
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setShowHTTPAuthPopUpWindow(z);
            }
        });
    }

    public static void setCalloutEnabled(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.47
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.setCalloutEnabled(z);
            }
        });
    }

    public static void showWebViewDialog(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.48
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                if (z) {
                    uniWebViewDialog.goForeground();
                    uniWebViewDialog.hideSystemUI();
                } else {
                    uniWebViewDialog.goBackground();
                }
            }
        });
    }

    public static void addJavascriptInterface(final String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.49
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(final UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.addJavascriptInterface(new UniJavascriptInterface.JavascriptListener() { // from class: com.onevcat.uniwebview.UniWebViewInterface.49.1
                    @Override // com.onevcat.uniwebview.UniJavascriptInterface.JavascriptListener
                    public void OnPageResult(String str2, String str3) {
                        UniWebViewInterface._sendMessage(str, "OnJavascript", "UniWebViewNative://OnPageResult?pageName=" + str2 + "&result=" + str3);
                    }

                    @Override // com.onevcat.uniwebview.UniJavascriptInterface.JavascriptListener
                    public void OpenWeb(String str2) {
                        UniWebViewInterface._sendMessage(str, "OnJavascript", "UniWebViewNative://OnOpenWeb?url=" + str2);
                        try {
                            uniWebViewDialog.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
                        } catch (Throwable unused) {
                        }
                    }

                    @Override // com.onevcat.uniwebview.UniJavascriptInterface.JavascriptListener
                    public void OnClose() {
                        UniWebViewInterface._sendMessage(str, "OnJavascript", "UniWebViewNative://OnClose");
                    }

                    @Override // com.onevcat.uniwebview.UniJavascriptInterface.JavascriptListener
                    public String GetDeviceInfo() {
                        return UniWebViewInterface.deviceInfo;
                    }

                    @Override // com.onevcat.uniwebview.UniJavascriptInterface.JavascriptListener
                    public void SetWebViewOrientation(int i) {
                        UniWebViewInterface._sendMessage(str, "OnJavascript", "UniWebViewNative://SetWebViewOrientation?orientation=" + i);
                    }
                });
            }
        });
    }

    public static void removeJavascriptInterface(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.50
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.removeJavascriptInterface();
            }
        });
    }

    public static void setJumpAble(String str, final boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        runSafelyOnUiThread(new DialogRunnable(str) { // from class: com.onevcat.uniwebview.UniWebViewInterface.51
            @Override // com.onevcat.uniwebview.UniWebViewInterface.DialogRunnable
            void runWith(UniWebViewDialog uniWebViewDialog) {
                uniWebViewDialog.canjump = z;
            }
        });
    }

    private static void runSafelyOnUiThread(final DialogRunnable dialogRunnable) {
        _getUnityActivity().runOnUiThread(new Runnable() { // from class: com.onevcat.uniwebview.UniWebViewInterface.52
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DialogRunnable.this.run();
                } catch (Throwable th) {
                    Logger.getInstance().critical("runSafelyOnUiThread, Throwable: " + th.toString());
                }
            }
        });
    }

    private static Activity _getUnityActivity() {
        return UnityBridge.getCurrentActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void _sendMessage(String str, String str2, String str3) {
        UnityBridge.sendMessage("UniWebViewAndroidStaticListener", "OnJavaMessage", str + "@" + str2 + "@" + str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DialogRunnable implements Runnable {
        private String name;

        DialogRunnable(String str) {
            this.name = str;
        }

        void runWith(UniWebViewDialog uniWebViewDialog) {
            Logger.getInstance().critical("DialogRunnable, runWith is not implemented for name: " + this.name);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                UniWebViewDialog uniWebViewDialog = UniWebViewManager.getInstance().getUniWebViewDialog(this.name);
                if (uniWebViewDialog != null) {
                    runWith(uniWebViewDialog);
                } else {
                    Logger.getInstance().critical("DialogRunnable, did not find the correct web view dialog for name: " + this.name);
                }
            } catch (Throwable th) {
                Logger.getInstance().critical("DialogRunnable, run, Throwable: " + th.toString());
            }
        }
    }
}
