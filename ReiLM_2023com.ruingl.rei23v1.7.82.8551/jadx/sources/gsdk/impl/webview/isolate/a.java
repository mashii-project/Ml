package gsdk.impl.webview.isolate;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.just.agentweb.AbsAgentWebSettings;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.IAgentWebSettings;

/* compiled from: AgentWebSettingsCompat.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f4043a = true;

    public static IAgentWebSettings a() {
        return new AbsAgentWebSettings() { // from class: gsdk.impl.webview.isolate.a.1
            @Override // com.just.agentweb.AbsAgentWebSettings
            protected void bindAgentWebSupport(AgentWeb agentWeb) {
            }

            @Override // com.just.agentweb.AbsAgentWebSettings, com.just.agentweb.IAgentWebSettings
            public IAgentWebSettings toSetting(WebView webView) {
                super.toSetting(webView);
                WebSettings webSettings = getWebSettings();
                if (Build.VERSION.SDK_INT == 19) {
                    webView.setLayerType(1, null);
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
                } else {
                    webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
                }
                webSettings.setUseWideViewPort(true);
                webSettings.setLoadWithOverviewMode(true);
                webSettings.setUserAgentString(a.b(webSettings.getUserAgentString()));
                a.f4043a = ar.a("web_auto_play", webView.getContext(), true);
                webSettings.setMediaPlaybackRequiresUserGesture(!a.f4043a);
                return this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str) {
        return str + " BDWebView/3.11.0.0";
    }
}
