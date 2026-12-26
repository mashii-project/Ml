package com.bytedance.framwork.core.sdklib.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.Pair;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/* compiled from: NetUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    static final boolean f2332a = false;

    /* renamed from: b, reason: collision with root package name */
    private static c f2333b = null;

    /* renamed from: c, reason: collision with root package name */
    private static b f2334c = b.UNKNOWN;
    private static boolean d = false;
    private static final String e = "&";
    private static final String f = "=";

    /* renamed from: g, reason: collision with root package name */
    private static final String f2335g = "ISO-8859-1";

    /* compiled from: NetUtils.java */
    /* loaded from: classes.dex */
    public interface c {
        b getNetworkType();
    }

    /* compiled from: NetUtils.java */
    /* loaded from: classes.dex */
    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);


        /* renamed from: a, reason: collision with root package name */
        final int f2337a;

        a(int i) {
            this.f2337a = i;
        }
    }

    /* compiled from: NetUtils.java */
    /* loaded from: classes.dex */
    public enum b {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);


        /* renamed from: a, reason: collision with root package name */
        final int f2339a;

        b(int i) {
            this.f2339a = i;
        }

        public int getValue() {
            return this.f2339a;
        }

        public boolean is2G() {
            return this == MOBILE || this == MOBILE_2G;
        }

        public boolean isWifi() {
            return this == WIFI;
        }

        public boolean isAvailable() {
            return (this == UNKNOWN || this == NONE) ? false : true;
        }
    }

    static void a(b bVar) {
        f2334c = bVar;
    }

    public static void setNetworkTypeInterceptor(c cVar) {
        f2333b = cVar;
    }

    public static boolean is2G(Context context) {
        b networkType = getNetworkType(context);
        return networkType == b.MOBILE || networkType == b.MOBILE_2G;
    }

    public static boolean isWifi(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                c cVar = f2333b;
                return (cVar == null || cVar.getNetworkType() == b.NONE) ? 1 == activeNetworkInfo.getType() : f2333b.getNetworkType() == b.WIFI;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static b getNetworkType(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return b.WIFI;
                }
                if (type == 0) {
                    switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return b.MOBILE_3G;
                        case 4:
                        case 7:
                        case 11:
                        default:
                            return b.MOBILE;
                        case 13:
                            return b.MOBILE_4G;
                    }
                }
                return b.MOBILE;
            }
            return b.NONE;
        } catch (Throwable unused) {
            return b.MOBILE;
        }
    }

    public static String getNetworkAccessType(b bVar) {
        return bVar == b.WIFI ? "wifi" : bVar == b.MOBILE_2G ? "2g" : bVar == b.MOBILE_3G ? "3g" : bVar == b.MOBILE_4G ? "4g" : bVar == b.MOBILE ? "mobile" : "";
    }

    public static String format(List<Pair<String, String>> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (Pair<String, String> pair : list) {
            String a2 = a((String) pair.first, str);
            String str2 = (String) pair.second;
            String a3 = str2 != null ? a(str2, str) : "";
            if (sb.length() > 0) {
                sb.append(e);
            }
            sb.append(a2);
            sb.append(f);
            sb.append(a3);
        }
        return sb.toString();
    }

    private static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
