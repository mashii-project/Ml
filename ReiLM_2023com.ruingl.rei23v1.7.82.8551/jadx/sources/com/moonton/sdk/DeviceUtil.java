package com.moonton.sdk;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class DeviceUtil {
    static String androidId = null;
    static String macSha1 = null;
    static String macShortMd5 = null;
    private static boolean nonGoogleIdsReadOnce = false;
    String abi;
    String apiLevel;
    String appInstallTime;
    String appUpdateTime;
    String appVersion;
    String buildName;
    String clientSdk;
    String country;
    String deviceManufacturer;
    String deviceName;
    String deviceType;
    String displayHeight;
    String displayWidth;
    String fbAttributionId;
    String hardwareName;
    Boolean isTrackingEnabled;
    String language;
    String osName;
    String osVersion;
    String packageName;
    String playAdId;
    String playAdIdSource;
    String screenDensity;
    String screenFormat;
    String screenSize;

    private String getDeviceType(int i) {
        int i2 = i & 15;
        if (i2 == 1 || i2 == 2) {
            return "phone";
        }
        if (i2 == 3 || i2 == 4) {
            return "tablet";
        }
        return null;
    }

    private String getOsName() {
        return com.facebook.appevents.codeless.internal.Constants.PLATFORM;
    }

    private String getScreenFormat(int i) {
        int i2 = i & 48;
        if (i2 == 16) {
            return "normal";
        }
        if (i2 != 32) {
            return null;
        }
        return "long";
    }

    private String getScreenSize(int i) {
        int i2 = i & 15;
        if (i2 == 1) {
            return "small";
        }
        if (i2 == 2) {
            return "normal";
        }
        if (i2 == 3) {
            return "large";
        }
        if (i2 != 4) {
            return null;
        }
        return "xlarge";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DeviceUtil(Context context) {
        try {
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            Configuration configuration = resources.getConfiguration();
            Locale locale = Util.getLocale(configuration);
            int i = configuration.screenLayout;
            this.packageName = getPackageName(context);
            this.appVersion = getAppVersion(context);
            this.deviceType = getDeviceType(i);
            this.deviceName = getDeviceName();
            this.deviceManufacturer = getDeviceManufacturer();
            this.osName = getOsName();
            this.osVersion = getOsVersion();
            this.apiLevel = getApiLevel();
            this.language = getLanguage(locale);
            this.country = getCountry(locale);
            this.screenSize = getScreenSize(i);
            this.screenFormat = getScreenFormat(i);
            this.screenDensity = getScreenDensity(displayMetrics);
            this.displayWidth = getDisplayWidth(displayMetrics);
            this.displayHeight = getDisplayHeight(displayMetrics);
            this.fbAttributionId = getFacebookAttributionId(context);
            this.hardwareName = getHardwareName();
            this.abi = getABI();
            this.buildName = getBuildName();
            this.appInstallTime = getAppInstallTime(context);
            this.appUpdateTime = getAppUpdateTime(context);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reloadPlayIds(Context context) {
        this.playAdIdSource = null;
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            try {
                String gpsAdid = GooglePlayServicesClient.getGooglePlayServicesInfo(context).getGpsAdid();
                this.playAdId = gpsAdid;
                if (gpsAdid != null) {
                    this.playAdIdSource = "service";
                    break;
                }
            } catch (Exception unused) {
            }
            String playAdId = Util.getPlayAdId(context);
            this.playAdId = playAdId;
            if (playAdId != null) {
                this.playAdIdSource = "library";
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            try {
                Boolean isTrackingEnabled = GooglePlayServicesClient.getGooglePlayServicesInfo(context).isTrackingEnabled();
                this.isTrackingEnabled = isTrackingEnabled;
                if (isTrackingEnabled != null) {
                    return;
                }
            } catch (Exception unused2) {
            }
            Boolean isPlayTrackingEnabled = Util.isPlayTrackingEnabled(context);
            this.isTrackingEnabled = isPlayTrackingEnabled;
            if (isPlayTrackingEnabled != null) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void reloadNonPlayIds(Context context) {
        if (nonGoogleIdsReadOnce) {
            return;
        }
        if (!Util.checkPermission(context, "android.permission.ACCESS_WIFI_STATE")) {
            Log.w("Moonton", "Missing permission: ACCESS_WIFI_STATE");
        }
        String macAddress = Util.getMacAddress(context);
        macSha1 = getMacSha1(macAddress);
        macShortMd5 = getMacShortMd5(macAddress);
        androidId = Util.getAndroidId(context);
        nonGoogleIdsReadOnce = true;
    }

    private String getPackageName(Context context) {
        return context.getPackageName();
    }

    private String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    private String getDeviceName() {
        return Build.MODEL;
    }

    private String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    private String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    private String getApiLevel() {
        return "" + Build.VERSION.SDK_INT;
    }

    private String getLanguage(Locale locale) {
        return locale.getLanguage();
    }

    private String getCountry(Locale locale) {
        return locale.getCountry();
    }

    private String getBuildName() {
        return Build.ID;
    }

    private String getHardwareName() {
        return Build.DISPLAY;
    }

    private String getScreenDensity(DisplayMetrics displayMetrics) {
        int i = displayMetrics.densityDpi;
        if (i == 0) {
            return null;
        }
        return i < 140 ? "low" : i > 200 ? "high" : "medium";
    }

    private String getDisplayWidth(DisplayMetrics displayMetrics) {
        return String.valueOf(displayMetrics.widthPixels);
    }

    private String getDisplayHeight(DisplayMetrics displayMetrics) {
        return String.valueOf(displayMetrics.heightPixels);
    }

    private static String getMacSha1(String str) {
        if (str == null) {
            return null;
        }
        return Util.sha1(str);
    }

    private static String getMacShortMd5(String str) {
        if (str == null) {
            return null;
        }
        return Util.md5(str.replaceAll(":", ""));
    }

    private String getFacebookAttributionId(Context context) {
        try {
            Cursor query = context.getContentResolver().query(Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider"), new String[]{"aid"}, null, null, null);
            if (query == null) {
                return null;
            }
            if (!query.moveToFirst()) {
                query.close();
                return null;
            }
            String string = query.getString(query.getColumnIndex("aid"));
            query.close();
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    private String getABI() {
        String[] supportedAbis = Util.getSupportedAbis();
        if (supportedAbis == null || supportedAbis.length == 0) {
            return Util.getCpuAbi();
        }
        return supportedAbis[0];
    }

    private String getAppInstallTime(Context context) {
        try {
            return Util.dateFormatter.format(new Date(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).firstInstallTime));
        } catch (Exception unused) {
            return null;
        }
    }

    private String getAppUpdateTime(Context context) {
        try {
            return Util.dateFormatter.format(new Date(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).lastUpdateTime));
        } catch (Exception unused) {
            return null;
        }
    }
}
