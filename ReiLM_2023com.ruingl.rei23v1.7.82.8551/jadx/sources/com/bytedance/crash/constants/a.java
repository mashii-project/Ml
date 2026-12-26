package com.bytedance.crash.constants;

import android.text.TextUtils;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.c;

/* compiled from: FilePath.java */
/* loaded from: classes.dex */
public class a {
    public static String CONFIG_CRASH = null;
    public static String CONFIG_DIR = null;
    public static String CONFIG_FILE = null;
    public static String CONFIG_INVALID = null;
    public static String HAS_SIGNAL_ANR = null;
    public static String NATIVE_ROOT = null;
    public static String OLD_CONFIG_FILE = null;
    public static String PROCESS_TRACK_PATH = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f1875c;
    public static String d;
    public static String e;

    /* renamed from: a, reason: collision with root package name */
    public static String f1873a = "npth";
    public static String RUNTIME_CONTEXT_DIR = f1873a + "/RuntimeContext/";
    public static String JAVA_CRASH_LOG_DIR = f1873a + "/CrashLogJava";
    public static String SIMPLE_CRASH_LOG_DIR = f1873a + "/CrashLogSimple";
    public static String NATIVE_CRASH_LOG_DIR = f1873a + "/CrashLogNative";

    /* renamed from: b, reason: collision with root package name */
    public static final String f1874b = f1873a + "/procanr";
    public static String EXTERNAL_FILE_LOG_DIR = f1873a + "/CrashCommonLog";
    public static String ALOG_CRASH_LOG_DIR = f1873a + "/alogCrash";
    public static String CRASH_TIMES_DIR = f1873a + "/issueCrashTimes";
    public static String AVAILABLE_CHECK_DIR = f1873a + "/availableCheck";
    public static String KILL_HISTORY_DIR = f1873a + "/killHistory";
    public static String MONITOR_LOG_DIR = f1873a + "/monitorLog";
    public static String ASAN_LOG_DIR = f1873a + "/asan";
    public static String CRASH_COMMAND_FOLDER = f1873a + "/crashCommand";
    public static String NPTH_LIB_DIR = c.a.SEPARATOR + f1873a + "/selflib/";

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(c.a.SEPARATOR);
        sb.append(f1873a);
        NATIVE_ROOT = sb.toString();
        PROCESS_TRACK_PATH = f1873a + "/ProcessTrack/";
        CONFIG_CRASH = f1873a + "/configCrash/configFile";
        f1875c = f1873a + "/configCrash/networkState";
        CONFIG_INVALID = f1873a + "/configCrash/configInvalid";
        CONFIG_FILE = f1873a + "/configCrash/configFile";
        d = f1873a + "/configCrash/configNative";
        OLD_CONFIG_FILE = f1873a + "/configCrash/oldConfigFile";
        CONFIG_DIR = f1873a + "/configCrash/";
        HAS_SIGNAL_ANR = f1873a + "/has_anr_signal_";
        e = f1873a + "/configCrash/keyEvents";
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f1873a = str;
        RUNTIME_CONTEXT_DIR = f1873a + "/RuntimeContext/";
        f1875c = f1873a + "/configCrash/networkState";
        JAVA_CRASH_LOG_DIR = f1873a + "/CrashLogJava";
        SIMPLE_CRASH_LOG_DIR = f1873a + "/CrashLogSimple";
        NATIVE_CRASH_LOG_DIR = f1873a + "/CrashLogNative";
        EXTERNAL_FILE_LOG_DIR = f1873a + "/CrashCommonLog";
        ALOG_CRASH_LOG_DIR = f1873a + "/alogCrash";
        CRASH_TIMES_DIR = f1873a + "/issueCrashTimes";
        AVAILABLE_CHECK_DIR = f1873a + "/availableCheck";
        KILL_HISTORY_DIR = f1873a + "/killHistory";
        MONITOR_LOG_DIR = f1873a + "/monitorLog";
        ASAN_LOG_DIR = f1873a + "/asan";
        CRASH_COMMAND_FOLDER = f1873a + "/crashCommand";
        NPTH_LIB_DIR = c.a.SEPARATOR + f1873a + "/selflib/";
        StringBuilder sb = new StringBuilder();
        sb.append(c.a.SEPARATOR);
        sb.append(f1873a);
        NATIVE_ROOT = sb.toString();
        PROCESS_TRACK_PATH = f1873a + "/ProcessTrack/";
        CONFIG_CRASH = f1873a + "/configCrash/configFile";
        CONFIG_INVALID = f1873a + "/configCrash/configInvalid";
        CONFIG_FILE = f1873a + "/configCrash/configFile";
        d = f1873a + "/configCrash/configNative";
        OLD_CONFIG_FILE = f1873a + "/configCrash/oldConfigFile";
        CONFIG_DIR = f1873a + "/configCrash/";
        HAS_SIGNAL_ANR = f1873a + "/has_anr_signal_";
        e = f1873a + "/configCrash/keyEvents";
        y.i("setEngWorkPath:" + f1873a);
    }
}
