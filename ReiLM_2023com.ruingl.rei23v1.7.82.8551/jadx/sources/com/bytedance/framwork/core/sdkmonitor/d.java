package com.bytedance.framwork.core.sdkmonitor;

/* compiled from: HttpResponseException.java */
/* loaded from: classes.dex */
public class d extends Exception {
    public String message;
    public int statusCode;

    public d(int i, String str) {
        this.statusCode = i;
        this.message = str;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getMsg() {
        return this.message;
    }
}
