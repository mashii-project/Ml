package com.alibaba.sdk.android.httpdns.g;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public class c<T> {

    /* renamed from: a, reason: collision with root package name */
    private d f272a;

    /* renamed from: a, reason: collision with other field name */
    private j<T> f53a;

    /* JADX INFO: Access modifiers changed from: protected */
    public c() {
    }

    public c(d dVar, j<T> jVar) {
        this.f272a = dVar;
        this.f53a = jVar;
    }

    public static StringBuilder a(BufferedReader bufferedReader) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb;
            }
            sb.append(readLine);
        }
    }

    public d a() {
        return this.f272a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* renamed from: a, reason: collision with other method in class */
    public T mo36a() {
        Object obj;
        Throwable th;
        ?? r5;
        ?? r6;
        HttpURLConnection httpURLConnection;
        int responseCode;
        long currentTimeMillis = System.currentTimeMillis();
        String i = this.f272a.i();
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("request url " + i);
        }
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(i).openConnection();
            try {
                httpURLConnection.setReadTimeout(this.f272a.getTimeout());
                httpURLConnection.setConnectTimeout(this.f272a.getTimeout());
                if (httpURLConnection instanceof HttpsURLConnection) {
                    ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new HostnameVerifier() { // from class: com.alibaba.sdk.android.httpdns.g.c.1
                        @Override // javax.net.ssl.HostnameVerifier
                        public boolean verify(String str, SSLSession sSLSession) {
                            return HttpsURLConnection.getDefaultHostnameVerifier().verify("203.107.1.1", sSLSession);
                        }
                    });
                }
                responseCode = httpURLConnection.getResponseCode();
                r6 = 200;
            } catch (Throwable th2) {
                th = th2;
                obj = null;
                httpURLConnection2 = httpURLConnection;
                th = th;
                r5 = obj;
                r6 = obj;
                try {
                    HttpDnsLog.w("request " + i + " fail, cost " + (System.currentTimeMillis() - currentTimeMillis), th);
                    throw th;
                } catch (Throwable th3) {
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    if (r5 != 0) {
                        try {
                            r5.close();
                        } catch (IOException unused) {
                            throw th3;
                        }
                    }
                    if (r6 != 0) {
                        r6.close();
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            obj = null;
        }
        try {
            try {
                if (responseCode != 200) {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    if (errorStream == null) {
                        throw b.a(httpURLConnection.getResponseCode(), "");
                    }
                    throw b.a(httpURLConnection.getResponseCode(), a(new BufferedReader(new InputStreamReader(errorStream, "UTF-8"))).toString());
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                String sb = a(bufferedReader).toString();
                if (HttpDnsLog.e()) {
                    HttpDnsLog.d("request success " + sb);
                }
                T a2 = this.f53a.a(sb);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                bufferedReader.close();
                return a2;
            } catch (Throwable th5) {
                r6 = 0;
                httpURLConnection2 = httpURLConnection;
                th = th5;
                r5 = responseCode;
                HttpDnsLog.w("request " + i + " fail, cost " + (System.currentTimeMillis() - currentTimeMillis), th);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            httpURLConnection2 = httpURLConnection;
            r5 = responseCode;
            HttpDnsLog.w("request " + i + " fail, cost " + (System.currentTimeMillis() - currentTimeMillis), th);
            throw th;
        }
    }
}
