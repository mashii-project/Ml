package com.muf.sdk.bytebench;

import android.util.Log;
import com.benchmark.network.ByteBenchRequest;
import com.benchmark.network.ByteBenchResponse;
import com.benchmark.network.IByteBenchNetWorker;
import com.benchmark.port.ByteBench;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ByteBenchNetWorkImp implements IByteBenchNetWorker {
    private static final String TAG = "ByteBenchNetWorkImp";

    @Override // com.benchmark.network.IByteBenchNetWorker
    public boolean downloadFile(String str, String str2, String str3) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
    
        if (r0 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ad, code lost:
    
        r0.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0113, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0110, code lost:
    
        if (r0 == null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b A[Catch: Exception -> 0x00b2, all -> 0x00b7, LOOP:1: B:22:0x0084->B:24:0x008b, LOOP_END, TRY_LEAVE, TryCatch #4 {Exception -> 0x00b2, blocks: (B:21:0x0082, B:22:0x0084, B:24:0x008b), top: B:20:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[EDGE_INSN: B:25:0x008f->B:26:0x008f BREAK  A[LOOP:1: B:22:0x0084->B:24:0x008b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #9 {all -> 0x0114, blocks: (B:16:0x0071, B:49:0x00d6, B:51:0x00da, B:104:0x0062), top: B:103:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.benchmark.network.IByteBenchNetWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ByteArrayOutputStream execute(ByteBenchRequest byteBenchRequest, ByteBenchResponse byteBenchResponse) throws IOException {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStream;
        InputStream inputStream2;
        byte[] bArr;
        int read;
        OutputStream outputStream2 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        outputStream2 = null;
        InputStream inputStream3 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(ByteBench.getConfiguration().getBaseUrl() + byteBenchRequest.mUrl).openConnection();
            try {
                HashMap<String, String> hashMap = byteBenchRequest.mHeaders;
                if (hashMap != null) {
                    for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                try {
                    try {
                        try {
                            if (byteBenchRequest.mHttpMethod != 0 && byteBenchRequest.mHttpMethod == 1) {
                                httpURLConnection.setDoOutput(true);
                                httpURLConnection.setChunkedStreamingMode(0);
                                outputStream = httpURLConnection.getOutputStream();
                                try {
                                    try {
                                        outputStream.write(byteBenchRequest.mRequestBody.getBytes(Charset.defaultCharset()));
                                        byteBenchResponse.mHttpCode = httpURLConnection.getResponseCode();
                                        inputStream2 = httpURLConnection.getInputStream();
                                        byteArrayOutputStream = new ByteArrayOutputStream();
                                        bArr = new byte[1024];
                                        while (true) {
                                            read = inputStream2.read(bArr);
                                            if (read != -1) {
                                                break;
                                            }
                                            byteArrayOutputStream.write(bArr, 0, read);
                                        }
                                        if (outputStream != null) {
                                            try {
                                                outputStream.close();
                                            } catch (Exception e) {
                                                if (SDKByteBench.sandbox) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Exception e2) {
                                                if (SDKByteBench.sandbox) {
                                                    e2.printStackTrace();
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        inputStream = inputStream3;
                                        outputStream2 = outputStream;
                                        if (outputStream2 != null) {
                                            try {
                                                outputStream2.close();
                                            } catch (Exception e3) {
                                                if (SDKByteBench.sandbox) {
                                                    e3.printStackTrace();
                                                }
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Exception e4) {
                                                if (SDKByteBench.sandbox) {
                                                    e4.printStackTrace();
                                                }
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            throw th;
                                        }
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    byteArrayOutputStream = null;
                                    if (SDKByteBench.sandbox) {
                                    }
                                    if (outputStream != null) {
                                    }
                                    if (inputStream3 != null) {
                                    }
                                }
                            }
                            bArr = new byte[1024];
                            while (true) {
                                read = inputStream2.read(bArr);
                                if (read != -1) {
                                }
                                byteArrayOutputStream.write(bArr, 0, read);
                            }
                            if (outputStream != null) {
                            }
                            if (inputStream2 != null) {
                            }
                        } catch (Exception e6) {
                            inputStream3 = inputStream2;
                            e = e6;
                            if (SDKByteBench.sandbox) {
                                Log.e(TAG, "execute, Exception: " + e.toString());
                            }
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (Exception e7) {
                                    if (SDKByteBench.sandbox) {
                                        e7.printStackTrace();
                                    }
                                }
                            }
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (Exception e8) {
                                    if (SDKByteBench.sandbox) {
                                        e8.printStackTrace();
                                    }
                                }
                            }
                        }
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e9) {
                        inputStream3 = inputStream2;
                        e = e9;
                        byteArrayOutputStream = null;
                    }
                } catch (Throwable th2) {
                    outputStream2 = outputStream;
                    inputStream = inputStream2;
                    th = th2;
                    if (outputStream2 != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                }
                outputStream = null;
                byteBenchResponse.mHttpCode = httpURLConnection.getResponseCode();
                inputStream2 = httpURLConnection.getInputStream();
            } catch (Exception e10) {
                e = e10;
                byteArrayOutputStream = null;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            byteArrayOutputStream = null;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            httpURLConnection = null;
        }
    }
}
