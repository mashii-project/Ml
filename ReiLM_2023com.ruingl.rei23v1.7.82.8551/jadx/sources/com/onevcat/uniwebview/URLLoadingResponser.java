package com.onevcat.uniwebview;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.net.MailTo;
import com.just.agentweb.DefaultWebClient;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class URLLoadingResponser {
    private final Context context;
    private final UniWebViewDialog dialog;
    private String url;

    private String getLowerUrl() {
        return this.url.toLowerCase(Locale.ROOT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public URLLoadingResponser(Context context, UniWebViewDialog uniWebViewDialog, String str) {
        this.context = context;
        this.dialog = uniWebViewDialog;
        this.url = str;
    }

    Intent smsIntent() {
        if (!getLowerUrl().startsWith(DefaultWebClient.SCHEME_SMS)) {
            return null;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            return intent;
        } catch (Exception e) {
            Logger.getInstance().critical("sms url intent open exception: " + e.getMessage());
            return null;
        }
    }

    private Intent telIntent() {
        if (getLowerUrl().startsWith("tel:")) {
            return new Intent("android.intent.action.DIAL", Uri.parse(this.url));
        }
        return null;
    }

    private Intent mailToIntent() {
        if (getLowerUrl().startsWith(MailTo.MAILTO_SCHEME)) {
            return new Intent("android.intent.action.SENDTO", Uri.parse(this.url));
        }
        return null;
    }

    private Intent explicitlyIntent() {
        if (!getLowerUrl().startsWith("intent:")) {
            return null;
        }
        try {
            Intent parseUri = Intent.parseUri(this.url, 1);
            if (this.context.getPackageManager().resolveActivity(parseUri, 65536) != null) {
                return parseUri;
            }
            String str = parseUri.getPackage();
            if (str == null) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=" + str));
            return intent;
        } catch (Exception e) {
            Logger.getInstance().critical("Parsing intent url error. " + e.getMessage());
            return null;
        }
    }

    private Intent marketIntent() {
        if (!getLowerUrl().startsWith("market:")) {
            return null;
        }
        try {
            return Intent.parseUri(this.url, 1);
        } catch (URISyntaxException e) {
            Logger.getInstance().critical("Parsing market url error. " + e.getMessage());
            return null;
        }
    }

    private Intent thirdPartyAppIntent() {
        String lowerUrl = getLowerUrl();
        if (lowerUrl.startsWith("http:") || lowerUrl.startsWith("https:") || lowerUrl.startsWith("file:") || lowerUrl.startsWith("about:blank")) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
        List<ResolveInfo> queryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities == null || queryIntentActivities.size() != 0) {
            return intent;
        }
        return null;
    }

    private boolean tryToRunIntent(Intent intent) {
        if (intent == null) {
            return false;
        }
        Context context = this.context;
        if (context == null) {
            return true;
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            Logger.getInstance().critical("No Activity found to handle Intent: " + intent.getData());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean handleWithIntent() {
        return tryToRunIntent(mailToIntent()) || tryToRunIntent(telIntent()) || tryToRunIntent(smsIntent()) || tryToRunIntent(explicitlyIntent()) || tryToRunIntent(marketIntent());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean handleWithThirdPartyApp() {
        return tryToRunIntent(thirdPartyAppIntent());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean canResponseDefinedScheme() {
        Iterator<String> it = this.dialog.getSchemes().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (this.url.startsWith(next + "://")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean canResponseBuiltinScheme() {
        if (!this.url.startsWith("uniwebviewinternal://")) {
            return false;
        }
        if (!this.url.contains("__uniwebview_internal_video_end")) {
            return true;
        }
        this.dialog.getWebView().notifyVideoEnd();
        return true;
    }
}
