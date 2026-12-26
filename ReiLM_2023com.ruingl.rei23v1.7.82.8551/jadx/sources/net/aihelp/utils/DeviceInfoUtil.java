package net.aihelp.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import com.bytedance.crash.Constants;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.internal.AnalyticsEvents;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import net.aihelp.BuildConfig;
import net.aihelp.common.Const;
import net.aihelp.common.CustomConfig;
import net.aihelp.common.UserProfile;
import net.aihelp.config.AIHelpContext;
import net.aihelp.config.enums.PushPlatform;
import net.aihelp.core.net.json.JsonHelper;
import net.aihelp.core.net.mqtt.config.MqttConfig;
import net.aihelp.data.model.init.PrivacyControlEntity;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DeviceInfoUtil {
    private static DeviceInfoUtil sInstance;
    private final Context context;

    private DeviceInfoUtil(Context context) {
        this.context = context;
    }

    public static DeviceInfoUtil getInstance() {
        if (sInstance == null) {
            sInstance = new DeviceInfoUtil(AIHelpContext.getInstance().getContext().getApplicationContext());
        }
        return sInstance;
    }

    public int getStatusBarHeight() {
        int identifier = this.context.getResources().getIdentifier("status_bar_height", "dimen", Constants.PLATFORM);
        if (identifier > 0) {
            return this.context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public String getSimCountryIso() {
        TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getSimCountryIso();
    }

    public String getTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH).format(new Date());
    }

    public String getAvailMemory() {
        ActivityManager activityManager = (ActivityManager) this.context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return Formatter.formatFileSize(this.context, memoryInfo.availMem);
    }

    public String getTotalMemory() {
        long j = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            String readLine = bufferedReader.readLine();
            for (String str : readLine.split("\\s+")) {
                Log.i(readLine, str + Constants.Split.TAB);
            }
            j = Integer.parseInt(r4[1]) * 1024;
            bufferedReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Formatter.formatFileSize(this.context, j);
    }

    public String getCarrierName() {
        TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    public String getNetworkType() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : activeNetworkInfo.getTypeName();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public String getBatteryStatus() {
        Intent registerReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return "Not charging";
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5 ? "Charging" : "Not charging";
    }

    public String getBatteryLevel() {
        if (this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
            return "";
        }
        return ((int) ((r0.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1) / r0.getIntExtra("scale", -1)) * 100.0f)) + "%";
    }

    public String getTotalDiskSpace() {
        double round;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            double blockCountLong = statFs.getBlockCountLong();
            double blockSizeLong = statFs.getBlockSizeLong();
            Double.isNaN(blockCountLong);
            Double.isNaN(blockSizeLong);
            round = Math.round(((blockCountLong * blockSizeLong) / 1.073741824E9d) * 100.0d);
            Double.isNaN(round);
        } else {
            double blockCount = statFs.getBlockCount();
            double blockSize = statFs.getBlockSize();
            Double.isNaN(blockCount);
            Double.isNaN(blockSize);
            round = Math.round(((blockCount * blockSize) / 1.073741824E9d) * 100.0d);
            Double.isNaN(round);
        }
        return (round / 100.0d) + "GB";
    }

    public String getRemainDiskSpace() {
        double round;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            double availableBlocksLong = statFs.getAvailableBlocksLong();
            double blockSizeLong = statFs.getBlockSizeLong();
            Double.isNaN(availableBlocksLong);
            Double.isNaN(blockSizeLong);
            round = Math.round(((availableBlocksLong * blockSizeLong) / 1.073741824E9d) * 100.0d);
            Double.isNaN(round);
        } else {
            double availableBlocks = statFs.getAvailableBlocks();
            double blockSize = statFs.getBlockSize();
            Double.isNaN(availableBlocks);
            Double.isNaN(blockSize);
            round = Math.round(((availableBlocks * blockSize) / 1.073741824E9d) * 100.0d);
            Double.isNaN(round);
        }
        return (round / 100.0d) + "GB";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONObject getHostGameInfo(PrivacyControlEntity privacyControlEntity) {
        String str;
        JSONObject jSONObject;
        Context context;
        String str2 = "unknown";
        String str3 = "0.0.0";
        try {
            context = AIHelpContext.getInstance().getContext();
            str = context.getPackageName();
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            str = "unknown";
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            str3 = context.getPackageManager().getPackageInfo(str, 0).versionName;
            str2 = (String) context.getPackageManager().getApplicationLabel(applicationInfo);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            e.printStackTrace();
            jSONObject = new JSONObject();
            if (privacyControlEntity != null) {
            }
            if (privacyControlEntity != null) {
                jSONObject.put("Application_Version", str3);
            }
            if (privacyControlEntity != null) {
                jSONObject.put("Name", str2);
            }
            if (privacyControlEntity != null) {
                jSONObject.put("ServerId", UserProfile.SERVER_ID);
            }
            return jSONObject;
        }
        jSONObject = new JSONObject();
        if (privacyControlEntity != null) {
            try {
                if (privacyControlEntity.getApplicationIdentifier()) {
                    jSONObject.put("Application_Identifier", str);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (privacyControlEntity != null && privacyControlEntity.getApplicationVersion()) {
            jSONObject.put("Application_Version", str3);
        }
        if (privacyControlEntity != null && privacyControlEntity.getApplicationName()) {
            jSONObject.put("Name", str2);
        }
        if (privacyControlEntity != null && privacyControlEntity.getServerId()) {
            jSONObject.put("ServerId", UserProfile.SERVER_ID);
        }
        return jSONObject;
    }

    private JSONObject getHardwareInfo(PrivacyControlEntity privacyControlEntity) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("DeviceId", DeviceUuidFactory.id(this.context));
            if (privacyControlEntity != null && privacyControlEntity.getTotalMemory()) {
                jSONObject.put("totalMemory", getTotalMemory());
            }
            if (privacyControlEntity != null && privacyControlEntity.getAvailableMemory()) {
                jSONObject.put("availableMemory", getAvailMemory());
            }
            if (privacyControlEntity != null && privacyControlEntity.getDeviceModel()) {
                jSONObject.put("Device_Model", String.format("%s %s", Build.MANUFACTURER, Build.MODEL));
            }
            if (privacyControlEntity != null && privacyControlEntity.getFreeSpacePhone()) {
                jSONObject.put("Free_Space_Phone", getRemainDiskSpace());
            }
            if (privacyControlEntity != null && privacyControlEntity.getTotalSpacePhone()) {
                jSONObject.put("Total_Space_Phone", getTotalDiskSpace());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject getOtherInfo(PrivacyControlEntity privacyControlEntity) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Platform", com.facebook.appevents.codeless.internal.Constants.PLATFORM);
            jSONObject.put("Language", Const.ORIGINAL_LANGUAGE);
            jSONObject.put("SDK_Version", BuildConfig.SDK_VERSION);
            if (privacyControlEntity != null && privacyControlEntity.getOsVersion()) {
                jSONObject.put("OS_Version", Build.VERSION.RELEASE);
            }
            if (privacyControlEntity != null && privacyControlEntity.getNetworkType()) {
                jSONObject.put("Network_Type", getNetworkType());
            }
            if (privacyControlEntity != null && privacyControlEntity.getOperator()) {
                jSONObject.put("Carrier", getCarrierName());
            }
            if (privacyControlEntity != null && privacyControlEntity.getCountryCode()) {
                jSONObject.put("Country_Code", getSimCountryIso());
            }
            JSONObject jSONObject2 = new JSONObject(getPushDeviceToken());
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private HashMap<String, String> getPushDeviceToken() {
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(Const.PUSH_INFO) && Const.PUSH_INFO.contains("|")) {
            String str = Const.PUSH_INFO.split("\\|")[0];
            int parseInt = Integer.parseInt(Const.PUSH_INFO.split("\\|")[1]);
            if (parseInt == PushPlatform.APNS.getValue()) {
                hashMap.put("ApnsDeviceToken", str);
            }
            if (parseInt == PushPlatform.FIREBASE.getValue()) {
                hashMap.put("DeviceToken", str);
            }
            if (parseInt == PushPlatform.JPUSH.getValue()) {
                hashMap.put("JDeviceToken", str);
            }
            if (parseInt == PushPlatform.GETUI.getValue()) {
                hashMap.put("GeTuiDeviceToken", str);
            }
            if (parseInt == PushPlatform.HUAWEI.getValue()) {
                hashMap.put("HuaweiToken", str);
            }
        }
        return hashMap;
    }

    private String fillStoryNodeToCustomData() {
        if (TextUtils.isEmpty(Const.CUSTOM_STORY_NODE) || MqttConfig.getInstance().getLoginType() == 2) {
            return UserProfile.CUSTOM_DATA;
        }
        try {
            JSONObject jsonObject = JsonHelper.getJsonObject(new JSONObject(UserProfile.CUSTOM_DATA), "elva-custom-metadata");
            jsonObject.put("anotherWelcomeText", Const.CUSTOM_STORY_NODE);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("elva-custom-metadata", jsonObject);
            jSONObject.put("hs-custom-metadata", new JSONObject(jsonObject.toString()));
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return UserProfile.CUSTOM_DATA;
        }
    }

    public String getProxyConfiguration() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (TextUtils.isEmpty(property) && TextUtils.isEmpty(property2)) {
            return "";
        }
        return property + ":" + property2;
    }

    public JSONObject getGameInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            PrivacyControlEntity privacyControlEntity = CustomConfig.CommonSetting.privacyControlData;
            jSONObject.put("APPLICATION", getHostGameInfo(privacyControlEntity));
            jSONObject.put("HARDWARE", getHardwareInfo(privacyControlEntity));
            jSONObject.put("OTHER", getOtherInfo(privacyControlEntity));
            jSONObject.put("CUSTOMDATA", fillStoryNodeToCustomData());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public String getDeviceIdFromCustomData() {
        try {
            return JsonHelper.getJsonObject(new JSONObject(UserProfile.CUSTOM_DATA), "elva-custom-metadata").optString("deviceId");
        } catch (Exception unused) {
            return "";
        }
    }
}
