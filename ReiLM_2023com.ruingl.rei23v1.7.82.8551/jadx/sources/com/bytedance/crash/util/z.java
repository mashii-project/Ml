package com.bytedance.crash.util;

import android.text.TextUtils;
import com.bytedance.crash.Constants;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.facebook.internal.AnalyticsEvents;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NpthUtil.java */
/* loaded from: classes.dex */
public class z {
    public static final String HAS_ENVINFO_FILE = "has_envinfo_file";
    public static final String HAS_FDS_FILE = "has_fds_file";
    public static final String HAS_KEYMAP_FILE = "has_pthread_key_map_file";
    public static final String HAS_LOGCAT = "has_logcat";
    public static final String HAS_LOGCAT_FILE = "has_logcat_file";
    public static final String HAS_MALLOC_INFO_FILE = "has_malloc_file";
    public static final String HAS_MAPS_FILE = "has_maps_file";
    public static final String HAS_MEMINFO_FILE = "has_meminfo_file";
    public static final String HAS_NATIVE_STACK = "has_native_stack";
    public static final String HAS_PTHREADKEY_FILE = "has_pthread_key_file";
    public static final String HAS_PTHREADS_FILE = "has_pthreads_file";
    public static final String HAS_THREADS_FILE = "has_threads_file";
    public static final String HAS_TOMBSTONE_FILE = "has_tombstone_file";
    public static final String HAS_VIEW_TREE = "has_view_tree";
    public static final String LOGCAT_TYPE = "logcat_type";
    public static final int RETURN_ANR = 256;
    public static final int RETURN_CRASH_DEFAULT = 512;
    public static final int RETURN_CRASH_SIMPLE = 1;
    public static final int RETURN_CRASH_STEP = 4;
    public static final int RETURN_IS_LAUNCH = 2;
    public static final int RETURN_NO_LAUNCH = 1024;
    public static final int RETURN_NO_LIMIT_CRASH = 65536;
    public static final int RETURN_UPLOAD_DIRECT = 2048;
    public static final int RETURN_WRITE_STACK_BASE_ERR = 32768;
    public static final int RETURN_WRITE_STACK_NPTH_ERR = 8192;
    public static final int RETURN_WRITE_STACK_SYS_ERR = 16384;

    /* renamed from: a, reason: collision with root package name */
    private static final String f2264a = "UPLOAD_CHECK";

    /* renamed from: b, reason: collision with root package name */
    private static int f2265b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final int f2266c = 4;
    private static final int d = 8;
    private static final int e = 16;
    private static final int f = 32;

    /* renamed from: g, reason: collision with root package name */
    private static final int f2267g = 64;
    private static final int h = 128;
    private static final int i = 4096;

    public static boolean shouldReturn(int i2) {
        return false;
    }

    public static int stepTag(int i2) {
        if (i2 == 0) {
            return 4;
        }
        if (i2 == 1) {
            return 8;
        }
        if (i2 == 2) {
            return 16;
        }
        if (i2 == 3) {
            return 32;
        }
        if (i2 != 4) {
            return i2 != 5 ? 0 : 128;
        }
        return 64;
    }

    public static boolean isEmpty(List<?> list) {
        return list == null || list.isEmpty();
    }

