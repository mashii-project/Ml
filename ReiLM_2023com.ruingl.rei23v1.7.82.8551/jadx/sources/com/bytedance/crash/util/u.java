package com.bytedance.crash.util;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.librarian.c;
import java.io.File;
import java.net.URL;

/* compiled from: LogPath.java */
/* loaded from: classes.dex */
public class u {
    public static final String COMMON_MAPS_SIZE_FILE = "maps_size.txt";
    public static final String CORE_DUMP_LOG_DIR = "asdawd";
    public static final String CRASH_ALOG_TEMP = ".atmp";
    public static final int CRASH_COMMAND_FORCE_APM = 0;
    public static final String CRASH_EXTERNAL_FILES = "external_files";
    public static final String CRASH_LOCK_FILE = "lock";
    public static final String CRASH_LOGCAT_FILE = "logcat.txt";
    public static final String CRASH_LOGERR_FILE = "logerr.txt";
    public static final String CRASH_LOG_EVENT_STACK = "logEventStack";
    public static final String CRASH_LOG_ZIP = "logZip";
    public static final String CURRENT_CRASH_TIMES = "current.times";
    public static final String NATIVE_CRASH_ABORTMSG_FILE = "abortmsg.txt";
    public static final String NATIVE_CRASH_CALLBACK_FILE = "callback.json";
    public static final String NATIVE_CRASH_DUMP_FILE = "dump.zip";
    public static final String NATIVE_CRASH_FDS_FILE = "fds.txt";
    public static final String NATIVE_CRASH_FLOG_FILE = "flog.txt";
    public static final String NATIVE_CRASH_FUNNEL_FILE = "flog.txt";
    public static final String NATIVE_CRASH_HEADER_FILE = "header.bin";
    public static final String NATIVE_CRASH_JAVASTACK_FILE = "javastack.txt";
    public static final String NATIVE_CRASH_KEY_INFO_FILE = "pthread_key_info.txt";
    public static final String NATIVE_CRASH_KEY_MAP_FILE = "pthread_key_map.txt";
    public static final String NATIVE_CRASH_MALLOC_INFO_FILE = "malloc.txt";
    public static final String NATIVE_CRASH_MAPS_FILE = "maps.txt";
    public static final String NATIVE_CRASH_MEMINFO_FILE = "meminfo.txt";
    public static final String NATIVE_CRASH_NET_TCP = "net_tcp.txt";
    public static final String NATIVE_CRASH_NET_TCP6 = "net_tcp6.txt";
    public static final String NATIVE_CRASH_NET_UDP = "net_udp.txt";
    public static final String NATIVE_CRASH_NET_UDP6 = "net_udp6.txt";
    public static final String NATIVE_CRASH_THREADS_FILE = "threads.txt";
    public static final String NATIVE_CRASH_TOMBSTONE_FILE = "tombstone.txt";
    public static final String NATIVE_CRASH_UPLOAD_FILE = "upload.json";
    public static final String NATIVE_ENVINFO_FILE = "envinfo.txt";
    public static final String VIEW_TREE_FILE = "viewTree.txt";

    /* renamed from: a, reason: collision with root package name */
    private static final String f2257a = "issueCrashTimes";

    /* renamed from: c, reason: collision with root package name */
    private static final String f2259c = "npth/NativeHeapTracker";
    private static final String d = "FDLeakDetector";
    public static final String f = "drop";

    /* renamed from: g, reason: collision with root package name */
    private static final String f2260g = ".npth";
    private static final String h = "anr_";
    private static final String i = "alog_%s.npth";
    private static final String j = "ensure_%s";
    private static final String k = "asan_report.";
    private static String l;
    private static File m;
    private static File n;
    private static File o;
    private static File p;
    private static File q;
    private static File r;
    public static final String TMP_LOGERR_PATH = com.bytedance.crash.constants.a.f1873a + "/tmp/logerr.txt";
    public static final String NPTH_CONFIG_LOG_DIR = com.bytedance.crash.constants.a.f1873a + "/configCrash/";

    /* renamed from: b, reason: collision with root package name */
    private static final String f2258b = com.bytedance.crash.constants.a.f1873a + "/tmpFiles";
    private static final String e = com.bytedance.crash.constants.a.f1873a + "/GwpReport";
    private static final String s = com.bytedance.crash.constants.a.f1873a + "/configCrash/";

    private u() {
    }

