package net.aihelp.ui.webkit;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import net.aihelp.common.Const;
import net.aihelp.common.IntentValues;
import net.aihelp.core.util.bus.EventBus;
import net.aihelp.data.event.PageHoppingEvent;
import net.aihelp.utils.AppInfoUtil;
import org.apache.http.HttpHost;

/* loaded from: classes3.dex */
public class AIHelpWebViewClient extends WebViewClient {
    public static final String TAG = "AIHelpWebViewClient";
    private Context context;
    private OnPageLoadingProgressListener mPageLoadingProgressListener;
    private ShouldOverrideUrlLoadingListener mUrlLoadingListener;
    private boolean openInNewWindow;
    private AIHelpWebProgress webProgress;

    /* loaded from: classes3.dex */
    public interface OnPageLoadingProgressListener {
        void onPageFinished(WebView webView, String str);

        void onPageStarted(WebView webView, String str);
    }

    /* loaded from: classes3.dex */
    public interface ShouldOverrideUrlLoadingListener {
        void handleUrlClickAndCancelCurrentLoad(boolean z);
    }

    public void setOpenInNewWindow(boolean z) {
        this.openInNewWindow = z;
    }

    public void setOnPageLoadingProgressListener(OnPageLoadingProgressListener onPageLoadingProgressListener) {
        this.mPageLoadingProgressListener = onPageLoadingProgressListener;
    }

    public void setUrlLoadingListener(ShouldOverrideUrlLoadingListener shouldOverrideUrlLoadingListener) {
        this.mUrlLoadingListener = shouldOverrideUrlLoadingListener;
    }

    public AIHelpWebViewClient(Context context, AIHelpWebProgress aIHelpWebProgress) {
        this.context = context;
        this.webProgress = aIHelpWebProgress;
    }

    public AIHelpWebViewClient(Context context, AIHelpWebProgress aIHelpWebProgress, boolean z) {
        this.context = context;
        this.webProgress = aIHelpWebProgress;
        this.openInNewWindow = z;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean z = (Build.VERSION.SDK_INT >= 24 && handleUrlClickAndCancelCurrentLoad(webView, webResourceRequest.getUrl().toString())) || super.shouldOverrideUrlLoading(webView, webResourceRequest);
        ShouldOverrideUrlLoadingListener shouldOverrideUrlLoadingListener = this.mUrlLoadingListener;
        if (shouldOverrideUrlLoadingListener != null) {
            shouldOverrideUrlLoadingListener.handleUrlClickAndCancelCurrentLoad(z);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        boolean z = (Build.VERSION.SDK_INT < 24 && handleUrlClickAndCancelCurrentLoad(webView, str)) || super.shouldOverrideUrlLoading(webView, str);
        ShouldOverrideUrlLoadingListener shouldOverrideUrlLoadingListener = this.mUrlLoadingListener;
        if (shouldOverrideUrlLoadingListener != null) {
            shouldOverrideUrlLoadingListener.handleUrlClickAndCancelCurrentLoad(z);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.webProgress.show();
        OnPageLoadingProgressListener onPageLoadingProgressListener = this.mPageLoadingProgressListener;
        if (onPageLoadingProgressListener != null) {
            onPageLoadingProgressListener.onPageStarted(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        OnPageLoadingProgressListener onPageLoadingProgressListener = this.mPageLoadingProgressListener;
        if (onPageLoadingProgressListener != null) {
            onPageLoadingProgressListener.onPageFinished(webView, str);
        }
    }

    private boolean handleUrlClickAndCancelCurrentLoad(WebView webView, String str) {
        if (!AppInfoUtil.isUrlStillNeedResponding(this.context, str) || !this.openInNewWindow) {
            return (!TextUtils.isEmpty(str) && !str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) || (!TextUtils.isEmpty(str) && str.contains("js-bridge=enable") && Const.sOnSpecificUrlClickedListener != null);
        }
        Bundle bundle = new Bundle();
        bundle.putString(IntentValues.INTENT_URL, str);
        EventBus.getDefault().post(new PageHoppingEvent(1009, bundle));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        int primaryError = sslError.getPrimaryError();
        String str = primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? "SslError unknown" : "SSL_INVALID" : "SSL_DATE_INVALID" : "SSL_UNTRUSTED" : "SSL_IDMISMATCH" : "SSL_EXPIRED" : "SSL_NOTYETVALID";
        Log.d(TAG, "onReceivedSslError: " + str);
    }
}