    public static void checkUploadJson(JSONObject jSONObject, File file) {
        CrashType crashType;
        JSONObject jSONObject2;
        CrashType crashType2;
        Object opt = jSONObject.opt("data");
        JSONObject optJSONObject = jSONObject.optJSONObject("header");
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        if (opt == null) {
            y.e(f2264a, "upload data empty");
            return;
        }
        if (optJSONObject == null) {
            y.e(f2264a, "upload header empty");
            return;
        }
        if (opt instanceof JSONArray) {
            crashType2 = CrashType.LAUNCH;
            y.e(f2264a, "check launch ");
            jSONObject2 = ((JSONArray) opt).optJSONObject(0);
            g(jSONObject2, jSONObject3);
        } else {
            if (jSONObject.optInt(com.bytedance.crash.anr.c.IS_ANR) == 1) {
                crashType = CrashType.ANR;
                b(jSONObject, jSONObject3);
                y.e(f2264a, "check anr ");
            } else if (jSONObject.optInt(com.bytedance.crash.entity.b.IS_NATIVE_CRASH) == 1) {
                crashType = CrashType.NATIVE;
                y.e(f2264a, "check native ");
            } else if (jSONObject.optInt(com.bytedance.crash.entity.b.IS_DART) == 1) {
                CrashType crashType3 = CrashType.DART;
                y.e(f2264a, "check dart ");
                return;
            } else {
                crashType = CrashType.JAVA;
                y.e(f2264a, "check java ");
            }
            CrashType crashType4 = crashType;
            jSONObject2 = jSONObject;
            crashType2 = crashType4;
        }
        q.jsonPutWithCatch(jSONObject3, "crash_type", crashType2);
        q.jsonPutWithCatch(jSONObject3, com.bytedance.crash.entity.b.SUCCESS_STEP, Integer.valueOf(jSONObject2.optInt(com.bytedance.crash.entity.b.SUCCESS_STEP, -1)));
        f(jSONObject2, jSONObject3);
        a(optJSONObject, jSONObject2, jSONObject3, jSONObject4);
        a(jSONObject2, jSONObject3);
        a(jSONObject2, jSONObject3, file);
        com.bytedance.crash.runtime.m.reportEvent("crash_data_check", jSONObject3, jSONObject4);
    }

    public static boolean crashFileExist(File file) {
        return file.exists() && file.length() > 128;
    }

