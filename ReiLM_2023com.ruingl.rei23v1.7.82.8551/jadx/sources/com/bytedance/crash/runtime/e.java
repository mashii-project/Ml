package com.bytedance.crash.runtime;

import androidx.core.app.NotificationCompat;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.y;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ConfigAid.java */
/* loaded from: classes.dex */
public class e extends com.bytedance.crash.runtime.config.a {
    public static boolean enableANR(String str) {
        return true;
    }

    public static boolean enableJavaCrash(String str) {
        return true;
    }

    public static boolean enableLaunchCrash(String str) {
        return true;
    }

    public static boolean enableNativeCrash(String str) {
        return true;
    }

    public static boolean isInited(String str) {
        return true;
    }

    public e(JSONObject jSONObject, String str) {
        super(jSONObject, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[Catch: all -> 0x000e, TryCatch #2 {all -> 0x000e, blocks: (B:42:0x0004, B:6:0x0016, B:8:0x001d, B:11:0x0021, B:13:0x0027, B:15:0x002e, B:17:0x0032, B:27:0x0068, B:29:0x006e, B:35:0x0063), top: B:41:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #2 {all -> 0x000e, blocks: (B:42:0x0004, B:6:0x0016, B:8:0x001d, B:11:0x0021, B:13:0x0027, B:15:0x002e, B:17:0x0032, B:27:0x0068, B:29:0x006e, B:35:0x0063), top: B:41:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean configInvalid(Map<String, String> map, String str) {
        boolean z;
        boolean z2 = false;
        if (str == null) {
            try {
                str = NpthBus.getCommonParams().getAid();
                z = true;
            } catch (Throwable th) {
                y.e(com.bytedance.crash.constants.b.NPTH_NAME, NotificationCompat.CATEGORY_ERROR, th);
                return true;
            }
        } else {
            z = false;
        }
        if (map == null) {
            y.i("config should be updated cause no config.");
            if (z) {
                com.bytedance.crash.upload.n.checkAndUpdateConfigAsync(com.bytedance.common.utility.date.a.HOUR);
            }
            return true;
        }
        if (map.get(str) == null) {
            y.i("config should be updated cause config not complete.");
            if (z) {
                com.bytedance.crash.upload.n.checkAndUpdateConfigAsync(com.bytedance.common.utility.date.a.HOUR);
            }
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            return false;
        }
        try {
            long longValue = Long.decode(map.get(str)).longValue();
            long configInterval = configInterval(str);
            long j = currentTimeMillis - longValue;
            if (j > configInterval) {
                if (z) {
                    try {
                        com.bytedance.crash.upload.n.checkAndUpdateConfigAsync(configInterval);
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = true;
                        y.e(th);
                        if (!z2) {
                        }
                        return z2;
                    }
                }
                z2 = true;
            } else if (z) {
                com.bytedance.crash.upload.n.checkAndUpdateConfigAsync(configInterval - j);
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (!z2) {
            y.i("config should be updated cause delayed");
        } else {
            y.i("config should not be updated");
        }
        return z2;
    }

    @Override // com.bytedance.crash.runtime.config.a
    public long configInterval() {
        return Long.decode(com.bytedance.crash.util.q.getStringFromParent(getRawJson(), "general", "slardar_api_settings", com.bytedance.apm.constant.p.SETTING_GENERAL_API_FETCH, com.bytedance.apm.constant.p.SETTING_GENERAL_API_FETCH_INTERVAL)).longValue() * 1000;
    }
}
