package com.bytedance.crash.util;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.bytedance.crash.NpthBus;
import com.facebook.internal.ServerProtocol;
import java.io.StringReader;
import java.util.List;
import java.util.Properties;
import org.json.JSONObject;

/* compiled from: AppExitInfoUtils.java */
/* loaded from: classes.dex */
public final class c {
    public static boolean enableProcessExitReason() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static List<ApplicationExitInfo> getProcessExitReasons() {
        Context applicationContext;
        ActivityManager activityManager;
        List<ApplicationExitInfo> historicalProcessExitReasons;
        if (!enableProcessExitReason() || (applicationContext = NpthBus.getApplicationContext()) == null || (activityManager = (ActivityManager) applicationContext.getSystemService("activity")) == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(applicationContext.getPackageName(), 0, 30)) == null || historicalProcessExitReasons.size() <= 0) {
            return null;
        }
        return historicalProcessExitReasons;
    }

    public static void ExitInfoToProp(ApplicationExitInfo applicationExitInfo, Properties properties) {
        properties.setProperty("process", String.valueOf(applicationExitInfo.getProcessName()));
        properties.setProperty("reason", String.valueOf(applicationExitInfo.getReason()));
        properties.setProperty("sub_reason", String.valueOf(com.bytedance.crash.jni.a.callMethod(applicationExitInfo, "getSubReason", new Object[0])));
        properties.setProperty("description", String.valueOf(applicationExitInfo.getDescription()));
        properties.setProperty("status", String.valueOf(applicationExitInfo.getStatus()));
        properties.setProperty("importance", String.valueOf(applicationExitInfo.getImportance()));
        properties.setProperty("pss", String.valueOf(applicationExitInfo.getPss()));
        properties.setProperty(com.bytedance.crash.entity.b.RESIDENT_SET_SIZE, String.valueOf(applicationExitInfo.getRss()));
    }

    public static void filterExitReason(String str, JSONObject jSONObject) {
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.HAS_EXIT_INFO, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        Properties properties = new Properties();
        try {
            properties.load(new StringReader(str));
        } catch (Throwable unused) {
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "exit_reason", properties.getProperty("reason", NotificationCompat.CATEGORY_ERROR));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "exit_sub_reason", properties.getProperty("sub_reason", NotificationCompat.CATEGORY_ERROR));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "exit_status", properties.getProperty("status", NotificationCompat.CATEGORY_ERROR));
    }
}
