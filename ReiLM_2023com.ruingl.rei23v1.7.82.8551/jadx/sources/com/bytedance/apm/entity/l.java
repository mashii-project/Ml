package com.bytedance.apm.entity;

/* compiled from: UploadInfo.java */
/* loaded from: classes.dex */
public class l {
    public static final long DEFAULT_SEND_DURATION = 600000;
    public String mKey;
    public long mLastSendTime;
    public boolean mUploading = false;

    public l(String str, long j) {
        this.mKey = str;
        this.mLastSendTime = j;
    }

    public void setUploading(boolean z) {
        this.mUploading = z;
    }
}
