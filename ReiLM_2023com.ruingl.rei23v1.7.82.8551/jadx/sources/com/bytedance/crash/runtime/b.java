package com.bytedance.crash.runtime;

import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.util.y;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ApmConfig.java */
/* loaded from: classes.dex */
public class b {
    public static final String NPTH_SIMPLE_SETTING = "npth_simple_setting";

    /* renamed from: a, reason: collision with root package name */
    private static final String f2032a = "exception_modules";

    /* renamed from: b, reason: collision with root package name */
    private static final String f2033b = "npth";

    /* renamed from: c, reason: collision with root package name */
    private static final String f2034c = "exception";
    private static final String d = "enable_upload";
    private static final String e = "custom_event_settings";
    private static final ConcurrentLinkedQueue<a> f = new ConcurrentLinkedQueue<>();

    /* renamed from: g, reason: collision with root package name */
    private static boolean f2035g;

    /* compiled from: ApmConfig.java */
    /* loaded from: classes.dex */
    public interface a {
        void configFresh();

        void configInit();
    }

    public static JSONObject getAppConfig() {
        return com.bytedance.crash.runtime.config.a.getRawJson(NpthBus.getCommonParams().getAid());
    }

    public static boolean getLogTypeSwitch(String str) {
        com.bytedance.crash.runtime.config.a appConfig = com.bytedance.crash.runtime.config.a.getAppConfig();
        if (appConfig == null) {
            return false;
        }
        return appConfig.getLogTypeSwitch(str);
    }

    public static boolean getLogTypeSwitchToken(Object obj, String str) {
        com.bytedance.crash.runtime.config.a byToken = com.bytedance.crash.runtime.config.a.getByToken(obj);
        if (byToken == null) {
            return false;
        }
        return byToken.getLogTypeSwitch(str);
    }

    public static boolean getExceptionMessageSwitchToken(Object obj, String str) {
        com.bytedance.crash.runtime.config.a byToken = com.bytedance.crash.runtime.config.a.getByToken(obj);
        if (byToken == null) {
            return false;
        }
        return byToken.getExceptionMessageSampled(str);
    }

    public static boolean getServiceNameSwitchToken(Object obj, String str) {
        com.bytedance.crash.runtime.config.a byToken = com.bytedance.crash.runtime.config.a.getByToken(obj);
        if (byToken == null) {
            return false;
        }
        return byToken.getServiceNameSwitch(str);
    }

