package com.onevcat.uniwebview;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.LinearLayout;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class UniWebViewClient extends WebViewClient {
    private UniWebViewDialog dialog;
    private int httpStatusCode = 200;
    private boolean loadingSuccess;
    private boolean sslErrored;
    private boolean userStopped;

    /* JADX INFO: Access modifiers changed from: package-private */
    public UniWebViewClient(UniWebViewDialog uniWebViewDialog) {
        this.dialog = uniWebViewDialog;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog != null) {
            uniWebViewDialog.setLoading(true);
        }
        this.loadingSuccess = true;
        this.userStopped = false;
        this.sslErrored = false;
        this.httpStatusCode = 200;
        UniWebViewDialog uniWebViewDialog2 = this.dialog;
        if (uniWebViewDialog2 != null) {
            if (uniWebViewDialog2.isShowSpinnerWhileLoading() && this.dialog.isShowing()) {
                this.dialog.showSpinner();
            }
            this.dialog.hideSystemUI();
            if (this.dialog.listener != null) {
                this.dialog.listener.onPageStarted(this.dialog, str);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog == null || uniWebViewDialog.listener == null) {
            return;
        }
        this.dialog.listener.onLoadResource(this.dialog, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog != null) {
            uniWebViewDialog.setLoading(false);
            this.dialog.hideSpinner();
            this.dialog.hideSystemUI();
            if (this.loadingSuccess) {
                if (this.sslErrored) {
                    if (this.dialog.listener != null) {
                        this.dialog.listener.onReceivedError(this.dialog, -1202, "ssl error", str);
                    }
                } else if (this.userStopped) {
                    if (this.dialog.listener != null) {
                        this.dialog.listener.onReceivedError(this.dialog, -999, "Operation cancelled.", str);
                    }
                } else if (this.dialog.listener != null) {
                    this.dialog.listener.onPageFinished(this.dialog, this.httpStatusCode, str);
                }
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (Build.VERSION.SDK_INT < 21 || !webResourceRequest.isForMainFrame()) {
            return;
        }
        this.httpStatusCode = webResourceResponse.getStatusCode();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.loadingSuccess = false;
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog != null) {
            uniWebViewDialog.hideSpinner();
            this.dialog.hideSystemUI();
            if (this.dialog.listener != null) {
                this.dialog.listener.onReceivedError(this.dialog, i, str, str2);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog == null || uniWebViewDialog.listener == null || this.dialog.listener.shouldOverrideUrlLoading(this.dialog, str)) {
            return true;
        }
        if (str.startsWith("file://")) {
            return false;
        }
        webView.loadUrl(str, this.dialog.getHeaders());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            if (this.dialog.getSslExceptionDomains().contains(new URL(sslError.getUrl()).getHost())) {
                sslErrorHandler.proceed();
            } else {
                this.sslErrored = true;
                sslErrorHandler.cancel();
            }
        } catch (MalformedURLException unused) {
            this.sslErrored = true;
            sslErrorHandler.cancel();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        String str3;
        String[] httpAuthUsernamePassword;
        String str4 = null;
        if (!httpAuthHandler.useHttpAuthUsernamePassword() || webView == null || (httpAuthUsernamePassword = webView.getHttpAuthUsernamePassword(str, str2)) == null || httpAuthUsernamePassword.length != 2) {
            str3 = null;
        } else {
            str4 = httpAuthUsernamePassword[0];
            str3 = httpAuthUsernamePassword[1];
        }
        if (str4 != null && str3 != null) {
            httpAuthHandler.proceed(str4, str3);
            return;
        }
        UniWebViewDialog uniWebViewDialog = this.dialog;
        if (uniWebViewDialog != null && uniWebViewDialog.getShowHTTPAuthPopUpWindow()) {
            showHttpAuthDialog(webView, httpAuthHandler, str, str2);
        } else {
            httpAuthHandler.cancel();
        }
    }

    private void showHttpAuthDialog(final WebView webView, final HttpAuthHandler httpAuthHandler, final String str, final String str2) {
        Context context = this.dialog.getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        final EditText editText = new EditText(context);
        editText.setHint("User Name");
        final EditText editText2 = new EditText(context);
        editText2.setHint("Password");
        editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        linearLayout.setOrientation(1);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        new AlertDialog.Builder(context).setTitle("Authorization Required").setMessage(str).setView(linearLayout).setCancelable(false).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewClient.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = editText.getText().toString();
                String obj2 = editText2.getText().toString();
                webView.setHttpAuthUsernamePassword(str, str2, obj, obj2);
                httpAuthHandler.proceed(obj, obj2);
            }
        }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.onevcat.uniwebview.UniWebViewClient.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                httpAuthHandler.cancel();
            }
        }).create().show();
    }

    public void setUserStopped(boolean z) {
        this.userStopped = z;
    }
}
