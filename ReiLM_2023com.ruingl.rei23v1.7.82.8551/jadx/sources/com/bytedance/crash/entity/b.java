package com.bytedance.crash.entity;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICommonParams;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ab;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.af;
import com.bytedance.crash.util.o;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.u;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CrashBody.java */
/* loaded from: classes.dex */
public class b {
    public static final String ACTIVITY_TRACE = "activity_trace";
    public static final String ACTIVITY_TRACK = "activity_track";
    public static final String ALIVE_ACTIVITIES = "alive_activities";
    public static final String ALIVE_PIDS = "alive_pids";
    public static final String ALL_THREAD_STACKS = "all_thread_stacks";
    public static final String ALOG_DIR = "alogDir";
    public static final String ALOG_INITED = "alog_inited";
    public static final String ANR_TIMESTAMP = "anr_timestamp";
    public static final String APP_START_TIME = "app_start_time";
    public static final String APP_START_TIME_READABLE = "app_start_time_readable";
    public static final String APP_START_UP_TIME = "app_start_up_time";
    public static final String BATTERY = "battery";
    public static final String BUSINESS = "business";
    public static final String CFG_CRASH_TYPE = "config_crash";
    public static final String COMMIT_ID = "commit_id";
    public static final String CORE_DUMP_BYTEST = "coredump_bytest";
    public static final String CORE_DUMP_CFG_UPDATE = "coredump_cfg_update";
    public static final String CORE_DUMP_CFG_VALID = "coredump_send_cfg_valid";
    public static final String CORE_DUMP_DELETE = "coredump_delete";
    public static final String CORE_DUMP_REAL_SIEZ = "coredump_real_size";
    public static final String CORE_DUMP_UUID = "core_dump_uuid";
    public static final String CORE_DUMP_VER = "coredump_ver";
    public static final String CRASH_COST = "crash_cost";
    public static final String CRASH_LIB_UUID = "crash_lib_uuid";
    public static final String CRASH_NAME = "crash_name";
    public static final String CRASH_REASON = "crash_reason";
    public static final String CRASH_THREAD_NAME = "crash_thread_name";
    public static final String CRASH_TIME = "crash_time";
    public static final String CRASH_TYPE = "crash_type";
    public static final String CRASH_TYPE_SIMPLE = "simple";
    public static final String CRASH_TYPE_STEP = "step";
    public static final String CRASH_UUID = "crash_uuid";
    public static final String CUSTOM = "custom";
    public static final String CUSTOM_LONG = "custom_long";
    public static final String DATA = "data";
    public static final String DETECTED_FD_LEAK = "detected_fd_leak";
    public static final String EVENT_TYPE = "event_type";
    public static final String EXIT_INFO = "exit_info";
    public static final String FD_COUNT = "fd_count";
    public static final String FD_LEAK = "fd_leak";
    public static final String FD_LEAK_REASON = "fd_leak_reason";
    public static final String FEATURES_NUM = "features_num";
    public static final String FEATURES_STR = "features_str";
    public static final String FILTERS = "filters";
    public static final String FINISH_ACTIVITIES = "finish_activities";
    public static final String HAS_ASAN = "has_asan";
    public static final String HAS_ASAN_FILE = "has_asan_file";
    public static final String HAS_CRASH_BEFORE = "crash_after_crash";
    public static final String HAS_DUMP = "has_dump";
    public static final String HAS_EXIT_INFO = "has_exit_info";
    public static final String HAS_GWP_ASAN = "has_gwpasan";
    public static final String HAS_JAVA_STACK = "has_java_stack";
    public static final String HAS_KILL_INFO = "has_kill_info";
    public static final String HAS_NATIVE_BEFORE = "crash_after_native";
    public static final String HAVE_CORE_DUMP = "may_have_core_dump";
    public static final String HEADER = "header";
    public static final String IS_64_DEVICES = "is_64_devices";
    public static final String IS_64_RUNTIME = "is_64_runtime";
    public static final String IS_BACKGROUND = "is_background";
    public static final String IS_DART = "is_dart";
    public static final String IS_FORK_PROCESS = "fork_crash";
    public static final String IS_JAVA = "isJava";
    public static final String IS_NATIVE_CRASH = "is_native_crash";
    public static final String IS_NO_SPACE = "no_space";
    public static final String IS_OOM = "isOOM";
    public static final String IS_ROOT = "is_root";
    public static final String IS_X86_DEVICES = "is_x86_devices";
    public static final String JAVA_END_TIME = "java_end";
    public static final String JAVA_HEAP_LEAK = "java_heap_leak";
    public static final String JAVA_HEAP_USAGE = "java_heap_usage";
    public static final String JENKINS_JOB_ID = "jenkins_job_id";
    public static final String KEY_JAVA_DATA = "java_data";
    public static final String LAST_CREATE_ACTIVITY = "last_create_activity";
    public static final String LAST_PAUSE_ACTIVITY = "last_pause_activity";
    public static final String LAST_RESUME_ACTIVITY = "last_resume_activity";
    public static final String LAST_START_ACTIVITY = "last_start_activity";
    public static final String LAST_STOP_ACTIVITY = "last_stop_activity";
    public static final String LAUNCH_DID = "launch_did";
    public static final String LAUNCH_MODE = "launch_mode";
    public static final String LAUNCH_TIME = "launch_time";
    public static final String LIB_NAME = "lib_name";
    public static final String LIB_UUID = "lib_uuid";
    public static final String LOGCAT = "logcat";
    public static final String MAIN_PROCESS = "main_process";
    public static final String MAPS_SIZE = "maps_size";
    public static final String MEMINFO = "memory_info";
    public static final String MEMORY_LEAK = "memory_leak";
    public static final String MEMORY_SIZE = "memory_size";
    public static final String MINI_APP_ID = "miniapp_id";
    public static final String MIRA_INIT = "mira_init";
    public static final String NATIVE_DLG = "native_dlg";
    public static final String NATIVE_HEAP_LEAK = "native_heap_leak";
    public static final String NATIVE_HEAP_LEAK_300M = "native_heap_leak_300M";
    public static final String NATIVE_HEAP_LEAK_500M = "native_heap_leak_500M";
    public static final String NATIVE_HEAP_LEAK_800M = "native_heap_leak_800M";
    public static final String NATIVE_LIB_BUILD_ID = "native_library_build_id";
    public static final String NATIVE_LOG = "native_log";
    public static final String NATIVE_OOM_REASON = "native_oom_reason";
    public static final String PATCH_INFO = "patch_info";
    public static final String PID = "pid";
    public static final String PLUGIN_INFO = "plugin_info";
    public static final String PROCESS_NAME = "process_name";
    public static final String REMOTE_PROCESS = "remote_process";
    public static final String REPACK_TIME = "repack_time";
    public static final String RESIDENT_SET_SIZE = "rss";
    public static final String RUNNING_TASKS = "running_tasks";
    public static final String SIGNAL_LINE = "signal_line";
    public static final String STACK = "stack";
    public static final String STACK_MD5 = "crash_md5";
    public static final String START_CRASH = "start_crash";
    public static final String START_PID = "start_pid";
    public static final String START_TIME = "start_time";
    public static final String START_UUID = "start_uuid";
    public static final String STORAGE = "storage";
    public static final String SUCCESS_STEP = "succ_step";
    public static final String THEADS_COUNT = "threads_count";
    public static final String THEADS_LEAK = "threads_leak";
    public static final String TID = "tid";
    public static final String TIMESTAMP = "timestamp";
    public static final String TOTAL_COST = "total_cost";
    public static final int TOTAL_MEMORY_SIZE_THRESHOLD = 2867200;
    public static final int TOTAL_MEMORY_SIZE_THRESHOLD_64 = 3891200;
    public static final String UPLOAD_SCENE = "upload_scene";
    public static final String UPLOAD_SCENE_DIRECT = "direct";
    public static final String UPLOAD_SCENE_NEW_PROCESS = "new_process";
    public static final String UPLOAD_SCENE_SIMPLE = "simple_crash";
    public static final String UPLOAD_SCENE_START = "launch_scan";
    public static final String VMMEM_RANGE = "vmsize_range";

