package com.ss.sys.ces.gg;

import android.util.Log;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHost;
import tt.g.p.f.n.v;
import tt.g.p.f.n.w;

/* loaded from: classes3.dex */
public class tt {

    /* loaded from: classes3.dex */
    static class a implements NetworkParams.AddSecurityFactorProcessCallback {
        a() {
        }

        public Map<String, String> onCallToAddSecurityFactor(String str, Map<String, List<String>> map) {
            return tt.calcHttpRequestChecksum(str, map);
        }
    }

    private static boolean a(String str) {
        return false;
    }

    private static String b(String str) {
        for (String str2 : str.replace(" ", "").split(",")) {
            int indexOf = str2.indexOf("sessionid=");
            if (indexOf != -1) {
                return str2.substring(indexOf + 10);
            }
        }
        return null;
    }

    private static String c(String str) {
        int indexOf = str.indexOf("?");
        int indexOf2 = str.indexOf("#");
        if (indexOf == -1) {
            return null;
        }
        if (indexOf2 == -1) {
            return str.substring(indexOf + 1);
        }
        if (indexOf2 < indexOf) {
            return null;
        }
        return str.substring(indexOf + 1, indexOf2);
    }

    public static Map<String, String> calcHttpRequestChecksum(String str, Map<String, List<String>> map) {
        String str2;
        HashMap hashMap = new HashMap();
        try {
            if (!str.toLowerCase().contains(HttpHost.DEFAULT_SCHEME_NAME) && !str.toLowerCase().contains("https")) {
                throw new NullPointerException("nein http/https");
            }
            if (str.toLowerCase().contains("x-khronos") && str.toLowerCase().contains("x-gorgon")) {
                throw new NullPointerException("it was");
            }
        } catch (Throwable th) {
            if (!th.getMessage().contains("filter_1")) {
                Log.e("CZL_ALGO", "[-] ****** Gorgon Fetch Error !!!");
                th.printStackTrace();
            }
            hashMap.clear();
        }
        if (a(str)) {
            throw new NullPointerException("filter_1");
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String c2 = c(str);
        String str3 = null;
        String a2 = (c2 == null || c2.length() <= 0) ? null : w.a(c2);
        String str4 = null;
        String str5 = null;
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey().toUpperCase().contains("X-SS-STUB")) {
                str3 = entry.getValue().get(0);
            }
            if (entry.getKey().toUpperCase().contains("COOKIE") && (str2 = entry.getValue().get(0)) != null && str2.length() > 0) {
                str4 = w.a(str2);
                String b2 = b(str2);
                if (b2 != null && b2.length() > 0) {
                    str5 = w.a(b2);
                }
            }
        }
        hashMap.put("X-Khronos", "" + currentTimeMillis);
        if (a2 == null || a2.length() == 0) {
            a2 = "00000000000000000000000000000000";
        }
        if (str3 == null || str3.length() == 0) {
            str3 = "00000000000000000000000000000000";
        }
        if (str4 == null || str4.length() == 0) {
            str4 = "00000000000000000000000000000000";
        }
        if (str5 == null || str5.length() == 0) {
            str5 = "00000000000000000000000000000000";
        }
        hashMap.put("X-Gorgon", v.a(com.ss.sys.ces.a.leviathan(currentTimeMillis, v.a(a2 + str3 + str4 + str5))));
        return hashMap;
    }

    public static void init_gorgon() {
        NetworkParams.setAddSecurityFactorProcessCallback(new a());
    }
}
