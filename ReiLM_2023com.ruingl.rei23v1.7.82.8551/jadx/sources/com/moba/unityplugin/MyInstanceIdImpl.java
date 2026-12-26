package com.moba.unityplugin;

/* loaded from: classes2.dex */
public class MyInstanceIdImpl {
    private static final String TAG = "MyInstanceIdImpl";

    public static void setToken(String str) {
        MyFirebaseInstanceIdService.setToken(str);
    }

    public static String getToken() {
        return MyFirebaseInstanceIdService.getToken();
    }
}
