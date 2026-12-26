package com.bytedance.apm.agent.instrumentation;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: HttpsURLConnectionExtension.java */
/* loaded from: classes.dex */
public class c extends HttpsURLConnection {

    /* renamed from: c, reason: collision with root package name */
    private static final com.bytedance.apm.agent.logging.a f379c = com.bytedance.apm.agent.logging.b.getAgentLog();

    /* renamed from: a, reason: collision with root package name */
    private HttpsURLConnection f380a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.apm.agent.instrumentation.transaction.b f381b;

    public c(HttpsURLConnection httpsURLConnection) {
        super(httpsURLConnection.getURL());
        this.f380a = httpsURLConnection;
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.f380a.getCipherSuite();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.f380a.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() {
        try {
            return this.f380a.getServerCertificates();
        } catch (SSLPeerUnverifiedException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f380a.addRequestProperty(str, str2);
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        com.bytedance.apm.agent.instrumentation.transaction.b bVar = this.f381b;
        if (bVar != null && !bVar.isComplete()) {
            a(this.f381b);
        }
        this.f380a.disconnect();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f380a.usingProxy();
    }

    @Override // java.net.URLConnection
    public void connect() {
        b();
        try {
            this.f380a.connect();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f380a.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f380a.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        b();
        try {
            Object content = this.f380a.getContent();
            int contentLength = this.f380a.getContentLength();
            if (contentLength >= 0) {
                com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
                if (!b2.isComplete()) {
                    b2.setBytesReceived(contentLength);
                    a(b2);
                }
            }
            return content;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) {
        b();
        try {
            Object content = this.f380a.getContent(clsArr);
            a();
            return content;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        b();
        String contentEncoding = this.f380a.getContentEncoding();
        a();
        return contentEncoding;
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        b();
        int contentLength = this.f380a.getContentLength();
        a();
        return contentLength;
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        b();
        String contentType = this.f380a.getContentType();
        a();
        return contentType;
    }

    @Override // java.net.URLConnection
    public long getDate() {
        b();
        long date = this.f380a.getDate();
        a();
        return date;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        b();
        try {
            return new com.bytedance.apm.agent.instrumentation.io.a(this.f380a.getErrorStream(), true);
        } catch (Exception e) {
            f379c.error(e.toString());
            return this.f380a.getErrorStream();
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        b();
        long headerFieldDate = this.f380a.getHeaderFieldDate(str, j);
        a();
        return headerFieldDate;
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f380a.getInstanceFollowRedirects();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return this.f380a.getPermission();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f380a.getRequestMethod();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        b();
        try {
            int responseCode = this.f380a.getResponseCode();
            a();
            return responseCode;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() {
        b();
        try {
            String responseMessage = this.f380a.getResponseMessage();
            a();
            return responseMessage;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f380a.setChunkedStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f380a.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f380a.setInstanceFollowRedirects(z);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
        try {
            this.f380a.setRequestMethod(str);
        } catch (ProtocolException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f380a.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f380a.getDoInput();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f380a.getDoOutput();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        b();
        long expiration = this.f380a.getExpiration();
        a();
        return expiration;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        b();
        String headerField = this.f380a.getHeaderField(i);
        a();
        return headerField;
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        b();
        String headerField = this.f380a.getHeaderField(str);
        a();
        return headerField;
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        b();
        int headerFieldInt = this.f380a.getHeaderFieldInt(str, i);
        a();
        return headerFieldInt;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        b();
        String headerFieldKey = this.f380a.getHeaderFieldKey(i);
        a();
        return headerFieldKey;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        b();
        Map<String, List<String>> headerFields = this.f380a.getHeaderFields();
        a();
        return headerFields;
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        b();
        long ifModifiedSince = this.f380a.getIfModifiedSince();
        a();
        return ifModifiedSince;
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        final com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        try {
            com.bytedance.apm.agent.instrumentation.io.a aVar = new com.bytedance.apm.agent.instrumentation.io.a(this.f380a.getInputStream());
            h.inspectAndInstrumentResponse(b2, this.f380a);
            aVar.addStreamCompleteListener(new com.bytedance.apm.agent.instrumentation.io.d() { // from class: com.bytedance.apm.agent.instrumentation.c.1
                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamError(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (!b2.isComplete()) {
                        b2.setBytesReceived(cVar.getBytes());
                    }
                    c.this.a(cVar.getException());
                }

                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamComplete(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (b2.isComplete()) {
                        return;
                    }
                    long contentLength = c.this.f380a.getContentLength();
                    long bytes = cVar.getBytes();
                    if (contentLength < 0) {
                        contentLength = bytes;
                    }
                    b2.setBytesReceived(contentLength);
                    c.this.a(b2);
                }
            });
            return aVar;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        b();
        long lastModified = this.f380a.getLastModified();
        a();
        return lastModified;
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        final com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        try {
            com.bytedance.apm.agent.instrumentation.io.b bVar = new com.bytedance.apm.agent.instrumentation.io.b(this.f380a.getOutputStream());
            bVar.addStreamCompleteListener(new com.bytedance.apm.agent.instrumentation.io.d() { // from class: com.bytedance.apm.agent.instrumentation.c.2
                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamError(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (!b2.isComplete()) {
                        b2.setBytesSent(cVar.getBytes());
                    }
                    c.this.a(cVar.getException());
                }

                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamComplete(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (b2.isComplete()) {
                        return;
                    }
                    String requestProperty = c.this.f380a.getRequestProperty("content-length");
                    long bytes = cVar.getBytes();
                    if (requestProperty != null) {
                        try {
                            bytes = Long.parseLong(requestProperty);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    b2.setBytesSent(bytes);
                    c.this.a(b2);
                }
            });
            return bVar;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f380a.getReadTimeout();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f380a.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f380a.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f380a.getURL();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f380a.getUseCaches();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f380a.setAllowUserInteraction(z);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f380a.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f380a.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f380a.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f380a.setDoOutput(z);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f380a.setIfModifiedSince(j);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f380a.setReadTimeout(i);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f380a.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f380a.setUseCaches(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f380a.toString();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() {
        return this.f380a.getPeerPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.f380a.getLocalPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f380a.setHostnameVerifier(hostnameVerifier);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.f380a.getHostnameVerifier();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f380a.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.f380a.getSSLSocketFactory();
    }

    private void a() {
        if (b().isComplete()) {
            return;
        }
        h.inspectAndInstrumentResponse(b(), this.f380a);
    }

    private com.bytedance.apm.agent.instrumentation.transaction.b b() {
        if (this.f381b == null) {
            com.bytedance.apm.agent.instrumentation.transaction.b bVar = new com.bytedance.apm.agent.instrumentation.transaction.b();
            this.f381b = bVar;
            h.inspectAndInstrument(bVar, this.f380a);
        }
        return this.f381b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Exception exc) {
        com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        h.setErrorCodeFromException(b2, exc);
        if (b2.isComplete()) {
            return;
        }
        h.inspectAndInstrumentResponse(b2, this.f380a);
        com.bytedance.apm.agent.instrumentation.transaction.a end = b2.end();
        com.bytedance.apm.agent.instrumentation.okhttp3.b.reportMonitorData(b2, "httpurlconnection");
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.i(com.bytedance.apm.logging.b.TAG_NET, "addTransactionAndErrorData: " + end.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.apm.agent.instrumentation.transaction.b bVar) {
        com.bytedance.apm.agent.instrumentation.transaction.a end = bVar.end();
        com.bytedance.apm.agent.instrumentation.okhttp3.b.reportMonitorData(bVar, "httpurlconnection");
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(com.bytedance.apm.logging.b.TAG_NET, "addTransactionAndErrorData: " + end.toString());
        }
    }
}
