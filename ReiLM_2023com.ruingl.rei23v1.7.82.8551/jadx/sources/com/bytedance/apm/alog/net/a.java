package com.bytedance.apm.alog.net;

import android.text.TextUtils;
import com.bytedance.apm.alog.b;
import com.bytedance.apm.constant.k;
import com.bytedance.crash.Constants;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AlogUploadService.java */
/* loaded from: classes.dex */
public class a {
    public static String UPLOAD_URL = "https://i.isnssdk.com/monitor/collect/c/logcollect";

    /* compiled from: AlogUploadService.java */
    /* renamed from: com.bytedance.apm.alog.net.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0044a {
        void onSuccess(boolean z, int i, Exception exc, JSONObject jSONObject);
    }

    public static void setUploadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UPLOAD_URL = str;
    }

    public static void setUploadHost(String str) {
        UPLOAD_URL = "https://" + str + k.FILE_COLLECT_PATH;
    }

    public static boolean uploadAlogFiles(String str, String str2, String str3, List<String> list, String str4, JSONObject jSONObject) {
        return uploadAlogFiles(str, str2, str3, list, str4, jSONObject, null);
    }

    public static boolean uploadAlogFiles(String str, String str2, String str3, List<String> list, String str4, JSONObject jSONObject, InterfaceC0044a interfaceC0044a) {
        JSONObject jSONObject2;
        int optInt;
        try {
            com.bytedance.apm.net.a aVar = new com.bytedance.apm.net.a(UPLOAD_URL, "UTF-8", false);
            aVar.addFormField("aid", str);
            aVar.addFormField("device_id", str2);
            aVar.addFormField("os", Constants.ANDROID);
            aVar.addFormField("process_name", str3);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", "alog");
                    hashMap.put("scene", str4);
                    hashMap.put("env", "params.txt");
                    aVar.addFilePart(file.getName(), file, hashMap);
                }
            }
            aVar.writeAddtionalInfo(jSONObject);
            try {
                jSONObject2 = new JSONObject(aVar.finish());
                optInt = jSONObject2.optInt("errno", -1);
            } catch (JSONException e) {
                if (interfaceC0044a != null) {
                    interfaceC0044a.onSuccess(false, 7, e, null);
                }
            }
            if (optInt == 200) {
                if (interfaceC0044a != null) {
                    interfaceC0044a.onSuccess(true, -1, null, jSONObject2);
                }
                return true;
            }
            if (interfaceC0044a != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(b.ALOG_RESULT_INFO, optInt);
                interfaceC0044a.onSuccess(false, 6, null, jSONObject3);
            }
            return false;
        } catch (IOException e2) {
            if (interfaceC0044a != null) {
                interfaceC0044a.onSuccess(false, 8, e2, null);
            }
            return false;
        }
    }
}