    /* renamed from: a, reason: collision with root package name */
    private static final String f1886a = "session_id";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1887b = "sdk_info";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1888c = "miniapp_version";
    private static final String d = "package_name";
    private static final String e = "version_code";
    private static final int f = 960;

    /* renamed from: g, reason: collision with root package name */
    private static final int f1889g = 350;
    public static final String n = "coredump_no_upload";
    public static final String o = "coredump_miss";
    public static final String p = "enable_slient_anr";
    public static final String v = "has_minidump";
    public static final String w = "from_custom";
    private final JSONObject h;
    private Header i;

    private static String a(long j) {
        return j <= 1024 ? "0 - 1K" : j <= 65536 ? "1K - 64K" : j <= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED ? "64K - 512K" : j <= 1048576 ? "512K - 1M" : j <= 67108864 ? "1M - 64M" : "64M - ";
    }

    public b() {
        this.h = new JSONObject();
    }

    public b(JSONObject jSONObject) {
        this.h = jSONObject;
    }

    public static b wrapJava(long j, Context context, Thread thread, Throwable th) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        b bVar = new b();
        bVar.put(IS_JAVA, 1);
        bVar.put("data", ae.getExceptionStack(th));
        bVar.put("crash_time", Long.valueOf(j));
        bVar.put("process_name", com.bytedance.crash.util.b.getCurProcessName(context));
        if (!com.bytedance.crash.util.b.isMainProcess(context)) {
            bVar.put(REMOTE_PROCESS, 1);
        }
        String name = thread == null ? null : thread.getName();
        if (name != null) {
            bVar.put(CRASH_THREAD_NAME, name);
        }
        return bVar;
    }

    public boolean hasLogcat() {
        if (getJson().opt("data") instanceof JSONArray) {
            return !q.jsonArrayEmpty(((JSONArray) r0).optJSONObject(0), LOGCAT);
        }
        return !q.jsonArrayEmpty(this.h, LOGCAT);
    }

    public void filterDevice() {
        addFilter(IS_64_DEVICES, String.valueOf(Header.is64BitDevice()));
        addFilter(IS_64_RUNTIME, String.valueOf(NativeTools.get().is64BitRuntime()));
        addFilter(IS_X86_DEVICES, String.valueOf(Header.isX86Device()));
        addFilter(Header.KERNEL_VERSION, o.getKernelVersion());
        addFilter(Header.IS_HM_OS, String.valueOf(ab.isHarmonyOs()));
    }

    public static boolean hasMemoryInfo(String str) {
        return u.getNativeCrashMemInfoFile(str).exists();
    }

    public static boolean hasMallocInfo(String str) {
        return u.getNativeCrashMallocInfoFile(str).exists();
    }

    public static boolean isMemoryLeak(String str) {
        return ((long) com.bytedance.crash.nativecrash.g.getTotalMemSize(str)) > com.bytedance.crash.nativecrash.e.getNativeOOMThreshold();
    }

    public static boolean isFdLeak(String str) {
        return com.bytedance.crash.nativecrash.g.getTotalFdCount(str) > f;
    }

    public boolean isFdLeak() {
        return isFdLeak(NpthBus.getNativeUUID());
    }

    public static boolean isThreadLeak(String str) {
        return com.bytedance.crash.nativecrash.g.getTotalThreadsCount(str) > 350;
    }

    public boolean isThreadLeak() {
        return isThreadLeak(NpthBus.getNativeUUID());
    }

    public boolean isMemoryLeak() {
        return isMemoryLeak(NpthBus.getNativeUUID());
    }

    public boolean hasMemInfo() {
        return hasMemoryInfo(NpthBus.getNativeUUID());
    }

    public boolean hasMallocInfo() {
        return hasMallocInfo(NpthBus.getNativeUUID());
    }

    private static String a(JSONArray jSONArray, String str, String str2) {
        if (jSONArray == null) {
            return null;
        }
        String str3 = null;
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i, null);
            if (optString != null && optString.startsWith(str)) {
                str3 = optString.split(str2)[1].trim();
            }
        }
        return str3;
    }

    public static b warpDart(long j, Context context, String str) {
        b bVar = new b();
        bVar.put(IS_DART, 1);
        bVar.put("crash_time", Long.valueOf(j));
        bVar.put("process_name", com.bytedance.crash.util.b.getCurProcessName(context));
        bVar.put("data", str);
        com.bytedance.crash.util.b.getMemoryInfo(context, bVar.getJson());
        return bVar;
    }

    public static b wrapGame(Context context, String str, String str2, String str3) {
        b bVar = new b();
        bVar.put("crash_time", Long.valueOf(System.currentTimeMillis()));
        bVar.put("process_name", com.bytedance.crash.util.b.getCurProcessName(context));
        bVar.put(CRASH_NAME, str);
        bVar.put(CRASH_REASON, str2);
        bVar.put("data", str3);
        bVar.put("crash_type", CrashType.GAME.getName());
        com.bytedance.crash.util.b.getMemoryInfo(context, bVar.getJson());
        return bVar;
    }

    public JSONObject getJson() {
        return this.h;
    }

    public JSONObject getHeaderJson() {
        return this.h.optJSONObject("header");
    }

    public b setHeader(Header header) {
        put("header", header.getHeaderJson());
        this.i = header;
        return this;
    }

    public b setHeader(JSONObject jSONObject) {
        put("header", jSONObject);
        return this;
    }

    public Header getHeader() {
        if (this.i == null) {
            Header header = new Header(NpthBus.getApplicationContext());
            this.i = header;
            setHeader(header);
        }
        return this.i;
    }

    public static void putJson(JSONObject jSONObject, Map<? extends String, ? extends String> map) {
        if (map != null) {
            try {
                for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void putErr(JSONObject jSONObject, Throwable th) {
        try {
            if (jSONObject.opt("npth_err_info") != null) {
                for (int i = 0; i < 5; i++) {
                    if (jSONObject.opt("npth_err_info" + i) == null) {
                        jSONObject.put("npth_err_info" + i, ae.getExceptionStack(th));
                    }
                }
                return;
            }
            jSONObject.put("npth_err_info", ae.getExceptionStack(th));
        } catch (Throwable unused) {
        }
    }

    public b setAppStartTime(long j) {
        return setAppStartTime(j, 0L);
    }

    public b setAppStartTime(long j, long j2) {
        try {
            put("app_start_time", Long.valueOf(j));
            if (j2 != 0) {
                put(APP_START_UP_TIME, Long.valueOf(j2));
            }
            put(APP_START_TIME_READABLE, new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return this;
    }

    public b setSessionId(String str) {
        if (!TextUtils.isEmpty(str)) {
            put("session_id", str);
        }
        return this;
    }

    public b setActivityTrace(com.bytedance.crash.runtime.assembly.a aVar) {
        put(ACTIVITY_TRACE, aVar.getActivityTrace());
        a(ACTIVITY_TRACK, aVar.getActivityLife());
        return this;
    }

    public b setPluginInfo(ICommonParams iCommonParams) {
        JSONArray jSONArray;
        boolean miraInited = com.bytedance.crash.mira.c.miraInited();
        q.jsonPutWithCatch(this.h, MIRA_INIT, Boolean.valueOf(miraInited));
        if (miraInited) {
            jSONArray = com.bytedance.crash.mira.c.getPluginInfo();
            if (jSONArray == null) {
                try {
                    Map<String, Integer> pluginInfo = iCommonParams.getPluginInfo();
                    if (pluginInfo != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        try {
                            for (Map.Entry<String, Integer> entry : pluginInfo.entrySet()) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("package_name", entry.getKey());
                                jSONObject.put("version_code", entry.getValue());
                                jSONArray2.put(jSONObject);
                            }
                            jSONArray = jSONArray2;
                        } catch (Throwable th) {
                            th = th;
                            jSONArray = jSONArray2;
                            try {
                                this.h.put(com.bytedance.crash.runtime.assembly.b.INTERFACE_ERR_INFO + ae.getExceptionStack(th), 0);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } else {
            jSONArray = null;
        }
        q.jsonPutWithCatch(this.h, PLUGIN_INFO, jSONArray);
        return this;
    }

    public b setSdkInfo(Map<Integer, String> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Integer num : map.keySet()) {
                q.jsonPutWithCatch(jSONObject, String.valueOf(num), map.get(num));
            }
            q.jsonPutWithCatch(this.h, f1887b, jSONObject);
        }
        return this;
    }

    public b setMiniAppInfo(int i, String str) {
        q.jsonPutWithCatch(this.h, MINI_APP_ID, Integer.valueOf(i));
        q.jsonPutWithCatch(this.h, f1888c, str);
        return this;
    }

    public b setPatchInfo(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null || list.isEmpty()) {
            put(PATCH_INFO, jSONArray);
            return this;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        put(PATCH_INFO, jSONArray);
        return this;
    }

    public b setStorageInfo(JSONObject jSONObject) {
        setStorageInfo(this.h, jSONObject);
        return this;
    }

    public static void setStorageInfo(JSONObject jSONObject, JSONObject jSONObject2) {
        q.jsonPutWithCatch(jSONObject, STORAGE, jSONObject2);
        long optLong = jSONObject2.optLong(af.INNER_FREE);
        long optLong2 = jSONObject2.optLong(af.SDCARD_FREE);
        long optLong3 = jSONObject2.optLong(af.INNER_FREE_REAL);
        String a2 = a(optLong);
        String a3 = a(optLong2);
        String a4 = a(optLong3);
        putInJson(jSONObject, "filters", af.INNER_FREE, a2);
        putInJson(jSONObject, "filters", af.INNER_FREE_REAL, a4);
        putInJson(jSONObject, "filters", af.SDCARD_FREE, a3);
    }

    public b addCustomLong(String str, List<String> list) {
        if (list == null) {
            return this;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        a(str, jSONArray);
        return this;
    }

    private b a(String str, JSONArray jSONArray) {
        JSONObject optJSONObject = getJson().optJSONObject(CUSTOM_LONG);
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            put(CUSTOM_LONG, optJSONObject);
        }
        q.jsonPutWithCatch(optJSONObject, str, jSONArray);
        return this;
    }

    public b setFilters(Map<? extends String, ? extends String> map) {
        if (map != null) {
            JSONObject a2 = a("filters");
            try {
                try {
                    for (Map.Entry<? extends String, ? extends String> entry : map.entrySet()) {
                        q.jsonPutWithCatch(a2, entry.getKey(), entry.getValue());
                    }
                } catch (Throwable unused) {
                    for (Map.Entry<? extends String, ? extends String> entry2 : map.entrySet()) {
                        q.jsonPutWithCatch(a2, entry2.getKey(), entry2.getValue());
                    }
                }
            } catch (Throwable unused2) {
            }
            put("filters", a2);
        }
        return this;
    }

    private JSONObject a(String str) {
        JSONObject json;
        Object opt = getJson().opt("data");
        if (opt instanceof JSONArray) {
            json = ((JSONArray) opt).optJSONObject(0);
        } else {
            json = getJson();
        }
        if (json == null) {
            return new JSONObject();
        }
        JSONObject optJSONObject = json.optJSONObject(str);
        if (optJSONObject != null) {
            return optJSONObject;
        }
        JSONObject jSONObject = new JSONObject();
        put(str, jSONObject);
        return jSONObject;
    }

    public JSONObject getDataJson() {
        Object opt = getJson().opt("data");
        if (opt instanceof JSONArray) {
            return ((JSONArray) opt).optJSONObject(0);
        }
        return getJson();
    }

    public b addFilter(String str, String str2) {
        putInJson(getDataJson(), "filters", str, str2);
        return this;
    }

    public b addFeature(String str, String str2) {
        putInJson(getJson(), FEATURES_STR, str, str2);
        return this;
    }

    public b addFeature(String str, float f2) {
        putInJson(getJson(), FEATURES_NUM, str, f2);
        return this;
    }

    public b addFeature(String str, long j) {
        putInJson(getJson(), FEATURES_NUM, str, j);
        return this;
    }

    public b addCustom(String str, String str2) {
        putInJson(getDataJson(), "custom", str, str2);
        return this;
    }

    public b addAnrTimestamp(String str, String str2) {
        putInJson(getJson(), ANR_TIMESTAMP, str, str2);
        return this;
    }

    public b addAnrTimestamp(String str, long j) {
        putInJson(getJson(), ANR_TIMESTAMP, str, j);
        return this;
    }

    public static void putInJson(JSONObject jSONObject, String str, String str2, Object obj) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            q.jsonPutWithCatch(jSONObject, str, optJSONObject);
        }
        q.jsonPutWithCatch(optJSONObject, str2, obj);
    }

    public static void putInJson(JSONObject jSONObject, String str, String str2, float f2) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
                jSONObject.put(str, optJSONObject);
            } catch (Throwable unused) {
                return;
            }
        }
        optJSONObject.put(str2, f2);
    }

    public static void putInJson(JSONObject jSONObject, String str, String str2, long j) {
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
                jSONObject.put(str, optJSONObject);
            } catch (Throwable unused) {
                return;
            }
        }
        optJSONObject.put(str2, j);
    }

    public void expandCustom(JSONObject jSONObject) {
        combineJson(this.h, jSONObject);
    }

    public static void combineJson(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt == null) {
                    jSONObject.put(next, jSONObject2.opt(next));
                } else if (opt instanceof JSONObject) {
                    combineJson(jSONObject.getJSONObject(next), jSONObject2.getJSONObject(next));
                } else if (opt instanceof JSONArray) {
                    JSONArray optJSONArray = jSONObject2.optJSONArray(next);
                    if (optJSONArray != null) {
                        JSONArray jSONArray = (JSONArray) opt;
                        if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (optJSONArray.opt(0) instanceof JSONObject)) {
                            combineJson(jSONArray.getJSONObject(0), optJSONArray.getJSONObject(0));
                        } else {
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                jSONArray.put(optJSONArray.get(i));
                            }
                        }
                    }
                } else {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            }
        } catch (JSONException unused) {
        }
    }

    public void put(String str, Object obj) {
        q.jsonPutWithCatch(this.h, str, obj);
    }
}
