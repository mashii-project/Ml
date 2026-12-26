package org.onepf.oms;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.onepf.oms.appstore.GooglePlay;
import org.onepf.oms.appstore.googleUtils.IabException;
import org.onepf.oms.appstore.googleUtils.IabHelper;
import org.onepf.oms.appstore.googleUtils.IabResult;
import org.onepf.oms.appstore.googleUtils.Inventory;
import org.onepf.oms.appstore.googleUtils.Purchase;
import org.onepf.oms.appstore.googleUtils.Security;
import org.onepf.oms.util.CollectionUtils;
import org.onepf.oms.util.Logger;
import org.onepf.oms.util.Utils;

/* loaded from: classes3.dex */
public class OpenIabHelper {
    public static final int BILLING_RESPONSE_RESULT_BILLING_UNAVAILABLE = 3;
    public static final int BILLING_RESPONSE_RESULT_ERROR = 6;
    public static final int BILLING_RESPONSE_RESULT_OK = 0;
    private static final String BIND_INTENT = "org.onepf.oms.openappstore.BIND";
    public static final String ITEM_TYPE_INAPP = "inapp";
    public static final String ITEM_TYPE_SUBS = "subs";
    public static final String NAME_AMAZON = "com.amazon.apps";
    public static final String NAME_APPLAND = "Appland";
    public static final String NAME_APTOIDE = "cm.aptoide.pt";
    public static final String NAME_FORTUMO = "com.fortumo.billing";
    public static final String NAME_GOOGLE = "com.google.play";
    public static final String NAME_NOKIA = "com.nokia.nstore";
    public static final String NAME_SAMSUNG = "com.samsung.apps";
    public static final String NAME_SKUBIT = "com.skubit.android";
    public static final String NAME_SKUBIT_TEST = "net.skubit.android";
    public static final String NAME_SLIDEME = "SlideME";
    public static final String NAME_YANDEX = "com.yandex.store";
    public static final int SETUP_DISPOSED = 2;
    public static final int SETUP_IN_PROGRESS = 3;
    public static final int SETUP_RESULT_FAILED = 1;
    public static final int SETUP_RESULT_NOT_STARTED = -1;
    public static final int SETUP_RESULT_SUCCESSFUL = 0;
    static final String TAG = "OpenIabHelper";
    private Activity activity;
    private volatile AppstoreInAppBillingService appStoreBillingService;
    private final Map<String, AppstoreFactory> appStoreFactoryMap;
    private volatile Appstore appStoreInSetup;
    private final Map<String, String> appStorePackageMap;
    private volatile Appstore appstore;
    private final Set<Appstore> availableAppstores;
    private final Context context;
    private final Handler handler;
    private final ExecutorService inventoryExecutor;
    private final Options options;
    private final PackageManager packageManager;
    private ExecutorService setupExecutorService;
    private volatile int setupState;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public interface AppstoreFactory {
        Appstore get();
    }

    /* loaded from: classes3.dex */
    public interface OnInitListener {
        void onInitFinished();
    }

    /* loaded from: classes3.dex */
    public interface OnOpenIabHelperInitFinished {
        void onOpenIabHelperInitFinished();
    }

    /* loaded from: classes3.dex */
    public interface OpenStoresDiscoveredListener {
        void openStoresDiscovered(List<Appstore> list);
    }

    private void discoverOpenStores(OpenStoresDiscoveredListener openStoresDiscoveredListener, Queue<Intent> queue, List<Appstore> list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean versionOk(Appstore appstore) {
        return true;
    }

    public static void mapSku(String str, String str2, String str3) {
        SkuManager.getInstance().mapSku(str, str2, str3);
    }

    public static String getStoreSku(String str, String str2) {
        return SkuManager.getInstance().getStoreSku(str, str2);
    }

    public static String getSku(String str, String str2) {
        return SkuManager.getInstance().getSku(str, str2);
    }

    public static List<String> getAllStoreSkus(String str) {
        List<String> allStoreSkus = SkuManager.getInstance().getAllStoreSkus(str);
        return allStoreSkus == null ? Collections.emptyList() : new ArrayList(allStoreSkus);
    }

    public OpenIabHelper(Context context, Map<String, String> map) {
        this(context, new Options.Builder().addStoreKeys(map).build());
    }

    public OpenIabHelper(Context context, Map<String, String> map, String[] strArr) {
        this(context, new Options.Builder().addStoreKeys(map).addPreferredStoreName(strArr).build());
    }

    public OpenIabHelper(Context context, Map<String, String> map, String[] strArr, Appstore[] appstoreArr) {
        this(context, new Options.Builder().addStoreKeys(map).addPreferredStoreName(strArr).addAvailableStores(appstoreArr).build());
    }

    public OpenIabHelper(Context context, Options options) {
        this.setupState = -1;
        this.handler = new Handler(Looper.getMainLooper());
        this.availableAppstores = new LinkedHashSet();
        this.inventoryExecutor = Executors.newSingleThreadExecutor();
        HashMap hashMap = new HashMap();
        this.appStorePackageMap = hashMap;
        HashMap hashMap2 = new HashMap();
        this.appStoreFactoryMap = hashMap2;
        hashMap.put("com.android.vending", NAME_GOOGLE);
        hashMap2.put(NAME_GOOGLE, new AppstoreFactory() { // from class: org.onepf.oms.OpenIabHelper.1
            @Override // org.onepf.oms.OpenIabHelper.AppstoreFactory
            public Appstore get() {
                return new GooglePlay(new ContextWrapper(OpenIabHelper.this.context.getApplicationContext()) { // from class: org.onepf.oms.OpenIabHelper.1.1
                    @Override // android.content.ContextWrapper, android.content.Context
                    public Context getApplicationContext() {
                        return this;
                    }

                    @Override // android.content.ContextWrapper, android.content.Context
                    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
                        List<ResolveInfo> queryIntentServices = getPackageManager().queryIntentServices(intent, 0);
                        if (CollectionUtils.isEmpty(queryIntentServices)) {
                            return super.bindService(intent, serviceConnection, i);
                        }
                        ResolveInfo resolveInfo = queryIntentServices.get(0);
                        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        return super.bindService(intent2, serviceConnection, i);
                    }
                }, OpenIabHelper.this.options.getVerifyMode() != 1 ? OpenIabHelper.this.options.getStoreKeys().get(OpenIabHelper.NAME_GOOGLE) : null);
            }
        });
        this.context = context.getApplicationContext();
        this.packageManager = context.getPackageManager();
        this.options = options;
        if (context instanceof Activity) {
            this.activity = (Activity) context;
        }
        checkOptions();
    }

