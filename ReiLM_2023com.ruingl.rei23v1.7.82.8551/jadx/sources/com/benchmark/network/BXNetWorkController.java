package com.benchmark.network;

import android.util.Log;
import com.benchmark.BXPolicyAdapter;
import com.benchmark.tools.BXLogUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class BXNetWorkController {
    private static final String TAG = "BXNetWorkController";
    private static IByteBenchNetWorker mNetWorker;

    public static void setNetWorkImp(IByteBenchNetWorker iByteBenchNetWorker) {
        BXLogUtils.i(TAG, "setNetWorkImp: " + iByteBenchNetWorker.toString());
        mNetWorker = iByteBenchNetWorker;
    }

    public static void init() {
        if (mNetWorker == null) {
            mNetWorker = new ByteBenchNetWorkImp();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0022, code lost:
    
        if (r3 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0024, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0033, code lost:
    
        if (0 == 0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ByteBenchResponse execute(ByteBenchRequest byteBenchRequest) {
        ByteBenchResponse byteBenchResponse = new ByteBenchResponse();
        IByteBenchNetWorker iByteBenchNetWorker = mNetWorker;
        if (iByteBenchNetWorker != null) {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                try {
                    byteArrayOutputStream = iByteBenchNetWorker.execute(byteBenchRequest, byteBenchResponse);
                    if (byteArrayOutputStream == null) {
                        byteBenchResponse.mErrorCode = -1;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused) {
                            }
                        }
                        return byteBenchResponse;
                    }
                    byteBenchResponse.mData = byteArrayOutputStream.toString();
                    byteBenchResponse.mErrorCode = 0;
                } catch (IOException e) {
                    byteBenchResponse.mMessage = e.getMessage();
                    byteBenchResponse.mErrorCode = -1;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } else {
            Log.e(TAG, "please init before execute");
            byteBenchResponse.mErrorCode = -1;
        }
        return byteBenchResponse;
    }

    public static boolean downloadFile(String str, String str2, String str3) {
        IByteBenchNetWorker iByteBenchNetWorker = mNetWorker;
        if (iByteBenchNetWorker == null) {
            return false;
        }
        return iByteBenchNetWorker.downloadFile(str, str2, str3);
    }

    public static String getNetworkClassify() {
        return BXPolicyAdapter.getNetworkTypePolicy();
    }
}
