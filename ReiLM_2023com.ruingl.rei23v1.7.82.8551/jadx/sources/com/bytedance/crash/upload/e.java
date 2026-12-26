package com.bytedance.crash.upload;

import com.bytedance.crash.entity.a;
import com.bytedance.crash.util.y;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CrashUploadAids.java */
/* loaded from: classes.dex */
public class e {
    public static boolean upload(JSONObject jSONObject, JSONArray jSONArray, a.InterfaceC0080a interfaceC0080a) {
        JSONObject optJSONObject;
        if (com.bytedance.crash.util.q.isEmpty(jSONArray)) {
            y.i("uploadFromFile with empty aid Data ");
            return interfaceC0080a.upload(jSONObject);
        }
        boolean z = true;
        for (int i = 0; i < jSONArray.length() && (optJSONObject = jSONArray.optJSONObject(i)) != null; i++) {
            JSONObject jSONObject2 = new JSONObject();
            com.bytedance.crash.entity.b.combineJson(jSONObject2, jSONObject);
            com.bytedance.crash.entity.b.combineJson(jSONObject2, optJSONObject);
            y.i("uploadFromFile with aidData " + optJSONObject);
            z &= interfaceC0080a.upload(jSONObject2);
        }
        return z;
    }
}
