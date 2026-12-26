package com.bytedance.apm.doctor;

import android.text.TextUtils;
import com.ss.android.common.util.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DoctorDataUtil.java */
/* loaded from: classes.dex */
public class b {
    public static final String KEY_DATA = "data";
    public static final String KEY_LIST = "list";

    /* renamed from: a, reason: collision with root package name */
    private static AtomicInteger f792a = new AtomicInteger(0);

    public static void onReceivedEvent(String str, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(a.DATA_ID, f792a.incrementAndGet());
            jSONObject2.put(a.DATA_PROCESS, d.getCurProcessName(com.bytedance.apm6.foundation.context.a.getContext()));
            jSONObject2.put(a.DATA_TYPE, str);
            jSONObject2.put(a.DATA_SAMPLE, z);
            jSONObject2.put(a.DATA_SAVE_DB_IMMEDIATE, false);
            jSONObject2.put(a.DATA_UPLOAD_IMMEDIATE, false);
            jSONObject.put(a.DATA_DOCTOR, jSONObject2);
            JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
            c.getInstance().onDataEvent(a.DATA_RECEIVE, jSONObject3);
            c.getInstance().onDataEvent(a.DATA_CACHE, jSONObject3);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveToFileEvent(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            c.getInstance().onDataEvent(a.DATA_SAVE_TO_DB, new JSONObject(jSONObject.toString()));
        } catch (Exception unused) {
        }
    }

    public static void sendBeginEvent(byte[] bArr) {
        List<JSONObject> a2 = a(bArr);
        if (a2 == null) {
            return;
        }
        Iterator<JSONObject> it = a2.iterator();
        while (it.hasNext()) {
            a(it.next(), a.DATA_SEND_BEGIN);
        }
    }

    public static void sendSuccessEvent(byte[] bArr) {
        for (JSONObject jSONObject : a(bArr)) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(a.DATA_DOCTOR);
                if (jSONObject2 != null) {
                    jSONObject2.put(a.DATA_SEND_RESULT, 200);
                }
            } catch (Exception unused) {
            }
            a(jSONObject, a.DATA_SEND_SUCCESS);
            a(jSONObject, a.DATA_SEND_END);
        }
    }

    public static void sendFailEvent(byte[] bArr) {
        for (JSONObject jSONObject : a(bArr)) {
            a(jSONObject, a.DATA_SEND_FAIL);
            a(jSONObject, a.DATA_SEND_END);
        }
    }

    private static void a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        try {
            c.getInstance().onDataEvent(str, jSONObject);
        } catch (Exception unused) {
        }
    }

    private static List<JSONObject> a(byte[] bArr) {
        JSONArray optJSONArray;
        if (bArr == null) {
            return null;
        }
        String str = new String(bArr);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("list")) {
                JSONArray optJSONArray2 = jSONObject.optJSONArray("list");
                if (optJSONArray2 == null) {
                    return null;
                }
                for (int i = 0; i < optJSONArray2.length(); i++) {
                    JSONObject jSONObject2 = optJSONArray2.getJSONObject(i);
                    if (jSONObject2 != null && (optJSONArray = jSONObject2.optJSONArray("data")) != null) {
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            arrayList.add(optJSONArray.getJSONObject(i2));
                        }
                    }
                }
            } else {
                JSONArray optJSONArray3 = jSONObject.optJSONArray("data");
                for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                    arrayList.add(optJSONArray3.getJSONObject(i3));
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
