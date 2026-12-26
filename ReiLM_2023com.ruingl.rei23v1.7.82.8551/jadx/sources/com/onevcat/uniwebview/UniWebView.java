package com.onevcat.uniwebview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.webkit.CookieManager;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.just.agentweb.DefaultWebClient;
import com.moba.unityplugin.Utile;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class UniWebView extends VideoEnabledWebView {
    private static boolean allowAutoPlay = false;
    private static boolean allowJavaScriptOpenWindow = true;
    private static boolean javaScriptEnabled = true;
    private Activity activity;
    boolean calloutEnabled;
    private UniWebViewClient client;
    protected Bitmap defaultVideoPoster;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setAllowAutoPlay(boolean z) {
        allowAutoPlay = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setAllowJavaScriptOpenWindow(boolean z) {
        allowJavaScriptOpenWindow = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setJavaScriptEnabled(boolean z) {
        javaScriptEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Bitmap getDefaultVideoPoster() {
        if (this.defaultVideoPoster == null) {
            this.defaultVideoPoster = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
            new Canvas(this.defaultVideoPoster).drawARGB(255, 0, 0, 0);
        }
        return this.defaultVideoPoster;
    }

    private void recycleDefaultVideoPoster() {
        Bitmap bitmap = this.defaultVideoPoster;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.defaultVideoPoster.recycle();
        this.defaultVideoPoster = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UniWebView(Context context) {
        super(context);
        this.defaultVideoPoster = null;
        this.calloutEnabled = true;
        this.activity = (Activity) context;
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setGeolocationEnabled(true);
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        settings.setUserAgentString((Utile.GetSharedPreferences(this.activity, Utile.DISABLE_WEBVIEW_FLAG).equals("1") ? defaultUserAgent.replace("; wv", "") : defaultUserAgent) + ";UniWebView");
        try {
            settings.setAppCacheEnabled(true);
            settings.setAppCachePath(getContext().getDir("appcache", 0).getPath());
        } catch (Throwable unused) {
        }
        try {
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(getContext().getDir("database", 0).getPath());
        } catch (Throwable unused2) {
        }
        if (Build.VERSION.SDK_INT >= 8) {
            settings.setPluginState(WebSettings.PluginState.ON);
        }
        if (Build.VERSION.SDK_INT >= 11) {
            settings.setDisplayZoomControls(false);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 17) {
            settings.setMediaPlaybackRequiresUserGesture(!allowAutoPlay);
        }
        settings.setJavaScriptCanOpenWindowsAutomatically(allowJavaScriptOpenWindow);
        settings.setJavaScriptEnabled(javaScriptEnabled);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(2);
        }
        setScrollBarStyle(0);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 19) {
            settings.setLoadsImagesAutomatically(true);
        } else {
            settings.setLoadsImagesAutomatically(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void clearCookies() {
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeAllCookies(null);
            if (Build.VERSION.SDK_INT >= 21) {
                cookieManager.flush();
            }
        } catch (Throwable th) {
            Logger.getInstance().critical("UniWebView, clearCookies, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setCookie(String str, String str2) {
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setCookie(str, str2);
            if (Build.VERSION.SDK_INT >= 21) {
                cookieManager.flush();
            }
        } catch (Throwable th) {
            Logger.getInstance().critical("UniWebView, setCookie, Throwable: " + th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getCookie(String str, String str2) {
        String cookie;
        String str3 = "";
        try {
            cookie = CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            Logger.getInstance().critical("UniWebView, getCookie, Throwable: " + th.toString());
        }
        if (cookie == null) {
            return "";
        }
        for (String str4 : cookie.split(";")) {
            if (str4.contains(str2)) {
                String[] split = str4.split("=", 2);
                if (split.length >= 2) {
                    str3 = split[1];
                }
            }
        }
        return str3;
    }

    public UniWebViewClient getClient() {
        return this.client;
    }

    public void setClient(UniWebViewClient uniWebViewClient) {
        this.client = uniWebViewClient;
        setWebViewClient(uniWebViewClient);
    }

    public HashMap<String, String> getCustomizeHeaders() {
        throw new RuntimeException("Stub!");
    }

    @Override // android.view.View
    protected void onCreateContextMenu(ContextMenu contextMenu) {
        if (this.calloutEnabled) {
            super.onCreateContextMenu(contextMenu);
            WebView.HitTestResult hitTestResult = getHitTestResult();
            int type = hitTestResult.getType();
            if (type == 5 || type == 8) {
                final String extra = hitTestResult.getExtra();
                if (extra.toLowerCase(Locale.ROOT).startsWith(DefaultWebClient.HTTP_SCHEME) || extra.toLowerCase(Locale.ROOT).startsWith("https://")) {
                    contextMenu.setHeaderTitle(extra);
                    contextMenu.add(0, 1, 0, "Save Image").setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.onevcat.uniwebview.UniWebView.1
                        @Override // android.view.MenuItem.OnMenuItemClickListener
                        public boolean onMenuItemClick(MenuItem menuItem) {
                            if (Build.VERSION.SDK_INT >= 23 && UniWebView.this.activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                UniWebView.this.activity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                                Toast.makeText(UniWebView.this.getContext(), "No external storage write permission.", 1).show();
                                return false;
                            }
                            if (URLUtil.isValidUrl(extra)) {
                                String str = extra;
                                String guessFileName = URLUtil.guessFileName(str, null, MimeTypeMap.getFileExtensionFromUrl(str));
                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(extra));
                                request.allowScanningByMediaScanner();
                                request.setNotificationVisibility(1);
                                request.setDescription(guessFileName);
                                request.setTitle(guessFileName);
                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                for (Map.Entry<String, String> entry : UniWebView.this.getCustomizeHeaders().entrySet()) {
                                    request.addRequestHeader(entry.getKey(), entry.getValue());
                                }
                                ((DownloadManager) UniWebView.this.getContext().getSystemService("download")).enqueue(request);
                                Toast.makeText(UniWebView.this.getContext(), "Download Started.", 1).show();
                            } else {
                                Toast.makeText(UniWebView.this.getContext(), "Invalid URL.", 1).show();
                            }
                            return false;
                        }
                    });
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        recycleDefaultVideoPoster();
        super.onDetachedFromWindow();
    }
}