    public static void updateConfig(JSONArray jSONArray, boolean z) {
        if (jSONArray == null) {
            return;
        }
        y.i("apmconfig", "fromnet " + z + " : " + jSONArray);
        String aid = NpthBus.getCommonParams().getAid();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                String next = optJSONObject.keys().next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                y.i("update config " + next + " : " + optJSONObject2);
                com.bytedance.crash.runtime.config.a.updateConfigWithAid(next, optJSONObject2);
                if (TextUtils.equals(aid, next)) {
                    onAppConfigUpdate();
                }
                com.bytedance.crash.upload.n.onUpdateAidConfig(next, z);
            } catch (Throwable unused) {
            }
        }
        if (z || com.bytedance.crash.upload.n.shouldUpdateInvalid()) {
            com.bytedance.crash.upload.n.afterUpdateConfig();
        }
    }

    public static JSONObject findConfigWithAid(JSONArray jSONArray, String str) {
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i).optJSONObject(str);
                if (optJSONObject != null) {
                    return optJSONObject;
                }
            }
        }
        return null;
    }

    public static boolean isInited() {
        return NpthCore.isInit() && getAppConfig() != null;
    }

    public static boolean ensureEnable() {
        return com.bytedance.crash.runtime.config.a.enableEnsure(NpthBus.getCommonParams().getAid());
    }

    public static String getNpthConfigFromRawConfig(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("exception_modules")) == null) {
            return null;
        }
        return optJSONObject.optString("npth");
    }

    public static void registerConfigRefreshListener(a aVar) {
        f.add(aVar);
        if (f2035g) {
            aVar.configInit();
            aVar.configFresh();
        }
    }

    public static void onAppConfigUpdate() {
        com.bytedance.crash.runtime.a.a(b(), c());
        Iterator<a> it = f.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!f2035g) {
                next.configInit();
            }
            next.configFresh();
        }
        f2035g = true;
    }

    public static boolean a() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_network_disaster") == 1;
    }

    public static String b() {
        return com.bytedance.crash.util.q.getStringFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "crash_upload_domain");
    }

    public static JSONArray c() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "crash_upload_domain_list");
    }

    public static int getSampleResult(String... strArr) {
        return com.bytedance.crash.util.q.getFromParent(getAppConfig(), -1, strArr);
    }

    public static int getIntResult(int i, String... strArr) {
        return com.bytedance.crash.util.q.getFromParent(getAppConfig(), i, strArr);
    }

    public static JSONArray getMaxUtmThreadIgnore() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "max_utm_thread_ignore");
    }

    public static int anrAtributeLongMessageTime(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "anr_atribute_long_message_time");
    }

    public static int anrAtributeLongLongMessageTime(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "anr_atribute_long_long_message_time");
    }

    public static boolean disableLooperMonitor() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_looper_monitor") == 1;
    }

    public static boolean enableAllThreadStackNative() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_all_thread_stack_native") == 1;
    }

    public static boolean enableAnrWithSystemTracesTxt() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "anr_with_traces_txt") == 1;
    }

    public static boolean enableUploadCrashCrash() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "upload_crash_crash") == 1;
    }

    public static boolean enableForceUploadApm() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "force_apm_crash") == 1;
    }

    public static boolean enableBackgroundKilledAnr() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_background_killed_anr") == 1;
    }

    public static boolean enableKilledAnr() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_killed_anr") == 1;
    }

    public static boolean enableAnrAllProcessTrace() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_anr_all_process_trace") == 1;
    }

    public static boolean disableCrashWithCustomFiles() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_crash_with_custom_files") == 1;
    }

    public static boolean enableUploadCoreDump() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "upload_core_dump") == 1;
    }

    public static int getCoreAndGwpAsanCheckTime(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "coredump_gwpasan_check_time");
    }

    public static boolean enableCoredump() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_coredump") == 1;
    }

    public static boolean enableGwpASAN() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_gwp_asan") == 1;
    }

    public static String getGwpHookMonitorPath() {
        return com.bytedance.crash.util.q.getStringFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "gwp_asan_monitor_path");
    }

    public static JSONArray getEnableDeviceBrandArray() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "enable_device_brand");
    }

    public static JSONArray getEnableApiLevelArray() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "enable_api_level");
    }

    public static JSONArray getGwpAsanInitParam() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "gwp_asan_set_init_param");
    }

    public static JSONArray getNativeCrashFeature() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "native_crash_feature");
    }

    public static int getDeleteConfigFile(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "npth_delete_config");
    }

    public static boolean enableHprofAllCrash() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_hprof_all_java_crash") == 1;
    }

    public static boolean disableForceAnrBlock() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_force_anr_block") == 1;
    }

    public static boolean enableNativeHeapTrack() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_native_heap_track") == 1;
    }

    public static boolean enablePthreadKeyMonitor() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_pthread_key_monitor") == 1;
    }

    public static boolean enableEnvMonitor() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_env_monitor") == 1;
    }

    public static boolean enableDebug() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_debug") == 1;
    }

    public static JSONArray g() {
        return com.bytedance.crash.util.q.getArrayFromParent(getAppConfig(), "custom_event_settings", NPTH_SIMPLE_SETTING, "native_heap_params");
    }

    public static int getMapsCollectInterval(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "maps_collect_interval");
    }

    public static boolean enableAnrDumpForJavaCrash() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_anr_dump_for_java_crash") == 1;
    }

    public static int getKillHistoryLimit(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "kill_history_limit");
    }

    public static int getExitReasonLimit(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "exit_reason_limit");
    }

    public static boolean disableKillHistory() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_kill_history") == 1;
    }

    public static boolean enableAllWorker() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_all_worker") == 1;
    }

    public static boolean disableKillHistoryData() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_kill_history_data") == 1;
    }

    public static boolean enableKillHistoryDataSub() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_kill_history_data_sub") == 1;
    }

    public static boolean enableKillHistoryErr() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_kill_history_err") == 1;
    }

    public static boolean disableKillHistorySubProcess() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_kill_history_subprocess") == 1;
    }

    public static boolean disableKillHistoryWithAlog() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "disable_kill_history_alog") == 1;
    }

    public static boolean enableNativeHeapMemInfo() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_native_heap_mem_info") == 1;
    }

    public static int getCrashInnerLimit(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "crash_inner_limit");
    }

    public static int getCrashFileSizeLimit(int i) {
        return getIntResult(i, "custom_event_settings", NPTH_SIMPLE_SETTING, "crash_file_size_limit");
    }

    public static boolean enableUploadForkCrash() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_upload_fork_crash") == 1;
    }

    public static boolean h() {
        return getSampleResult("custom_event_settings", NPTH_SIMPLE_SETTING, "enable_upload_custom_java_crash") == 1;
    }

    public static boolean enableJavaCrash(String str) {
        if (!e.isInited(str)) {
            com.bytedance.crash.upload.a.fetchSync();
        }
        return e.enableJavaCrash(str);
    }

    public static boolean enableLaunchCrash(String str) {
        if (!e.isInited(str)) {
            com.bytedance.crash.upload.a.fetchSync();
        }
        return e.enableLaunchCrash(str);
    }

    public static boolean enableANR(String str) {
        if (!e.isInited(str)) {
            com.bytedance.crash.upload.a.fetchSync();
        }
        return e.enableANR(str);
    }

    public static boolean enableNativeCrash(String str) {
        if (!e.isInited(str)) {
            com.bytedance.crash.upload.a.fetchSync();
        }
        return e.enableNativeCrash(str);
    }
}