    public void startSetup(final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener) {
        if (this.options != null && Logger.isLoggable()) {
            Logger.d("OpenIabHelper, startSetup: options: ", this.options);
        }
        if (onIabSetupFinishedListener == null) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, startSetup: Setup listener must be not null!");
                return;
            }
            return;
        }
        if (this.setupState != -1 && this.setupState != 1) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, startSetup: Couldn't be set up. Current state: " + setupStateToString(this.setupState));
                return;
            }
            return;
        }
        this.setupState = 3;
        this.setupExecutorService = Executors.newSingleThreadExecutor();
        this.availableAppstores.clear();
        this.availableAppstores.addAll(this.options.getAvailableStores());
        final ArrayList arrayList = new ArrayList(this.options.getAvailableStoreNames());
        Iterator<Appstore> it = this.availableAppstores.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next().getAppstoreName());
        }
        final ArrayList arrayList2 = new ArrayList();
        for (String str : this.options.getAvailableStoreNames()) {
            if (this.appStoreFactoryMap.containsKey(str)) {
                Appstore appstore = this.appStoreFactoryMap.get(str).get();
                arrayList2.add(appstore);
                this.availableAppstores.add(appstore);
                arrayList.remove(str);
            }
        }
        if (!arrayList.isEmpty()) {
            discoverOpenStores(new OpenStoresDiscoveredListener() { // from class: org.onepf.oms.OpenIabHelper.2
                @Override // org.onepf.oms.OpenIabHelper.OpenStoresDiscoveredListener
                public void openStoresDiscovered(List<Appstore> list) {
                    for (Appstore appstore2 : list) {
                        if (arrayList.contains(appstore2.getAppstoreName())) {
                            OpenIabHelper.this.availableAppstores.add(appstore2);
                        } else {
                            AppstoreInAppBillingService inAppBillingService = appstore2.getInAppBillingService();
                            if (inAppBillingService != null) {
                                inAppBillingService.dispose();
                                if (Logger.isLoggable()) {
                                    Logger.d("OpenIabHelper, startSetup: billing service disposed for ", appstore2.getAppstoreName());
                                }
                            }
                        }
                    }
                    final List list2 = arrayList2;
                    final Runnable runnable = new Runnable() { // from class: org.onepf.oms.OpenIabHelper.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            for (Appstore appstore3 : list2) {
                                AppstoreInAppBillingService inAppBillingService2 = appstore3.getInAppBillingService();
                                if (inAppBillingService2 != null) {
                                    inAppBillingService2.dispose();
                                    if (Logger.isLoggable()) {
                                        Logger.d("OpenIabHelper, startSetup: billing service disposed for ", appstore3.getAppstoreName());
                                    }
                                }
                            }
                        }
                    };
                    if (OpenIabHelper.this.setupState != 3) {
                        runnable.run();
                        return;
                    }
                    OpenIabHelper openIabHelper = OpenIabHelper.this;
                    final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener2 = onIabSetupFinishedListener;
                    final List list3 = arrayList2;
                    openIabHelper.setupWithStrategy(new IabHelper.OnIabSetupFinishedListener() { // from class: org.onepf.oms.OpenIabHelper.2.2
                        @Override // org.onepf.oms.appstore.googleUtils.IabHelper.OnIabSetupFinishedListener
                        public void onIabSetupFinished(IabResult iabResult) {
                            onIabSetupFinishedListener2.onIabSetupFinished(iabResult);
                            list3.remove(OpenIabHelper.this.appstore);
                            runnable.run();
                        }
                    });
                }
            });
        } else {
            setupWithStrategy(onIabSetupFinishedListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupWithStrategy(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener) {
        int storeSearchStrategy = this.options.getStoreSearchStrategy();
        String packageName = this.context.getPackageName();
        String installerPackageName = this.packageManager.getInstallerPackageName(packageName);
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, setupWithStrategy: store search strategy: ", String.valueOf(storeSearchStrategy) + "package name: ", String.valueOf(packageName) + "package installer: ", installerPackageName);
        }
        boolean z = !TextUtils.isEmpty(installerPackageName);
        if (storeSearchStrategy == 0) {
            if (z) {
                setupForPackage(onIabSetupFinishedListener, installerPackageName, false);
                return;
            } else {
                finishSetup(onIabSetupFinishedListener);
                return;
            }
        }
        if (storeSearchStrategy != 2) {
            setup(onIabSetupFinishedListener);
        } else if (z) {
            setupForPackage(onIabSetupFinishedListener, installerPackageName, true);
        } else {
            setup(onIabSetupFinishedListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void setupForPackage(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, String str, boolean z) {
        Appstore appstore;
        Intent intent = null;
        if (this.appStorePackageMap.containsKey(str)) {
            String str2 = this.appStorePackageMap.get(str);
            if (this.availableAppstores.isEmpty()) {
                if (this.appStoreFactoryMap.containsKey(str2)) {
                    appstore = this.appStoreFactoryMap.get(str2).get();
                }
            } else {
                appstore = getAvailableStoreByName(str2);
                if (appstore == null) {
                    if (z) {
                        setup(onIabSetupFinishedListener);
                        return;
                    } else {
                        finishSetup(onIabSetupFinishedListener);
                        return;
                    }
                }
            }
            if (appstore == null) {
                checkBillingAndFinish(onIabSetupFinishedListener, appstore);
                return;
            }
            Iterator<ServiceInfo> it = queryOpenStoreServices().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ServiceInfo next = it.next();
                if (TextUtils.equals(next.packageName, str)) {
                    intent = getBindServiceIntent(next);
                    break;
                }
            }
            if (intent == null) {
                if (z) {
                    setup(onIabSetupFinishedListener);
                    return;
                } else {
                    finishSetup(onIabSetupFinishedListener);
                    return;
                }
            }
            return;
        }
        appstore = null;
        if (appstore == null) {
        }
    }

    private void setup(final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener) {
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final Set<String> availableStoreNames = this.options.getAvailableStoreNames();
        if (!this.availableAppstores.isEmpty() || !availableStoreNames.isEmpty()) {
            Iterator<String> it = availableStoreNames.iterator();
            while (it.hasNext()) {
                Appstore availableStoreByName = getAvailableStoreByName(it.next());
                if (availableStoreByName != null) {
                    linkedHashSet.add(availableStoreByName);
                }
            }
            linkedHashSet.addAll(this.availableAppstores);
            checkBillingAndFinish(onIabSetupFinishedListener, linkedHashSet);
            return;
        }
        discoverOpenStores(new OpenStoresDiscoveredListener() { // from class: org.onepf.oms.OpenIabHelper.3
            @Override // org.onepf.oms.OpenIabHelper.OpenStoresDiscoveredListener
            public void openStoresDiscovered(List<Appstore> list) {
                ArrayList arrayList = new ArrayList(list);
                for (String str : OpenIabHelper.this.appStorePackageMap.keySet()) {
                    String str2 = (String) OpenIabHelper.this.appStorePackageMap.get(str);
                    if (!TextUtils.isEmpty(str2) && OpenIabHelper.this.appStoreFactoryMap.containsKey(str2) && Utils.packageInstalled(OpenIabHelper.this.context, str)) {
                        arrayList.add(((AppstoreFactory) OpenIabHelper.this.appStoreFactoryMap.get(str2)).get());
                    }
                }
                for (String str3 : OpenIabHelper.this.appStoreFactoryMap.keySet()) {
                    if (!OpenIabHelper.this.appStorePackageMap.values().contains(str3)) {
                        arrayList.add(((AppstoreFactory) OpenIabHelper.this.appStoreFactoryMap.get(str3)).get());
                    }
                }
                for (String str4 : availableStoreNames) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Appstore appstore = (Appstore) it2.next();
                        if (TextUtils.equals(appstore.getAppstoreName(), str4)) {
                            linkedHashSet.add(appstore);
                            break;
                        }
                    }
                }
                linkedHashSet.addAll(arrayList);
                OpenIabHelper.this.checkBillingAndFinish(onIabSetupFinishedListener, linkedHashSet);
            }
        });
    }

    private Intent getBindServiceIntent(ServiceInfo serviceInfo) {
        Intent intent = new Intent(BIND_INTENT);
        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
        return intent;
    }

    private void checkBillingAndFinish(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, Appstore appstore) {
        if (appstore == null) {
            finishSetup(onIabSetupFinishedListener);
        } else {
            checkBillingAndFinish(onIabSetupFinishedListener, Arrays.asList(appstore));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBillingAndFinish(final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, final Collection<Appstore> collection) {
        Runnable runnable;
        if (this.setupState != 3) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, checkBillingAndFinish: Can't check billing. Current state: " + setupStateToString(this.setupState));
                return;
            }
            return;
        }
        final String packageName = this.context.getPackageName();
        if (collection.isEmpty()) {
            finishSetup(onIabSetupFinishedListener);
            return;
        }
        if (this.options.isCheckInventory()) {
            runnable = new Runnable() { // from class: org.onepf.oms.OpenIabHelper.4
                @Override // java.lang.Runnable
                public void run() {
                    final ArrayList arrayList = new ArrayList();
                    for (Appstore appstore : collection) {
                        OpenIabHelper.this.appStoreInSetup = appstore;
                        if (appstore.isBillingAvailable(packageName) && OpenIabHelper.this.versionOk(appstore)) {
                            arrayList.add(appstore);
                        }
                    }
                    final Appstore checkInventory = OpenIabHelper.this.checkInventory(new HashSet(arrayList));
                    if (checkInventory == null) {
                        checkInventory = arrayList.isEmpty() ? null : (Appstore) arrayList.get(0);
                    }
                    final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener2 = onIabSetupFinishedListener;
                    final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener3 = new IabHelper.OnIabSetupFinishedListener() { // from class: org.onepf.oms.OpenIabHelper.4.1
                        @Override // org.onepf.oms.appstore.googleUtils.IabHelper.OnIabSetupFinishedListener
                        public void onIabSetupFinished(IabResult iabResult) {
                            ArrayList arrayList2 = new ArrayList(arrayList);
                            Appstore appstore2 = checkInventory;
                            if (appstore2 != null) {
                                arrayList2.remove(appstore2);
                            }
                            OpenIabHelper.this.dispose(arrayList2);
                            onIabSetupFinishedListener2.onIabSetupFinished(iabResult);
                        }
                    };
                    OpenIabHelper.this.handler.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            OpenIabHelper.this.finishSetup(onIabSetupFinishedListener3, checkInventory);
                        }
                    });
                }
            };
        } else {
            runnable = new Runnable() { // from class: org.onepf.oms.OpenIabHelper.5
                @Override // java.lang.Runnable
                public void run() {
                    final Appstore appstore;
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            appstore = null;
                            break;
                        }
                        Appstore appstore2 = (Appstore) it.next();
                        OpenIabHelper.this.appStoreInSetup = appstore2;
                        if (appstore2.isBillingAvailable(packageName) && OpenIabHelper.this.versionOk(appstore2)) {
                            appstore = appstore2;
                            break;
                        }
                    }
                    final Collection collection2 = collection;
                    final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener2 = onIabSetupFinishedListener;
                    final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener3 = new IabHelper.OnIabSetupFinishedListener() { // from class: org.onepf.oms.OpenIabHelper.5.1
                        @Override // org.onepf.oms.appstore.googleUtils.IabHelper.OnIabSetupFinishedListener
                        public void onIabSetupFinished(IabResult iabResult) {
                            ArrayList arrayList = new ArrayList(collection2);
                            Appstore appstore3 = appstore;
                            if (appstore3 != null) {
                                arrayList.remove(appstore3);
                            }
                            OpenIabHelper.this.dispose(arrayList);
                            Appstore appstore4 = appstore;
                            if (appstore4 != null) {
                                appstore4.getInAppBillingService().startSetup(onIabSetupFinishedListener2);
                            } else {
                                onIabSetupFinishedListener2.onIabSetupFinished(iabResult);
                            }
                        }
                    };
                    OpenIabHelper.this.handler.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            OpenIabHelper.this.finishSetup(onIabSetupFinishedListener3, appstore);
                        }
                    });
                }
            };
        }
        this.setupExecutorService.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispose(Collection<Appstore> collection) {
        for (Appstore appstore : collection) {
            appstore.getInAppBillingService().dispose();
            if (Logger.isLoggable()) {
                Logger.d("OpenIabHelper, dispose: was called for: ", appstore.getAppstoreName());
            }
        }
    }

    private void finishSetupWithError(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener) {
        finishSetupWithError(onIabSetupFinishedListener, null);
    }

    private void finishSetupWithError(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, Exception exc) {
        String str;
        if (Logger.isLoggable()) {
            Object[] objArr = new Object[2];
            objArr[0] = "OpenIabHelper, finishSetupWithError: error occurred during setup";
            if (exc == null) {
                str = "";
            } else {
                str = " : " + exc;
            }
            objArr[1] = str;
            Logger.e(objArr);
        }
        finishSetup(onIabSetupFinishedListener, new IabResult(6, "Error occured, setup failed"), null);
    }

    private void finishSetup(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener) {
        finishSetup(onIabSetupFinishedListener, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishSetup(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, Appstore appstore) {
        IabResult iabResult;
        if (appstore == null) {
            iabResult = new IabResult(3, "No suitable appstore was found");
        } else {
            iabResult = new IabResult(0, "Setup ok");
        }
        finishSetup(onIabSetupFinishedListener, iabResult, appstore);
    }

    private void finishSetup(IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener, IabResult iabResult, Appstore appstore) {
        if (!Utils.uiThread()) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, finishSetup: Must be called from UI thread.");
                return;
            }
            return;
        }
        this.activity = null;
        this.appStoreInSetup = null;
        this.setupExecutorService.shutdownNow();
        this.setupExecutorService = null;
        if (this.setupState == 2) {
            if (appstore != null) {
                dispose(Arrays.asList(appstore));
                return;
            }
            return;
        }
        if (this.setupState != 3 && Logger.isLoggable()) {
            Logger.e("OpenIabHelper, finishSetup: Setup is not started or already finished.");
        }
        boolean isSuccess = iabResult.isSuccess();
        this.setupState = !isSuccess ? 1 : 0;
        if (isSuccess) {
            if (appstore == null && Logger.isLoggable()) {
                Logger.e("OpenIabHelper, finishSetup: Appstore can't be null if setup is successful");
            }
            this.appstore = appstore;
            this.appStoreBillingService = appstore.getInAppBillingService();
        }
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, finishSetup: result: " + iabResult + ", Appstore: ", appstore);
        }
        onIabSetupFinishedListener.onIabSetupFinished(iabResult);
    }

    private Appstore getAvailableStoreByName(String str) {
        for (Appstore appstore : this.availableAppstores) {
            if (str.equals(appstore.getAppstoreName())) {
                return appstore;
            }
        }
        return null;
    }

    public int getSetupState() {
        return this.setupState;
    }

    public List<Appstore> discoverOpenStores() {
        if (Utils.uiThread() && Logger.isLoggable()) {
            Logger.e("OpenIabHelper, discoverOpenStores: Must not be called from UI thread");
        }
        final ArrayList arrayList = new ArrayList();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        discoverOpenStores(new OpenStoresDiscoveredListener() { // from class: org.onepf.oms.OpenIabHelper.6
            @Override // org.onepf.oms.OpenIabHelper.OpenStoresDiscoveredListener
            public void openStoresDiscovered(List<Appstore> list) {
                arrayList.addAll(list);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(4500L, TimeUnit.MILLISECONDS);
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void discoverOpenStores(OpenStoresDiscoveredListener openStoresDiscoveredListener) {
        List<ServiceInfo> queryOpenStoreServices = queryOpenStoreServices();
        LinkedList linkedList = new LinkedList();
        Iterator<ServiceInfo> it = queryOpenStoreServices.iterator();
        while (it.hasNext()) {
            linkedList.add(getBindServiceIntent(it.next()));
        }
        discoverOpenStores(openStoresDiscoveredListener, linkedList, new ArrayList());
    }

    @Deprecated
    public static List<Appstore> discoverOpenStores(Context context, List<Appstore> list, Options options) {
        if (!Logger.isLoggable()) {
            return null;
        }
        Logger.e("OpenIabHelper, discoverOpenStores: This action is no longer supported.");
        return null;
    }

    private List<ServiceInfo> queryOpenStoreServices() {
        List<ResolveInfo> queryIntentServices = this.context.getPackageManager().queryIntentServices(new Intent(BIND_INTENT), 0);
        ArrayList arrayList = new ArrayList();
        Iterator<ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().serviceInfo);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String getConnectedAppstoreName() {
        if (this.appstore == null) {
            return null;
        }
        return this.appstore.getAppstoreName();
    }

    public void checkOptions() {
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, checkOptions: options: " + this.options);
        }
        checkGoogle();
    }

    private void checkGoogle() {
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, checkGoogle: verify mode: " + this.options.getVerifyMode());
        }
        boolean z = true;
        if (this.options.getVerifyMode() == 1) {
            return;
        }
        boolean containsKey = this.options.getStoreKeys().containsKey(NAME_GOOGLE);
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, checkGoogle: google key available: ", Boolean.valueOf(containsKey));
        }
        if (containsKey) {
            return;
        }
        if (this.options.getAvailableStoreByName(NAME_GOOGLE) == null && !this.options.getAvailableStoreNames().contains(NAME_GOOGLE) && !this.options.getPreferredStoreNames().contains(NAME_GOOGLE)) {
            z = false;
        }
        if (z && this.options.getVerifyMode() == 0 && Logger.isLoggable()) {
            Logger.e("OpenIabHelper, checkGoogle: You must supply Google verification key");
        }
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, checkGoogle: ignoring GooglePlay wrapper.");
        }
        this.appStoreFactoryMap.remove(NAME_GOOGLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Appstore checkInventory(Set<Appstore> set) {
        if (Utils.uiThread()) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, checkInventory: Must not be called from UI thread");
            }
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        final Appstore[] appstoreArr = new Appstore[1];
        for (final Appstore appstore : set) {
            final AppstoreInAppBillingService inAppBillingService = appstore.getInAppBillingService();
            final IabHelper.OnIabSetupFinishedListener onIabSetupFinishedListener = new IabHelper.OnIabSetupFinishedListener() { // from class: org.onepf.oms.OpenIabHelper.7
                @Override // org.onepf.oms.appstore.googleUtils.IabHelper.OnIabSetupFinishedListener
                public void onIabSetupFinished(IabResult iabResult) {
                    if (!iabResult.isSuccess()) {
                        semaphore.release();
                        return;
                    }
                    final AppstoreInAppBillingService appstoreInAppBillingService = inAppBillingService;
                    final Appstore[] appstoreArr2 = appstoreArr;
                    final Appstore appstore2 = appstore;
                    final Semaphore semaphore2 = semaphore;
                    OpenIabHelper.this.inventoryExecutor.execute(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Inventory queryInventory = appstoreInAppBillingService.queryInventory(false, null, null);
                                if (queryInventory != null && !queryInventory.getAllPurchases().isEmpty()) {
                                    appstoreArr2[0] = appstore2;
                                    if (Logger.isLoggable()) {
                                        Logger.d("OpenIabHelper, checkInventory: appstoreName: ", appstore2.getAppstoreName(), ", found: ", Integer.valueOf(queryInventory.getAllPurchases().size()), " purchases");
                                    }
                                }
                            } catch (IabException e) {
                                if (Logger.isLoggable()) {
                                    Logger.e("OpenIabHelper, checkInventory: appstoreName: ", appstore2.getAppstoreName(), ", IabException: ", e.toString());
                                }
                            }
                            semaphore2.release();
                        }
                    });
                }
            };
            this.handler.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.8
                @Override // java.lang.Runnable
                public void run() {
                    inAppBillingService.startSetup(onIabSetupFinishedListener);
                }
            });
            try {
                semaphore.acquire();
                if (appstoreArr[0] != null) {
                    return appstoreArr[0];
                }
            } catch (InterruptedException e) {
                if (Logger.isLoggable()) {
                    Logger.e("OpenIabHelper, checkInventory: Error during inventory check: ", e);
                }
                return null;
            }
        }
        return null;
    }

    public void dispose() {
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, dispose");
        }
        if (this.appStoreBillingService != null) {
            this.appStoreBillingService.dispose();
        }
        this.appstore = null;
        this.appStoreBillingService = null;
        this.activity = null;
        this.setupState = 2;
    }

    public boolean subscriptionsSupported() {
        checkSetupDone("subscriptionsSupported");
        if (this.setupState != 0 && Logger.isLoggable()) {
            Logger.e("OpenIabHelper, subscriptionsSupported: OpenIabHelper is not set up.");
        }
        return this.appStoreBillingService.subscriptionsSupported();
    }

    public void launchPurchaseFlow(Activity activity, String str, int i, IabHelper.OnIabPurchaseFinishedListener onIabPurchaseFinishedListener) {
        launchPurchaseFlow(activity, str, i, onIabPurchaseFinishedListener, "");
    }

    public void launchPurchaseFlow(Activity activity, String str, int i, IabHelper.OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str2) {
        launchPurchaseFlow(activity, str, "inapp", i, onIabPurchaseFinishedListener, str2);
    }

    public void launchSubscriptionPurchaseFlow(Activity activity, String str, int i, IabHelper.OnIabPurchaseFinishedListener onIabPurchaseFinishedListener) {
        launchSubscriptionPurchaseFlow(activity, str, i, onIabPurchaseFinishedListener, "");
    }

    public void launchSubscriptionPurchaseFlow(Activity activity, String str, int i, IabHelper.OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str2) {
        launchPurchaseFlow(activity, str, "subs", i, onIabPurchaseFinishedListener, str2);
    }

    public void launchPurchaseFlow(Activity activity, String str, String str2, int i, IabHelper.OnIabPurchaseFinishedListener onIabPurchaseFinishedListener, String str3) {
        if (!checkSetupDone("launchPurchaseFlow")) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, launchPurchaseFlow: setup failed");
                return;
            }
            return;
        }
        this.appStoreBillingService.launchPurchaseFlow(activity, SkuManager.getInstance().getStoreSku(this.appstore.getAppstoreName(), str), str2, i, onIabPurchaseFinishedListener, str3);
    }

    public boolean handleActivityResult(int i, int i2, Intent intent) {
        if (Logger.isLoggable()) {
            Logger.d("OpenIabHelper, handleActivityResult: requestCode: ", Integer.valueOf(i), " resultCode: ", Integer.valueOf(i2), " data: ", intent);
        }
        if (i == this.options.samsungCertificationRequestCode && this.appStoreInSetup != null) {
            return this.appStoreInSetup.getInAppBillingService().handleActivityResult(i, i2, intent);
        }
        if (this.setupState != 0) {
            if (Logger.isLoggable()) {
                Logger.d("OpenIabHelper, handleActivityResult: setup is not done.");
            }
            return false;
        }
        return this.appStoreBillingService.handleActivityResult(i, i2, intent);
    }

    public Inventory queryInventory(boolean z, List<String> list) throws IabException {
        return queryInventory(z, list, null);
    }

    public Inventory queryInventory(boolean z, List<String> list, List<String> list2) throws IabException {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (Utils.uiThread()) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, queryInventory: Must not be called from the UI thread");
            }
            return null;
        }
        if (this.setupState != 0 || this.appstore == null || this.appStoreBillingService == null) {
            return null;
        }
        SkuManager skuManager = SkuManager.getInstance();
        if (list != null) {
            arrayList = null;
            for (String str : list) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(skuManager.getStoreSku(this.appstore.getAppstoreName(), str));
            }
        } else {
            arrayList = null;
        }
        if (list2 != null) {
            for (String str2 : list2) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(skuManager.getStoreSku(this.appstore.getAppstoreName(), str2));
            }
        }
        return this.appStoreBillingService.queryInventory(z, arrayList, arrayList2);
    }

    public void queryInventoryAsync(IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener) {
        queryInventoryAsync(true, queryInventoryFinishedListener);
    }

    public void queryInventoryAsync(boolean z, IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener) {
        queryInventoryAsync(z, null, queryInventoryFinishedListener);
    }

    public void queryInventoryAsync(boolean z, List<String> list, IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener) {
        queryInventoryAsync(z, list, null, queryInventoryFinishedListener);
    }

    public void queryInventoryAsync(final boolean z, final List<String> list, final List<String> list2, final IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener) {
        if (!checkSetupDone("queryInventoryAsync")) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, queryInventoryAsync: setup failed");
            }
        } else if (queryInventoryFinishedListener == null) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, queryInventoryAsync: listener must not be null");
            }
        } else {
            try {
                new Thread(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.9
                    @Override // java.lang.Runnable
                    public void run() {
                        final IabResult result;
                        final Inventory inventory = null;
                        try {
                            inventory = OpenIabHelper.this.queryInventory(z, list, list2);
                            result = new IabResult(0, "Inventory refresh successful.");
                        } catch (IabException e) {
                            if (Logger.isLoggable()) {
                                Logger.e("OpenIabHelper, queryInventoryAsync: IabException: ", e.toString());
                            }
                            result = e.getResult();
                        }
                        Handler handler = OpenIabHelper.this.handler;
                        final IabHelper.QueryInventoryFinishedListener queryInventoryFinishedListener2 = queryInventoryFinishedListener;
                        handler.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.9.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (OpenIabHelper.this.setupState == 0) {
                                    queryInventoryFinishedListener2.onQueryInventoryFinished(result, inventory);
                                }
                            }
                        });
                    }
                }, "OpenIabHelper-queryInventoryAsync").start();
            } catch (Throwable th) {
                if (Logger.isLoggable()) {
                    Logger.e("OpenIabHelper, queryInventoryAsync, Throwable: ", th.toString());
                }
            }
        }
    }

    public void consume(Purchase purchase) throws IabException {
        Appstore appstore = this.appstore;
        AppstoreInAppBillingService appstoreInAppBillingService = this.appStoreBillingService;
        if (this.setupState != 0 || appstore == null || appstoreInAppBillingService == null) {
            return;
        }
        Purchase purchase2 = (Purchase) purchase.clone();
        purchase2.setSku(SkuManager.getInstance().getStoreSku(appstore.getAppstoreName(), purchase.getSku()));
        appstoreInAppBillingService.consume(purchase2);
    }

    public void consumeAsync(Purchase purchase, IabHelper.OnConsumeFinishedListener onConsumeFinishedListener) {
        consumeAsyncInternal(Arrays.asList(purchase), onConsumeFinishedListener, null);
    }

    public void consumeAsync(List<Purchase> list, IabHelper.OnConsumeMultiFinishedListener onConsumeMultiFinishedListener) {
        consumeAsyncInternal(list, null, onConsumeMultiFinishedListener);
    }

    void consumeAsyncInternal(final List<Purchase> list, final IabHelper.OnConsumeFinishedListener onConsumeFinishedListener, final IabHelper.OnConsumeMultiFinishedListener onConsumeMultiFinishedListener) {
        if (!checkSetupDone("consumeAsyncInternal")) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, consumeAsyncInternal: setup failed");
            }
        } else if (list == null || list.isEmpty()) {
            if (Logger.isLoggable()) {
                Logger.e("OpenIabHelper, consumeAsyncInternal: Nothing to consume.");
            }
        } else {
            try {
                new Thread(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.10
                    @Override // java.lang.Runnable
                    public void run() {
                        final ArrayList arrayList = new ArrayList();
                        for (Purchase purchase : list) {
                            try {
                                OpenIabHelper.this.consume(purchase);
                                arrayList.add(new IabResult(0, "Successful consume of sku: " + purchase.getSku()));
                            } catch (IabException e) {
                                if (Logger.isLoggable()) {
                                    Logger.e("OpenIabHelper, consumeAsyncInternal: IabException: ", e.toString());
                                }
                                arrayList.add(e.getResult());
                            }
                        }
                        if (onConsumeFinishedListener != null) {
                            Handler handler = OpenIabHelper.this.handler;
                            final IabHelper.OnConsumeFinishedListener onConsumeFinishedListener2 = onConsumeFinishedListener;
                            final List list2 = list;
                            handler.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.10.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (OpenIabHelper.this.setupState == 0) {
                                        onConsumeFinishedListener2.onConsumeFinished((Purchase) list2.get(0), (IabResult) arrayList.get(0));
                                    }
                                }
                            });
                        }
                        if (onConsumeMultiFinishedListener != null) {
                            Handler handler2 = OpenIabHelper.this.handler;
                            final IabHelper.OnConsumeMultiFinishedListener onConsumeMultiFinishedListener2 = onConsumeMultiFinishedListener;
                            final List list3 = list;
                            handler2.post(new Runnable() { // from class: org.onepf.oms.OpenIabHelper.10.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (OpenIabHelper.this.setupState == 0) {
                                        onConsumeMultiFinishedListener2.onConsumeMultiFinished(list3, arrayList);
                                    }
                                }
                            });
                        }
                    }
                }, "OpenIabHelper-consumeAsyncInternal").start();
            } catch (Throwable th) {
                if (Logger.isLoggable()) {
                    Logger.e("OpenIabHelper, consumeAsyncInternal, Throwable: ", th.toString());
                }
            }
        }
    }

    boolean checkSetupDone(String str) {
        if (setupSuccessful()) {
            return true;
        }
        String str2 = setupStateToString(this.setupState);
        if (!Logger.isLoggable()) {
            return false;
        }
        Logger.e("OpenIabHelper, checkSetupDone: Can't perform operation: " + str + ", because of: " + str2);
        return false;
    }

    private static String setupStateToString(int i) {
        if (i == -1) {
            return "IAB helper is not set up.";
        }
        if (i == 2) {
            return "IAB helper was disposed of.";
        }
        if (i == 0) {
            return "IAB helper is set up.";
        }
        if (i == 1) {
            return "IAB helper setup failed.";
        }
        if (i == 3) {
            return "IAB helper setup is in progress.";
        }
        return "Wrong setup state: " + i;
    }

    public boolean setupSuccessful() {
        return this.setupState == 0;
    }

    public static boolean isDebugLog() {
        return Logger.isLoggable();
    }

    public static void enableDebugLogging(boolean z) {
        enableDebuglLogging(z, null);
    }

    public static void enableDebuglLogging(boolean z, String str) {
        Logger.setLogTag(str);
        Logger.setLoggable(z);
    }

    /* loaded from: classes3.dex */
    public static class Options {
        public static final int SEARCH_STRATEGY_BEST_FIT = 1;
        public static final int SEARCH_STRATEGY_INSTALLER = 0;
        public static final int SEARCH_STRATEGY_INSTALLER_THEN_BEST_FIT = 2;
        public static final int VERIFY_EVERYTHING = 0;
        public static final int VERIFY_ONLY_KNOWN = 2;
        public static final int VERIFY_SKIP = 1;
        private final Set<String> availableStoreNames;
        public final Set<Appstore> availableStores;
        public final boolean checkInventory;
        public final int checkInventoryTimeoutMs;
        public final int discoveryTimeoutMs;
        public final Set<String> preferredStoreNames;
        public final int samsungCertificationRequestCode;
        private final Map<String, String> storeKeys;
        private final int storeSearchStrategy;
        public final int verifyMode;

        @Deprecated
        public long getCheckInventoryTimeout() {
            return 0L;
        }

        @Deprecated
        public long getDiscoveryTimeout() {
            return 0L;
        }

        public Options() {
            this.discoveryTimeoutMs = 0;
            this.checkInventoryTimeoutMs = 0;
            this.checkInventory = false;
            this.availableStores = Collections.emptySet();
            this.availableStoreNames = Collections.emptySet();
            this.storeKeys = Collections.emptyMap();
            this.preferredStoreNames = Collections.emptySet();
            this.verifyMode = 1;
            this.samsungCertificationRequestCode = 0;
            this.storeSearchStrategy = 0;
        }

        private Options(Set<Appstore> set, Set<String> set2, Map<String, String> map, boolean z, int i, Set<String> set3, int i2, int i3) {
            this.discoveryTimeoutMs = 0;
            this.checkInventoryTimeoutMs = 0;
            this.checkInventory = z;
            this.availableStores = set;
            this.availableStoreNames = set2;
            this.storeKeys = map;
            this.preferredStoreNames = set3;
            this.verifyMode = i;
            this.samsungCertificationRequestCode = i2;
            this.storeSearchStrategy = i3;
        }

        /* synthetic */ Options(Set set, Set set2, Map map, boolean z, int i, Set set3, int i2, int i3, Options options) {
            this(set, set2, map, z, i, set3, i2, i3);
        }

        public int getSamsungCertificationRequestCode() {
            return this.samsungCertificationRequestCode;
        }

        public int getVerifyMode() {
            return this.verifyMode;
        }

        public int getStoreSearchStrategy() {
            return this.storeSearchStrategy;
        }

        public boolean isCheckInventory() {
            return this.checkInventory;
        }

        public Set<Appstore> getAvailableStores() {
            return this.availableStores;
        }

        public Set<String> getAvailableStoreNames() {
            return this.availableStoreNames;
        }

        public Set<String> getPreferredStoreNames() {
            return this.preferredStoreNames;
        }

        public Map<String, String> getStoreKeys() {
            return this.storeKeys;
        }

        public Appstore getAvailableStoreByName(String str) {
            for (Appstore appstore : this.availableStores) {
                if (str.equals(appstore.getAppstoreName())) {
                    return appstore;
                }
            }
            return null;
        }

        /* loaded from: classes3.dex */
        public static final class Builder {
            private final Set<String> preferredStoreNames = new LinkedHashSet();
            private final Set<Appstore> availableStores = new HashSet();
            private final Set<String> availableStoresNames = new LinkedHashSet();
            private final Map<String, String> storeKeys = new HashMap();
            private boolean checkInventory = false;
            private int samsungCertificationRequestCode = 0;
            private int verifyMode = 0;
            private int storeSearchStrategy = 0;

            @Deprecated
            public Builder setCheckInventoryTimeout(int i) {
                return this;
            }

            @Deprecated
            public Builder setDiscoveryTimeout(int i) {
                return this;
            }

            public Builder addAvailableStores(Appstore... appstoreArr) {
                addAvailableStores(Arrays.asList(appstoreArr));
                return this;
            }

            public Builder addAvailableStores(Collection<Appstore> collection) {
                this.availableStores.addAll(collection);
                return this;
            }

            public Builder addAvailableStoreNames(String... strArr) {
                addAvailableStoreNames(Arrays.asList(strArr));
                return this;
            }

            public Builder addAvailableStoreNames(Collection<String> collection) {
                this.availableStoresNames.addAll(collection);
                return this;
            }

            public Builder setCheckInventory(boolean z) {
                this.checkInventory = z;
                return this;
            }

            public Builder addStoreKey(String str, String str2) {
                try {
                    Security.generatePublicKey(str2);
                } catch (Throwable th) {
                    if (Logger.isLoggable()) {
                        Logger.e(String.format("OpenIabHelper, addStoreKey: Invalid publicKey for store: %s, key: %s.", str, str2), th);
                    }
                }
                this.storeKeys.put(str, str2);
                return this;
            }

            public Builder addStoreKeys(Map<String, String> map) {
                for (String str : map.keySet()) {
                    String str2 = map.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        addStoreKey(str, str2);
                    }
                }
                return this;
            }

            public Builder setVerifyMode(int i) {
                this.verifyMode = i;
                return this;
            }

            public Builder setStoreSearchStrategy(int i) {
                this.storeSearchStrategy = i;
                return this;
            }

            public Builder addPreferredStoreName(String... strArr) {
                addPreferredStoreName(Arrays.asList(strArr));
                return this;
            }

            public Builder addPreferredStoreName(Collection<String> collection) {
                this.preferredStoreNames.addAll(collection);
                return this;
            }

            public Builder setSamsungCertificationRequestCode(int i) {
                if (i <= 0 && Logger.isLoggable()) {
                    Logger.e("OpenIabHelper, setSamsungCertificationRequestCode: Value '" + i + "' can't be request code. Request code must be a positive value.");
                }
                this.samsungCertificationRequestCode = i;
                return this;
            }

            public Options build() {
                return new Options(Collections.unmodifiableSet(this.availableStores), Collections.unmodifiableSet(this.availableStoresNames), Collections.unmodifiableMap(this.storeKeys), this.checkInventory, this.verifyMode, Collections.unmodifiableSet(this.preferredStoreNames), this.samsungCertificationRequestCode, this.storeSearchStrategy, null);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{availableStores=");
            sb.append(this.availableStores);
            sb.append(", availableStoreNames=");
            sb.append(this.availableStoreNames);
            sb.append(", preferredStoreNames=");
            sb.append(this.preferredStoreNames);
            sb.append(", discoveryTimeoutMs=");
            sb.append(0);
            sb.append(", checkInventory=");
            sb.append(this.checkInventory);
            sb.append(", checkInventoryTimeoutMs=");
            sb.append(0);
            sb.append(", verifyMode=");
            sb.append(this.verifyMode);
            sb.append(", storeSearchStrategy=");
            sb.append(this.storeSearchStrategy);
            sb.append(", storeKeys=[");
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : this.storeKeys.entrySet()) {
                if (!TextUtils.isEmpty(entry.getValue())) {
                    if (!TextUtils.isEmpty(sb2.toString())) {
                        sb2.append(", ");
                    }
                    sb2.append(entry.getKey());
                }
            }
            sb.append((CharSequence) sb2);
            sb.append("]\n, samsungCertificationRequestCode=");
            sb.append(this.samsungCertificationRequestCode);
            sb.append('}');
            return sb.toString();
        }
    }
}
