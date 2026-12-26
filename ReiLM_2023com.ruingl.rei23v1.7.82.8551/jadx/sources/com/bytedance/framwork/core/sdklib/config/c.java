package com.bytedance.framwork.core.sdklib.config;

import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: MonitorConfigure.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static b f2296a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, b> f2297b;

    static {
        ConcurrentHashMap<String, b> concurrentHashMap = new ConcurrentHashMap<>();
        f2297b = concurrentHashMap;
        concurrentHashMap.put("default", f2296a);
    }

    public static void setCommonConfig(b bVar) {
        f2296a = bVar;
        setCommonConfig("default", bVar);
    }

    public static void setCommonConfig(String str, b bVar) {
        if (bVar == null) {
            return;
        }
        f2297b.put(str, bVar);
    }

    public static int getReportInterval(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).reportInterval();
        }
        return f2296a.reportInterval();
    }

    public static int getReportCount(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).reportCount();
        }
        return f2296a.reportCount();
    }

    public static List<String> getReportUrl(String str, String str2) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).reportUrl(str2);
        }
        return f2296a.reportUrl(str2);
    }

    public static JSONObject getReportJsonHeaderInfo(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).reportJsonHeaderInfo();
        }
        return f2296a.reportJsonHeaderInfo();
    }

    public static int getReportFailRepeatCount(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).reportFailRepeatCount();
        }
        return f2296a.reportFailRepeatCount();
    }

    public static int getReportFailBaseTime(String str) {
        int reportFailRepeatBaseTime;
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            reportFailRepeatBaseTime = f2297b.get(str).reportFailRepeatBaseTime();
        } else {
            reportFailRepeatBaseTime = f2296a.reportFailRepeatBaseTime();
        }
        return reportFailRepeatBaseTime * 1000;
    }

    public static long getStopMoreChannelInterval(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).stopMoreChannelInterval();
        }
        return f2296a.stopMoreChannelInterval();
    }

    public static boolean getLogRemoveSwitch(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).getRemoveSwitch();
        }
        return f2296a.getRemoveSwitch();
    }

    public static long getMaxMonitorLogSaveCount(String str) {
        if (!TextUtils.isEmpty(str) && f2297b.get(str) != null) {
            return f2297b.get(str).getMonitorLogMaxSaveCount();
        }
        return f2296a.getMonitorLogMaxSaveCount();
    }
}
