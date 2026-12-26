package com.adjust.sdk.oaid;

import android.content.Context;
import android.os.Build;
import com.adjust.sdk.Constants;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.PackageBuilder;
import com.adjust.sdk.oaid.OpenDeviceIdentifierClient;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Util {
    public static synchronized Map<String, String> getOaidParameters(Context context, ILogger iLogger) {
        synchronized (Util.class) {
            if (!AdjustOaid.isOaidToBeRead) {
                return null;
            }
            if (isManufacturerHuawei(iLogger)) {
                Map<String, String> oaidParametersUsingHMS = getOaidParametersUsingHMS(context, iLogger);
                if (oaidParametersUsingHMS != null) {
                    return oaidParametersUsingHMS;
                }
                return getOaidParametersUsingMSA(context, iLogger);
            }
            Map<String, String> oaidParametersUsingMSA = getOaidParametersUsingMSA(context, iLogger);
            if (oaidParametersUsingMSA != null) {
                return oaidParametersUsingMSA;
            }
            return getOaidParametersUsingHMS(context, iLogger);
        }
    }

    private static boolean isManufacturerHuawei(ILogger iLogger) {
        try {
            String str = Build.MANUFACTURER;
            if (str != null) {
                if (str.equalsIgnoreCase(Constants.REFERRER_API_HUAWEI)) {
                    return true;
                }
            }
        } catch (Exception unused) {
            iLogger.debug("Manufacturer not available", new Object[0]);
        }
        return false;
    }

    private static Map<String, String> getOaidParametersUsingHMS(Context context, ILogger iLogger) {
        for (int i = 1; i <= 3; i++) {
            OpenDeviceIdentifierClient.Info oaidInfo = OpenDeviceIdentifierClient.getOaidInfo(context, iLogger, i * 3000);
            if (oaidInfo != null) {
                HashMap hashMap = new HashMap();
                PackageBuilder.addString(hashMap, "oaid", oaidInfo.getOaid());
                PackageBuilder.addBoolean(hashMap, "oaid_tracking_enabled", Boolean.valueOf(!oaidInfo.isOaidTrackLimited()));
                PackageBuilder.addString(hashMap, "oaid_src", "hms");
                PackageBuilder.addLong(hashMap, "oaid_attempt", i);
                return hashMap;
            }
        }
        iLogger.debug("Fail to read the OAID using HMS", new Object[0]);
        return null;
    }

    private static Map<String, String> getOaidParametersUsingMSA(Context context, ILogger iLogger) {
        if (!AdjustOaid.isMsaSdkAvailable) {
            return null;
        }
        for (int i = 1; i <= 3; i++) {
            String oaid = MsaSdkClient.getOaid(context, iLogger, i * 3000);
            if (oaid != null && !oaid.isEmpty()) {
                HashMap hashMap = new HashMap();
                PackageBuilder.addString(hashMap, "oaid", oaid);
                PackageBuilder.addString(hashMap, "oaid_src", "msa");
                PackageBuilder.addLong(hashMap, "oaid_attempt", i);
                return hashMap;
            }
        }
        iLogger.debug("Fail to read the OAID using MSA", new Object[0]);
        return null;
    }
}
