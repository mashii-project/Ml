package com.bytedance.crash;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.crash.entity.e;
import com.bytedance.crash.runtime.ConfigManager;
import com.bytedance.crash.runtime.d;
import com.bytedance.crash.runtime.h;
import com.bytedance.crash.runtime.r;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.q;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class NpthBus {
    public static final int NATIVE_UUID_SPLIT_LENGTH_3_1_4 = 2;
    public static final int NATIVE_UUID_SPLIT_LENGTH_3_1_7 = 3;
    public static final int UUID_SPLIT_LENGTH_3_1_3 = 5;
    public static final String UUID_SUFIX_3_1_3 = "G";

    /* renamed from: a, reason: collision with root package name */
    private static Context f1813a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Application f1814b = null;

    /* renamed from: c, reason: collision with root package name */
    private static long f1815c = 0;
    private static long d = 0;
    private static String e = "default";
    private static boolean f = false;

    /* renamed from: g, reason: collision with root package name */
    private static d f1816g = null;
    private static volatile ConcurrentHashMap<Integer, String> j = null;
    private static r l = null;
    private static volatile String m = null;
    private static volatile int o = 0;
    private static volatile String p = null;
    private static final String r = "U";
    private static String t = null;
    public static final int u = 5;
    private static boolean w;
    private static boolean x;
    private static final ConfigManager h = new ConfigManager();
    private static final AppDataCenter i = new AppDataCenter();
    private static final JSONObject k = new JSONObject();
    private static final Object n = new Object();
    private static long q = -1;
    private static long v = 0;
    private static boolean s = false;

    public static void a(long j2) {
        v = j2;
    }

    public static long b() {
        return v;
    }

    public static d getCommonParams() {
        if (f1816g == null) {
            f1816g = h.getDefaultParams(f1813a);
        }
        return f1816g;
    }

    public static void setUpdateVersionCode(long j2) {
        q = j2;
    }

    public static long getUpdateVersionCode() {
        return q;
    }

    public static AppDataCenter getCallCenter() {
        return i;
    }

    public static r getSettingManager() {
        if (l == null) {
            synchronized (NpthBus.class) {
                l = new r(f1813a);
            }
        }
        return l;
    }

    public static void setApplication(Application application) {
        if (application != null) {
            f1814b = application;
        }
    }

    public static void initGlobal(Application application, Context context) {
        if (f1814b == null || f1813a == null) {
            f1815c = System.currentTimeMillis();
            d = SystemClock.uptimeMillis();
            f1813a = context;
            f1814b = application;
            m = getNativeUUID();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        if (s) {
            return;
        }
        initGlobal(application, context);
        f1816g = new d(f1813a, iCommonParams, getCommonParams());
        s = true;
    }

    public static boolean isLocalDebug() {
        return getConfigManager().isDebugMode() && a().contains("local_test");
    }

    public static boolean isLocalTest() {
        return a().contains("test_crash");
    }

    public static String getUUID() {
        return getNativeUUID() + '_' + Long.toHexString(new Random().nextLong()) + UUID_SUFIX_3_1_3;
    }

    public static String getUUID(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(getNativeUUID());
        sb.append('_');
        sb.append(z ? "oom_" : "normal_");
        sb.append(getAppStartTime());
        sb.append('_');
        sb.append(z2 ? "ignore_" : "normal_");
        sb.append(p.mayNoSpace() ? "nospace_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append(UUID_SUFIX_3_1_3);
        return sb.toString();
    }

    public static String getNativeUUID() {
        if (m == null) {
            synchronized (n) {
                if (m == null) {
                    m = newNativeUUID();
                }
            }
        }
        return m;
    }

    public static String newNativeUUID() {
        return Long.toHexString(new Random().nextLong()) + '-' + getAppStartTime() + '-' + Process.myPid() + UUID_SUFIX_3_1_3;
    }

    public static String getByTraceId() {
        if (t == null) {
            synchronized (NpthBus.class) {
                if (t == null) {
                    t = e.getTestInfoJson().optString("bytrace_id_prefix", String.valueOf(UUID.randomUUID())) + "-" + Process.myPid();
                }
            }
        }
        return t;
    }

    public static Context getApplicationContext() {
        return f1813a;
    }

    public static Application getApplication() {
        return f1814b;
    }

    public static ConfigManager getConfigManager() {
        return h;
    }

    public static long getAppStartTime() {
        return f1815c;
    }

    public static long getAppStartUpTime() {
        return d;
    }

    public static String getBusiness() {
        return e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        e = str;
    }

    public static boolean isCurrentMiniAppProcess() {
        return f;
    }

    private static String a() {
        Object obj = getCommonParams().getParamsMap().get("channel");
        return obj == null ? "unknown" : String.valueOf(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(boolean z) {
        f = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i2, String str) {
        if (j == null) {
            synchronized (NpthBus.class) {
                if (j == null) {
                    j = new ConcurrentHashMap<>();
                }
            }
        }
        j.put(Integer.valueOf(i2), str);
    }

    public static void registerSdk(String str, String str2) {
        q.jsonPutWithCatch(k, str, str2);
    }

    public static ConcurrentHashMap<Integer, String> getSdkInfo() {
        return j;
    }

    public static JSONObject getInnerSDKInfo() {
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(int i2, String str) {
        o = i2;
        p = str;
    }

    public static int getMiniAppId() {
        return o;
    }

    public static String getMiniAppVersion() {
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(boolean z) {
        w = z;
    }

    public static boolean c() {
        return w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(boolean z) {
        x = z;
    }

    public static boolean d() {
        return x && c();
    }
}
