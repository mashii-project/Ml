package com.bytedance.apm.agent.instrumentation;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;

/* compiled from: HttpURLConnectionExtension.java */
/* loaded from: classes.dex */
public class b extends HttpURLConnection {

    /* renamed from: c, reason: collision with root package name */
    private static final com.bytedance.apm.agent.logging.a f372c = com.bytedance.apm.agent.logging.b.getAgentLog();

    /* renamed from: a, reason: collision with root package name */
    private HttpURLConnection f373a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.apm.agent.instrumentation.transaction.b f374b;

    public b(HttpURLConnection httpURLConnection) {
        super(httpURLConnection.getURL());
        this.f373a = httpURLConnection;
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f373a.addRequestProperty(str, str2);
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        com.bytedance.apm.agent.instrumentation.transaction.b bVar = this.f374b;
        if (bVar != null && !bVar.isComplete()) {
            a(this.f374b);
        }
        this.f373a.disconnect();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f373a.usingProxy();
    }

    @Override // java.net.URLConnection
    public void connect() {
        b();
        try {
            this.f373a.connect();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f373a.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f373a.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        b();
        try {
            Object content = this.f373a.getContent();
            int contentLength = this.f373a.getContentLength();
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
            Object content = this.f373a.getContent(clsArr);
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
        String contentEncoding = this.f373a.getContentEncoding();
        a();
        return contentEncoding;
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        b();
        int contentLength = this.f373a.getContentLength();
        a();
        return contentLength;
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        b();
        String contentType = this.f373a.getContentType();
        a();
        return contentType;
    }

    @Override // java.net.URLConnection
    public long getDate() {
        b();
        long date = this.f373a.getDate();
        a();
        return date;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        b();
        try {
            return new com.bytedance.apm.agent.instrumentation.io.a(this.f373a.getErrorStream(), true);
        } catch (Exception e) {
            f372c.error(e.toString());
            return this.f373a.getErrorStream();
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        b();
        long headerFieldDate = this.f373a.getHeaderFieldDate(str, j);
        a();
        return headerFieldDate;
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f373a.getInstanceFollowRedirects();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return this.f373a.getPermission();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f373a.getRequestMethod();
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        b();
        try {
            int responseCode = this.f373a.getResponseCode();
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
            String responseMessage = this.f373a.getResponseMessage();
            a();
            return responseMessage;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f373a.setChunkedStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f373a.setFixedLengthStreamingMode(i);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f373a.setInstanceFollowRedirects(z);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
        b();
        try {
            this.f373a.setRequestMethod(str);
        } catch (ProtocolException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f373a.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f373a.getDoInput();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f373a.getDoOutput();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        b();
        long expiration = this.f373a.getExpiration();
        a();
        return expiration;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        b();
        String headerField = this.f373a.getHeaderField(i);
        a();
        return headerField;
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        b();
        String headerField = this.f373a.getHeaderField(str);
        a();
        return headerField;
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        b();
        int headerFieldInt = this.f373a.getHeaderFieldInt(str, i);
        a();
        return headerFieldInt;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        b();
        String headerFieldKey = this.f373a.getHeaderFieldKey(i);
        a();
        return headerFieldKey;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        b();
        Map<String, List<String>> headerFields = this.f373a.getHeaderFields();
        a();
        return headerFields;
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        b();
        long ifModifiedSince = this.f373a.getIfModifiedSince();
        a();
        return ifModifiedSince;
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        final com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        try {
            com.bytedance.apm.agent.instrumentation.io.a aVar = new com.bytedance.apm.agent.instrumentation.io.a(this.f373a.getInputStream());
            h.inspectAndInstrumentResponse(b2, this.f373a);
            aVar.addStreamCompleteListener(new com.bytedance.apm.agent.instrumentation.io.d() { // from class: com.bytedance.apm.agent.instrumentation.b.1
                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamError(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (!b2.isComplete()) {
                        b2.setBytesReceived(cVar.getBytes());
                    }
                    b.this.a(cVar.getException());
                }

                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamComplete(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (b2.isComplete()) {
                        return;
                    }
                    long contentLength = b.this.f373a.getContentLength();
                    long bytes = cVar.getBytes();
                    if (contentLength < 0) {
                        contentLength = bytes;
                    }
                    b2.setBytesReceived(contentLength);
                    b.this.a(b2);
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
        long lastModified = this.f373a.getLastModified();
        a();
        return lastModified;
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        final com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        try {
            com.bytedance.apm.agent.instrumentation.io.b bVar = new com.bytedance.apm.agent.instrumentation.io.b(this.f373a.getOutputStream());
            bVar.addStreamCompleteListener(new com.bytedance.apm.agent.instrumentation.io.d() { // from class: com.bytedance.apm.agent.instrumentation.b.2
                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamError(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (!b2.isComplete()) {
                        b2.setBytesSent(cVar.getBytes());
                    }
                    b.this.a(cVar.getException());
                }

                @Override // com.bytedance.apm.agent.instrumentation.io.d
                public void streamComplete(com.bytedance.apm.agent.instrumentation.io.c cVar) {
                    if (b2.isComplete()) {
                        return;
                    }
                    String requestProperty = b.this.f373a.getRequestProperty("content-length");
                    long bytes = cVar.getBytes();
                    if (requestProperty != null) {
                        try {
                            bytes = Long.parseLong(requestProperty);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    b2.setBytesSent(bytes);
                    b.this.a(b2);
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
        return this.f373a.getReadTimeout();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f373a.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f373a.getRequestProperty(str);
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f373a.getURL();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f373a.getUseCaches();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f373a.setAllowUserInteraction(z);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f373a.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f373a.setDefaultUseCaches(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f373a.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f373a.setDoOutput(z);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f373a.setIfModifiedSince(j);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f373a.setReadTimeout(i);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f373a.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f373a.setUseCaches(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f373a.toString();
    }

    private void a() {
        if (b().isComplete()) {
            return;
        }
        h.inspectAndInstrumentResponse(b(), this.f373a);
    }

    private com.bytedance.apm.agent.instrumentation.transaction.b b() {
        if (this.f374b == null) {
            com.bytedance.apm.agent.instrumentation.transaction.b bVar = new com.bytedance.apm.agent.instrumentation.transaction.b();
            this.f374b = bVar;
            h.inspectAndInstrument(bVar, this.f373a);
        }
        return this.f374b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Exception exc) {
        com.bytedance.apm.agent.instrumentation.transaction.b b2 = b();
        h.setErrorCodeFromException(b2, exc);
        if (b2.isComplete()) {
            return;
        }
        h.inspectAndInstrumentResponse(b2, this.f373a);
        com.bytedance.apm.agent.instrumentation.okhttp3.b.reportMonitorData(b2, "httpurlconnection");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.apm.agent.instrumentation.transaction.b bVar) {
        com.bytedance.apm.agent.instrumentation.okhttp3.b.reportMonitorData(bVar, "httpurlconnection");
    }
}
