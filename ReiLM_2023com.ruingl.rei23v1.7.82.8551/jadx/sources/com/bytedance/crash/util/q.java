package com.bytedance.crash.util;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JSONUtils.java */
/* loaded from: classes.dex */
public final class q {
    public static boolean isEmpty(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static void addKVs(JSONObject jSONObject, Object... objArr) {
        if (jSONObject == null || objArr == null || objArr.length % 2 != 0 || objArr.length == 0) {
            y.e("JSONUtils", "Err use of addKVs!!!!!");
            return;
        }
        for (int i = 0; i < objArr.length; i += 2) {
            jsonPutWithCatch(jSONObject, String.valueOf(objArr[i]), objArr[i + 1]);
        }
    }

    public static JSONArray splitArray(int i, int i2, JSONArray jSONArray) {
        int i3 = i2 + i;
        if (jSONArray.length() <= i3) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i4 = 0; i4 < i; i4++) {
            jSONArray2.put(jSONArray.opt(i4));
        }
        jSONArray2.put("... skip " + ((jSONArray.length() - i2) - i) + " lines");
        while (i < i3) {
            jSONArray2.put(jSONArray.opt(jSONArray.length() - (i3 - i)));
            i++;
        }
        return jSONArray2;
    }

    public static boolean jsonEquals(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                if (!jSONObject.has(next) || !objectEquals(jSONObject.opt(next), jSONObject2.opt(next))) {
                    return false;
                }
            } catch (Throwable unused) {
                return true;
            }
        }
        return true;
    }

    public static JSONArray getArrayFromParent(JSONObject jSONObject, String... strArr) {
        JSONObject jsonFromParent = getJsonFromParent(jSONObject, strArr);
        if (jsonFromParent == null) {
            return null;
        }
        return jsonFromParent.optJSONArray(strArr[strArr.length - 1]);
    }

    public static String getStringFromParent(JSONObject jSONObject, String... strArr) {
        JSONObject jsonFromParent = getJsonFromParent(jSONObject, strArr);
        if (jsonFromParent == null) {
            return null;
        }
        return jsonFromParent.optString(strArr[strArr.length - 1]);
    }

    public static int getIntFromParent(JSONObject jSONObject, int i, String... strArr) {
        return getFromParent(jSONObject, i, strArr);
    }

    public static JSONObject getJsonFromParent(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            y.i("err get JsonFromParent: null json", new RuntimeException());
            return null;
        }
        for (int i = 0; i < strArr.length - 1; i++) {
            jSONObject = jSONObject.optJSONObject(strArr[i]);
            if (jSONObject == null) {
                y.i("JSONUtil", "err get json: not found node:" + strArr[i]);
                return null;
            }
        }
        return jSONObject;
    }

    public static int getFromParent(JSONObject jSONObject, int i, String... strArr) {
        JSONObject jsonFromParent = getJsonFromParent(jSONObject, strArr);
        return jsonFromParent == null ? i : jsonFromParent.optInt(strArr[strArr.length - 1], i);
    }

    public static boolean jsonArrayContains(JSONArray jSONArray, Object obj) {
        if (!isEmpty(jSONArray) && obj != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                if (objectEquals(jSONArray.opt(i), obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean jsonArrayStrContains(JSONArray jSONArray, String str) {
        if (!isEmpty(jSONArray) && str != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                Object opt = jSONArray.opt(i);
                if (!(opt instanceof String)) {
                    break;
                }
                if (((String) opt).contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static HashMap<String, Object> toMap(JSONObject jSONObject) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject.opt(next));
        }
        return hashMap;
    }

    public static boolean objectEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    public static boolean stringEmpty(JSONObject jSONObject, String str) {
        return isEmpty(jSONObject) || TextUtils.isEmpty(jSONObject.optString(str, null));
    }

    public static boolean jsonArrayEmpty(JSONObject jSONObject, String str) {
        return isEmpty(jSONObject) || isEmpty(jSONObject.optJSONArray(str));
    }

    public static void assignIfNoExist(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    public static void jsonPutAll(JSONObject jSONObject, Map<String, ? extends Object> map) {
        if (jSONObject == null || map == null) {
            return;
        }
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONArray toJsonArray(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static JSONArray toArray(String str) {
        String[] split = str.split("\n");
        JSONArray jSONArray = new JSONArray();
        for (String str2 : split) {
            jSONArray.put(str2);
        }
        return jSONArray;
    }

    public static Map<String, Object> jsonToMap(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, jSONObject.opt(next));
        }
        return hashMap;
    }

    public static JSONObject jsonPutWithCatch(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null && obj != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static JSONArray propertiesToJsonArray(Properties properties) {
        if (properties == null || properties.isEmpty()) {
            return null;
        }
        Set keySet = properties.keySet();
        JSONArray jSONArray = new JSONArray();
        for (Object obj : keySet) {
            jSONArray.put(((String) obj) + ":" + properties.get(obj));
        }
        return jSONArray;
    }
}
