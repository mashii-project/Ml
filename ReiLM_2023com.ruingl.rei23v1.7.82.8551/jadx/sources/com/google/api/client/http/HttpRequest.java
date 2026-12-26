package com.google.api.client.http;

import com.google.api.client.util.IOUtils;
import com.google.api.client.util.LoggingStreamingContent;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import com.google.api.client.util.StringUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.http.message.TokenParser;

/* loaded from: classes2.dex */
public final class HttpRequest {
    public static final int DEFAULT_NUMBER_OF_RETRIES = 10;
    public static final String USER_AGENT_SUFFIX = "Google-HTTP-Java-Client/1.25.0 (gzip)";
    public static final String VERSION = "1.25.0";

    @Deprecated
    private BackOffPolicy backOffPolicy;
    private HttpContent content;
    private HttpEncoding encoding;
    private HttpExecuteInterceptor executeInterceptor;
    private HttpIOExceptionHandler ioExceptionHandler;
    private ObjectParser objectParser;
    private String requestMethod;
    private HttpResponseInterceptor responseInterceptor;
    private boolean suppressUserAgentSuffix;
    private final HttpTransport transport;
    private HttpUnsuccessfulResponseHandler unsuccessfulResponseHandler;
    private GenericUrl url;
    private HttpHeaders headers = new HttpHeaders();
    private HttpHeaders responseHeaders = new HttpHeaders();
    private int numRetries = 10;
    private int contentLoggingLimit = 16384;
    private boolean loggingEnabled = true;
    private boolean curlLoggingEnabled = true;
    private int connectTimeout = 20000;
    private int readTimeout = 20000;
    private boolean followRedirects = true;
    private boolean throwExceptionOnExecuteError = true;

    @Deprecated
    private boolean retryOnExecuteIOException = false;
    private Sleeper sleeper = Sleeper.DEFAULT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpRequest(HttpTransport httpTransport, String str) {
        this.transport = httpTransport;
        setRequestMethod(str);
    }

