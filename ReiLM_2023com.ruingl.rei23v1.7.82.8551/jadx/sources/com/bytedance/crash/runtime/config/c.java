package com.bytedance.crash.runtime.config;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.u;
import com.facebook.appevents.integrity.IntegrityManager;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NpthConfig.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static final String f2047b = "NPTHCFG";

    /* renamed from: c, reason: collision with root package name */
    private static final String f2048c = "header_";
    private static final String d = "java_";
    private static File e;
    private static JSONArray f;
    private static Context h;

    /* renamed from: a, reason: collision with root package name */
    protected static JSONObject f2046a = new JSONObject();

    /* renamed from: g, reason: collision with root package name */
    private static String[] f2049g = null;
    private static boolean i = false;
    private static boolean j = false;

    public static void a(int i2) {
        Context applicationContext = NpthBus.getApplicationContext();
        h = applicationContext;
        if (applicationContext != null) {
            e = u.getCoreDumpDir(applicationContext);
        }
        i = true;
        f2049g = new String[10];
        if (i2 > 0) {
            j = true;
        }
        NativeImpl.a(i2);
    }

    public static boolean a() {
        File file;
        try {
            if (!i) {
                Context applicationContext = NpthBus.getApplicationContext();
                h = applicationContext;
                e = u.getCoreDumpDir(applicationContext);
                i = true;
                f2049g = new String[10];
            }
            file = e;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        if (file == null) {
            return false;
        }
        if ((file.exists() || e.mkdir()) && a(u.getNpthConfigDirectory(NpthBus.getApplicationContext()), "corecheck") && c()) {
            return d();
        }
        return false;
    }

    public static boolean b() {
        int i2;
        try {
            if (j) {
                return true;
            }
            if (!a() || f2049g == null) {
                return false;
            }
            JSONArray nativeCrashFeature = com.bytedance.crash.runtime.b.getNativeCrashFeature();
            f = nativeCrashFeature;
            if (nativeCrashFeature != null && nativeCrashFeature.length() >= 6 && f.length() < 8) {
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        break;
                    }
                    if (!"0".equals(f.optString(i3)) && !"1".equals(f.optString(i3))) {
                        f2049g[i3] = "0";
                        i3++;
                    }
                    f2049g[i3] = f.optString(i3);
                    i3++;
                }
                for (i2 = 2; i2 < f.length(); i2++) {
                    if ("0".equals(f.optString(i2))) {
                        f2049g[i2] = "null";
                    } else {
                        f2049g[i2] = f.optString(i2);
                    }
                }
                String[] strArr = f2049g;
                if (strArr == null) {
                    return false;
                }
                strArr[6] = "1";
                NativeImpl.a(strArr);
                return true;
            }
            f = null;
            return false;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        return false;
    }

    private static boolean a(File file, String str) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        for (File file2 : listFiles) {
            try {
                if (file2.isDirectory()) {
                    continue;
                } else {
                    int i2 = 7;
                    int coreAndGwpAsanCheckTime = com.bytedance.crash.runtime.b.getCoreAndGwpAsanCheckTime(7);
                    if (coreAndGwpAsanCheckTime <= 7) {
                        i2 = coreAndGwpAsanCheckTime;
                    }
                    if (file2.getName().startsWith(str) && file2.length() > 0) {
                        long parseLong = Long.parseLong(m.readFile(file2.getAbsoluteFile()));
                        if (currentTimeMillis > parseLong && currentTimeMillis - parseLong < i2 * 24 * 3600) {
                            return false;
                        }
                        if (currentTimeMillis > parseLong && currentTimeMillis - parseLong >= i2 * 24 * 3600) {
                            m.deleteFile(file2.getAbsoluteFile());
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        return true;
    }

    public static boolean c() {
        JSONArray enableApiLevelArray = com.bytedance.crash.runtime.b.getEnableApiLevelArray();
        if (enableApiLevelArray == null || enableApiLevelArray.length() <= 0 || IntegrityManager.INTEGRITY_TYPE_NONE.equals(enableApiLevelArray.optString(0))) {
            return false;
        }
        if ("all".equals(enableApiLevelArray.optString(0))) {
            return true;
        }
        for (int i2 = 1; i2 < enableApiLevelArray.length(); i2++) {
            if (Build.VERSION.SDK_INT == Integer.parseInt(enableApiLevelArray.optString(i2))) {
                return true;
            }
        }
        return false;
    }

    public static boolean d() {
        JSONArray enableDeviceBrandArray;
        if (Build.BRAND.isEmpty() || (enableDeviceBrandArray = com.bytedance.crash.runtime.b.getEnableDeviceBrandArray()) == null || enableDeviceBrandArray.length() <= 0 || IntegrityManager.INTEGRITY_TYPE_NONE.equals(enableDeviceBrandArray.optString(0))) {
            return false;
        }
        if ("all".equals(enableDeviceBrandArray.optString(0))) {
            return true;
        }
        for (int i2 = 1; i2 < enableDeviceBrandArray.length(); i2++) {
            if (Build.BRAND.equals(enableDeviceBrandArray.optString(i2))) {
                return true;
            }
        }
        return false;
    }

    public static boolean configEnable(String str, b bVar) {
        if (f2046a == null) {
            return false;
        }
        if (bVar == null) {
            bVar = new b();
        }
        JSONObject optJSONObject = f2046a.optJSONObject(str);
        if (optJSONObject == null || a(optJSONObject.optJSONArray("disable"), bVar)) {
            return false;
        }
        return a(optJSONObject.optJSONArray("enable"), bVar);
    }

    private static boolean a(JSONArray jSONArray, b bVar) {
        if (q.isEmpty(jSONArray)) {
            return false;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            if (optJSONObject == null) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, new IllegalArgumentException("err config: " + jSONArray));
            } else if (a(optJSONObject, bVar)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(JSONObject jSONObject, b bVar) {
        Iterator<String> keys = jSONObject.keys();
        boolean z = false;
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                z = true;
                if (next.startsWith(f2048c)) {
                    if (!a(jSONObject.optJSONObject(next), bVar.getHeaderValue(next.substring(7)))) {
                        return false;
                    }
                } else if (next.startsWith(d) && !a(jSONObject.optJSONObject(next), bVar.getJavaInfo(next.substring(5)))) {
                    return false;
                }
            }
        }
        return z;
    }

    private static boolean a(JSONObject jSONObject, Object obj) {
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray.length() == 0) {
            return false;
        }
        String optString = jSONObject.optString("op");
        String valueOf = String.valueOf(obj);
        if (optString.equals("=")) {
            return valueOf.equals(String.valueOf(optJSONArray.opt(0)));
        }
        if (optString.equals("in")) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                if (String.valueOf(optJSONArray.opt(i2)).equals(valueOf)) {
                    return true;
                }
            }
        }
        return false;
    }
}
