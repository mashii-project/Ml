package com.ss.android.deviceregister.core;

import com.bytedance.crash.Constants;
import com.ss.android.deviceregister.utils.h;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HarmonyLoader.java */
/* loaded from: classes3.dex */
public final class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        boolean isHarmonyUI = com.ss.android.deviceregister.utils.e.isHarmonyUI();
        try {
            jSONObject.put("os", isHarmonyUI ? "Harmony" : Constants.ANDROID);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (isHarmonyUI) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("os_api", h.get("hw_sc.build.os.apiversion"));
                jSONObject2.put("os_version", h.get("hw_sc.build.platform.version"));
                jSONObject2.put("release_type", h.get("hw_sc.build.os.releasetype"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                jSONObject.put("harmony", jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }
}
