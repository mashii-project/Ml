package com.bytedance.crash.upload;

import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.m;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MultipartUtility.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2177a = "\r\n";

    /* renamed from: b, reason: collision with root package name */
    private static final int f2178b = 8192;

    /* renamed from: c, reason: collision with root package name */
    private final String f2179c = "AAA" + System.currentTimeMillis() + "AAA";
    private final HttpsURLConnection d;
    private final String e;
    private final boolean f;

    /* renamed from: g, reason: collision with root package name */
    private h f2180g;
    private q h;
    private b i;
    private m.a j;
    private p k;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m(String str, String str2, boolean z) {
        SSLContext sSLContext;
        this.e = str2;
        this.f = z;
        URL url = new URL(str);
        SSLContext sSLContext2 = null;
        try {
            sSLContext = SSLContext.getInstance("TLS");
            try {
                sSLContext.init(null, null, null);
            } catch (Throwable unused) {
                sSLContext2 = sSLContext;
                sSLContext = sSLContext2;
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                this.d = httpsURLConnection;
                if (sSLContext != null) {
                }
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.f2179c);
                this.j = com.bytedance.crash.runtime.m.newEvent("crash_upload_size");
                if (!z) {
                }
                this.k = new p(0);
            }
        } catch (Throwable unused2) {
        }
        HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
        this.d = httpsURLConnection2;
        if (sSLContext != null) {
            y.w("MultipartUtility:setSSLSocketFactory");
            httpsURLConnection2.setSSLSocketFactory(new u(sSLContext.getSocketFactory()));
        }
        httpsURLConnection2.setUseCaches(false);
        httpsURLConnection2.setDoOutput(true);
        httpsURLConnection2.setDoInput(true);
        httpsURLConnection2.setRequestMethod("POST");
        httpsURLConnection2.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.f2179c);
        this.j = com.bytedance.crash.runtime.m.newEvent("crash_upload_size");
        if (!z) {
            httpsURLConnection2.setRequestProperty("Content-Encoding", "gzip");
            this.i = new b(httpsURLConnection2.getOutputStream());
            this.h = new q(this.i);
        } else {
            this.i = new b(httpsURLConnection2.getOutputStream());
            this.f2180g = new h(this.i);
        }
        this.k = new p(0);
    }

    public void addFormField(String str, String str2) {
        addFormField(str, str2, false);
    }

    public void addFormField(String str, String str2, boolean z) {
        this.i.count();
        try {
            a(("--" + this.f2179c + f2177a + "Content-Disposition: form-data; name=\"" + str + "\"" + f2177a + "Content-Type: text/plain; charset=" + this.e + f2177a + f2177a).getBytes());
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        if (z) {
            bytes = NpthBus.getConfigManager().getEncryptImpl().encrypt(bytes);
        }
        try {
            a(bytes);
            a(f2177a.getBytes());
        } catch (IOException unused2) {
        }
        this.j.addMetrics(str + "_size", Long.valueOf(this.i.count()));
    }

    public void addFilePart(String str, File file) {
        this.i.count();
        a(str);
        a(file);
        a(f2177a.getBytes());
        this.j.addMetrics(str + "_size", Long.valueOf(this.i.count()));
    }

    private void a(String str) {
        a(str, null);
    }

    private void a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(this.f2179c);
        sb.append(f2177a);
        sb.append("Content-Disposition: form-data; name=\"");
        sb.append(str);
        sb.append("\"; filename=\"");
        sb.append(str);
        sb.append("\"");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append("; ");
                sb.append(entry.getKey());
                sb.append("=\"");
                sb.append(entry.getValue());
                sb.append("\"");
            }
        }
        sb.append(f2177a);
        sb.append("Content-Transfer-Encoding: binary");
        sb.append(f2177a);
        sb.append(f2177a);
        a(sb.toString().getBytes());
    }

    public void addFilePartAsZip(String str, Map<String, String> map, m.b... bVarArr) {
        this.i.count();
        a(str, map);
        if (this.f) {
            com.bytedance.crash.util.m.zip(this.h, bVarArr);
        } else {
            com.bytedance.crash.util.m.zip(this.f2180g, bVarArr);
        }
        a(f2177a.getBytes());
        this.j.addMetrics(str + "_size", Long.valueOf(this.i.count()));
    }

    public void addFilePartAsZip(String str, m.b... bVarArr) {
        addFilePartAsZip(str, null, bVarArr);
    }

    public void addFilePart(File file, Map<String, String> map) {
        a(file.getName(), map);
        a(file);
        a(f2177a.getBytes());
    }

    private void a(byte[] bArr) {
        if (this.f) {
            this.h.write(bArr);
        } else {
            this.f2180g.write(bArr);
        }
    }

    private void a(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read != -1) {
                if (this.f) {
                    this.h.write(bArr, 0, read);
                } else {
                    this.f2180g.write(bArr, 0, read);
                }
            } else {
                fileInputStream.close();
                return;
            }
        }
    }

    public p b(String str) {
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f2179c + "--" + f2177a).getBytes();
        if (this.f) {
            this.h.write(bytes);
            this.h.realFinish();
            this.h.realClose();
        } else {
            this.f2180g.write(bytes);
            this.f2180g.flush();
            this.f2180g.realClose();
        }
        this.j.addCategories(com.bytedance.apm6.cpu.collect.e.PERF_DATA_TYPE, str);
        this.j.addMetrics("total_size", Long.valueOf(this.i.length()));
        this.j.upload();
        int responseCode = this.d.getResponseCode();
        Map<String, List<String>> headerFields = this.d.getHeaderFields();
        p pVar = new p(0);
        this.k = pVar;
        pVar.b(responseCode);
        this.k.a(headerFields);
        if (responseCode == 200) {
            y.w("MultipartUtility:getResponseCode=" + responseCode);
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
            y.i("success upload crash log");
        } else {
            this.k.a(207);
            y.i("Server returned non-OK status: " + responseCode);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        try {
            jSONObject = new JSONObject(sb.toString());
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            this.k.a(207);
        }
        this.k.a(jSONObject);
        try {
            t.a(this.d.getURL(), this.k);
        } catch (Throwable unused2) {
        }
        this.k.a(sb.toString().getBytes());
        return this.k;
    }

    public p a() {
        return this.k;
    }
}
