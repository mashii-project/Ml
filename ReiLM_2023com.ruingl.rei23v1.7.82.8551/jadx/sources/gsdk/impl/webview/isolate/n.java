package gsdk.impl.webview.isolate;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.just.agentweb.WebViewClient;

/* compiled from: SslWebViewClient.java */
/* loaded from: classes3.dex */
public class n extends WebViewClient {
    @Override // com.just.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        new AlertDialog.Builder(webView.getContext()).setMessage("notification error ssl cert invalid").setPositiveButton("continue", new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.n.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.proceed();
            }
        }).setNegativeButton("cancel", new DialogInterface.OnClickListener() { // from class: gsdk.impl.webview.isolate.n.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.cancel();
            }
        }).create().show();
    }
}
