package com.bytedance.crash.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.IEncrypt;
import com.bytedance.crash.MonitorCrashHandler;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.util.x;
import com.bytedance.librarian.c;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public class ConfigManager {
    private static final long BLOCK_MONITOR_INTERVAL = 1000;
    private static final long BLOCK_MONITOR_MIN_INTERVAL = 10;
    private static final long LAUNCH_CRASH_INTERVAL = 8000;
    public static final String LOG_TYPE_ALL_STACK = "npth_enable_all_thread_stack";
    private static boolean sApmExists = true;
    private static IConfigManager sConfigManager;
    private boolean mBlockMonitorEnable;
    private long mDelayTime;
    private boolean mEnableCorefile;
    private boolean mEnsureWithLogcat;
    private boolean mIsDebugMode;
    private boolean mIsEngMode;
    private ThreadPoolExecutor mThreadPoolExecutor;
    private boolean reportErrorEnable = true;
    private String mNativeMemUrl = "";
    private String mCoreDumpUrl = "";
    private String mUploadCheckCoreDumpUrl = "";
    private String mJavaCrashUploadUrl = "";
    private String mLaunchCrashUploadUrl = "";
    private String mExceptionUploadUrl = "";
    private String mExceptionZipUploadUrl = "";
    private final String mEventUploadUrl = "";
    private String mNativeCrashUploadUrl = "";
    private String mAlogUploadUrl = "";
    private String mApmConfigUrl = "";
    private String mAsanReportUploadUrl = "";
    private final String mQuotaStateUrl = "/monitor/collect/quota_status";
    private long mLaunchCrashInterval = LAUNCH_CRASH_INTERVAL;
    private IEncrypt mEncryptImpl = new IEncrypt() { // from class: com.bytedance.crash.runtime.ConfigManager.1
        @Override // com.bytedance.crash.IEncrypt
        public byte[] encrypt(byte[] bArr) {
            return com.bytedance.crash.util.j.encrypt(bArr);
        }
    };
    private int mLogcatDumpCount = 512;
    private volatile long mAnrCheckInterval = 500;
    private int mLogcatLevel = 1;
    private final boolean mNativeCrashMiniDump = true;
    private boolean mEnsureEnable = true;
    private long mBlockMonitorInterval = 1000;

    public boolean isNativeCrashMiniDump() {
        return true;
    }

    public void setLaunchCrashUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mExceptionUploadUrl = str;
        int indexOf = str.indexOf("//");
        if (indexOf == -1) {
            this.mLaunchCrashUploadUrl = str.substring(0, str.indexOf(c.a.SEPARATOR) + 1) + "monitor/collect/c/exception/dump_collection";
            this.mExceptionZipUploadUrl = str.substring(0, str.indexOf(c.a.SEPARATOR) + 1) + "monitor/collect/c/custom_exception/zip";
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i = indexOf + 2;
        sb.append(str.substring(0, str.indexOf(c.a.SEPARATOR, i) + 1));
        sb.append("monitor/collect/c/exception/dump_collection");
        this.mLaunchCrashUploadUrl = sb.toString();
        this.mExceptionZipUploadUrl = str.substring(0, str.indexOf(c.a.SEPARATOR, i) + 1) + "monitor/collect/c/custom_exception/zip";
    }

    public void setNativeCrashUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mNativeCrashUploadUrl = str;
    }

    public void setDefaultAnrCheckInterval(long j) {
        this.mAnrCheckInterval = j;
    }

    public long getDefaultAnrCheckInterval() {
        return this.mAnrCheckInterval;
    }

    public void setAlogUploadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAlogUploadUrl = str;
    }

    public void setConfigGetUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mApmConfigUrl = str;
    }

    public void setBlockMonitorInterval(long j) {
        this.mBlockMonitorInterval = j;
    }

    public boolean isReportErrorEnable() {
        return this.reportErrorEnable;
    }

    public void setReportErrorEnable(boolean z) {
        this.reportErrorEnable = z;
    }

    public String getApmConfigUrl() {
        if (!TextUtils.isEmpty(this.mApmConfigUrl)) {
            return this.mApmConfigUrl;
        }
        return a.l + com.bytedance.framwork.core.sdkmonitor.h.SETTING_V3_PATH;
    }

    private String getUrlSuffix() {
        if (MonitorCrashHandler.getAppCrash() == null) {
            return "";
        }
        return "?aid=" + MonitorCrashHandler.getAppCrash().config().mAid + "&device_id=" + NpthBus.getSettingManager().getDeviceId();
    }

    public String getNativeCrashUploadUrl() {
        if (!TextUtils.isEmpty(this.mNativeCrashUploadUrl)) {
            return this.mNativeCrashUploadUrl;
        }
        return a.l + "/monitor/collect/c/native_bin_crash";
    }

    public String getLaunchCrashUploadUrl() {
        if (!TextUtils.isEmpty(this.mLaunchCrashUploadUrl)) {
            return this.mLaunchCrashUploadUrl;
        }
        return a.l + "/monitor/collect/c/exception/dump_collection";
    }

    public String getExceptionZipUploadUrl() {
        if (!TextUtils.isEmpty(this.mExceptionZipUploadUrl)) {
            return this.mExceptionZipUploadUrl;
        }
        return a.l + "/monitor/collect/c/custom_exception/zip";
    }

    public String getExceptionUploadUrl() {
        if (!TextUtils.isEmpty(this.mExceptionUploadUrl)) {
            return this.mExceptionUploadUrl;
        }
        return a.l + "/monitor/collect/c/exception";
    }

    public String getEventUploadUrl() {
        return a.l + com.bytedance.framwork.core.sdkmonitor.h.COLLECT_PATH;
    }

    public String getJavaCrashUploadUrl() {
        if (!TextUtils.isEmpty(this.mJavaCrashUploadUrl)) {
            return this.mJavaCrashUploadUrl;
        }
        return a.l + "/monitor/collect/c/crash";
    }

    public String getNativeMemUrl() {
        return a.l + "/monitor/collect/c/rapheal_file_collect";
    }

    public String getCoreDumpUrl() {
        return a.l + "/monitor/collect/c/core_dump_collect";
    }

    public String getUploadCheckCoreDumpUrl() {
        return a.l + "";
    }

    public String getAsanReportUploadUrl() {
        return a.l + "/monitor/collect/c/native_bin_crash";
    }

    public String getQuotaStateUrl() {
        return a.l + "/monitor/collect/quota_status";
    }

    public void setJavaCrashUploadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mJavaCrashUploadUrl = str;
    }

    public String getAlogUploadUrl() {
        if (!TextUtils.isEmpty(this.mAlogUploadUrl)) {
            return this.mAlogUploadUrl;
        }
        return a.l + com.bytedance.apm.constant.k.FILE_COLLECT_PATH;
    }

    public long getLaunchCrashInterval() {
        return this.mLaunchCrashInterval;
    }

    public void setLaunchCrashInterval(long j) {
        if (j > 0) {
            this.mLaunchCrashInterval = j;
        }
    }

    public int getLogcatDumpCount() {
        return this.mLogcatDumpCount;
    }

    public void setLogcatDumpCount(int i) {
        if (i > 0) {
            this.mLogcatDumpCount = i;
        }
    }

    public int getLogcatLevel() {
        return this.mLogcatLevel;
    }

    public void setLogcatLevel(int i) {
        if (i < 0 || i > 4) {
            return;
        }
        this.mLogcatLevel = i;
    }

    public Set<String> getFilterThreadSet() {
        return com.bytedance.crash.util.n.getFilterThreadSet();
    }

    public boolean isEnsureEnable() {
        return (b.isInited() && b.ensureEnable()) || this.mEnsureEnable;
    }

    public void setEnsureEnable(boolean z) {
        this.mEnsureEnable = z;
    }

    public boolean isEnsureWithLogcat() {
        return this.mEnsureWithLogcat;
    }

    public void setEnsureWithLogcat(boolean z) {
        this.mEnsureWithLogcat = z;
    }

    public long getBlockInterval() {
        return this.mBlockMonitorInterval;
    }

    public boolean isBlockMonitorEnable() {
        return this.mBlockMonitorEnable;
    }

    public void setBlockMonitorEnable(boolean z) {
        this.mBlockMonitorEnable = z;
    }

    public void setCurrentProcessName(String str) {
        com.bytedance.crash.util.b.setCurProcessName(str);
    }

    public IEncrypt getEncryptImpl() {
        return this.mEncryptImpl;
    }

    public void setEncryptImpl(IEncrypt iEncrypt) {
        if (iEncrypt != null) {
            this.mEncryptImpl = iEncrypt;
        }
    }

    public boolean isDebugMode() {
        return this.mIsDebugMode || com.bytedance.crash.entity.e.isBytest();
    }

    public void setDebugMode(boolean z) {
        this.mIsDebugMode = z;
    }

    public boolean isEngMode() {
        return this.mIsEngMode;
    }

    public boolean isEnableCorefile() {
        return this.mEnableCorefile;
    }

    public void setEngMode(Context context, boolean z, boolean z2, long j) {
        this.mIsEngMode = z;
        this.mEnableCorefile = z2;
        setDebugMode(z);
        if (z) {
            this.mDelayTime = j;
            NativeImpl.loadLibrary();
            NativeImpl.b(j);
            com.bytedance.crash.util.u.c(context);
        }
    }

    public long getDelayTime() {
        return this.mDelayTime;
    }

    public void setThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor) {
        this.mThreadPoolExecutor = threadPoolExecutor;
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.mThreadPoolExecutor;
    }

    public IConfigManager getApmConfigManager() {
        if (sApmExists && sConfigManager == null) {
            try {
                sConfigManager = (IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class);
            } catch (Throwable unused) {
                sApmExists = false;
            }
        }
        if (sApmExists) {
            return sConfigManager;
        }
        return null;
    }

    public boolean isCrashIgnored(final String str) {
        try {
            com.bytedance.crash.runtime.config.b bVar = new com.bytedance.crash.runtime.config.b() { // from class: com.bytedance.crash.runtime.ConfigManager.2
                @Override // com.bytedance.crash.runtime.config.b
                public Object getJavaInfo(String str2) {
                    if (str2.equals("md5")) {
                        return str;
                    }
                    return super.getJavaInfo(str2);
                }
            };
            if (com.bytedance.crash.runtime.config.c.configEnable("java_crash_ignore", bVar)) {
                return true;
            }
            if (!x.isNetworkAvailable(NpthBus.getApplicationContext())) {
                return false;
            }
            com.bytedance.crash.upload.a.updateWhenCrash();
            return com.bytedance.crash.runtime.config.c.configEnable("java_crash_ignore", bVar);
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean isApmExists() {
        return com.bytedance.crash.upload.a.isApmExists();
    }
}