    public static File getJavaCrashLogPath(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.JAVA_CRASH_LOG_DIR);
    }

    public static File getNativeHeapTrackerPath(Context context) {
        return new File(getRootDirectory(context), f2259c);
    }

    public static File getFDLeakDetectorPath(Context context) {
        return new File(getRootDirectory(context), d);
    }

    public static File getGwpAsanLogPath(Context context) {
        if (context == null) {
            context = NpthBus.getApplicationContext();
        }
        return new File(getRootDirectory(context), e);
    }

    public static File getSimpleCrashPath(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.SIMPLE_CRASH_LOG_DIR);
    }

    public static File getRuntimeContextDirectory(Context context) {
        String rootDirectory = getRootDirectory(context);
        StringBuilder sb = new StringBuilder();
        sb.append(com.bytedance.crash.constants.a.RUNTIME_CONTEXT_DIR);
        sb.append((b.isMainProcess(context) ? "main" : b.getCurProcessName(context)).replaceAll(":", "@"));
        return new File(rootDirectory, sb.toString());
    }

    public static File getAvailableCheckDirectory(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.AVAILABLE_CHECK_DIR);
    }

    public static File getRuntimeContextDirectory(Context context, String str) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.RUNTIME_CONTEXT_DIR + str.replaceAll(":", "@"));
    }

    public static File getNpthConfigDirectory(Context context) {
        return new File(getRootDirectory(context), NPTH_CONFIG_LOG_DIR);
    }

    public static File getMonitorLogPath(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.MONITOR_LOG_DIR);
    }

    public static File getAsanNativeCrashLogPath(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.ASAN_LOG_DIR);
    }

    public static File getAsanNativeCrashDirectory(Context context) {
        if (m == null) {
            if (context == null) {
                context = NpthBus.getApplicationContext();
            }
            m = new File(getRootDirectory(context), com.bytedance.crash.constants.a.ASAN_LOG_DIR);
        }
        return m;
    }

    public static File getNativeCrashDirectory(Context context) {
        if (n == null) {
            if (context == null) {
                context = NpthBus.getApplicationContext();
            }
            n = new File(getRootDirectory(context), com.bytedance.crash.constants.a.NATIVE_CRASH_LOG_DIR);
        }
        return n;
    }

    public static File getNativeCrashDirectory() {
        File file = n;
        return file == null ? getNativeCrashDirectory(NpthBus.getApplicationContext()) : file;
    }

    public static String getNativeCrashDirectoryPath(Context context) {
        return getRootDirectory(context) + c.a.SEPARATOR + com.bytedance.crash.constants.a.NATIVE_CRASH_LOG_DIR;
    }

    public static File a(Context context) {
        if (r == null) {
            if (context == null) {
                context = NpthBus.getApplicationContext();
            }
            r = new File(getRootDirectory(context), com.bytedance.crash.constants.a.f1874b);
        }
        return r;
    }

    public static String b(Context context) {
        return getRootDirectory(context) + c.a.SEPARATOR + com.bytedance.crash.constants.a.f1874b;
    }

    public static File getExternalFilePath(Context context) {
        if (o == null) {
            o = new File(getRootDirectory(context) + '/' + com.bytedance.crash.constants.a.EXTERNAL_FILE_LOG_DIR + '/' + NpthBus.getNativeUUID());
        }
        return o;
    }

    public static File getExternalFilePath(Context context, String str) {
        return new File(getRootDirectory(context) + '/' + com.bytedance.crash.constants.a.EXTERNAL_FILE_LOG_DIR + '/' + str);
    }

    public static File getExternalFileDir(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.EXTERNAL_FILE_LOG_DIR);
    }

    public static File getTmpFileDir(Context context) {
        return new File(getRootDirectory(context), f2258b);
    }

    public static File getCoreDumpDir(Context context) {
        if (p == null) {
            p = new File(getExternalFileDir(context), CORE_DUMP_LOG_DIR);
        }
        return p;
    }

    public static File getCoreDumpFile(String str) {
        return new File(getCoreDumpDir(NpthBus.getApplicationContext()), str);
    }

    public static File getCrashTimesDir(Context context) {
        return new File(getRootDirectory(context), f2257a);
    }

    public static File getCurrentCrashTimesFile(Context context) {
        return new File(getRootDirectory(context) + '/' + f2257a + '/' + CURRENT_CRASH_TIMES);
    }

    public static File getALogCrashFilePath(Context context) {
        return new File(getRootDirectory(context), com.bytedance.crash.constants.a.ALOG_CRASH_LOG_DIR);
    }

    public static String createDartDir(String str) {
        return "dart_" + str;
    }

    public static String createGameDir(String str) {
        return "game_" + str;
    }

    private static String a() {
        return h + NpthBus.getUUID();
    }

    public static File getTraceFile() {
        if (q == null) {
            File file = new File(new File(getExternalFileDir(NpthBus.getApplicationContext()), a()), "trace");
            q = file;
            file.getParentFile().mkdirs();
        }
        return q;
    }

    public static String createALogCrashFileName() {
        return String.format(i, NpthBus.getUUID());
    }

    public static String createEnsureFileName() {
        return String.format(j, NpthBus.getUUID());
    }

    public static String getAsanLogFileName(String str) {
        return k + str;
    }

    public static File getNativeCrashSubfile(File file, String str) {
        return new File(file, file.getName() + str);
    }

    public static File getNativeCrashDumpFile(File file) {
        return new File(file, NATIVE_CRASH_DUMP_FILE);
    }

    public static File getNativeCrashFunnelFile(File file) {
        return new File(file, "flog.txt");
    }

    public static File getNativeCrashFlogFile(File file) {
        return new File(file, "flog.txt");
    }

    public static File getNativeCrashTombstoneFile(File file) {
        return new File(file, NATIVE_CRASH_TOMBSTONE_FILE);
    }

    public static File getNativeCrashHeaderFile(File file) {
        return new File(file, NATIVE_CRASH_HEADER_FILE);
    }

    public static File getNativeCrashMapsFile(File file) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), file.getName()), NATIVE_CRASH_MAPS_FILE);
    }

    public static File getMapsSizeFile() {
        return new File(getTmpFileDir(NpthBus.getApplicationContext()), COMMON_MAPS_SIZE_FILE);
    }

    public static File getNativeCrashCallbackFile(File file) {
        return new File(file, file.getName());
    }

    public static File getNativeCrashUploadFile(File file) {
        return new File(file, NATIVE_CRASH_UPLOAD_FILE);
    }

    public static File getNativeCrashJavastackFile(File file) {
        return new File(file, NATIVE_CRASH_JAVASTACK_FILE);
    }

    public static File getNativeCrashLogcatFile(File file) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), file.getName()), CRASH_LOGCAT_FILE);
    }

    public static File getNativeCrashFdsFile(File file) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), file.getName()), NATIVE_CRASH_FDS_FILE);
    }

    public static File getNativeCrashThreadsFile(File file) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), file.getName()), NATIVE_CRASH_THREADS_FILE);
    }

    public static File getNativeCrashMemInfoFile(File file) {
        return new File(file, NATIVE_CRASH_MEMINFO_FILE);
    }

    public static File getNativeCrashMallocInfoFile(File file) {
        return new File(file, NATIVE_CRASH_MALLOC_INFO_FILE);
    }

    public static File getNativeCrashFdsFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), NATIVE_CRASH_FDS_FILE);
    }

    public static File getNativeCrashThreadsFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), NATIVE_CRASH_THREADS_FILE);
    }

    public static File getNativeCrashMemInfoFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), NATIVE_CRASH_MEMINFO_FILE);
    }

    public static File getNativeCrashMallocInfoFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), NATIVE_CRASH_MALLOC_INFO_FILE);
    }

    public static File getNativeCrashThreadsLeakFile(File file) {
        return new File(file, "pthreads.txt");
    }

    public static File getNativeCrashThreadsRoutineFile(File file) {
        return new File(file, "rountines.txt");
    }

    public static File getNativeCrashThreadsLeakResultFile(File file) {
        return new File(file, "leakd_threads.txt");
    }

    public static File getNativeCrashThreadsLeakFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), "pthreads.txt");
    }

    public static File getNativeCrashThreadsRoutineFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), "rountines.txt");
    }

    public static File getNativeCrashThreadsLeakResultFile(String str) {
        return new File(getExternalFilePath(NpthBus.getApplicationContext(), str), "leakd_threads.txt");
    }

    public static File getNativeCrashAbortMsgFile(File file) {
        return new File(file, NATIVE_CRASH_ABORTMSG_FILE);
    }

    public static String getRootDirectory(Context context) {
        if (context == null) {
            y.e("LogPath", "getDirBeforeInit!");
            return "";
        }
        if (TextUtils.isEmpty(l)) {
            try {
                l = context.getFilesDir().getAbsolutePath();
            } catch (Exception e2) {
                l = "";
                e2.printStackTrace();
            }
        }
        return l;
    }

    public static void a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            y.w("deleteCrashLog:" + str);
            if (new URL(com.bytedance.crash.upload.g.getJavaUploadUrl()).getPath().equals(str)) {
                a(CrashType.JAVA);
                a(CrashType.ANR);
            } else if (new URL(com.bytedance.crash.upload.g.getLaunchUploadUrl()).getPath().equals(str)) {
                m.c(getGwpAsanLogPath(NpthBus.getApplicationContext()));
                a(CrashType.LAUNCH);
            } else if (new URL(com.bytedance.crash.upload.g.getNativeUploadUrl()).getPath().equals(str)) {
                m.c(getCoreDumpDir(NpthBus.getApplicationContext()));
                a(CrashType.NATIVE);
            }
        } catch (Throwable th) {
            y.e(th);
        }
    }

    public static void a(CrashType crashType) {
        File[] listFiles;
        if (crashType == CrashType.JAVA || crashType == CrashType.LAUNCH) {
            listFiles = getJavaCrashLogPath(NpthBus.getApplicationContext()).listFiles();
        } else if (crashType == CrashType.NATIVE) {
            listFiles = getNativeCrashDirectory(NpthBus.getApplicationContext()).listFiles();
        } else if (crashType != CrashType.ANR) {
            return;
        } else {
            listFiles = a(NpthBus.getApplicationContext()).listFiles();
        }
        if (listFiles == null || listFiles.length <= 0) {
            return;
        }
        for (File file : listFiles) {
            try {
                if (!file.isFile()) {
                    m.a(file.getAbsolutePath());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void c(Context context) {
        l = context.getExternalFilesDir("diggo").getAbsolutePath();
    }
}
