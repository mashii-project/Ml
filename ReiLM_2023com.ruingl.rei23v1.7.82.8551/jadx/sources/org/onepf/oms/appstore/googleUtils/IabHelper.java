package org.onepf.oms.appstore.googleUtils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.RemoteException;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.onepf.oms.Appstore;
import org.onepf.oms.AppstoreInAppBillingService;
import org.onepf.oms.SkuManager;
import org.onepf.oms.util.Logger;

/* loaded from: classes3.dex */
public class IabHelper implements AppstoreInAppBillingService, PurchasesUpdatedListener {
    public static final int BILLING_RESPONSE_RESULT_BILLING_UNAVAILABLE = 3;
    public static final int BILLING_RESPONSE_RESULT_DEVELOPER_ERROR = 5;
    public static final int BILLING_RESPONSE_RESULT_ERROR = 6;
    public static final int BILLING_RESPONSE_RESULT_ITEM_ALREADY_OWNED = 7;
    public static final int BILLING_RESPONSE_RESULT_ITEM_NOT_OWNED = 8;
    public static final int BILLING_RESPONSE_RESULT_ITEM_UNAVAILABLE = 4;
    public static final int BILLING_RESPONSE_RESULT_OK = 0;
    public static final int BILLING_RESPONSE_RESULT_USER_CANCELED = 1;
    static final boolean DEBUG = false;
    public static final String GET_SKU_DETAILS_ITEM_LIST = "ITEM_ID_LIST";
    public static final String GET_SKU_DETAILS_ITEM_TYPE_LIST = "ITEM_TYPE_LIST";
    public static final int IABHELPER_BAD_RESPONSE = -1002;
    public static final int IABHELPER_ERROR_BASE = -1000;
    public static final int IABHELPER_INVALID_CONSUMPTION = -1010;
    public static final int IABHELPER_MISSING_TOKEN = -1007;
    public static final int IABHELPER_REMOTE_EXCEPTION = -1001;
    public static final int IABHELPER_SEND_INTENT_FAILED = -1004;
    public static final int IABHELPER_SUBSCRIPTIONS_NOT_AVAILABLE = -1009;
    public static final int IABHELPER_UNKNOWN_ERROR = -1008;
    public static final int IABHELPER_UNKNOWN_PURCHASE_RESPONSE = -1006;
    public static final int IABHELPER_USER_CANCELLED = -1005;
    public static final int IABHELPER_VERIFICATION_FAILED = -1003;
    public static final String INAPP_CONTINUATION_TOKEN = "INAPP_CONTINUATION_TOKEN";
    public static final String ITEM_TYPE_INAPP = "inapp";
    public static final String ITEM_TYPE_SUBS = "subs";
    public static final int QUERY_SKU_DETAILS_BATCH_SIZE = 20;
    public static final String RESPONSE_BUY_INTENT = "BUY_INTENT";
    public static final String RESPONSE_CODE = "RESPONSE_CODE";
    public static final String RESPONSE_GET_SKU_DETAILS_LIST = "DETAILS_LIST";
    public static final String RESPONSE_INAPP_ITEM_LIST = "INAPP_PURCHASE_ITEM_LIST";
    public static final String RESPONSE_INAPP_PURCHASE_DATA = "INAPP_PURCHASE_DATA";
    public static final String RESPONSE_INAPP_PURCHASE_DATA_LIST = "INAPP_PURCHASE_DATA_LIST";
    public static final String RESPONSE_INAPP_SIGNATURE = "INAPP_DATA_SIGNATURE";
    public static final String RESPONSE_INAPP_SIGNATURE_LIST = "INAPP_DATA_SIGNATURE_LIST";
    static final String TAG = "IabHelper";
    private Appstore appstore;
    ComponentName componentName;
    private BillingClient mBillingClient;
    Context mContext;
    OnIabPurchaseFinishedListener mPurchaseListener;
    String mPurchasingItemType;
    int mRequestCode;
    String mSignatureBase64;
    private Map<String, com.android.billingclient.api.SkuDetails> mSkuDetailsMap;
    private volatile Boolean mBillingAvailable = null;
    private int mBillingClientResponseCode = -1;
    private String mBillingClientResponseMsg = "";
    boolean mSetupDone = false;
    boolean mSubscriptionsSupported = false;
    boolean mAsyncInProgress = false;
    String mAsyncOperation = "";
    String mObfuscatedProfileId = null;
    private CountDownLatch mIsBillingAvailableLatch = null;
    private CountDownLatch mQuerySkuDetailsLatch = null;

    /* loaded from: classes3.dex */
    public interface OnConsumeFinishedListener {
        void onConsumeFinished(Purchase purchase, IabResult iabResult);
    }

    /* loaded from: classes3.dex */
    public interface OnConsumeMultiFinishedListener {
        void onConsumeMultiFinished(List<Purchase> list, List<IabResult> list2);
    }

