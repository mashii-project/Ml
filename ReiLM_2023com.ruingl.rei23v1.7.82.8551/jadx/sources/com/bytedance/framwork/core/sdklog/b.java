package com.bytedance.framwork.core.sdklog;

/* compiled from: LogItem.java */
/* loaded from: classes.dex */
class b {
    public long id;
    public int retryCount;
    public long retryTime;
    public long timestamp;
    public String type;
    public byte[] value;

    public b() {
    }

    public b(String str, byte[] bArr) {
        this.type = str;
        this.value = bArr;
    }
}
