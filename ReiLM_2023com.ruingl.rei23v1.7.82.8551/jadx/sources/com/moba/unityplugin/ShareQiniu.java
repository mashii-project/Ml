package com.moba.unityplugin;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.crash.anr.k;
import com.facebook.internal.AnalyticsEvents;
import com.qiniu.android.http.ResponseInfo;
import com.qiniu.android.storage.Configuration;
import com.qiniu.android.storage.UpCancellationSignal;
import com.qiniu.android.storage.UpCompletionHandler;
import com.qiniu.android.storage.UpProgressHandler;
import com.qiniu.android.storage.UploadManager;
import com.qiniu.android.storage.UploadOptions;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ShareQiniu {
    private static final String TAG = "ShareQiniu";
    private Context mContext;
    private UploadManager mUploadManager;
    private boolean isCancelled = false;
    private boolean isUploading = false;
    private String mGameObjectName = "";
    private HashMap<String, String> mCallbacks = null;

    public ShareQiniu(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void configDeveloperInfo(HashMap<String, String> hashMap) {
        int parseInt;
        if (hashMap.containsKey("chunkSize")) {
            try {
                parseInt = Integer.parseInt(hashMap.get("chunkSize"));
            } catch (Throwable unused) {
            }
            int i = 524288;
            if (hashMap.containsKey("putThreshhold")) {
                try {
                    i = Integer.parseInt(hashMap.get("putThreshhold"));
                } catch (Throwable unused2) {
                }
            }
            int i2 = 10;
            if (hashMap.containsKey("connectTimeout")) {
                try {
                    i2 = Integer.parseInt(hashMap.get("connectTimeout"));
                } catch (Throwable unused3) {
                }
            }
            int i3 = 60;
            if (hashMap.containsKey("responseTimeout")) {
                try {
                    i3 = Integer.parseInt(hashMap.get("responseTimeout"));
                } catch (Throwable unused4) {
                }
            }
            this.mUploadManager = new UploadManager(new Configuration.Builder().chunkSize(parseInt).putThreshhold(i).connectTimeout(i2).responseTimeout(i3).build());
        }
        parseInt = 262144;
        int i4 = 524288;
        if (hashMap.containsKey("putThreshhold")) {
        }
        int i22 = 10;
        if (hashMap.containsKey("connectTimeout")) {
        }
        int i32 = 60;
        if (hashMap.containsKey("responseTimeout")) {
        }
        this.mUploadManager = new UploadManager(new Configuration.Builder().chunkSize(parseInt).putThreshhold(i4).connectTimeout(i22).responseTimeout(i32).build());
    }

    public void registerCallback(String str, HashMap<String, String> hashMap) {
        this.mGameObjectName = str;
        this.mCallbacks = hashMap;
    }

    public void setCancelled(boolean z) {
        this.isCancelled = z;
    }

    public void upload(HashMap<String, String> hashMap) {
        if (this.isUploading) {
            return;
        }
        try {
            final String str = hashMap.get("FilePath");
            if (str != null && !str.isEmpty()) {
                String str2 = hashMap.get("Bucket");
                if (str != null && !str.isEmpty()) {
                    final String str3 = hashMap.get("Token");
                    if (str != null && !str.isEmpty()) {
                        final String str4 = hashMap.get("Key");
                        if (str != null && !str.isEmpty()) {
                            if (Utile.isDebug()) {
                                Utile.LogDebug(TAG, "upload, bucket: " + str2 + ", token: " + str3 + ", key: " + str4 + ", filePath: " + str);
                            }
                            setCancelled(false);
                            this.isUploading = true;
                            ((Activity) this.mContext).runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.ShareQiniu.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        ShareQiniu.this.mUploadManager.put(str, str4, str3, new UpCompletionHandler() { // from class: com.moba.unityplugin.ShareQiniu.1.1
                                            @Override // com.qiniu.android.storage.UpCompletionHandler
                                            public void complete(String str5, ResponseInfo responseInfo, JSONObject jSONObject) {
                                                ShareQiniu.this.isUploading = false;
                                                String str6 = "";
                                                if (responseInfo != null) {
                                                    str6 = "ResponseInfo: " + responseInfo.toString();
                                                }
                                                if (jSONObject != null) {
                                                    str6 = str6 + ", JSONObject: " + jSONObject.toString();
                                                }
                                                if (Utile.isDebug()) {
                                                    Utile.LogDebug(ShareQiniu.TAG, "upload, resultInfo: " + str6);
                                                }
                                                if (responseInfo != null && responseInfo.isOK()) {
                                                    ShareQiniu.this.SendMessage(k.FILTER_ANR_STEP_COMPLETE, "complete, , key: " + str5 + ", result: " + str6);
                                                    return;
                                                }
                                                if (responseInfo != null && responseInfo.isCancelled()) {
                                                    ShareQiniu.this.SendMessage(k.FILTER_ANR_STEP_COMPLETE, AnalyticsEvents.PARAMETER_SHARE_OUTCOME_CANCELLED);
                                                    return;
                                                }
                                                ShareQiniu.this.SendMessage(k.FILTER_ANR_STEP_COMPLETE, "failed, , key: " + str5 + ", result: " + str6);
                                            }
                                        }, new UploadOptions(null, null, false, new UpProgressHandler() { // from class: com.moba.unityplugin.ShareQiniu.1.2
                                            @Override // com.qiniu.android.storage.UpProgressHandler
                                            public void progress(String str5, double d) {
                                                if (Utile.isDebug()) {
                                                    Utile.LogDebug(ShareQiniu.TAG, "upload, key: " + str5 + ", percent: " + d);
                                                }
                                                ShareQiniu.this.SendMessage(NotificationCompat.CATEGORY_PROGRESS, String.valueOf(d));
                                            }
                                        }, new UpCancellationSignal() { // from class: com.moba.unityplugin.ShareQiniu.1.3
                                            @Override // com.qiniu.android.http.CancellationHandler
                                            public boolean isCancelled() {
                                                return ShareQiniu.this.isCancelled;
                                            }
                                        }));
                                    } catch (Throwable th) {
                                        if (Utile.isDebug()) {
                                            Utile.LogError(ShareQiniu.TAG, "upload failed: " + th.toString());
                                        }
                                        ShareQiniu.this.isUploading = false;
                                        ShareQiniu.this.SendMessage(k.FILTER_ANR_STEP_COMPLETE, "failed, , key: " + str4 + ", result: " + th.toString());
                                    }
                                }
                            });
                            return;
                        }
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "upload, Key is null or empty");
                            return;
                        }
                        return;
                    }
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "upload, Token is null or empty");
                        return;
                    }
                    return;
                }
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "upload, Bucket is null or empty");
                    return;
                }
                return;
            }
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "upload, FilePath is null or empty");
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "upload failed: " + th.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SendMessage(String str, String str2) {
        HashMap<String, String> hashMap;
        String str3 = this.mGameObjectName;
        if (str3 == null || str3.isEmpty() || (hashMap = this.mCallbacks) == null || !hashMap.containsKey(str)) {
            return;
        }
        UnityBridge.sendMessage(this.mGameObjectName, this.mCallbacks.get(str), str2);
    }
}
