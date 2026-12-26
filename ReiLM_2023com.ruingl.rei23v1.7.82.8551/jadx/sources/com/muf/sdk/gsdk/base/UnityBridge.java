package com.muf.sdk.gsdk.base;

import android.util.Log;
import com.unity3d.player.UnityPlayer;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UnityBridge {
    private static final String TAG = "UnityBridge";

    public static void sendMessage(String str, String str2, HashMap<String, Object> hashMap) {
        sendMessage(str, str2, toJson(hashMap));
    }

    public static void sendMessage(String str, String str2, String str3) {
        Log.d(TAG, "sendMessage: " + str + "  " + str2 + "   " + str3);
        UnityPlayer.UnitySendMessage(str, str2, str3);
    }

    public static String toJson(HashMap<String, Object> hashMap) {
        String str;
        if (hashMap == null) {
            return "null";
        }
        try {
            str = new JSONObject(hashMap).toString();
        } catch (Throwable th) {
            Log.e(TAG, "toJson, Throwable: " + th.toString());
            str = "null";
        }
        return str == null ? "null" : str;
    }
}
