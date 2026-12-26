package com.bytedance.apm.net;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MultipartUtility.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f929a = "\r\n";

    /* renamed from: b, reason: collision with root package name */
    private static final int f930b = 8192;

    /* renamed from: c, reason: collision with root package name */
    private final String f931c;
    private HttpURLConnection d;
    private String e;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private DataOutputStream f932g;
    private GZIPOutputStream h;

    public a(String str, String str2, boolean z) {
        this.e = str2;
        this.f = z;
        String str3 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f931c = str3;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.d = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.d.setDoOutput(true);
        this.d.setDoInput(true);
        this.d.setRequestMethod("POST");
        this.d.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str3);
        if (z) {
            this.d.setRequestProperty("Content-Encoding", "gzip");
            this.h = new GZIPOutputStream(this.d.getOutputStream());
        } else {
            this.f932g = new DataOutputStream(this.d.getOutputStream());
        }
    }

    public void addFormField(String str, String str2) {
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f931c);
        sb.append(f929a);
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"");
        sb.append(f929a);
        sb.append("Content-Type: text/plain; charset=");
        sb.append(this.e);
        sb.append(f929a);
        sb.append(f929a);
        sb.append(str2);
        sb.append(f929a);
        try {
            if (this.f) {
                this.h.write(sb.toString().getBytes());
            } else {
                this.f932g.write(sb.toString().getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addFilePart(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f931c);
        sb.append(f929a);
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(name);
        sb.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("; ");
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\"");
        }
        sb.append(f929a);
        sb.append("Content-Transfer-Encoding: binary");
        sb.append(f929a);
        sb.append(f929a);
        if (this.f) {
            this.h.write(sb.toString().getBytes());
        } else {
            this.f932g.write(sb.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f) {
                this.h.write(bArr, 0, read);
            } else {
                this.f932g.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f) {
            this.h.write(f929a.getBytes());
        } else {
            this.f932g.write(f929a.getBytes());
            this.f932g.flush();
        }
    }

    public void writeAddtionalInfo(JSONObject jSONObject) {
        String jSONObject2;
        StringBuilder sb = new StringBuilder(100);
        sb.append("--");
        sb.append(this.f931c);
        sb.append(f929a);
        sb.append("Content-Disposition: form-data; name=\"params.txt\"; filetype=\"common_params\"; logtype=\"env\"; filename=\"params.txt\"\r\n");
        sb.append("Content-Type: text/plain\r\n");
        sb.append(f929a);
        if (this.f) {
            this.h.write(sb.toString().getBytes());
        } else {
            this.f932g.write(sb.toString().getBytes());
        }
        if (jSONObject != null) {
            jSONObject2 = jSONObject.toString();
        } else {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("defaultData", "none commonParams");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jSONObject2 = jSONObject3.toString();
        }
        if (this.f) {
            this.h.write(jSONObject2.getBytes());
        } else {
            this.f932g.write(jSONObject2.getBytes());
        }
        if (this.f) {
            this.h.write(f929a.getBytes());
        } else {
            this.f932g.write(f929a.getBytes());
            this.f932g.flush();
        }
    }

    public String finish() {
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f931c + "--" + f929a).getBytes();
        if (this.f) {
            this.h.write(bytes);
            this.h.finish();
            this.h.close();
        } else {
            this.f932g.write(bytes);
            this.f932g.flush();
            this.f932g.close();
        }
        int responseCode = this.d.getResponseCode();
        if (responseCode == 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.d.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            bufferedReader.close();
            this.d.disconnect();
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            return sb.toString();
        }
        throw new IOException("Server returned non-OK status: " + responseCode);
    }
}
