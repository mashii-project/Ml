package com.bytedance.hades.downloader.impl.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* loaded from: classes.dex */
public class NetworkStatusUtils {
    private static final char MOBILE = 2;
    private static final char MOBILE_2G = 3;
    private static final char MOBILE_3G = 4;
    private static final char MOBILE_4G = 5;
    private static final char NOT_NETWORK = 0;
    private static final char WIFI = 1;
    private static ConnectivityManager sConnectivityManager;

    public static char getNetworkType(Context context) {
        try {
            ConnectivityManager connectivityManager = sConnectivityManager;
            if (connectivityManager == null) {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                sConnectivityManager = connectivityManager;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                return 1 == activeNetworkInfo.getType() ? WIFI : MOBILE;
            }
        } catch (Throwable unused) {
        }
        return (char) 0;
    }
}