    /* loaded from: classes3.dex */
    public interface OnIabPurchaseFinishedListener {
        void onIabPurchaseFinished(IabResult iabResult, Purchase purchase);
    }

    /* loaded from: classes3.dex */
    public interface OnIabSetupFinishedListener {
        void onIabSetupFinished(IabResult iabResult);
    }

    /* loaded from: classes3.dex */
    public interface QueryInventoryFinishedListener {
        void onQueryInventoryFinished(IabResult iabResult, Inventory inventory);
    }

    void checkSetupDone(String str) {
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public boolean handleActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    public IabHelper(Context context, String str, Appstore appstore) {
        this.mSignatureBase64 = null;
        this.mContext = context.getApplicationContext();
        this.mSignatureBase64 = str;
        this.appstore = appstore;
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, created.");
        }
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public boolean isBillingAvailable() {
        if (this.mBillingAvailable != null) {
            return this.mBillingAvailable.booleanValue();
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.mIsBillingAvailableLatch = new CountDownLatch(1);
        final boolean[] zArr = {false};
        try {
            if (this.mBillingClient == null) {
                this.mBillingClient = BillingClient.newBuilder(this.mContext).setListener(this).enablePendingPurchases().build();
            }
            this.mBillingClient.startConnection(new BillingClientStateListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.1
                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingSetupFinished(BillingResult billingResult) {
                    try {
                        IabHelper.this.mBillingClientResponseCode = billingResult.getResponseCode();
                        zArr[0] = IabHelper.this.mBillingClientResponseCode == 0;
                        IabHelper.this.mBillingClientResponseMsg = IabHelper.BillingResultToMsg(billingResult);
                    } catch (Throwable th) {
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, isBillingAvailable, onBillingSetupFinished, Throwable: " + th.toString());
                        }
                        IabHelper.this.mBillingClientResponseMsg = "isBillingAvailable, onBillingSetupFinished, Throwable: " + th.toString();
                    }
                    if (IabHelper.this.mIsBillingAvailableLatch != null) {
                        IabHelper.this.mIsBillingAvailableLatch.countDown();
                    }
                }

                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingServiceDisconnected() {
                    if (Logger.isLoggable()) {
                        Logger.e("IabHelper, isBillingAvailable, onBillingServiceDisconnected");
                    }
                    IabHelper.this.mBillingClientResponseMsg = "isBillingAvailable, onBillingServiceDisconnected";
                    if (IabHelper.this.mIsBillingAvailableLatch != null) {
                        IabHelper.this.mIsBillingAvailableLatch.countDown();
                    }
                }
            });
        } catch (Throwable th) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, isBillingAvailable, Throwable: " + th.toString());
            }
            this.mBillingClientResponseMsg = "isBillingAvailable, Throwable: " + th.toString();
        }
        try {
            this.mIsBillingAvailableLatch.await(4500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, isBillingAvailable, await, Throwable: " + th2.toString());
            }
            this.mBillingClientResponseMsg = "isBillingAvailable, await, Throwable: " + th2.toString();
        }
        this.mBillingAvailable = Boolean.valueOf(zArr[0]);
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, isBillingAvailable: " + this.mBillingAvailable + ", elapsedTime: " + (System.currentTimeMillis() - currentTimeMillis) + " milliseconds, BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg);
        }
        this.mIsBillingAvailableLatch = null;
        return this.mBillingAvailable.booleanValue();
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public void startSetup(OnIabSetupFinishedListener onIabSetupFinishedListener) {
        if (this.mSetupDone) {
            if (Logger.isLoggable()) {
                Logger.w("IabHelper, IAB helper is already set up.");
                return;
            }
            return;
        }
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, startSetup");
        }
        try {
            if (this.mBillingAvailable.booleanValue()) {
                BillingResult isFeatureSupported = this.mBillingClient.isFeatureSupported(BillingClient.FeatureType.SUBSCRIPTIONS);
                if (isFeatureSupported != null && isFeatureSupported.getResponseCode() == 0) {
                    this.mSubscriptionsSupported = true;
                }
                if (onIabSetupFinishedListener != null) {
                    onIabSetupFinishedListener.onIabSetupFinished(new IabResult(0, "Setup successful."));
                }
            } else if (onIabSetupFinishedListener != null) {
                onIabSetupFinishedListener.onIabSetupFinished(new IabResult(this.mBillingClientResponseCode, "Billing service unavailable on device. BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg));
            }
        } catch (Throwable th) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, startSetup, Throwable: " + th.toString());
            }
        }
        this.mSetupDone = true;
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public void dispose() {
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, dispose");
        }
        this.mSetupDone = false;
        BillingClient billingClient = this.mBillingClient;
        if (billingClient != null) {
            billingClient.endConnection();
            this.mBillingClient = null;
        }
        this.mPurchaseListener = null;
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public boolean subscriptionsSupported() {
        return this.mSubscriptionsSupported;
    }

    public void setSubscriptionsSupported(boolean z) {
        this.mSubscriptionsSupported = z;
    }

    public void setSetupDone(boolean z) {
        this.mSetupDone = z;
    }

    public void launchPurchaseFlow(Activity activity, String str, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener) {
        launchPurchaseFlow(activity, str, i, onIabPurchaseFinishedListener, "");
    }

    public void launchPurchaseFlow(Activity activity, String str, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str2) {
        launchPurchaseFlow(activity, str, "inapp", i, onIabPurchaseFinishedListener, str2);
    }

    public void launchSubscriptionPurchaseFlow(Activity activity, String str, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener) {
        launchSubscriptionPurchaseFlow(activity, str, i, onIabPurchaseFinishedListener, "");
    }

    public void launchSubscriptionPurchaseFlow(Activity activity, String str, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str2) {
        launchPurchaseFlow(activity, str, "subs", i, onIabPurchaseFinishedListener, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb A[Catch: all -> 0x0155, TryCatch #2 {all -> 0x0155, blocks: (B:34:0x00c5, B:36:0x00cb, B:37:0x0103, B:47:0x013b, B:49:0x0141, B:50:0x0146, B:45:0x011d), top: B:33:0x00c5, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9 A[Catch: all -> 0x0157, TRY_LEAVE, TryCatch #3 {all -> 0x0157, blocks: (B:14:0x0054, B:16:0x0058, B:18:0x005e, B:20:0x0065, B:21:0x0086, B:62:0x00b3, B:64:0x00b9), top: B:13:0x0054 }] */
    @Override // org.onepf.oms.AppstoreInAppBillingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void launchPurchaseFlow(final Activity activity, final String str, String str2, int i, OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, final String str3) {
        String str4;
        long j;
        long j2;
        long j3;
        long j4;
        checkSetupDone("launchPurchaseFlow");
        flagStartAsync("launchPurchaseFlow");
        if (str2.equals("subs") && !this.mSubscriptionsSupported) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, launchPurchaseFlow: Subscriptions are not available.");
            }
            if (onIabPurchaseFinishedListener != null) {
                onIabPurchaseFinishedListener.onIabPurchaseFinished(new IabResult(IABHELPER_SUBSCRIPTIONS_NOT_AVAILABLE, "Subscriptions are not available. BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg), null);
            }
            flagEndAsync();
            return;
        }
        try {
        } catch (Throwable th) {
            th = th;
            str4 = ", BillingClientResponseMsg: ";
        }
        if (this.mBillingClient == null) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, launchPurchaseFlow: In-app billing error: Unable to buy item, Error response: service is not connected.");
            }
            if (onIabPurchaseFinishedListener != null) {
                onIabPurchaseFinishedListener.onIabPurchaseFinished(new IabResult(6, "Unable to buy item. BillingClient is null. BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg), null);
            }
            flagEndAsync();
            return;
        }
        try {
            String[] split = new String(Base64.decode(str3)).split(":");
            j = Long.parseLong(split[0]);
            try {
                j2 = Long.parseLong(split[1]);
            } catch (Throwable unused) {
                j2 = 0;
                if (Logger.isLoggable()) {
                    Logger.e("IabHelper, launchPurchaseFlow: can not decode extraData");
                }
                j3 = 0;
                j4 = j2;
                str4 = ", BillingClientResponseMsg: ";
                if (Logger.isLoggable()) {
                }
                this.mRequestCode = i;
                this.mPurchasingItemType = str2;
                this.mPurchaseListener = onIabPurchaseFinishedListener;
                this.mObfuscatedProfileId = "";
                if (j > 0) {
                    try {
                        this.mObfuscatedProfileId = Base64.encode((String.valueOf(j) + ":" + j4).getBytes());
                    } catch (Throwable unused2) {
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, launchPurchaseFlow: can not encode profileId");
                        }
                    }
                }
                this.mBillingClient.startConnection(new BillingClientStateListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.2
                    @Override // com.android.billingclient.api.BillingClientStateListener
                    public void onBillingSetupFinished(BillingResult billingResult) {
                        if (billingResult == null) {
                            if (Logger.isLoggable()) {
                                Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                            }
                            if (IabHelper.this.mPurchaseListener != null) {
                                IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                                return;
                            }
                            return;
                        }
                        if (billingResult.getResponseCode() == 0) {
                            BillingFlowParams.Builder obfuscatedAccountId = BillingFlowParams.newBuilder().setSkuDetails((com.android.billingclient.api.SkuDetails) IabHelper.this.mSkuDetailsMap.get(str)).setObfuscatedAccountId(str3);
                            if (IabHelper.this.mObfuscatedProfileId != null && !IabHelper.this.mObfuscatedProfileId.isEmpty()) {
                                obfuscatedAccountId.setObfuscatedProfileId(IabHelper.this.mObfuscatedProfileId);
                            }
                            IabHelper.this.mBillingClient.launchBillingFlow(activity, obfuscatedAccountId.build());
                            return;
                        }
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                        }
                        if (IabHelper.this.mPurchaseListener != null) {
                            IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                        }
                    }

                    @Override // com.android.billingclient.api.BillingClientStateListener
                    public void onBillingServiceDisconnected() {
                        if (Logger.isLoggable()) {
                            Logger.d("IabHelper, launchPurchaseFlow, onBillingServiceDisconnected");
                        }
                        if (IabHelper.this.mPurchaseListener != null) {
                            IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingServiceDisconnected。 BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                        }
                    }
                });
                flagEndAsync();
            }
            try {
                j3 = Long.parseLong(split[2]);
            } catch (Throwable unused3) {
                if (Logger.isLoggable()) {
                }
                j3 = 0;
                j4 = j2;
                str4 = ", BillingClientResponseMsg: ";
                if (Logger.isLoggable()) {
                }
                this.mRequestCode = i;
                this.mPurchasingItemType = str2;
                this.mPurchaseListener = onIabPurchaseFinishedListener;
                this.mObfuscatedProfileId = "";
                if (j > 0) {
                }
                this.mBillingClient.startConnection(new BillingClientStateListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.2
                    @Override // com.android.billingclient.api.BillingClientStateListener
                    public void onBillingSetupFinished(BillingResult billingResult) {
                        if (billingResult == null) {
                            if (Logger.isLoggable()) {
                                Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                            }
                            if (IabHelper.this.mPurchaseListener != null) {
                                IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                                return;
                            }
                            return;
                        }
                        if (billingResult.getResponseCode() == 0) {
                            BillingFlowParams.Builder obfuscatedAccountId = BillingFlowParams.newBuilder().setSkuDetails((com.android.billingclient.api.SkuDetails) IabHelper.this.mSkuDetailsMap.get(str)).setObfuscatedAccountId(str3);
                            if (IabHelper.this.mObfuscatedProfileId != null && !IabHelper.this.mObfuscatedProfileId.isEmpty()) {
                                obfuscatedAccountId.setObfuscatedProfileId(IabHelper.this.mObfuscatedProfileId);
                            }
                            IabHelper.this.mBillingClient.launchBillingFlow(activity, obfuscatedAccountId.build());
                            return;
                        }
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                        }
                        if (IabHelper.this.mPurchaseListener != null) {
                            IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                        }
                    }

                    @Override // com.android.billingclient.api.BillingClientStateListener
                    public void onBillingServiceDisconnected() {
                        if (Logger.isLoggable()) {
                            Logger.d("IabHelper, launchPurchaseFlow, onBillingServiceDisconnected");
                        }
                        if (IabHelper.this.mPurchaseListener != null) {
                            IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingServiceDisconnected。 BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                        }
                    }
                });
                flagEndAsync();
            }
        } catch (Throwable unused4) {
            j = 0;
        }
        j4 = j2;
        str4 = ", BillingClientResponseMsg: ";
        try {
            if (Logger.isLoggable()) {
                Logger.d("IabHelper, launchPurchaseFlow: Constructing buy intent for ", str, ", item type: ", String.valueOf(str2) + ", zoneId: " + j + ", accountId: " + j4 + ", flowId: " + j3);
            }
            this.mRequestCode = i;
            this.mPurchasingItemType = str2;
            this.mPurchaseListener = onIabPurchaseFinishedListener;
            this.mObfuscatedProfileId = "";
            if (j > 0 && j4 > 0 && j3 > 0) {
                this.mObfuscatedProfileId = Base64.encode((String.valueOf(j) + ":" + j4).getBytes());
            }
            this.mBillingClient.startConnection(new BillingClientStateListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.2
                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingSetupFinished(BillingResult billingResult) {
                    if (billingResult == null) {
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                        }
                        if (IabHelper.this.mPurchaseListener != null) {
                            IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult is null. BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                            return;
                        }
                        return;
                    }
                    if (billingResult.getResponseCode() == 0) {
                        BillingFlowParams.Builder obfuscatedAccountId = BillingFlowParams.newBuilder().setSkuDetails((com.android.billingclient.api.SkuDetails) IabHelper.this.mSkuDetailsMap.get(str)).setObfuscatedAccountId(str3);
                        if (IabHelper.this.mObfuscatedProfileId != null && !IabHelper.this.mObfuscatedProfileId.isEmpty()) {
                            obfuscatedAccountId.setObfuscatedProfileId(IabHelper.this.mObfuscatedProfileId);
                        }
                        IabHelper.this.mBillingClient.launchBillingFlow(activity, obfuscatedAccountId.build());
                        return;
                    }
                    if (Logger.isLoggable()) {
                        Logger.e("IabHelper, launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg);
                    }
                    if (IabHelper.this.mPurchaseListener != null) {
                        IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingSetupFinished, billingResult code: " + billingResult.getResponseCode() + ", msg: " + IabHelper.BillingResultToMsg(billingResult) + ". BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                    }
                }

                @Override // com.android.billingclient.api.BillingClientStateListener
                public void onBillingServiceDisconnected() {
                    if (Logger.isLoggable()) {
                        Logger.d("IabHelper, launchPurchaseFlow, onBillingServiceDisconnected");
                    }
                    if (IabHelper.this.mPurchaseListener != null) {
                        IabHelper.this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IabHelper.IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, onBillingServiceDisconnected。 BillingClientResponseCode: " + IabHelper.this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + IabHelper.this.mBillingClientResponseMsg), null);
                    }
                }
            });
        } catch (Throwable th2) {
            th = th2;
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, launchPurchaseFlow: " + str + ", Throwable: " + th.toString());
            }
            if (onIabPurchaseFinishedListener != null) {
                onIabPurchaseFinishedListener.onIabPurchaseFinished(new IabResult(IABHELPER_UNKNOWN_ERROR, "launchPurchaseFlow, BillingClientResponseCode: " + this.mBillingClientResponseCode + str4 + this.mBillingClientResponseMsg + ", Throwable: " + th.toString()), null);
            }
            flagEndAsync();
        }
        flagEndAsync();
    }

    public Inventory queryInventory(boolean z, List<String> list) throws IabException {
        return queryInventory(z, list, null);
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public Inventory queryInventory(boolean z, List<String> list, List<String> list2) throws IabException {
        int querySkuDetails;
        int querySkuDetails2;
        checkSetupDone("queryInventory");
        try {
            Inventory inventory = new Inventory();
            int queryPurchases = queryPurchases(inventory, "inapp");
            if (queryPurchases != 0) {
                throw new IabException(queryPurchases, "Error refreshing inventory (querying owned items).");
            }
            if (z && (querySkuDetails2 = querySkuDetails("inapp", inventory, list)) != 0) {
                throw new IabException(querySkuDetails2, "Error refreshing inventory (querying prices of items).");
            }
            if (this.mSubscriptionsSupported) {
                int queryPurchases2 = queryPurchases(inventory, "subs");
                if (queryPurchases2 != 0) {
                    throw new IabException(queryPurchases2, "Error refreshing inventory (querying owned subscriptions).");
                }
                if (z && (querySkuDetails = querySkuDetails("subs", inventory, list2)) != 0) {
                    throw new IabException(querySkuDetails, "Error refreshing inventory (querying prices of subscriptions).");
                }
            }
            return inventory;
        } catch (RemoteException e) {
            throw new IabException(-1001, "Remote exception while refreshing inventory.", e);
        } catch (JSONException e2) {
            throw new IabException(IABHELPER_BAD_RESPONSE, "Error parsing JSON response while refreshing inventory.", e2);
        } catch (Throwable th) {
            throw new IabException(IABHELPER_UNKNOWN_ERROR, "Error: " + th);
        }
    }

    public void queryInventoryAsync(final boolean z, final List<String> list, final QueryInventoryFinishedListener queryInventoryFinishedListener) {
        final Handler handler = new Handler();
        checkSetupDone("queryInventoryAsync");
        flagStartAsync("queryInventoryAsync");
        try {
            new Thread(new Runnable() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    final Inventory inventory;
                    final IabResult iabResult = new IabResult(0, "Inventory refresh successful.");
                    try {
                        inventory = IabHelper.this.queryInventory(z, list);
                    } catch (IabException e) {
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, queryInventoryAsync: IabException: ", e.toString());
                        }
                        iabResult = e.getResult();
                        inventory = null;
                    }
                    IabHelper.this.flagEndAsync();
                    Handler handler2 = handler;
                    final QueryInventoryFinishedListener queryInventoryFinishedListener2 = queryInventoryFinishedListener;
                    handler2.post(new Runnable() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            queryInventoryFinishedListener2.onQueryInventoryFinished(iabResult, inventory);
                        }
                    });
                }
            }, "IabHelper-queryInventoryAsync").start();
        } catch (Throwable th) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, queryInventoryAsync, Throwable: ", th.toString());
            }
        }
    }

    public void queryInventoryAsync(QueryInventoryFinishedListener queryInventoryFinishedListener) {
        queryInventoryAsync(true, null, queryInventoryFinishedListener);
    }

    public void queryInventoryAsync(boolean z, QueryInventoryFinishedListener queryInventoryFinishedListener) {
        queryInventoryAsync(z, null, queryInventoryFinishedListener);
    }

    @Override // org.onepf.oms.AppstoreInAppBillingService
    public void consume(Purchase purchase) throws IabException {
        checkSetupDone("consume");
        try {
            this.mBillingClient.consumeAsync(ConsumeParams.newBuilder().setPurchaseToken(purchase.getToken()).build(), new ConsumeResponseListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.4
                @Override // com.android.billingclient.api.ConsumeResponseListener
                public void onConsumeResponse(BillingResult billingResult, String str) {
                    if (billingResult == null) {
                        if (Logger.isLoggable()) {
                            Logger.e("IabHelper, consume, billingResult is null");
                            return;
                        }
                        return;
                    }
                    int responseCode = billingResult.getResponseCode();
                    if (Logger.isLoggable()) {
                        Logger.d("IabHelper, consume, responseCode: " + responseCode + ", msg: " + IabHelper.BillingResultToMsg(billingResult));
                    }
                }
            });
        } catch (Throwable th) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, consume, Throwable: " + th.toString());
            }
        }
    }

    public String getPackageName() {
        return this.mContext.getPackageName();
    }

    public void consumeAsync(Purchase purchase, OnConsumeFinishedListener onConsumeFinishedListener) {
        checkSetupDone("consumeAsync");
        ArrayList arrayList = new ArrayList();
        arrayList.add(purchase);
        consumeAsyncInternal(arrayList, onConsumeFinishedListener, null);
    }

    public void consumeAsync(List<Purchase> list, OnConsumeMultiFinishedListener onConsumeMultiFinishedListener) {
        checkSetupDone("consumeAsync");
        consumeAsyncInternal(list, null, onConsumeMultiFinishedListener);
    }

    void flagStartAsync(String str) {
        if (this.mAsyncInProgress) {
            throw new IllegalStateException("Can't start async operation (" + str + ") because another async operation(" + this.mAsyncOperation + ") is in progress.");
        }
        this.mAsyncOperation = str;
        this.mAsyncInProgress = true;
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, flagStartAsync: Starting async operation: ", str);
        }
    }

    void flagEndAsync() {
        if (Logger.isLoggable()) {
            Logger.d("IabHelper, flagEndAsync: Ending async operation: ", this.mAsyncOperation);
        }
        this.mAsyncOperation = "";
        this.mAsyncInProgress = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class MufPurchasesResponseListener implements PurchasesResponseListener {
        private CountDownLatch cdl;
        private Object[] data;

        MufPurchasesResponseListener(Object[] objArr, CountDownLatch countDownLatch) {
            this.data = objArr;
            this.cdl = countDownLatch;
        }

        @Override // com.android.billingclient.api.PurchasesResponseListener
        public void onQueryPurchasesResponse(BillingResult billingResult, List<com.android.billingclient.api.Purchase> list) {
            Object[] objArr = this.data;
            objArr[0] = billingResult;
            objArr[1] = list;
            this.cdl.countDown();
        }
    }

    int queryPurchases(Inventory inventory, String str) throws JSONException, RemoteException {
        Object[] objArr;
        if (this.mBillingClient == null) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, queryPurchases, service is not connected");
            }
            return 6;
        }
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            objArr = new Object[2];
            this.mBillingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(str).build(), new MufPurchasesResponseListener(objArr, countDownLatch));
            try {
                countDownLatch.await();
            } catch (Throwable th) {
                if (Logger.isLoggable()) {
                    Logger.e("IabHelper, queryPurchases, queryPurchasesAsync, CountDownLatch Exception: " + th.toString());
                }
            }
        } catch (Throwable th2) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, queryPurchases, Throwable: " + th2.toString());
            }
        }
        if (objArr[0] == null) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, queryPurchases, billingResult is null");
            }
            return 6;
        }
        BillingResult billingResult = (BillingResult) objArr[0];
        int responseCode = billingResult.getResponseCode();
        if (responseCode != 0) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, queryPurchases, responseCode: " + responseCode + ", msg: " + BillingResultToMsg(billingResult));
            }
            return responseCode;
        }
        if (objArr[1] != null) {
            List list = (List) objArr[1];
            for (int i = 0; i < list.size(); i++) {
                com.android.billingclient.api.Purchase purchase = (com.android.billingclient.api.Purchase) list.get(i);
                int purchaseState = purchase.getPurchaseState();
                if (purchaseState == 1) {
                    if (Logger.isLoggable()) {
                        Logger.d("IabHelper, queryPurchases, PURCHASED, orderId: " + purchase.getOrderId() + ", products: " + purchase.getProducts());
                    }
                    Purchase purchase2 = new Purchase(str, purchase.getOriginalJson(), purchase.getSignature(), this.appstore.getAppstoreName());
                    List<String> products = purchase.getProducts();
                    if (products != null && products.size() != 0) {
                        purchase2.setSku(SkuManager.getInstance().getSku(this.appstore.getAppstoreName(), products.get(0)));
                        AccountIdentifiers accountIdentifiers = purchase.getAccountIdentifiers();
                        if (accountIdentifiers != null) {
                            purchase2.setDeveloperPayload(accountIdentifiers.getObfuscatedAccountId());
                        }
                        inventory.addPurchase(purchase2);
                    }
                } else if (purchaseState == 2 && Logger.isLoggable()) {
                    Logger.w("IabHelper, queryPurchases, PENDING, orderId: " + purchase.getOrderId() + ", products: " + purchase.getProducts());
                }
            }
        }
        return 0;
    }

    int querySkuDetails(final String str, final Inventory inventory, List<String> list) throws RemoteException, JSONException {
        if (this.mBillingClient == null) {
            if (!Logger.isLoggable()) {
                return 6;
            }
            Logger.e("IabHelper, querySkuDetails, service is not connected");
            return 6;
        }
        final String appstoreName = this.appstore.getAppstoreName();
        final SkuManager skuManager = SkuManager.getInstance();
        ArrayList arrayList = null;
        for (String str2 : inventory.getAllOwnedSkus(str)) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(skuManager.getStoreSku(appstoreName, str2));
        }
        if (list != null) {
            for (String str3 : list) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(skuManager.getStoreSku(appstoreName, str3));
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            this.mQuerySkuDetailsLatch = new CountDownLatch(1);
            try {
                SkuDetailsParams.Builder newBuilder = SkuDetailsParams.newBuilder();
                newBuilder.setSkusList(arrayList).setType(str);
                this.mBillingClient.querySkuDetailsAsync(newBuilder.build(), new SkuDetailsResponseListener() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.5
                    @Override // com.android.billingclient.api.SkuDetailsResponseListener
                    public void onSkuDetailsResponse(BillingResult billingResult, List<com.android.billingclient.api.SkuDetails> list2) {
                        if (billingResult != null) {
                            try {
                                if (billingResult.getResponseCode() == 0 && list2 != null) {
                                    if (IabHelper.this.mSkuDetailsMap == null) {
                                        IabHelper.this.mSkuDetailsMap = new HashMap();
                                    }
                                    for (com.android.billingclient.api.SkuDetails skuDetails : list2) {
                                        try {
                                            IabHelper.this.mSkuDetailsMap.put(skuDetails.getSku(), skuDetails);
                                        } catch (Throwable th) {
                                            if (Logger.isLoggable()) {
                                                Logger.e("IabHelper, querySkuDetails, onSkuDetailsResponse, 1, Throwable: " + th.toString());
                                            }
                                        }
                                        try {
                                            SkuDetails skuDetails2 = new SkuDetails(str, skuDetails.getOriginalJson());
                                            skuDetails2.setSku(skuManager.getSku(appstoreName, skuDetails2.getSku()));
                                            inventory.addSkuDetails(skuDetails2);
                                        } catch (Throwable th2) {
                                            if (Logger.isLoggable()) {
                                                Logger.e("IabHelper, querySkuDetails, onSkuDetailsResponse, 2, Throwable: " + th2.toString());
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                if (Logger.isLoggable()) {
                                    Logger.e("IabHelper, querySkuDetails, onSkuDetailsResponse, Throwable: " + th3.toString());
                                }
                            }
                        }
                        if (IabHelper.this.mQuerySkuDetailsLatch != null) {
                            IabHelper.this.mQuerySkuDetailsLatch.countDown();
                        }
                    }
                });
            } catch (Throwable th) {
                if (Logger.isLoggable()) {
                    Logger.e("IabHelper, querySkuDetails, Throwable: " + th.toString());
                }
            }
            try {
                this.mQuerySkuDetailsLatch.await(4500L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                if (Logger.isLoggable()) {
                    Logger.e("IabHelper, querySkuDetails, await, Throwable: " + th2.toString());
                }
            }
            this.mQuerySkuDetailsLatch = null;
        }
        return 0;
    }

    void consumeAsyncInternal(final List<Purchase> list, final OnConsumeFinishedListener onConsumeFinishedListener, final OnConsumeMultiFinishedListener onConsumeMultiFinishedListener) {
        final Handler handler = new Handler();
        flagStartAsync("consume");
        try {
            new Thread(new Runnable() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.6
                @Override // java.lang.Runnable
                public void run() {
                    final ArrayList arrayList = new ArrayList();
                    for (Purchase purchase : list) {
                        try {
                            IabHelper.this.consume(purchase);
                            arrayList.add(new IabResult(0, "Successful consume of sku " + purchase.getSku()));
                        } catch (IabException e) {
                            if (Logger.isLoggable()) {
                                Logger.e("IabHelper, consumeAsyncInternal: IabException: ", e.toString());
                            }
                            arrayList.add(e.getResult());
                        }
                    }
                    IabHelper.this.flagEndAsync();
                    final OnConsumeFinishedListener onConsumeFinishedListener2 = onConsumeFinishedListener;
                    if (onConsumeFinishedListener2 != null) {
                        Handler handler2 = handler;
                        final List list2 = list;
                        handler2.post(new Runnable() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.6.1
                            @Override // java.lang.Runnable
                            public void run() {
                                onConsumeFinishedListener2.onConsumeFinished((Purchase) list2.get(0), (IabResult) arrayList.get(0));
                            }
                        });
                    }
                    final OnConsumeMultiFinishedListener onConsumeMultiFinishedListener2 = onConsumeMultiFinishedListener;
                    if (onConsumeMultiFinishedListener2 != null) {
                        Handler handler3 = handler;
                        final List list3 = list;
                        handler3.post(new Runnable() { // from class: org.onepf.oms.appstore.googleUtils.IabHelper.6.2
                            @Override // java.lang.Runnable
                            public void run() {
                                onConsumeMultiFinishedListener2.onConsumeMultiFinished(list3, arrayList);
                            }
                        });
                    }
                }
            }, "IabHelper-consumeAsyncInternal").start();
        } catch (Throwable th) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, consumeAsyncInternal, Throwable: ", th.toString());
            }
        }
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List<com.android.billingclient.api.Purchase> list) {
        List<String> products;
        if (billingResult == null) {
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, onPurchasesUpdated, billingResult is null");
            }
            if (this.mPurchaseListener != null) {
                this.mPurchaseListener.onIabPurchaseFinished(new IabResult(6, "onPurchasesUpdated, billingResult is null. BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg), null);
                return;
            }
            return;
        }
        int responseCode = billingResult.getResponseCode();
        String str = "";
        int i = 0;
        if (responseCode != 0) {
            String BillingResultToMsg = BillingResultToMsg(billingResult);
            if (list != null) {
                if (list.size() > 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= list.size()) {
                            break;
                        }
                        com.android.billingclient.api.Purchase purchase = list.get(i2);
                        if (purchase != null && (products = purchase.getProducts()) != null && products.size() > 0) {
                            str = products.get(0);
                            break;
                        }
                        i2++;
                    }
                }
                i = list.size();
            }
            if (Logger.isLoggable()) {
                Logger.e("IabHelper, onPurchasesUpdated, billingResult code: " + responseCode + ", msg: " + BillingResultToMsg + ", sku: " + str);
            }
            if (this.mPurchaseListener != null) {
                this.mPurchaseListener.onIabPurchaseFinished(new IabResult(responseCode, "onPurchasesUpdated, billingResult code: " + responseCode + ", msg: " + BillingResultToMsg + ", sku: " + str + "(" + i + "). BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg), null);
                return;
            }
            return;
        }
        if (this.mPurchaseListener == null || list == null) {
            return;
        }
        while (i < list.size()) {
            com.android.billingclient.api.Purchase purchase2 = list.get(i);
            try {
                Purchase purchase3 = new Purchase(this.mPurchasingItemType, purchase2.getOriginalJson(), purchase2.getSignature(), this.appstore.getAppstoreName());
                AccountIdentifiers accountIdentifiers = purchase2.getAccountIdentifiers();
                if (accountIdentifiers != null) {
                    purchase3.setDeveloperPayload(accountIdentifiers.getObfuscatedAccountId());
                }
                this.mPurchaseListener.onIabPurchaseFinished(new IabResult(responseCode, ""), purchase3);
            } catch (Throwable th) {
                if (Logger.isLoggable()) {
                    Logger.e("IabHelper, onPurchasesUpdated, Throwable: " + th.toString());
                }
                this.mPurchaseListener.onIabPurchaseFinished(new IabResult(IABHELPER_UNKNOWN_ERROR, "onPurchasesUpdated, Throwable: " + th.toString() + ". BillingClientResponseCode: " + this.mBillingClientResponseCode + ", BillingClientResponseMsg: " + this.mBillingClientResponseMsg), null);
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String BillingResultToMsg(BillingResult billingResult) {
        if (billingResult == null) {
            return "billingResult is null";
        }
        String debugMessage = billingResult.getDebugMessage();
        if (debugMessage != null && !debugMessage.isEmpty()) {
            return debugMessage;
        }
        int responseCode = billingResult.getResponseCode();
        return responseCode == -3 ? "SERVICE_TIMEOUT" : responseCode == -2 ? "FEATURE_NOT_SUPPORTED" : responseCode == -1 ? "SERVICE_DISCONNECTED" : responseCode == 0 ? "OK" : responseCode == 1 ? "USER_CANCELED" : responseCode == 2 ? "SERVICE_UNAVAILABLE" : responseCode == 3 ? "BILLING_UNAVAILABLE" : responseCode == 4 ? "ITEM_UNAVAILABLE" : responseCode == 5 ? "DEVELOPER_ERROR" : responseCode == 6 ? "ERROR" : responseCode == 7 ? "ITEM_ALREADY_OWNED" : responseCode == 8 ? "ITEM_NOT_OWNED" : debugMessage;
    }
}
