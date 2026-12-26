package com.bytedance.ttgame.module.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.ttgame.module.webview.api.WebViewService;
import com.just.agentweb.WebChromeClient;
import gsdk.impl.webview.isolate.ag;
import gsdk.impl.webview.isolate.e;

/* loaded from: classes2.dex */
public class GChromeClient extends WebChromeClient {
    private static final String TAG = "gsdk_webview_service";
    private ag mChooseFilePresenter;
    private e mChromeListener;

    public void setChooseFilePresenter(ag agVar) {
        this.mChooseFilePresenter = agVar;
    }

    public void setChromeListener(e eVar) {
        this.mChromeListener = eVar;
    }

    public ag getChooseFilePresenter() {
        return this.mChooseFilePresenter;
    }

    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        e eVar = this.mChromeListener;
        if (eVar != null) {
            eVar.b(webView, str);
        }
        WebViewService.INSTANCE.getInstance().webviewLogPrint("gsdk_webview_service", "gsdk_webview:" + str, 1);
    }

    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        WebViewService.INSTANCE.getInstance().webviewLogPrint("onShowFileChooser", "sdk_int:" + Build.VERSION.SDK_INT, 1);
        if (this.mChooseFilePresenter == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 21 && fileChooserParams != null && fileChooserParams.getAcceptTypes() != null) {
            for (String str : fileChooserParams.getAcceptTypes()) {
                if (!TextUtils.isEmpty(str) && str.contains("video")) {
                    this.mChooseFilePresenter.a(valueCallback);
                    return true;
                }
            }
        }
        this.mChooseFilePresenter.a(valueCallback, "*/*", (String) null);
        return true;
    }

    @Override // com.just.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        WebViewService.INSTANCE.getInstance().webviewLogPrint("openFileChooser", "uploadMsg", 1);
        ag agVar = this.mChooseFilePresenter;
        if (agVar != null) {
            agVar.b(valueCallback, "*/*", (String) null);
        }
    }

    @Override // com.just.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback valueCallback, String str) {
        WebViewService.INSTANCE.getInstance().webviewLogPrint("openFileChooser", "uploadMsg, acceptType:" + str, 1);
        if (this.mChooseFilePresenter != null) {
            if (!TextUtils.isEmpty(str) && str.contains("video")) {
                this.mChooseFilePresenter.b(valueCallback);
            } else {
                this.mChooseFilePresenter.b((ValueCallback<Uri>) valueCallback, "*/*", (String) null);
            }
        }
    }

    @Override // com.just.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        WebViewService.INSTANCE.getInstance().webviewLogPrint("openFileChooser", "uploadMsg, acceptType:" + str + " capture:" + str2, 1);
        if (this.mChooseFilePresenter != null) {
            if (!TextUtils.isEmpty(str) && str.contains("video")) {
                this.mChooseFilePresenter.b(valueCallback);
            } else {
                this.mChooseFilePresenter.b(valueCallback, "*/*", str2);
            }
        }
    }

    @Override // com.just.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }
}