    private static void a(JSONObject jSONObject, JSONObject jSONObject2, File file) {
        if (file == null) {
            return;
        }
        a(HAS_LOGCAT_FILE, crashFileExist(new File(file, u.CRASH_LOGCAT_FILE)), jSONObject, jSONObject2);
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", LOGCAT_TYPE, new File(file, u.CRASH_LOGERR_FILE).exists() ? AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE : "java");
        a(HAS_MAPS_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_MAPS_FILE)), jSONObject, jSONObject2);
        a(HAS_PTHREADKEY_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_KEY_INFO_FILE)), jSONObject, jSONObject2);
        a(HAS_KEYMAP_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_KEY_MAP_FILE)), jSONObject, jSONObject2);
        a(HAS_ENVINFO_FILE, crashFileExist(new File(file, u.NATIVE_ENVINFO_FILE)), jSONObject, jSONObject2);
        a(HAS_MEMINFO_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_MEMINFO_FILE)), jSONObject, jSONObject2);
        a(HAS_THREADS_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_THREADS_FILE)), jSONObject, jSONObject2);
        a(HAS_PTHREADS_FILE, crashFileExist(u.getNativeCrashThreadsLeakFile(file)), jSONObject, jSONObject2);
        a(HAS_MALLOC_INFO_FILE, crashFileExist(u.getNativeCrashMallocInfoFile(file)), jSONObject, jSONObject2);
        a(HAS_FDS_FILE, crashFileExist(new File(file, u.NATIVE_CRASH_FDS_FILE)), jSONObject, jSONObject2);
        a(HAS_VIEW_TREE, crashFileExist(new File(file, u.NATIVE_CRASH_THREADS_FILE)), jSONObject, jSONObject2);
    }

    private static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        c(jSONObject, jSONObject2);
        d(jSONObject, jSONObject2);
        e(jSONObject, jSONObject2);
    }

    private static void b(JSONObject jSONObject, JSONObject jSONObject2) {
        int i2;
        try {
            i2 = !new JSONObject(jSONObject.optString("data")).optString("mainStackFromTrace").trim().startsWith("at") ? 1 : 0;
        } catch (Throwable unused) {
            i2 = -1;
        }
        a((Object) 1, (Object) Integer.valueOf(i2), HAS_NATIVE_STACK, jSONObject2);
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", HAS_NATIVE_STACK, String.valueOf(i2 == 1));
    }

    private static void c(JSONObject jSONObject, JSONObject jSONObject2) {
        a(jSONObject.opt(com.bytedance.crash.entity.b.MINI_APP_ID), com.bytedance.crash.entity.b.MINI_APP_ID, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.PLUGIN_INFO), com.bytedance.crash.entity.b.PLUGIN_INFO, jSONObject2);
        a(jSONObject.opt("process_name"), "process_name", jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.PLUGIN_INFO), com.bytedance.crash.entity.b.PLUGIN_INFO, jSONObject2);
    }

    private static void d(JSONObject jSONObject, JSONObject jSONObject2) {
        a(jSONObject.opt("pid"), "pid", jSONObject2);
        a(jSONObject.opt("app_start_time"), "app_start_time", jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.APP_START_TIME_READABLE), com.bytedance.crash.entity.b.APP_START_TIME_READABLE, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.PATCH_INFO), com.bytedance.crash.entity.b.PATCH_INFO, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.IS_BACKGROUND), com.bytedance.crash.entity.b.IS_BACKGROUND, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.ACTIVITY_TRACE), com.bytedance.crash.entity.b.ACTIVITY_TRACE, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.CUSTOM_LONG), com.bytedance.crash.entity.b.CUSTOM_LONG, jSONObject2);
        a(jSONObject.opt("custom"), "custom", jSONObject2);
        if (jSONObject.optJSONObject(com.bytedance.crash.entity.b.CUSTOM_LONG) != null) {
            a(jSONObject.optJSONObject(com.bytedance.crash.entity.b.CUSTOM_LONG).opt(com.bytedance.crash.entity.b.ACTIVITY_TRACK), com.bytedance.crash.entity.b.ACTIVITY_TRACK, jSONObject2);
        }
    }

    private static void e(JSONObject jSONObject, JSONObject jSONObject2) {
        a(jSONObject.opt("battery"), "battery", jSONObject2);
        a(jSONObject.opt("filters"), "filters", jSONObject2);
    }

    private static void a(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        a(jSONObject.optString(Header.KEY_SDK_VERSION_NAME), Header.KEY_SDK_VERSION_NAME, jSONObject3);
        a(jSONObject.optString("sdk_version"), "sdk_version", jSONObject3);
        a(Constants.ANDROID, jSONObject.optString("os"), "os", jSONObject3);
        a(jSONObject.optString("os_version"), "os_version", jSONObject3);
        a(jSONObject.optString("os_api"), "os_api", jSONObject3);
        a(jSONObject.optString("device_model"), "device_model", jSONObject3);
        a(jSONObject.optString("device_brand"), "device_brand", jSONObject3);
        a(jSONObject.optString("device_manufacturer"), "device_manufacturer", jSONObject3);
        a(jSONObject.optString(Header.KEY_CPU_ABI), Header.KEY_CPU_ABI, jSONObject3);
        a(jSONObject.optString("package"), "package", jSONObject3);
        a(jSONObject.optString("package"), "package", jSONObject3);
        a(jSONObject.optString(Header.KEY_UNIQUE_KEY), Header.KEY_UNIQUE_KEY, jSONObject3);
        long optLong = jSONObject.optLong(Header.VERSION_GET_TIME) == 0 ? 0L : jSONObject.optLong(Header.VERSION_GET_TIME) - jSONObject2.optLong("crash_time");
        com.bytedance.crash.entity.b.putInJson(jSONObject2, "filters", Header.VERSION_GET_TIME, optLong == 0 ? "normal" : optLong < 0 ? "old" : "new");
        a(optLong, Header.VERSION_GET_TIME, jSONObject3, jSONObject4);
        int optInt = jSONObject.optInt(Header.FIRST_UPDATE_LAUNCH, -1);
        a(optInt == -1 ? null : "value", Header.FIRST_UPDATE_LAUNCH, jSONObject3);
        com.bytedance.crash.entity.b.putInJson(jSONObject2, "filters", Header.FIRST_UPDATE_LAUNCH, String.valueOf(optInt));
    }

    private static void f(JSONObject jSONObject, JSONObject jSONObject2) {
        a(jSONObject.opt(com.bytedance.crash.entity.b.LOGCAT), com.bytedance.crash.entity.b.LOGCAT, jSONObject2);
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", HAS_LOGCAT, String.valueOf(!q.jsonArrayEmpty(jSONObject, com.bytedance.crash.entity.b.LOGCAT)));
        a(jSONObject.opt("crash_time"), "crash_time", jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.CRASH_UUID), com.bytedance.crash.entity.b.CRASH_UUID, jSONObject2);
        a(jSONObject.opt(com.bytedance.crash.entity.b.STORAGE), com.bytedance.crash.entity.b.STORAGE, jSONObject2);
        a(jSONObject.opt("filters"), "filters", jSONObject2);
        if (jSONObject.opt("filters") != null) {
            a(jSONObject.optJSONObject("filters").opt("sdk_version"), "filters:sdk_version", jSONObject2);
            a(jSONObject.optJSONObject("filters").opt(com.bytedance.crash.entity.b.IS_ROOT), "filters:is_root", jSONObject2);
            a(jSONObject.optJSONObject("filters").opt(com.bytedance.crash.entity.b.IS_64_DEVICES), "filters:is_64_devices", jSONObject2);
            a(jSONObject.optJSONObject("filters").opt(com.bytedance.crash.entity.b.IS_64_RUNTIME), "filters:is_64_runtime", jSONObject2);
            a(jSONObject.optJSONObject("filters").opt(com.bytedance.crash.entity.b.IS_X86_DEVICES), "filters:is_x86_devices", jSONObject2);
            a(jSONObject.optJSONObject("filters").opt(Header.KERNEL_VERSION), "filters:kernel_version", jSONObject2);
        }
    }

    private static void g(JSONObject jSONObject, JSONObject jSONObject2) {
        a(jSONObject.opt("launch_did"), "launch_did", jSONObject2);
    }

    private static void a(Object obj, String str, JSONObject jSONObject) {
        if (obj == null) {
            a("err_null_" + str, jSONObject);
        }
    }

    private static void a(String str, boolean z, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!z) {
            a(str + "_false", jSONObject2);
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", str, String.valueOf(z));
    }

    private static void a(String str, String str2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            a("err_empty_" + str2, jSONObject);
        }
    }

    private static void a(Object obj, Object obj2, String str, JSONObject jSONObject) {
        if (obj != obj2) {
            if (obj != null) {
                if (obj.equals(obj2)) {
                    return;
                }
                a("err_" + str + "_not_" + obj, jSONObject);
                return;
            }
            a("err_" + str + "_not_" + obj, jSONObject);
        }
    }

    private static void a(long j, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (j != 0) {
            q.jsonPutWithCatch(jSONObject2, str, Long.valueOf(j));
        }
    }

    private static void a(String str, JSONObject jSONObject) {
        try {
            jSONObject.put(str, 1);
        } catch (JSONException unused) {
        }
    }

    private static void b(int i2) {
        f2265b = i2 | f2265b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(int i2) {
        f2265b = 512;
        b(i2);
        com.bytedance.crash.java.a.getInstance().uncaughtException(Thread.currentThread(), new RuntimeException("TestMockException:" + d(f2265b)));
    }

    public static void doJavaCrashMulti(Integer... numArr) {
        if (m.isEmpty(u.getJavaCrashLogPath(NpthBus.getApplicationContext()))) {
            final ArrayList arrayList = new ArrayList(numArr.length);
            a(numArr, 0, arrayList, new Runnable() { // from class: com.bytedance.crash.util.z.1
                @Override // java.lang.Runnable
                public void run() {
                    Integer num = 65536;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        num = Integer.valueOf(num.intValue() | ((Integer) it.next()).intValue());
                    }
                    z.c(num.intValue());
                }
            });
        }
    }

    private static <T> void a(T[] tArr, int i2, ArrayList<T> arrayList, Runnable runnable) {
        if (i2 == tArr.length - 1) {
            arrayList.add(tArr[i2]);
            runnable.run();
            arrayList.remove(arrayList.size() - 1);
            runnable.run();
            return;
        }
        arrayList.add(tArr[i2]);
        int i3 = i2 + 1;
        a(tArr, i3, arrayList, runnable);
        arrayList.remove(arrayList.size() - 1);
        a(tArr, i3, arrayList, runnable);
    }

    private static String d(int i2) {
        StringBuilder sb = new StringBuilder();
        if ((i2 & 256) > 0) {
            sb.append("RETURN_ANR ");
        }
        if ((i2 & 2) > 0) {
            sb.append("RETURN_IS_LAUNCH ");
        }
        if ((i2 & 1) > 0) {
            sb.append("RETURN_CRASH_SIMPLE ");
        }
        int i3 = i2 & 4;
        if (i3 > 0) {
            sb.append("RETURN_CRASH_STEP ");
        }
        if (i3 > 0) {
            sb.append("RETURN_CRASH_STEP_1 ");
        }
        if ((i2 & 8) > 0) {
            sb.append("RETURN_CRASH_STEP_2 ");
        }
        if ((i2 & 16) > 0) {
            sb.append("RETURN_CRASH_STEP_3 ");
        }
        if ((i2 & 32) > 0) {
            sb.append("RETURN_CRASH_STEP_4 ");
        }
        if ((i2 & 64) > 0) {
            sb.append("RETURN_CRASH_STEP_5 ");
        }
        if ((i2 & 128) > 0) {
            sb.append("RETURN_CRASH_STEP_6 ");
        }
        if ((i2 & 512) > 0) {
            sb.append("RETURN_CRASH_DEFAULT ");
        }
        if ((i2 & 1024) > 0) {
            sb.append("RETURN_NO_LAUNCH ");
        }
        if ((i2 & 2048) > 0) {
            sb.append("RETURN_UPLOAD_DIRECT ");
        }
        if ((65536 & i2) > 0) {
            sb.append("RETURN_NO_LIMIT_CRASH ");
        }
        if ((i2 & 4096) > 0) {
            sb.append("RETURN_IS_OOM ");
        }
        if ((i2 & 8192) > 0) {
            sb.append("RETURN_WRITE_STACK_NPTH_ERR ");
        }
        if ((i2 & 16384) > 0) {
            sb.append("RETURN_WRITE_STACK_SYS_ERR ");
        }
        if ((i2 & 32768) > 0) {
            sb.append("RETURN_WRITE_STACK_BASE_ERR ");
        }
        return sb.toString();
    }

    public static void mapPutOrIncrease(Map<? super String, Float> map, String str, Float f2) {
        if (str == null || map == null) {
            return;
        }
        Float f3 = map.get(str);
        map.put(str, Float.valueOf(f3 != null ? f3.floatValue() + f2.floatValue() : f2.floatValue()));
    }

    public static Long mapPutOrIncrease(Map<? super String, Long> map, String str, Long l) {
        if (str == null || map == null) {
            return -1L;
        }
        Long l2 = map.get(str);
        if (l2 != null) {
            l = Long.valueOf(l2.longValue() + l.longValue());
        }
        map.put(str, l);
        return l;
    }

    public static Float mapValueSum(Map<? super String, Float> map) {
        float f2 = 0.0f;
        for (Float f3 : map.values()) {
            if (f3 != null) {
                f2 += f3.floatValue();
            }
        }
        return Float.valueOf(f2);
    }

    public static int parseInt(Object obj, int i2) {
        if (obj == null) {
            return i2;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt(String.valueOf(obj));
            } catch (Throwable unused) {
            }
        }
        return i2;
    }
}
