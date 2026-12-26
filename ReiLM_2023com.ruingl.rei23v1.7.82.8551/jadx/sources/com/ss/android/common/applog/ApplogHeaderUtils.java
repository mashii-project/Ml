package com.ss.android.common.applog;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ApplogHeaderUtils {
    static final String[] HEADER_KEYS = AppLog.BASE_HEADER_KEYS;

    public static void updateAppLogHeader(Context context, JSONObject jSONObject) {
    }

    public static JSONObject updateEventTimelyHeader(Context context, JSONObject jSONObject) {
        return jSONObject;
    }
}
