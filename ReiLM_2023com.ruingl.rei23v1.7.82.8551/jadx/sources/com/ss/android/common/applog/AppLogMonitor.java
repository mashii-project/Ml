package com.ss.android.common.applog;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.monitor.b;
import com.bytedance.applog.monitor.c;
import com.ss.android.deviceregister.DeviceRegisterManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AppLogMonitor {
    private static final c sMonitor = new c(null, null, "applog_");

    public static void setContextAndUploader(Context context, b bVar) {
        DeviceRegisterManager.setContextAndUploader(context, bVar);
    }

    public static void initMonitor(Context context, b bVar) {
        c cVar = sMonitor;
        if (cVar != null) {
            com.ss.android.common.util.b.d("[setContextAndUploader]context: " + context + ", monitorUploader: " + bVar);
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            cVar.setContext(context);
            cVar.setMonitorUploader(bVar);
        }
    }

    public static void recordEvent(String str, c.EnumC0066c enumC0066c) {
        c cVar = sMonitor;
        if (cVar == null) {
            return;
        }
        if ("event_v3".equals(str)) {
            cVar.record(c.a.event_v3, enumC0066c);
        } else {
            cVar.record(c.a.event, enumC0066c);
        }
    }

    public static void record(c.a aVar, c.EnumC0066c enumC0066c) {
        c cVar = sMonitor;
        if (cVar == null) {
            return;
        }
        cVar.record(aVar, enumC0066c);
    }

    public static void recordCount(c.a aVar, c.EnumC0066c enumC0066c, int i) {
        c cVar = sMonitor;
        if (cVar == null) {
            return;
        }
        cVar.recordCount(aVar, enumC0066c, i);
    }

    private static void recordPackItem(JSONObject jSONObject, String str, c.a aVar, c.EnumC0066c enumC0066c) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return;
        }
        long optLong = jSONObject.optLong("_gen_time", 0L);
        if (EventVerify.TYPE_LAUNCH.equals(str)) {
            int i = 0;
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null && optJSONObject.isNull(com.bytedance.crash.entity.b.IS_BACKGROUND)) {
                    i++;
                }
            }
            if (i > 0) {
                if (optLong > 0 && c.EnumC0066c.success == enumC0066c) {
                    sMonitor.recordCountWithTime(aVar, enumC0066c, i, optLong);
                    return;
                } else {
                    sMonitor.recordCount(aVar, enumC0066c, i);
                    return;
                }
            }
            return;
        }
        if (optLong > 0 && c.EnumC0066c.success == enumC0066c) {
            sMonitor.recordCountWithTime(aVar, enumC0066c, optJSONArray.length(), optLong);
        } else {
            sMonitor.recordCount(aVar, enumC0066c, optJSONArray.length());
        }
    }

    public static void recordPack(String str, c.EnumC0066c enumC0066c) {
        if (sMonitor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            recordPack(new JSONObject(str), enumC0066c);
        } catch (Throwable th) {
            com.ss.android.common.util.b.e("[recordPack]state: " + enumC0066c, th);
        }
    }

    public static void recordPack(JSONObject jSONObject, c.EnumC0066c enumC0066c) {
        if (sMonitor == null || jSONObject == null) {
            return;
        }
        recordPackItem(jSONObject, "event", c.a.event, enumC0066c);
        recordPackItem(jSONObject, "event_v3", c.a.event_v3, enumC0066c);
        recordPackItem(jSONObject, EventVerify.TYPE_LAUNCH, c.a.launch, enumC0066c);
        recordPackItem(jSONObject, EventVerify.TYPE_TERMINATE, c.a.terminate, enumC0066c);
        recordPackItem(jSONObject, EventVerify.TYPE_LOG_DATA, c.a.log_data, enumC0066c);
        recordPackItem(jSONObject, EventVerify.TYPE_ITEM_IMPRESSION, c.a.item_impression, enumC0066c);
    }

    public static void recordTime(c.a aVar, c.EnumC0066c enumC0066c, long j) {
        c cVar = sMonitor;
        if (cVar == null) {
            return;
        }
        cVar.recordTime(aVar, enumC0066c, (int) j);
    }
}
