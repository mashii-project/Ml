package org.onepf.oms.appstore;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import org.onepf.oms.Appstore;
import org.onepf.oms.AppstoreInAppBillingService;
import org.onepf.oms.OpenIabHelper;
import org.onepf.oms.appstore.googleUtils.IabHelper;
import org.onepf.oms.util.Logger;
import org.onepf.oms.util.Utils;

/* loaded from: classes3.dex */
public class GooglePlay implements Appstore {
    public static final String ANDROID_INSTALLER = "com.android.vending";
    private static final String GOOGLE_INSTALLER = "com.google.vending";
    static final String TAG = "GooglePlay";
    public static final String VENDING_ACTION = "com.android.vending.billing.InAppBillingService.BIND";
    private Context context;
    private final boolean isDebugMode = false;
    private IabHelper mBillingService;
    private String publicKey;

    @Override // org.onepf.oms.Appstore
    public boolean areOutsideLinksAllowed() {
        return false;
    }

    @Override // org.onepf.oms.Appstore
    public String getAppstoreName() {
        return OpenIabHelper.NAME_GOOGLE;
    }

    @Override // org.onepf.oms.Appstore
    public int getPackageVersion(String str) {
        return -1;
    }

    @Override // org.onepf.oms.Appstore
    public Intent getProductPageIntent(String str) {
        return null;
    }

    @Override // org.onepf.oms.Appstore
    public Intent getRateItPageIntent(String str) {
        return null;
    }

    @Override // org.onepf.oms.Appstore
    public Intent getSameDeveloperPageIntent(String str) {
        return null;
    }

    public GooglePlay(Context context, String str) {
        this.context = context;
        this.publicKey = str;
    }

    @Override // org.onepf.oms.Appstore
    public boolean isPackageInstaller(String str) {
        return Utils.isPackageInstaller(this.context, "com.android.vending");
    }

    @Override // org.onepf.oms.Appstore
    public boolean isBillingAvailable(String str) {
        if (Logger.isLoggable()) {
            Logger.d("GooglePlay, isBillingAvailable, packageName: ", str);
        }
        if (Utils.uiThread()) {
            throw new IllegalStateException("Must no be called from UI thread.");
        }
        if (!packageExists(this.context, "com.android.vending") && !packageExists(this.context, GOOGLE_INSTALLER)) {
            if (Logger.isLoggable()) {
                Logger.d("GooglePlay, isBillingAvailable, Google Play is not available.");
            }
            return false;
        }
        return getInAppBillingService().isBillingAvailable();
    }

    @Override // org.onepf.oms.Appstore
    public AppstoreInAppBillingService getInAppBillingService() {
        if (this.mBillingService == null) {
            this.mBillingService = new IabHelper(this.context, this.publicKey, this);
        }
        return this.mBillingService;
    }

    private boolean packageExists(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            if (Logger.isLoggable()) {
                Logger.d("GooglePlay, isBillingAvailable: package was not found: " + str);
            }
            return false;
        }
    }
}
