package com.bytedance.crash.upload;

import android.text.TextUtils;
import com.bytedance.crash.Constants;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.y;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CrashUploader.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2146a = 2097152;

    /* renamed from: b, reason: collision with root package name */
    private static final int f2147b = 8192;

    /* renamed from: c, reason: collision with root package name */
    private static final String f2148c = "application/octet-stream;tt-data=a";
    private static final String d = "application/json; charset=utf-8";
    private static final String e = "gzip";
    private static final String f = "deflate";

    /* renamed from: g, reason: collision with root package name */
    private static final String f2149g = "tt_data=a";
    private static final String h = "POST";
    private static final String i = "GET";
    private static final int j = 128;
    private static final String k = "crash";
    private static final String l = "alog";
    private static k m = null;
    private static final boolean n = true;
    private static r o;
    public static boolean sIsMiui;

    public static boolean isCrashEncrypt() {
        return true;
    }

    private static boolean a(String str, String str2, String str3, String str4, String str5, byte[] bArr, File file, List<String> list, m.b... bVarArr) {
        if (o == null || str != "POST") {
            return true;
        }
        try {
            URL url = new URL(str4);
            String host = url.getHost();
            String path = url.getPath();
            ArrayList arrayList = new ArrayList();
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            if (bVarArr != null) {
                for (m.b bVar : bVarArr) {
                    if (bVar != null && bVar.mFileOrDir != null) {
                        arrayList.add(bVar.mFileOrDir.getAbsolutePath());
                    }
                    if (bVar != null && bVar.mFileOrDirs != null) {
                        for (File file2 : bVar.mFileOrDirs) {
                            arrayList.add(file2.getAbsolutePath());
                        }
                    }
                }
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Host", host);
            hashMap.put("POST", path);
            hashMap.put("Content-Type", str2);
            if (str3 != null) {
                hashMap.put("Content-Encoding", str3);
            }
            hashMap.put("Accept-Encoding", "gzip");
            if (str5 != null) {
                str5.getBytes();
            } else if (bArr == null) {
                "".getBytes();
            }
            if (o.a(str4, hashMap, bArr, arrayList)) {
                return true;
            }
            y.w("network request is not permitted:" + str4);
            return false;
        } catch (Throwable th) {
            y.e(th);
            return true;
        }
    }

    private static p a(long j2, String str, byte[] bArr, a aVar, String str2, boolean z) {
        if (NpthCore.isStopUpload()) {
            return new p(201);
        }
        if (str == null) {
            return new p(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        String str3 = null;
        if (a.GZIP == aVar && length > 128) {
            bArr = b(bArr);
            str3 = "gzip";
        } else if (a.DEFLATER == aVar && length > 128) {
            bArr = a(bArr);
            str3 = f;
        }
        String str4 = str3;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            return new p(202);
        }
        if (z) {
            byte[] encrypt = NpthBus.getConfigManager().getEncryptImpl().encrypt(bArr2);
            if (encrypt != null) {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    if (!str.endsWith("?")) {
                        str = str + "?";
                    }
                } else if (!str.endsWith("&")) {
                    str = str + "&";
                }
                str = str + f2149g;
                str2 = f2148c;
                bArr2 = encrypt;
            }
            return b(str, bArr2, str2, str4, "POST", true, true);
        }
        return b(str, bArr2, str2, str4, "POST", true, false);
    }

    private static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                y.w(th);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    public static void setRequestIntercept(k kVar) {
        m = kVar;
    }

    public static void a(r rVar) {
        o = rVar;
    }

    public static String getCommonParamsUrl(String str, JSONObject jSONObject) {
        return a(str, com.bytedance.crash.runtime.d.getMapSelectKey(jSONObject, "aid", "4444", "os", Constants.ANDROID, "device_id", NpthBus.getSettingManager().getDeviceId(), "app_version", "unknown", "update_version_code", "unknown", "sdk_version", String.valueOf(30106111)));
    }

    public static String getCommonParamsUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            str2 = NpthBus.getCommonParams().getAid();
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = NpthBus.getCommonParams().getDeviceId();
        }
        return urlAppendParam(str, "aid=" + str2 + "&os=Android&device_id=" + str3 + "&app_version=" + NpthBus.getCommonParams().a() + "&update_version_code=" + NpthBus.getCommonParams().b() + "&sdk_version=" + String.valueOf(30106111));
    }

    public static byte[] doGet(String str, Map<String, String> map) {
        return a(a(str, map), null, "application/json; charset=utf-8", "gzip", "GET", false, false).getData();
    }

    public static p b(String str, Map<String, String> map) {
        return a(a(str, map), null, "application/json; charset=utf-8", "gzip", "GET", false, false);
    }

    public static byte[] doPost(String str, Map<String, String> map, byte[] bArr) {
        try {
            return a(2097152L, a(str, map), bArr, a.GZIP, "application/json; charset=utf-8", false).getData();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static p a(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) {
        return b(str, bArr, str2, str3, str4, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[Catch: all -> 0x0165, TRY_LEAVE, TryCatch #2 {all -> 0x0165, blocks: (B:3:0x000b, B:8:0x001c, B:10:0x0031, B:19:0x0047, B:21:0x0056, B:26:0x0065, B:29:0x0070), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static p b(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) {
        InputStream inputStream;
        String requestUrlVerify;
        SSLContext sSLContext;
        int i2;
        byte[] a2;
        DataOutputStream dataOutputStream;
        HttpsURLConnection httpsURLConnection = null;
        GZIPInputStream gZIPInputStream = null;
        try {
            k kVar = m;
            if (kVar != null) {
                try {
                    requestUrlVerify = kVar.requestUrlVerify(str, bArr);
                } catch (Throwable unused) {
                }
                if (a(str4, str2, str3, requestUrlVerify, null, bArr, null, null, new m.b[0])) {
                    p pVar = new p(Constants.ErrorCode.f1794a);
                    com.bytedance.crash.util.p.close((Closeable) null);
                    return pVar;
                }
                try {
                    sSLContext = SSLContext.getInstance("TLS");
                    try {
                        sSLContext.init(null, null, null);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    sSLContext = null;
                }
                URL url = new URL(requestUrlVerify);
                long a3 = t.a((String) null, url);
                if (a3 < 0) {
                    p pVar2 = new p(Constants.ErrorCode.f1795b);
                    com.bytedance.crash.util.p.close((Closeable) null);
                    return pVar2;
                }
                if (a3 > 0) {
                    p pVar3 = new p(Constants.ErrorCode.f1796c);
                    com.bytedance.crash.util.p.close((Closeable) null);
                    return pVar3;
                }
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                if (sSLContext != null) {
                    try {
                        y.w("executeRequestInner:setSSLSocketFactory");
                        httpsURLConnection2.setSSLSocketFactory(new u(sSLContext.getSocketFactory()));
                    } catch (Throwable th) {
                        th = th;
                        inputStream = null;
                        httpsURLConnection = httpsURLConnection2;
                        try {
                            y.e(th);
                            return new p(207, th);
                        } finally {
                            if (httpsURLConnection != null) {
                                try {
                                    httpsURLConnection.disconnect();
                                } catch (Exception unused4) {
                                }
                            }
                            com.bytedance.crash.util.p.close(inputStream);
                        }
                    }
                }
                if (z) {
                    httpsURLConnection2.setDoOutput(true);
                    i2 = 0;
                } else {
                    i2 = 0;
                    httpsURLConnection2.setDoOutput(false);
                }
                if (str2 != null) {
                    httpsURLConnection2.setRequestProperty("Content-Type", str2);
                }
                if (str3 != null) {
                    httpsURLConnection2.setRequestProperty("Content-Encoding", str3);
                }
                httpsURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                if (str4 == null) {
                    throw new IllegalArgumentException("request method is not null");
                }
                httpsURLConnection2.setRequestMethod(str4);
                if (bArr != null && bArr.length > 0) {
                    try {
                        dataOutputStream = new DataOutputStream(httpsURLConnection2.getOutputStream());
                        try {
                            dataOutputStream.write(bArr);
                            dataOutputStream.flush();
                            com.bytedance.crash.util.p.close(dataOutputStream);
                        } catch (Throwable th2) {
                            th = th2;
                            com.bytedance.crash.util.p.close(dataOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream = null;
                    }
                }
                int responseCode = httpsURLConnection2.getResponseCode();
                p pVar4 = new p(i2);
                pVar4.b(responseCode);
                pVar4.a(httpsURLConnection2.getHeaderFields());
                if (responseCode != 200) {
                    t.a(url, pVar4);
                    pVar4.a(206);
                    pVar4.a("http response code " + responseCode);
                    if (httpsURLConnection2 != null) {
                        try {
                            httpsURLConnection2.disconnect();
                        } catch (Exception unused5) {
                        }
                    }
                    com.bytedance.crash.util.p.close((Closeable) null);
                    return pVar4;
                }
                inputStream = httpsURLConnection2.getInputStream();
                try {
                    if ("gzip".equalsIgnoreCase(httpsURLConnection2.getContentEncoding())) {
                        try {
                            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
                            try {
                                a2 = a(gZIPInputStream2);
                                com.bytedance.crash.util.p.close(gZIPInputStream2);
                            } catch (Throwable th4) {
                                th = th4;
                                gZIPInputStream = gZIPInputStream2;
                                com.bytedance.crash.util.p.close(gZIPInputStream);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } else {
                        a2 = a(inputStream);
                    }
                    if (a2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject = new JSONObject(new String(a2));
                        } catch (Throwable unused6) {
                        }
                        pVar4.a(jSONObject);
                    }
                    t.a(url, pVar4);
                    pVar4.a(a2);
                    if (httpsURLConnection2 != null) {
                        try {
                            httpsURLConnection2.disconnect();
                        } catch (Exception unused7) {
                        }
                    }
                    com.bytedance.crash.util.p.close(inputStream);
                    return pVar4;
                } catch (Throwable th6) {
                    th = th6;
                    httpsURLConnection = httpsURLConnection2;
                    y.e(th);
                    return new p(207, th);
                }
            }
            requestUrlVerify = str;
            if (a(str4, str2, str3, requestUrlVerify, null, bArr, null, null, new m.b[0])) {
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
    }

    private static p c(byte[] bArr) {
        return new p(204, bArr);
    }

    public static p uploadLaunchCrashLog(String str, String str2) {
        return a(str, str2, isCrashEncrypt());
    }

    public static p b(String str, String str2) {
        return a(str, str2, false);
    }

    public static p uploadJavaCrashLog(String str, String str2) {
        return a(str, str2, isCrashEncrypt());
    }

    public static p uploadNativeCrashLog(String str, String str2, File... fileArr) {
        return uploadNativeCrashLogInner("unknown_old", str, str2, new m.b(fileArr, true));
    }

    public static p uploadNativeCrashLog(String str, String str2, String str3, File... fileArr) {
        return uploadNativeCrashLogInner(str, str2, str3, new m.b(fileArr, true));
    }

    public static p uploadNativeCrashLog(String str, String str2, String str3, m.b... bVarArr) {
        return uploadNativeCrashLogInner(str, str2, str3, bVarArr);
    }

    public static p a(String str, String str2, File file, m.b... bVarArr) {
        return a(CrashType.NATIVE.getName(), str, str2, file, bVarArr);
    }

    public static p uploadNativeCrashLogInner(String str, String str2, String str3, m.b... bVarArr) {
        return a(str, str2, str3, null, bVarArr);
    }

    public static p a(String str, String str2, String str3, File file, m.b... bVarArr) {
        if (NpthCore.isStopUpload()) {
            return new p(201);
        }
        try {
            String urlAppendParam = urlAppendParam(str2, "have_dump=true&encrypt=true");
            if (!a("POST", "multipart/form-data", "gzip", urlAppendParam, str3, null, file, null, bVarArr)) {
                return new p(Constants.ErrorCode.f1794a);
            }
            long a2 = t.a((String) null, new URL(urlAppendParam));
            if (a2 < 0) {
                return new p(Constants.ErrorCode.f1795b);
            }
            if (a2 > 0) {
                return new p(Constants.ErrorCode.f1796c);
            }
            m mVar = new m(urlAppendParam, "UTF-8", true);
            mVar.addFormField("json", str3, true);
            mVar.addFilePartAsZip("file", bVarArr);
            if (file != null) {
                mVar.addFilePart("minidmp", file);
            }
            return mVar.b(str);
        } catch (IOException e2) {
            e2.printStackTrace();
            y.w("err upload crash log " + e2);
            return new p(207);
        }
    }

    private static boolean a(String str, String str2, String str3, File file) {
        try {
            if (!a("POST", "multipart/form-data", null, str, str3, null, file, null, new m.b[0])) {
                return false;
            }
            if (t.a(a(str2), new URL(str)) != 0) {
                return true;
            }
            m mVar = new m(str, "UTF-8", false);
            mVar.addFormField("data", str3);
            mVar.addFormField("header", str2);
            mVar.addFilePartAsZip("file", new m.b(file, true));
            mVar.b("custom_zip");
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean uploadRawFile(String str, String str2, String str3, File file) {
        return uploadRawFile("custom_file", str, str2, str3, file);
    }

    private static String a(String str) {
        try {
            return new JSONObject(str).optString("aid");
        } catch (JSONException unused) {
            return "";
        }
    }

    public static boolean uploadRawFile(String str, String str2, String str3, String str4, File file) {
        try {
            if (!a("POST", "multipart/form-data", null, str2, str4, null, file, null, new m.b[0])) {
                return false;
            }
            if (t.a(a(str3), new URL(str2)) != 0) {
                return true;
            }
            m mVar = new m(str2, "UTF-8", false);
            mVar.addFormField("data", str4);
            mVar.addFormField("header", str3);
            mVar.addFilePart("file", file);
            p b2 = mVar.b(str);
            if (b2 != null) {
                return b2.isSuccess();
            }
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean uploadRaphealFile(File file) {
        try {
            return uploadRawFile("raphael", getCommonParamsUrl(NpthBus.getConfigManager().getNativeMemUrl(), "", ""), Header.createHeaderCurrent(NpthBus.getApplicationContext()).getHeaderJson().toString(), new JSONObject().put("event_type", "raphael_file").put("timestamp", System.currentTimeMillis()).toString(), file);
        } catch (JSONException unused) {
            return false;
        }
    }

    public static boolean uploadCoreDumpFile(File file, String str) {
        try {
            return uploadRawFile("coredump", getCommonParamsUrl(NpthBus.getConfigManager().getCoreDumpUrl(), "", ""), Header.createHeaderCurrent(NpthBus.getApplicationContext()).getHeaderJson().toString(), new JSONObject().put("event_type", "raphael_file").put("timestamp", System.currentTimeMillis()).put(Constants.EventKey.UUID, str).toString(), file);
        } catch (JSONException unused) {
            return false;
        }
    }

    public static String urlAppendParam(String str, String str2) {
        try {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str + "?";
                }
            } else if (!str.endsWith("&")) {
                str = str + "&";
            }
            return str + str2;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static boolean uploadAlogFiles(String str, String str2, String str3, String str4, List<String> list) {
        boolean z;
        if (NpthCore.isStopUpload()) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", str2);
            jSONObject.put("device_id", str3);
            jSONObject.put("os", Constants.ANDROID);
            jSONObject.put("process_name", str4);
            if (!a("POST", "multipart/form-data", null, str, jSONObject.toString(), null, null, list, new m.b[0])) {
                return false;
            }
            z = false;
            try {
                if (t.a(str2, new URL(str)) != 0) {
                    return true;
                }
                m mVar = new m(str, "UTF-8", false);
                mVar.addFormField("aid", str2);
                mVar.addFormField("device_id", str3);
                mVar.addFormField("os", Constants.ANDROID);
                mVar.addFormField("process_name", str4);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    File file = new File(it.next());
                    if (file.exists()) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("logtype", l);
                        hashMap.put("scene", "crash");
                        mVar.addFilePart(file, hashMap);
                    }
                }
                try {
                    JSONObject serverJson = mVar.b(l).getServerJson();
                    if (serverJson != null) {
                        if (serverJson.optInt("errno", -1) == 200) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return false;
            } catch (Throwable th) {
                th = th;
                y.e(th);
                return z;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    public static boolean uploadCommonFilesZip(File file) {
        return uploadCommonFilesZip(NpthBus.getConfigManager().getAlogUploadUrl(), NpthBus.getCommonParams().getAid(), NpthBus.getSettingManager().getDeviceId(), NpthBus.getApplicationContext().getPackageName(), file);
    }

    public static boolean uploadCommonFilesZip(String str, String str2, String str3, String str4, File file) {
        boolean z;
        if (NpthCore.isStopUpload()) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", str2);
            jSONObject.put("device_id", str3);
            jSONObject.put("os", Constants.ANDROID);
            jSONObject.put("process_name", str4);
            if (!a("POST", "multipart/form-data", null, str, jSONObject.toString(), null, file, null, new m.b[0])) {
                return false;
            }
            z = false;
            try {
                if (t.a(str2, new URL(str)) != 0) {
                    return true;
                }
                m mVar = new m(str, "UTF-8", false);
                mVar.addFormField("aid", str2);
                mVar.addFormField("device_id", str3);
                mVar.addFormField("os", Constants.ANDROID);
                mVar.addFormField("process_name", str4);
                y.i("upload common file " + str2 + " " + str3 + " " + str4);
                if (file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", "common");
                    hashMap.put("scene", "common");
                    mVar.addFilePartAsZip("customFile.zip", hashMap, new m.b(file, true));
                }
                return mVar.b("custom_common_zip").getServerJson().optInt("errno", -1) == 200;
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
                return z;
            } catch (JSONException e3) {
                e = e3;
                e.printStackTrace();
                return z;
            }
        } catch (IOException | JSONException e4) {
            e = e4;
            z = false;
        }
    }

    public static String getJavaUploadUrl() {
        return NpthBus.getConfigManager().getJavaCrashUploadUrl();
    }

    public static String getAlogUploadUrl() {
        return NpthBus.getConfigManager().getAlogUploadUrl();
    }

    public static String getLaunchUploadUrl() {
        return NpthBus.getConfigManager().getLaunchCrashUploadUrl();
    }

    public static String getExceptionUploadUrl() {
        return NpthBus.getConfigManager().getExceptionUploadUrl();
    }

    public static String getNativeUploadUrl() {
        return NpthBus.getConfigManager().getNativeCrashUploadUrl();
    }

    public static String getAsanUploadUrl() {
        return NpthBus.getConfigManager().getAsanReportUploadUrl();
    }

    public static String a() {
        return NpthBus.getConfigManager().getEventUploadUrl();
    }

    public static p execute(o oVar) {
        if (oVar == null) {
            return new p(201);
        }
        try {
            return a(2097152L, oVar.url(), oVar.postBytes(), a.GZIP, "application/json; charset=utf-8", oVar.encrypt());
        } catch (Throwable th) {
            y.w(th);
            return new p(207, th);
        }
    }

    private static p a(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return a(2097152L, str, str2.getBytes(), a.GZIP, "application/json; charset=utf-8", z);
            }
            return new p(201);
        } catch (Throwable th) {
            y.w(th);
            return new p(207, th);
        }
    }

    private static String a(String str, Map map) {
        if (TextUtils.isDigitsOnly(str) || map == null || map.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (!str.contains("?")) {
            sb.append("?");
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    if (!sb.toString().endsWith("?")) {
                        sb.append("&");
                    }
                    sb.append(a(entry.getKey().toString(), "UTF-8"));
                    sb.append("=");
                    sb.append(a(entry.getValue().toString(), "UTF-8"));
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    private static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    com.bytedance.crash.util.p.close(byteArrayOutputStream);
                }
            }
        }
    }

    /* compiled from: CrashUploader.java */
    /* loaded from: classes.dex */
    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);


        /* renamed from: a, reason: collision with root package name */
        final int f2151a;

        a(int i) {
            this.f2151a = i;
        }
    }

    /* compiled from: CrashUploader.java */
    /* loaded from: classes.dex */
    public enum b {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);


        /* renamed from: a, reason: collision with root package name */
        final int f2153a;

        b(int i) {
            this.f2153a = i;
        }

        public int getValue() {
            return this.f2153a;
        }
    }
}