    public HttpTransport getTransport() {
        return this.transport;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public HttpRequest setRequestMethod(String str) {
        Preconditions.checkArgument(str == null || HttpMediaType.matchesToken(str));
        this.requestMethod = str;
        return this;
    }

    public GenericUrl getUrl() {
        return this.url;
    }

    public HttpRequest setUrl(GenericUrl genericUrl) {
        this.url = (GenericUrl) Preconditions.checkNotNull(genericUrl);
        return this;
    }

    public HttpContent getContent() {
        return this.content;
    }

    public HttpRequest setContent(HttpContent httpContent) {
        this.content = httpContent;
        return this;
    }

    public HttpEncoding getEncoding() {
        return this.encoding;
    }

    public HttpRequest setEncoding(HttpEncoding httpEncoding) {
        this.encoding = httpEncoding;
        return this;
    }

    @Deprecated
    public BackOffPolicy getBackOffPolicy() {
        return this.backOffPolicy;
    }

    @Deprecated
    public HttpRequest setBackOffPolicy(BackOffPolicy backOffPolicy) {
        this.backOffPolicy = backOffPolicy;
        return this;
    }

    public int getContentLoggingLimit() {
        return this.contentLoggingLimit;
    }

    public HttpRequest setContentLoggingLimit(int i) {
        Preconditions.checkArgument(i >= 0, "The content logging limit must be non-negative.");
        this.contentLoggingLimit = i;
        return this;
    }

    public boolean isLoggingEnabled() {
        return this.loggingEnabled;
    }

    public HttpRequest setLoggingEnabled(boolean z) {
        this.loggingEnabled = z;
        return this;
    }

    public boolean isCurlLoggingEnabled() {
        return this.curlLoggingEnabled;
    }

    public HttpRequest setCurlLoggingEnabled(boolean z) {
        this.curlLoggingEnabled = z;
        return this;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public HttpRequest setConnectTimeout(int i) {
        Preconditions.checkArgument(i >= 0);
        this.connectTimeout = i;
        return this;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public HttpRequest setReadTimeout(int i) {
        Preconditions.checkArgument(i >= 0);
        this.readTimeout = i;
        return this;
    }

    public HttpHeaders getHeaders() {
        return this.headers;
    }

    public HttpRequest setHeaders(HttpHeaders httpHeaders) {
        this.headers = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    public HttpHeaders getResponseHeaders() {
        return this.responseHeaders;
    }

    public HttpRequest setResponseHeaders(HttpHeaders httpHeaders) {
        this.responseHeaders = (HttpHeaders) Preconditions.checkNotNull(httpHeaders);
        return this;
    }

    public HttpExecuteInterceptor getInterceptor() {
        return this.executeInterceptor;
    }

    public HttpRequest setInterceptor(HttpExecuteInterceptor httpExecuteInterceptor) {
        this.executeInterceptor = httpExecuteInterceptor;
        return this;
    }

    public HttpUnsuccessfulResponseHandler getUnsuccessfulResponseHandler() {
        return this.unsuccessfulResponseHandler;
    }

    public HttpRequest setUnsuccessfulResponseHandler(HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler) {
        this.unsuccessfulResponseHandler = httpUnsuccessfulResponseHandler;
        return this;
    }

    public HttpIOExceptionHandler getIOExceptionHandler() {
        return this.ioExceptionHandler;
    }

    public HttpRequest setIOExceptionHandler(HttpIOExceptionHandler httpIOExceptionHandler) {
        this.ioExceptionHandler = httpIOExceptionHandler;
        return this;
    }

    public HttpResponseInterceptor getResponseInterceptor() {
        return this.responseInterceptor;
    }

    public HttpRequest setResponseInterceptor(HttpResponseInterceptor httpResponseInterceptor) {
        this.responseInterceptor = httpResponseInterceptor;
        return this;
    }

    public int getNumberOfRetries() {
        return this.numRetries;
    }

    public HttpRequest setNumberOfRetries(int i) {
        Preconditions.checkArgument(i >= 0);
        this.numRetries = i;
        return this;
    }

    public HttpRequest setParser(ObjectParser objectParser) {
        this.objectParser = objectParser;
        return this;
    }

    public final ObjectParser getParser() {
        return this.objectParser;
    }

    public boolean getFollowRedirects() {
        return this.followRedirects;
    }

    public HttpRequest setFollowRedirects(boolean z) {
        this.followRedirects = z;
        return this;
    }

    public boolean getThrowExceptionOnExecuteError() {
        return this.throwExceptionOnExecuteError;
    }

    public HttpRequest setThrowExceptionOnExecuteError(boolean z) {
        this.throwExceptionOnExecuteError = z;
        return this;
    }

    @Deprecated
    public boolean getRetryOnExecuteIOException() {
        return this.retryOnExecuteIOException;
    }

    @Deprecated
    public HttpRequest setRetryOnExecuteIOException(boolean z) {
        this.retryOnExecuteIOException = z;
        return this;
    }

    public boolean getSuppressUserAgentSuffix() {
        return this.suppressUserAgentSuffix;
    }

    public HttpRequest setSuppressUserAgentSuffix(boolean z) {
        this.suppressUserAgentSuffix = z;
        return this;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:(1:9)|10|(1:12)|13|(1:169)(1:17)|(9:(2:19|(23:21|(1:23)|24|(2:26|(1:28)(1:29))|30|(1:32)|33|(1:166)(1:37)|38|(7:40|(1:42)|43|(1:45)(3:160|(1:162)(1:164)|163)|(5:47|(2:49|(1:51))(1:158)|(2:53|(1:55))|56|(1:58))(1:159)|(1:60)|61)(1:165)|(2:63|(3:65|(1:67)|68))|(1:157)(1:71)|72|73|74|75|76|77|(3:105|106|(7:108|(1:110)(1:130)|(3:112|(1:(3:120|121|(2:123|124)))|114)|127|(1:129)|82|(2:85|(4:87|(1:89)|90|(1:102)(3:94|95|96))(1:103))(1:84)))|(1:80)(1:104)|81|82|(0)(0)))(1:168)|75|76|77|(0)|(0)(0)|81|82|(0)(0))|167|24|(0)|30|(0)|33|(1:35)|166|38|(0)(0)|(0)|(0)|157|72|73|74) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x020a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x020d, code lost:
    
        if (r1.retryOnExecuteIOException != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x021a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x021b, code lost:
    
        if (r8 != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x021d, code lost:
    
        r7.log(java.util.logging.Level.WARNING, "exception thrown while executing request", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0224, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0227 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02a4 A[LOOP:0: B:8:0x0021->B:84:0x02a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.google.api.client.util.LoggingStreamingContent] */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.google.api.client.http.HttpEncodingStreamingContent, com.google.api.client.util.StreamingContent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpResponse execute() throws IOException {
        StringBuilder sb;
        StringBuilder sb2;
        HttpContent httpContent;
        int i;
        HttpResponse httpResponse;
        boolean z;
        BackOffPolicy backOffPolicy;
        LowLevelHttpResponse execute;
        String name;
        long computeLength;
        HttpRequest httpRequest = this;
        Preconditions.checkArgument(httpRequest.numRetries >= 0);
        int i2 = httpRequest.numRetries;
        BackOffPolicy backOffPolicy2 = httpRequest.backOffPolicy;
        if (backOffPolicy2 != null) {
            backOffPolicy2.reset();
        }
        Preconditions.checkNotNull(httpRequest.requestMethod);
        Preconditions.checkNotNull(httpRequest.url);
        int i3 = i2;
        HttpResponse httpResponse2 = null;
        while (true) {
            if (httpResponse2 != null) {
                httpResponse2.ignore();
            }
            HttpExecuteInterceptor httpExecuteInterceptor = httpRequest.executeInterceptor;
            if (httpExecuteInterceptor != null) {
                httpExecuteInterceptor.intercept(httpRequest);
            }
            String build = httpRequest.url.build();
            LowLevelHttpRequest buildRequest = httpRequest.transport.buildRequest(httpRequest.requestMethod, build);
            Logger logger = HttpTransport.LOGGER;
            boolean z2 = httpRequest.loggingEnabled && logger.isLoggable(Level.CONFIG);
            try {
                if (z2) {
                    sb = new StringBuilder();
                    sb.append("-------------- REQUEST  --------------");
                    sb.append(StringUtils.LINE_SEPARATOR);
                    sb.append(httpRequest.requestMethod);
                    sb.append(TokenParser.SP);
                    sb.append(build);
                    sb.append(StringUtils.LINE_SEPARATOR);
                    if (httpRequest.curlLoggingEnabled) {
                        sb2 = new StringBuilder("curl -v --compressed");
                        if (!httpRequest.requestMethod.equals("GET")) {
                            sb2.append(" -X ");
                            sb2.append(httpRequest.requestMethod);
                        }
                        String userAgent = httpRequest.headers.getUserAgent();
                        if (!httpRequest.suppressUserAgentSuffix) {
                            if (userAgent == null) {
                                httpRequest.headers.setUserAgent(USER_AGENT_SUFFIX);
                            } else {
                                httpRequest.headers.setUserAgent(userAgent + " " + USER_AGENT_SUFFIX);
                            }
                        }
                        HttpHeaders.serializeHeaders(httpRequest.headers, sb, sb2, logger, buildRequest);
                        if (!httpRequest.suppressUserAgentSuffix) {
                            httpRequest.headers.setUserAgent(userAgent);
                        }
                        httpContent = httpRequest.content;
                        boolean z3 = httpContent != null || httpContent.retrySupported();
                        if (httpContent == null) {
                            String type = httpRequest.content.getType();
                            if (z2) {
                                httpContent = new LoggingStreamingContent(httpContent, HttpTransport.LOGGER, Level.CONFIG, httpRequest.contentLoggingLimit);
                            }
                            HttpEncoding httpEncoding = httpRequest.encoding;
                            if (httpEncoding == null) {
                                computeLength = httpRequest.content.getLength();
                                name = null;
                            } else {
                                name = httpEncoding.getName();
                                ?? httpEncodingStreamingContent = new HttpEncodingStreamingContent(httpContent, httpRequest.encoding);
                                computeLength = z3 ? IOUtils.computeLength(httpEncodingStreamingContent) : -1L;
                                httpContent = httpEncodingStreamingContent;
                            }
                            if (z2) {
                                if (type != null) {
                                    StringBuilder sb3 = new StringBuilder();
                                    i = i3;
                                    sb3.append("Content-Type: ");
                                    sb3.append(type);
                                    String sb4 = sb3.toString();
                                    sb.append(sb4);
                                    sb.append(StringUtils.LINE_SEPARATOR);
                                    if (sb2 != null) {
                                        sb2.append(" -H '" + sb4 + "'");
                                    }
                                } else {
                                    i = i3;
                                }
                                if (name != null) {
                                    String str = "Content-Encoding: " + name;
                                    sb.append(str);
                                    sb.append(StringUtils.LINE_SEPARATOR);
                                    if (sb2 != null) {
                                        sb2.append(" -H '" + str + "'");
                                    }
                                }
                                if (computeLength >= 0) {
                                    sb.append("Content-Length: " + computeLength);
                                    sb.append(StringUtils.LINE_SEPARATOR);
                                }
                            } else {
                                i = i3;
                            }
                            if (sb2 != null) {
                                sb2.append(" -d '@-'");
                            }
                            buildRequest.setContentType(type);
                            buildRequest.setContentEncoding(name);
                            buildRequest.setContentLength(computeLength);
                            buildRequest.setStreamingContent(httpContent);
                        } else {
                            i = i3;
                        }
                        if (z2) {
                            logger.config(sb.toString());
                            if (sb2 != null) {
                                sb2.append(" -- '");
                                sb2.append(build.replaceAll("'", "'\"'\"'"));
                                sb2.append("'");
                                if (httpContent != null) {
                                    sb2.append(" << $$$");
                                }
                                logger.config(sb2.toString());
                            }
                        }
                        boolean z4 = !z3 && i > 0;
                        httpRequest = this;
                        buildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
                        execute = buildRequest.execute();
                        httpResponse = new HttpResponse(httpRequest, execute);
                        e = null;
                        if (httpResponse != null) {
                            try {
                                if (!httpResponse.isSuccessStatusCode()) {
                                    HttpUnsuccessfulResponseHandler httpUnsuccessfulResponseHandler = httpRequest.unsuccessfulResponseHandler;
                                    boolean handleResponse = httpUnsuccessfulResponseHandler != null ? httpUnsuccessfulResponseHandler.handleResponse(httpRequest, httpResponse, z4) : false;
                                    if (!handleResponse) {
                                        if (!httpRequest.handleRedirect(httpResponse.getStatusCode(), httpResponse.getHeaders())) {
                                            if (z4 && (backOffPolicy = httpRequest.backOffPolicy) != null && backOffPolicy.isBackOffRequired(httpResponse.getStatusCode())) {
                                                long nextBackOffMillis = httpRequest.backOffPolicy.getNextBackOffMillis();
                                                if (nextBackOffMillis != -1) {
                                                    try {
                                                        httpRequest.sleeper.sleep(nextBackOffMillis);
                                                    } catch (InterruptedException unused) {
                                                    }
                                                }
                                            }
                                        }
                                        handleResponse = true;
                                    }
                                    z = z4 & handleResponse;
                                    if (z) {
                                        httpResponse.ignore();
                                    }
                                    i3 = i - 1;
                                    if (!z) {
                                        if (httpResponse == null) {
                                            throw e;
                                        }
                                        HttpResponseInterceptor httpResponseInterceptor = httpRequest.responseInterceptor;
                                        if (httpResponseInterceptor != null) {
                                            httpResponseInterceptor.interceptResponse(httpResponse);
                                        }
                                        if (!httpRequest.throwExceptionOnExecuteError || httpResponse.isSuccessStatusCode()) {
                                            return httpResponse;
                                        }
                                        try {
                                            throw new HttpResponseException(httpResponse);
                                        } finally {
                                            httpResponse.disconnect();
                                        }
                                    }
                                    httpResponse2 = httpResponse;
                                }
                            } catch (Throwable th) {
                                if (httpResponse != null) {
                                }
                                throw th;
                            }
                        }
                        z = z4 & (httpResponse != null);
                        i3 = i - 1;
                        if (!z) {
                        }
                    }
                } else {
                    sb = null;
                }
                httpResponse = new HttpResponse(httpRequest, execute);
                e = null;
                if (httpResponse != null) {
                }
                z = z4 & (httpResponse != null);
                i3 = i - 1;
                if (!z) {
                }
            } catch (Throwable th2) {
                InputStream content = execute.getContent();
                if (content != null) {
                    content.close();
                }
                throw th2;
                break;
            }
            sb2 = null;
            String userAgent2 = httpRequest.headers.getUserAgent();
            if (!httpRequest.suppressUserAgentSuffix) {
            }
            HttpHeaders.serializeHeaders(httpRequest.headers, sb, sb2, logger, buildRequest);
            if (!httpRequest.suppressUserAgentSuffix) {
            }
            httpContent = httpRequest.content;
            if (httpContent != null) {
            }
            if (httpContent == null) {
            }
            if (z2) {
            }
            if (z3) {
            }
            httpRequest = this;
            buildRequest.setTimeout(httpRequest.connectTimeout, httpRequest.readTimeout);
            execute = buildRequest.execute();
        }
    }

    public Future<HttpResponse> executeAsync(Executor executor) {
        FutureTask futureTask = new FutureTask(new Callable<HttpResponse>() { // from class: com.google.api.client.http.HttpRequest.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public HttpResponse call() throws Exception {
                return HttpRequest.this.execute();
            }
        });
        executor.execute(futureTask);
        return futureTask;
    }

    public Future<HttpResponse> executeAsync() {
        return executeAsync(Executors.newSingleThreadExecutor());
    }

    public boolean handleRedirect(int i, HttpHeaders httpHeaders) {
        String location = httpHeaders.getLocation();
        if (!getFollowRedirects() || !HttpStatusCodes.isRedirect(i) || location == null) {
            return false;
        }
        setUrl(new GenericUrl(this.url.toURL(location)));
        if (i == 303) {
            setRequestMethod("GET");
            setContent(null);
        }
        String str = (String) null;
        this.headers.setAuthorization(str);
        this.headers.setIfMatch(str);
        this.headers.setIfNoneMatch(str);
        this.headers.setIfModifiedSince(str);
        this.headers.setIfUnmodifiedSince(str);
        this.headers.setIfRange(str);
        return true;
    }

    public Sleeper getSleeper() {
        return this.sleeper;
    }

    public HttpRequest setSleeper(Sleeper sleeper) {
        this.sleeper = (Sleeper) Preconditions.checkNotNull(sleeper);
        return this;
    }
}
