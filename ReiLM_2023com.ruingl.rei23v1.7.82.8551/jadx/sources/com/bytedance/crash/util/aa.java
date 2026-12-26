package com.bytedance.crash.util;

import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PackUtil.java */
/* loaded from: classes.dex */
public final class aa {
    private aa() {
    }

    public static void packUniqueKey(com.bytedance.crash.entity.b bVar, Header header, CrashType crashType) {
        if (bVar != null) {
            a(bVar.getJson(), header, crashType);
        }
    }

    private static void a(JSONObject jSONObject, Header header, CrashType crashType) {
        if (jSONObject == null || crashType == null) {
            return;
        }
        long optLong = jSONObject.optLong("crash_time");
        String deviceId = NpthBus.getSettingManager().getDeviceId();
        if (optLong <= 0 || TextUtils.isEmpty(crashType.getName())) {
            return;
        }
        try {
            String str = "android__" + deviceId + "_" + optLong + "_" + crashType;
            if (header != null) {
                JSONObject headerJson = header.getHeaderJson();
                if (headerJson != null) {
                    headerJson.put(Header.KEY_UNIQUE_KEY, str);
                }
            } else {
                jSONObject.put(Header.KEY_UNIQUE_KEY, str);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
