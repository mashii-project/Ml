package com.bytedance.crash.nativecrash;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.crash.runtime.m;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.y;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NativeDataChecker.java */
/* loaded from: classes.dex */
public class f {
    f() {
    }

    public static void check(j jVar, JSONObject jSONObject) {
        String signal = jVar.getSignal();
        Pair<String, String> a2 = a(jVar, jSONObject.optJSONArray(com.bytedance.crash.entity.b.NATIVE_LOG), jVar.getBacktrace(), signal, jVar.getCrashMessage());
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put((String) a2.first, a2.second);
            jSONObject2.put("signal", signal);
            y.i("native_crash_watch: " + ((String) a2.first));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "native_crash_watch", a2.first);
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "native_crash_watch_value", String.valueOf(a2.second));
        m.reportEvent("testEvent", jSONObject2, null);
    }

    private static Pair<String, String> a(j jVar, JSONArray jSONArray, String str, String str2, String str3) {
        if (jSONArray == null) {
            return new Pair<>("unknown_err", "1");
        }
        if (jVar.isEnsureComplete()) {
            return new Pair<>("normal", "1");
        }
        String b2 = b(jSONArray);
        if (b2 != null) {
            return new Pair<>("xcrash_crash", b2);
        }
        if (a(jSONArray)) {
            return new Pair<>("xcrash_block", "1");
        }
        if (b(str)) {
            return new Pair<>("backtrace_err", "1");
        }
        if (a(str2) && TextUtils.isEmpty(str3)) {
            return new Pair<>("abort_nomsg", "1");
        }
        return new Pair<>("normal", "1");
    }

    private static boolean a(String str) {
        return str.contains("SIGABRT");
    }

    private static boolean b(String str) {
        int i = 0;
        for (String str2 : str.split("\n")) {
            if (str2.trim().startsWith("#")) {
                i++;
            }
        }
        return i <= 1;
    }

    private static boolean a(JSONArray jSONArray) {
        return q.jsonArrayStrContains(jSONArray, "[xcrash] enter") && !q.jsonArrayStrContains(jSONArray, "[xcrash] exit");
    }

    private static String b(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i);
            if (optString.endsWith(")") && optString.contains("[xcrash] child terminated by a signal")) {
                return optString.substring(optString.lastIndexOf(40) + 1, optString.length() - 1);
            }
        }
        return null;
    }
}
