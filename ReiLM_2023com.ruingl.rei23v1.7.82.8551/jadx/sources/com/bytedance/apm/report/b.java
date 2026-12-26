package com.bytedance.apm.report;

import android.text.TextUtils;
import com.bytedance.apm.constant.k;
import com.bytedance.apm.util.i;
import com.bytedance.crash.Constants;
import com.bytedance.librarian.c;
import com.bytedance.services.apm.api.f;
import com.bytedance.services.apm.api.g;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FileUploadServiceImpl.java */
/* loaded from: classes.dex */
public class b implements g {
    public static String sHost;
    public static String sMappingFileUploadUrl;
    public static String sUploadUrl;

    @Deprecated
    public void setOverSea(boolean z) {
    }

    @Deprecated
    public void setUploadUrl(String str) {
        sUploadUrl = str;
    }

    public static void setUploadHost(String str) {
        sUploadUrl = "https://" + str + k.FILE_COLLECT_PATH;
        sHost = str;
    }

    public static void setMappingFileUploadHost(String str) {
        sMappingFileUploadUrl = "https://" + str + k.MAPPING_FILE_COLLECT_PATH;
    }

    @Override // com.bytedance.services.apm.api.g
    public void uploadFiles(final String str, final String str2, final String str3, final List<String> list, final String str4, final JSONObject jSONObject, final f fVar) {
        com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.report.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.a(str, str2, str3, list, str4, jSONObject, fVar);
            }
        });
    }

    public static void uploadMappingFiles(final String str, final String str2, final String str3, final String str4, final String str5, final JSONObject jSONObject, final f fVar) {
        com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.report.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.b(str, str2, str3, str4, str5, jSONObject, null, fVar);
            }
        });
    }

    public static void uploadMappingFiles(final String str, final String str2, final String str3, final String str4, final String str5, final JSONObject jSONObject, final String str6, final f fVar) {
        com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.report.b.3
            @Override // java.lang.Runnable
            public void run() {
                b.b(str, str2, str3, str4, str5, jSONObject, str6, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, List<String> list, String str4, JSONObject jSONObject, f fVar) {
        try {
            com.bytedance.apm.net.a aVar = new com.bytedance.apm.net.a(sUploadUrl, "UTF-8", false);
            aVar.addFormField("aid", str);
            aVar.addFormField("device_id", str2);
            aVar.addFormField("os", Constants.ANDROID);
            aVar.addFormField("process_name", "main");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                File file = new File(it.next());
                if (file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", str3);
                    hashMap.put("scene", str4);
                    hashMap.put("env", "params.txt");
                    aVar.addFilePart(file.getName(), file, hashMap);
                }
            }
            aVar.writeAddtionalInfo(jSONObject);
            String finish = aVar.finish();
            int i = -1;
            try {
                i = new JSONObject(finish).optInt("errno", -1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (fVar != null) {
                if (i == 200) {
                    fVar.onSuccess();
                } else {
                    fVar.onFail(finish);
                }
            }
        } catch (IOException e2) {
            if (fVar != null) {
                fVar.onFail(e2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6, f fVar) {
        try {
            com.bytedance.apm.net.a aVar = new com.bytedance.apm.net.a(sMappingFileUploadUrl, "UTF-8", false);
            aVar.addFormField("aid", str);
            aVar.addFormField("os", Constants.ANDROID);
            aVar.addFormField("update_version_code", str2);
            aVar.addFormField("channel", str3);
            aVar.addFormField("release_build", str4);
            if (!TextUtils.isEmpty(str6)) {
                aVar.addFormField("device_id", str6);
            }
            aVar.addFormField("monitor_version", "5.0.19.1-alpha.26");
            File file = new File(str5);
            if (file.exists()) {
                String str7 = file.getParent() + c.a.SEPARATOR + (i.getFileNameWithoutSuffix(file) + ".zip");
                i.compress(str7, str5);
                File file2 = new File(str7);
                aVar.addFilePart(file2.getName(), file2, new HashMap());
                file2.delete();
            }
            aVar.writeAddtionalInfo(jSONObject);
            String finish = aVar.finish();
            int i = -1;
            try {
                i = new JSONObject(finish).optInt("errno", -1);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (fVar != null) {
                if (i == 200) {
                    fVar.onSuccess();
                } else {
                    fVar.onFail(finish);
                }
            }
        } catch (IOException e2) {
            if (fVar != null) {
                fVar.onFail(e2.getMessage());
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
