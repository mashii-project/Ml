package com.bytedancehttpdns.httpdns.util;

import android.text.TextUtils;
import com.benchmark.BXResult;
import com.bytedancehttpdns.httpdns.HttpDns;
import com.bytedancehttpdns.httpdns.HttpDnsResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: classes2.dex */
public class HttpsURLConnClient {
    private static final String KHTTPDNSKeyTimeStamp = "X-HTTPDNS-Key-Timestamp";
    private static final String KHTTPDNSTmpKey = "X-HTTPDNS-Tmp-Key";
    private static final String TAG = "veHttpDns";

    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0136 A[Catch: IOException -> 0x0132, TRY_LEAVE, TryCatch #7 {IOException -> 0x0132, blocks: (B:55:0x012e, B:48:0x0136), top: B:54:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpDnsResponse executeGet(String str, String str2) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        Logger.d(TAG, "start HttpDns request, url is " + str);
        StringBuilder sb = new StringBuilder();
        HttpDnsResponse httpDnsResponse = new HttpDnsResponse();
        HttpsURLConnection httpsURLConnection = null;
        r2 = null;
        r2 = null;
        BufferedReader bufferedReader2 = null;
        httpsURLConnection = null;
        int i = 0;
        try {
            try {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
                try {
                    httpsURLConnection2.setConnectTimeout(HttpDns.getService().getHttpDnsRequestTimeout() * 1000);
                    httpsURLConnection2.setReadTimeout(HttpDns.getService().getHttpDnsRequestTimeout() * 1000);
                    httpsURLConnection2.setRequestProperty("User-Agent", "trafficroute");
                    if (HttpDns.getService().getHttpDnsDepend().isTemporaryAuthentication()) {
                        httpsURLConnection2.setRequestProperty(KHTTPDNSTmpKey, "1");
                        httpsURLConnection2.setRequestProperty(KHTTPDNSKeyTimeStamp, String.valueOf(HttpDns.getService().getHttpDnsDepend().getHttpdnsTemporaryKeyTimeStamp()));
                    }
                    i = httpsURLConnection2.getResponseCode();
                    if (i == 200) {
                        inputStream = httpsURLConnection2.getInputStream();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                            while (true) {
                                try {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    sb.append(readLine);
                                } catch (IOException e) {
                                    e = e;
                                    httpsURLConnection = httpsURLConnection2;
                                    try {
                                        Logger.d(TAG, "httpdns request exception: " + e.getMessage());
                                        httpDnsResponse.setNetErrorCode(convertExceptionToErrorCode(e));
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        Logger.d(TAG, "httpdns request completed, response code is " + i + ", err " + httpDnsResponse.getNetErrorCode());
                                        return httpDnsResponse;
                                    } catch (Throwable th) {
                                        th = th;
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                                throw th;
                                            }
                                        }
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    httpsURLConnection = httpsURLConnection2;
                                    if (httpsURLConnection != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    throw th;
                                }
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (IOException e3) {
                            e = e3;
                            bufferedReader = bufferedReader2;
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader = bufferedReader2;
                        }
                    } else {
                        inputStream = null;
                    }
                    httpDnsResponse.setResponse(i, sb.toString());
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = null;
                    bufferedReader = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    bufferedReader = null;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        } catch (IOException e6) {
            e = e6;
            inputStream = null;
            bufferedReader = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            bufferedReader = null;
        }
        Logger.d(TAG, "httpdns request completed, response code is " + i + ", err " + httpDnsResponse.getNetErrorCode());
        return httpDnsResponse;
    }

    public static int convertExceptionToErrorCode(IOException iOException) {
        if (iOException instanceof SSLHandshakeException) {
            return -148;
        }
        if (iOException instanceof SSLKeyException) {
            return -149;
        }
        if (iOException instanceof SSLProtocolException) {
            return BXResult.BXR_TIMEOUT;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -153;
        }
        if (iOException instanceof UnknownHostException) {
            return BXResult.BXR_INVALID_STAT;
        }
        if (iOException instanceof ConnectException) {
            return convertConnectException(iOException, BXResult.BXR_IO_ERROR);
        }
        if (iOException instanceof PortUnreachableException) {
            return BXResult.BXR_INVALID_ENV;
        }
        if (iOException instanceof NoRouteToHostException) {
            return BXResult.BXR_MEM_ERROR;
        }
        if (iOException instanceof BindException) {
            return -147;
        }
        if (iOException instanceof SocketException) {
            return convertConnectException(iOException, -15);
        }
        if (iOException instanceof MalformedURLException) {
            return BXResult.BXR_GL_ERROR;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -118;
        }
        if (iOException instanceof ProtocolException) {
            return -901;
        }
        if (!(iOException instanceof HttpRetryException)) {
            return iOException instanceof UnknownServiceException ? -902 : -1;
        }
        String message = iOException.getMessage();
        return (TextUtils.isEmpty(message) || !message.contains("Too many follow-up requests")) ? -196 : -310;
    }

    private static int convertConnectException(IOException iOException, int i) {
        if (iOException == null) {
            return i;
        }
        try {
            int convertConnectionExceptionInternal = convertConnectionExceptionInternal(iOException.getMessage(), i);
            if (convertConnectionExceptionInternal != i) {
                return convertConnectionExceptionInternal;
            }
            try {
                Throwable cause = iOException.getCause();
                if (cause == null) {
                    return convertConnectionExceptionInternal;
                }
                String message = cause.getMessage();
                return TextUtils.isEmpty(message) ? convertConnectionExceptionInternal : convertConnectionExceptionInternal(message, i);
            } catch (Throwable unused) {
                i = convertConnectionExceptionInternal;
                return i;
            }
        } catch (Throwable unused2) {
        }
    }

    private static int convertConnectionExceptionInternal(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (str.contains("ECONNRESET") || str.contains("Connection reset") || str.contains("reset by peer")) {
            return BXResult.BXR_INVALID_CONTEXT;
        }
        if (str.contains("ECONNREFUSED")) {
            return BXResult.BXR_OUT_OF_MEMORY;
        }
        if (str.contains("CONNECTION_ABORTED") || str.contains("connection abort")) {
            return BXResult.BXR_OVERFLOW;
        }
        if (str.contains("ENETDOWN") || str.contains("Network is unreachable")) {
            return BXResult.BXR_JNI_ERROR;
        }
        if (str.contains("EHOSTUNREACH") || str.contains("ENETUNREACH")) {
            return BXResult.BXR_MEM_ERROR;
        }
        if (str.contains("EADDRNOTAVAIL")) {
            return BXResult.BXR_INVALID_ENV;
        }
        if (str.contains("EADDRINUSE")) {
            return -147;
        }
        return i;
    }
}
