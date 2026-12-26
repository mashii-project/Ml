package com.bytedance.apm.util;

import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FileUploadUtils.java */
/* loaded from: classes.dex */
public class h {
    public static com.bytedance.services.apm.api.d uploadFiles(String str, List<File> list, Map<String, String> map) {
        try {
            com.bytedance.apm.net.a aVar = new com.bytedance.apm.net.a(str, "UTF-8", false);
            if (list != null && !list.isEmpty()) {
                for (File file : list) {
                    if (file.exists()) {
                        aVar.addFilePart(file.getName(), file, new HashMap());
                    }
                }
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVar.addFormField(entry.getKey(), entry.getValue());
                }
            }
            String finish = aVar.finish();
            if (TextUtils.isEmpty(finish)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(finish);
                return new com.bytedance.services.apm.api.d(jSONObject.optInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, 0), jSONObject.optString("message", "").getBytes());
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
