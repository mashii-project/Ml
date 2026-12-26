package com.bytedance.apm.agent.instrumentation.okhttp3;

import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* compiled from: InterceptorImpl.java */
/* loaded from: classes.dex */
public class a implements Interceptor {

    /* renamed from: a, reason: collision with root package name */
    private static final String f401a = "InterceptorImpl";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        String header = request.header("User-Agent");
        if (header != null && header.contains(TtmlNode.TAG_TT)) {
            return chain.proceed(request);
        }
        com.bytedance.apm.agent.instrumentation.transaction.b bVar = new com.bytedance.apm.agent.instrumentation.transaction.b();
        b.recordRequest(request, bVar);
        try {
            Response proceed = chain.proceed(request);
            b.recordResponse(proceed, bVar);
            if (bVar.getReceivedBytes() < 0 && !TextUtils.isEmpty(proceed.header("Transfer-Encoding"))) {
                bVar.addAssistData("Transfer-Encoding", proceed.header("Transfer-Encoding"));
                return proceed.newBuilder().body(new C0041a(proceed, bVar)).build();
            }
            b.reportMonitorData(bVar, proceed);
            return proceed;
        } catch (IOException e) {
            b.reportExceptionMonitor(bVar, e);
            throw e;
        }
    }

    /* compiled from: InterceptorImpl.java */
    /* renamed from: com.bytedance.apm.agent.instrumentation.okhttp3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class C0041a extends ResponseBody {

        /* renamed from: b, reason: collision with root package name */
        private final Response f403b;

        /* renamed from: c, reason: collision with root package name */
        private final ResponseBody f404c;
        private final com.bytedance.apm.agent.instrumentation.transaction.b d;
        private BufferedSource e;
        private long f = 0;

        public C0041a(Response response, com.bytedance.apm.agent.instrumentation.transaction.b bVar) {
            this.f403b = response;
            this.f404c = response.body();
            this.d = bVar;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentType */
        public MediaType get$contentType() {
            return this.f404c.get$contentType();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: contentLength */
        public long getContentLength() {
            return this.f404c.getContentLength();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: source */
        public BufferedSource getBodySource() {
            if (this.e == null) {
                this.e = Okio.buffer(a(this.f404c.getBodySource()));
            }
            return this.e;
        }

        private Source a(Source source) {
            return new ForwardingSource(source) { // from class: com.bytedance.apm.agent.instrumentation.okhttp3.a.a.1
                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer buffer, long j) {
                    long read = super.read(buffer, j);
                    if (read >= 0) {
                        C0041a.this.f += read;
                    }
                    return read;
                }

                @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    super.close();
                    C0041a.this.a();
                }
            };
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f404c.close();
            a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (this.d.isComplete()) {
                return;
            }
            this.d.setBytesReceived(this.f);
            b.reportMonitorData(this.d, this.f403b);
        }
    }
}
