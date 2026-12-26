package com.ss.android.common.applog;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.apm.constant.r;
import com.bytedance.applog.monitor.c;
import com.bytedance.common.utility.d;
import com.bytedance.common.utility.l;
import com.bytedance.crash.Constants;
import com.facebook.internal.NativeProtocol;
import com.service.middleware.applog.b;
import com.ss.android.common.a;
import com.ss.android.common.applog.LogTrace;
import com.ss.android.common.applog.UserProfileHelper;
import com.ss.android.common.lib.AppLogNewUtils;
import com.ss.android.deviceregister.DeviceRegisterInitiator;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.c;
import com.ss.android.deviceregister.base.e;
import com.ss.android.deviceregister.n;
import com.ss.android.deviceregister.o;
import com.ss.android.deviceregister.utils.h;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes3.dex */
public class AppLog {
    private static final long ACTIVE_RETRY_TIME = 900000;
    public static final int ALIYUN_PUSH = 9;
    public static final int ALLOW_PUSH_SERVICE = 1;
    static final long BATCH_EVENT_INTERVAL_DEFAULT = 60000;
    static final String BLOCK_LIST_KEY = "blocklist";
    static final String BLOCK_LIST_V1 = "v1";
    static final String BLOCK_LIST_V3 = "v3";
    static final String CONTENT_TYPE = "application/octet-stream;tt-data=b";
    private static final int DENSITY_XHIGH = 320;
    static final String EVENT_TIMELY = "real_time_events";
    public static final String EVENT_V1_CATEGORY = "event_v1";
    private static final String FORBID_REPORT_PHONE_DETAIL_INFO = "forbid_report_phone_detail_info";
    public static final int GCM_PUSH = 5;
    public static final int GETUI_PUSH = 4;
    private static final int GLOBAL_EVENT_INDEX_INTERVAL = 1000;
    public static final int HW_PUSH = 7;
    private static final long INTERVAL_LOG_SETTING_DEFAULT = 21600;
    public static final int IXINTUI_PUSH = 3;
    static final String KEY_ACCESS = "access";
    public static final String KEY_ACTIVITES = "activites";
    public static final String KEY_AID = "aid";
    private static final String KEY_ALLOW_KEEP_ALIVE = "allow_keep_alive";
    private static final String KEY_ALLOW_OLD_IMAGE_SAMPLE = "allow_old_image_sample";
    private static final String KEY_ALLOW_PUSH_LIST = "allow_push_list";
    private static final String KEY_APP_LOG_CONFIG_LAST_CONFIG_TIME = "app_log_last_config_time";
    private static final String KEY_APP_LOG_CONFIG_LAST_CONFIG_VERSION = "app_log_last_config_version";
    static final String KEY_APP_VERSION = "app_version";
    static final String KEY_BATCH_EVENT_INTERVAL = "batch_event_interval";
    static final String KEY_BG_SESSION = "bg_session";
    public static final String KEY_CATEGORY = "category";
    static final String KEY_CHANNEL = "channel";
    public static final String KEY_CLIENTUDID = "clientudid";
    static final String KEY_CNT_FAILURE = "cnt_failure";
    static final String KEY_CNT_SUCCESS = "cnt_success";
    static final String KEY_CPU_ABI = "cpu_abi";
    static final String KEY_CRASH_SESSION_ID = "session_id";
    static final String KEY_CUSTOM = "custom";
    static final String KEY_DATA = "data";
    public static final String KEY_DATETIME = "datetime";
    static final String KEY_DEVICE_BRAND = "device_brand";
    public static final String KEY_DEVICE_ID = "device_id";
    static final String KEY_DEVICE_MANUFACTURER = "device_manufacturer";
    static final String KEY_DEVICE_MODEL = "device_model";
    private static final String KEY_DEVICE_REGISTER_THROTTLE = "device_register_throttle";
    private static final String KEY_DNS_REPORT_TIME = "dns_report_time";
    public static final String KEY_DURATION = "duration";
    private static final String KEY_ENABLE_EVENT_FILTER = "event_filter";
    public static final String KEY_ENCRYPT_RESP_IV = "iv";
    public static final String KEY_ENCRYPT_RESP_KEY = "key";
    static final String KEY_EVENT = "event";
    public static final String KEY_EVENT_INDEX = "tea_event_index";
    public static final String KEY_EVENT_UID_ENABLE = "uid_enable";
    static final String KEY_EVENT_V3 = "event_v3";
    public static final String KEY_EXT_JSON = "ext_json";
    public static final String KEY_EXT_VALUE = "ext_value";
    static final String KEY_FROM_SESSION = "from_session";
    static final String KEY_GEN_TIME = "_gen_time";
    private static final String KEY_GLOBAL_EVENT_INDEX_MATRIX = "key_global_event_index_matrix";
    static final String KEY_HEADER = "header";
    private static final String KEY_HP_STAT_SAMPLE = "hp_stat_sampling_ratio";
    private static final String KEY_HTTP_MONITOR_PORT = "http_monitor_port";
    private static final String KEY_IMAGE_ERROR_CODES = "image_error_codes";
    private static final String KEY_IMAGE_ERROR_REPORT = "image_error_report";
    private static final String KEY_IMAGE_SAMPLE = "image_sampling_ratio";
    public static final String KEY_INSTALL_ID = "install_id";
    static final String KEY_IS_BACKGROUND = "is_background";
    private static final long KEY_IS_RETRY_INTERVAL = 600000;
    static final String KEY_ITEM_IMPRESSION = "item_impression";
    public static final String KEY_LABEL = "label";
    private static final String KEY_LAST_ANR_TAG = "last_anr_tag";
    static final String KEY_LATEST_FORGROUND_SESSION_TIME = "latest_forground_session_time";
    static final String KEY_LAUNCH = "launch";
    public static final String KEY_LAUNCH_FROM = "launch_from";
    static final String KEY_LOCAL_TIME = "local_time";
    public static final String KEY_LOCAL_TIME_MS = "local_time_ms";
    static final String KEY_LOG_DATA = "log_data";
    private static final String KEY_LOG_SETTING_INTERVAL = "fetch_interval";
    static final String KEY_MAGIC_TAG = "magic_tag";
    static final String KEY_MANIFEST_VERSION_CODE = "manifest_version_code";
    static final String KEY_MCC_MNC = "mcc_mnc";
    static final String KEY_MESSAGE = "message";
    static final String KEY_MONITOR_SWITCH = "monitor_switch";
    static final String KEY_NETWORKTYPE = "networktype";
    public static final String KEY_NOT_REQUEST_SENDER = "not_request_sender";
    public static final String KEY_OPENUDID = "openudid";
    static final String KEY_OS = "os";
    static final String KEY_OS_API = "os_api";
    static final String KEY_OS_VERSION = "os_version";
    static final String KEY_PACKAGE = "package";
    static final String KEY_RELEASE_BUILD = "release_build";
    static final String KEY_ROM_VERSION = "rom_version";
    static final String KEY_SAMPLES = "samples";
    static final String KEY_SDK_VERSION = "sdk_version";
    private static final String KEY_SEND_ANR_LOG = "send_anr_log";
    private static final String KEY_SEND_LAUNCH_TIMELY = "send_launch_timely";
    private static final String KEY_SEND_POLICY = "send_policy";
    static final String KEY_SERVER_TIME = "server_time";
    public static final String KEY_SESSION_ID = "session_id";
    private static final String KEY_SESSION_INTERVAL = "session_interval";
    static final String KEY_SESSION_TYPE = "session_type";
    public static final String KEY_TAG = "tag";
    static final String KEY_TERMINATE = "terminate";
    static final String KEY_TIME = "time";
    static final String KEY_TIMESTAMP = "timestamp";
    static final String KEY_TIME_SYNC = "time_sync";
    static final String KEY_TO_SESSION = "to_session";
    static final String KEY_UPDATE_VERSION_CODE = "update_version_code";
    static final String KEY_URL = "url";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_USER_IS_AUTH = "user_is_auth";
    public static final String KEY_USER_IS_LOGIN = "user_is_login";
    public static final String KEY_USER_TYPE = "user_type";
    public static final String KEY_VALUE = "value";
    static final String KEY_VERSION_CODE = "version_code";
    static final int LIMIT_EVENT_SIZE = 50000;
    static final int LIMIT_LOG_SIZE = 950000;
    private static final long LOG_EXPIRE_TIME = 432000000;
    private static final int LOG_MAX_RETRY = 10;
    static final String MAGIC_TAG = "ss_app_log";
    private static final long MAX_BATCH_EVENT_INTERVAL = 300000;
    private static final int MAX_QUEUE_SIZE = 2000;
    public static final int MAX_UDID_LENGTH = 160;
    private static final long MIN_BATCH_EVENT_INTERVAL = 10000;
    public static final int MIN_UDID_LENGTH = 13;
    public static final int MI_PUSH = 1;
    public static final int MYSELF_PUSH = 2;
    public static final int MZ_PUSH = 8;
    public static final int NOT_ALLOW_PUSH_SERVICE = 0;
    public static final int SC_BIND_EXCEPTION = 7;
    public static final int SC_CLIENT_PROTOCOL_EXCEPTION = 19;
    public static final int SC_CONNECT_EXCEPTION = 8;
    public static final int SC_CONNECT_TIMEOUT = 2;
    public static final int SC_EACCES = 36;
    public static final int SC_EADDRINUSE = 17;
    public static final int SC_EADDRNOTAVAIL = 16;
    public static final int SC_ECONNREFUSED = 13;
    public static final int SC_ECONNRESET = 12;
    public static final int SC_EDQUOT = 34;
    public static final int SC_EHOSTUNREACH = 14;
    public static final int SC_EIO = 37;
    public static final int SC_ENETUNREACH = 15;
    public static final int SC_ENOENT = 33;
    public static final int SC_EROFS = 35;
    public static final int SC_FILE_TOO_LARGE = 20;
    public static final int SC_IO_EXCEPTION = 4;
    public static final int SC_JSON_EXCEPTION = 38;
    public static final int SC_NO_HTTP_RESPONSE = 18;
    public static final int SC_NO_REOUTE_TO_HOST = 9;
    public static final int SC_NO_SPACE = 32;
    public static final int SC_PORT_UNREACHABLE = 10;
    public static final int SC_RESET_BY_PEER = 6;
    public static final int SC_SECURITY_EXCEPTION = 39;
    public static final int SC_SOCKET_EXCEPTION = 5;
    public static final int SC_SOCKET_TIMEOUT = 3;
    public static final int SC_TOO_MANY_REDIRECT = 21;
    public static final int SC_UNKNOWN = 1;
    public static final int SC_UNKNOWN_CLIENT_ERROR = 31;
    public static final int SC_UNKNOWN_HOST = 11;
    private static final String SDK_VERSION = "2.15.0";
    private static final String SP_KEY_STATS_VALUE = "stats_value";
    static final String STATUS_OK = "success";
    private static final long STOP_EVENT_SEND_TIMELY_INTERVAL = 900000;
    public static final String THREAD_NAME_ACTIONREAPER = "ActionReaper";
    private static volatile boolean mCollectFreeSpace = false;
    private static volatile FreeSpaceCollector mFreeSpaceCollector = null;
    private static boolean mHasHandledCache = false;
    private static volatile long mLastGetAppConfigTime = 0;
    public static int mLaunchFrom = 0;
    private static volatile String sAbSDKVersion = null;
    private static volatile boolean sAbortPackMiscIfException = false;
    private static boolean sActiveOnce = false;
    private static volatile boolean sAdjustTerminate = false;
    private static boolean sAliyunPushInclude = true;
    private static boolean sAnonymous = false;
    private static a sAppContext = null;
    private static volatile boolean sChildMode = false;
    private static volatile long sConfigStartTime = 0;
    static ICustomInfo sCustomInfo = null;
    private static volatile boolean sEnableEventInTouristMode = true;
    private static volatile com.ss.android.common.applog.filter.a sEventFilter = null;
    private static volatile com.ss.android.common.applog.filter.a sEventFilterFromClient = null;
    private static volatile boolean sExtendCursorWindowIfOverflow = false;
    private static GlobalEventCallback sGlobalEventCallback = null;
    private static boolean sHasManualInvokeActiveUser = false;
    private static boolean sHwPushInclude = true;
    private static volatile IAbSdkVersion sIAbSdkVersion = null;
    private static volatile b sIHeaderCustomTimelyCallback = null;
    private static volatile boolean sIgnoreMigration = false;
    private static volatile boolean sInitGuard = false;
    private static volatile AppLog sInstance = null;
    private static volatile boolean sIsTouristMode = false;
    static String sLastCreateActivityName = null;
    static String sLastCreateActivityNameAndTime = null;
    static String sLastResumeActivityName = null;
    static String sLastResumeActivityNameAndTime = null;
    static volatile long sLogDbSizeLimit = 0;
    static ILogEncryptConfig sLogEncryptCfg = null;
    static volatile long sLogExpireTime = 432000000;
    static volatile int sLogRetryMaxCount = 10;
    private static boolean sMiPushInclude = true;
    private static boolean sMyPushInclude = true;
    private static boolean sMzPushInclude = true;
    private static int sRetryCount = -1;
    private static String sUserUniqueId = null;
    private static long sWaitDid = -1;
    private static UrlConfig urlConfig;
    ActivityRecord mActivityRecord;
    private final Context mContext;
    private long mGlobalEventIndexSavePoint;
    private final JSONObject mHeader;
    volatile boolean mInitOk;
    private int mLastConfigVersion;
    private final com.bytedance.common.utility.a mNetWorkMonitor;
    private LogSession mSession;
    private volatile long mStartWaitSendTimely;
    static final String KEY_APPKEY = "appkey";
    static final String KEY_DISPLAY_NAME = "display_name";
    static final String KEY_TIMEZONE = "timezone";
    static final String KEY_LANGUAGE = "language";
    static final String KEY_RESOLUTION = "resolution";
    static final String KEY_DISPLAY_DENSITY = "display_density";
    static final String KEY_DENSITY_DPI = "density_dpi";
    static final String KEY_CARRIER = "carrier";
    static final String KEY_SIG_HASH = "sig_hash";
    static final String KEY_PUSH_SDK = "push_sdk";
    static final String KEY_ROM = "rom";
    static final String KEY_APP_VERSION_MINOR = "app_version_minor";
    static final String KEY_APP_TRACK = "app_track";
    public static final String KEY_AB_SDK_VERSION = "ab_sdk_version";
    public static final String KEY_USER_UNIQUE_ID = "user_unique_id";
    private static final String KEY_PLATFORM = "platform";
    private static final String KEY_HARMONY_OS_API = "harmony_os_api";
    private static final String KEY_HARMONY_OS_VERSION = "harmony_os_version";
    private static final String KEY_HARMONY_RELEASE_TYPE = "harmony_release_type";
    public static final String[] BASE_HEADER_KEYS = {KEY_APPKEY, "openudid", "sdk_version", "package", "channel", KEY_DISPLAY_NAME, "app_version", "version_code", KEY_TIMEZONE, "access", "os", "os_version", "os_api", "device_model", "device_brand", "device_manufacturer", KEY_LANGUAGE, KEY_RESOLUTION, KEY_DISPLAY_DENSITY, KEY_DENSITY_DPI, KEY_CARRIER, "mcc_mnc", "clientudid", "install_id", "device_id", KEY_SIG_HASH, "aid", KEY_PUSH_SDK, KEY_ROM, "release_build", "update_version_code", "manifest_version_code", KEY_APP_VERSION_MINOR, "cpu_abi", KEY_APP_TRACK, "not_request_sender", "rom_version", "region", e.KEY_TIMEZONE_NAME, e.KEY_TIMEZONE_OFFSET, e.KEY_SIM_REGION, "custom", "google_aid", "app_language", "app_region", KEY_AB_SDK_VERSION, KEY_USER_UNIQUE_ID, KEY_PLATFORM, KEY_HARMONY_OS_API, KEY_HARMONY_OS_VERSION, KEY_HARMONY_RELEASE_TYPE, e.KEY_CDID};
    static final SimpleDateFormat sDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private static final Object sLock = new Object();
    static volatile boolean sStopped = false;
    static AtomicLong sUserId = new AtomicLong();
    static volatile long sUserIdFromResp = 0;
    static volatile int sUserTypeFromResp = 0;
    static volatile int sUserIsLoginFromResp = 0;
    static volatile int sUserIsAuthFromResp = 0;
    static String sSessionKey = "";
    static final List<ILogSessionHook> sSessionHookList = new ArrayList(2);
    static String sRomInfo = null;
    private static volatile JSONObject sHeaderCopy = null;
    private static volatile int sEventFilterEnable = 0;
    private static boolean sInitWithActivity = false;
    static int sAppCount = 0;
    private static final ConcurrentHashMap<String, String> sLogHttpHeader = new ConcurrentHashMap<>();
    private static final Bundle sCustomBundle = new Bundle();
    private static final Object sLogConfigLock = new Object();
    private static final ThreadLocal<Boolean> sIsConfigThread = new ThreadLocal<>();
    private static WeakReference<ConfigUpdateListener> sConfigUpdateListener = null;
    private static volatile boolean sHasLoadDid = false;
    private static volatile boolean sPendingActiveUser = false;
    private static boolean sIsNotRequestSender = false;
    private static long sFetchActiveTime = 0;
    private static long sBatchEventInterval = -1;
    private static volatile boolean sInterceptLogSetting = false;
    static volatile boolean sInterceptAppLog = false;
    private static volatile boolean sEnableEventUserId = false;
    private boolean mForbidReportPhoneDetailInfo = false;
    private boolean mHasUpdateConfig = false;
    private int mVersionCode = 1;
    final LinkedList<ActionQueueItem> mQueue = new LinkedList<>();
    final LinkedList<LogQueueItem> mLogQueue = new LinkedList<>();
    volatile LogReaper mLogReaper = null;
    private long mActivityTime = 0;
    private boolean mSetupOk = false;
    private boolean mHasSetup = false;
    private boolean mHasTryResendConfig = false;
    private final HashSet<Integer> mAllowPushSet = new HashSet<>();
    private String mAllowPushListJsonStr = "";
    private volatile boolean mAllowOldImageSample = false;
    private final AtomicBoolean mStopFlag = new AtomicBoolean();
    private long mSessionInterval = 30000;
    private long mBatchEventInterval = 60000;
    private volatile long mLogSettingInterval = 21600000;
    private int mSendLaunchTimely = 1;
    private int mHttpMonitorPort = 0;
    private JSONObject mTimeSync = null;
    private Random mRandom = new Random();
    private AtomicInteger mImageSuccessCount = new AtomicInteger();
    private AtomicInteger mImageFailureCount = new AtomicInteger();
    private LinkedList<ImageSample> mSamples = new LinkedList<>();
    private long mHeartbeatTime = System.currentTimeMillis();
    private volatile long mUpdateConfigTime = 0;
    private volatile long mTryUpdateConfigTime = 0;
    private volatile boolean mLoadingOnlineConfig = false;
    private final ConcurrentHashMap<String, String> mBlockV1 = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> mBlockV3 = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> mEventTimely = new ConcurrentHashMap<>();
    private final AtomicLong mGlobalEventIndexMatrix = new AtomicLong();
    private final AtomicLong mGlobalEventIndexMatrixV1 = new AtomicLong();

    /* loaded from: classes3.dex */
    public interface ConfigUpdateListener {
        void onConfigUpdate();

        void onRemoteConfigUpdate(boolean z);
    }

    /* loaded from: classes3.dex */
    public interface ConfigUpdateListenerEnhanced extends ConfigUpdateListener {
        void handleConfigUpdate(JSONObject jSONObject);
    }

    /* loaded from: classes3.dex */
    public interface FreeSpaceCollector {
        JSONObject getFreeSpace();
    }

    /* loaded from: classes3.dex */
    public interface IAbSdkVersion {
        String getAbSdkVersion(String str);
    }

    /* loaded from: classes3.dex */
    public interface ICustomInfo extends c {
        JSONObject getUserDefineInfo();
    }

    /* loaded from: classes3.dex */
    public interface ILogEncryptConfig {
        boolean getEncryptSwitch();

        boolean getEventV3Switch();

        boolean getRecoverySwitch();
    }

    /* loaded from: classes3.dex */
    public interface ILogSessionHook {
        void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject);

        void onLogSessionStart(long j);

        void onLogSessionTerminate(long j, String str, JSONObject jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean checkValidInterval(long j) {
        return j >= MIN_BATCH_EVENT_INTERVAL && j <= 300000;
    }

    public static boolean getDebugNetError() {
        return false;
    }

    public static void onNetConfigUpdate(JSONObject jSONObject, boolean z) {
    }

    public static void reportNetError(Throwable th, String str, String str2) {
    }

    public static void setWaitDid(long j) {
        sWaitDid = j;
    }

    public static void setRetryCount(int i) {
        sRetryCount = i;
        DeviceRegisterManager.setRetryCount(i);
    }

    public static long getWaitDid() {
        return sWaitDid;
    }

    public static int getRetryCount() {
        return sRetryCount;
    }

    public static void setAnonymous(boolean z) {
        if (sInitGuard) {
            throw new IllegalStateException("please call before init");
        }
        sAnonymous = z;
    }

    public static void setPreInstallChannelCallback(o oVar) {
        if (sInitGuard) {
            throw new IllegalStateException("please call before init");
        }
        DeviceRegisterManager.setPreInstallChannelCallback(oVar);
    }

    public static void registerLogRequestCallback(LogTrace.LogRequestTraceCallback logRequestTraceCallback) {
        LogTrace.registerLogRequestCallback(logRequestTraceCallback);
    }

    public static void setFakePackage(String str) {
        e.setFakePackage(str);
    }

    /* loaded from: classes3.dex */
    public static class ActivityRecord {
        public String mActivityClassName;
        public int mHashcode;

        public ActivityRecord(String str, int i) {
            this.mActivityClassName = str;
            this.mHashcode = i;
        }

        public ActivityRecord() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public enum ActionQueueType {
        PAGE_START(0),
        PAGE_END(1),
        EVENT(2),
        IMAGE_SAMPLE(3),
        CONFIG_UPDATE(4),
        API_SAMPLE(5),
        UA_UPDATE(6),
        SAVE_ANR_TAG(7),
        SAVE_DNS_REPORT(8),
        SAVE_MISC_LOG(9),
        DEVICE_ID_UPDATE(10),
        CUSTOMER_HEADER_UPDATE(11),
        UPDATE_GOOGLE_AID(12),
        UPDATE_APP_LANGUAGE_REGION(13),
        CLEAR_WHEN_SWITCH_CHILD_MODE(14),
        RESET_WHEN_SWITCH_CHILD_MODE(15),
        FLUSH_EVENT(16),
        UPDATE_USER_UNIQUE_ID(17);

        final int nativeInt;

        ActionQueueType(int i) {
            this.nativeInt = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class ActionQueueItem {
        public long arg;
        public CountDownLatch countDownLatch;
        public Object obj;
        public String strArg;
        public final ActionQueueType type;

        public ActionQueueItem(ActionQueueType actionQueueType) {
            this.type = actionQueueType;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class ImageSample {
        public final int networktype;
        public final long time;
        public final long timestamp;
        public final String url;

        public ImageSample(String str, int i, long j, long j2) {
            this.url = str;
            this.networktype = i;
            this.time = j;
            this.timestamp = j2;
        }
    }

    static String[] APPLOG_TIMELY_URL() {
        return urlConfig.mApplogTimelyUrl;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] APPLOG_URL() {
        return urlConfig.mApplogURL;
    }

    static String APPLOG_CONFIG_URL() {
        return urlConfig.mApplogSettingsUrl;
    }

    static String APPLOG_CONFIG_URL_FALLBACK() {
        return urlConfig.mApplogSettingsFallbackUrl;
    }

    static String[] ACTIVE_USER_URL() {
        return urlConfig.mAppActiveUrl;
    }

    static String USER_PROFILE_URL() {
        return urlConfig.mUserProfileUrl;
    }

    public static void setCollectFreeSpace(boolean z, FreeSpaceCollector freeSpaceCollector) {
        mCollectFreeSpace = z;
        mFreeSpaceCollector = freeSpaceCollector;
    }

    private static void setDeviceRegisterURL(String[] strArr) {
        DeviceRegisterManager.setDeviceRegisterURL(strArr);
    }

    public static void setDBNamme(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return;
        }
        DBHelper.setDBName(str);
    }

    public static void setSPName(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return;
        }
        com.ss.android.deviceregister.base.a.setSPName(str);
    }

    public static void setEncryptCountSPName(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return;
        }
        NetUtil.setEncryptSPName(str);
    }

    public static void addAppCount() {
        sAppCount++;
    }

    public static void setAppContext(a aVar) {
        sAppContext = aVar;
        DeviceRegisterManager.setAppContext(aVar);
    }

    public static void init(Context context, boolean z, UrlConfig urlConfig2) {
        if (urlConfig2 == null) {
            throw new IllegalArgumentException("urlConfig must not be null");
        }
        urlConfig = urlConfig2;
        setDeviceRegisterURL(urlConfig2.mDeviceRegisterUrl);
        sInitGuard = true;
        if (context instanceof Activity) {
            sInitWithActivity = true;
        }
        getInstance(context);
        if (!mHasHandledCache) {
            mHasHandledCache = true;
            AppLogCache.getCacheInstance().handleCacheEvent(context);
        }
        sHasManualInvokeActiveUser = !z;
        mLaunchFrom = 1;
        ApplogServiceImpl.isServicePrepared = true;
        ApplogServiceImpl.handleCachedData();
    }

    @Deprecated
    public static int getAllowPushService(int i) {
        AppLog appLog = sInstance;
        synchronized (sLock) {
            if (appLog != null) {
                return appLog.mAllowPushSet.contains(Integer.valueOf(i)) ? 1 : 0;
            }
            return 0;
        }
    }

    @Deprecated
    public static void setPushCustomValues(boolean z, boolean z2, boolean z3, boolean z4) {
        sMiPushInclude = z;
        sHwPushInclude = z2;
        sMzPushInclude = z3;
        sAliyunPushInclude = z4;
    }

    @Deprecated
    public static void setMyPushIncludeValues(boolean z) {
        sMyPushInclude = z;
    }

    @Deprecated
    public static void setAllowPushService(int i, int i2) {
        AppLog appLog = sInstance;
        if (appLog != null) {
            if (i2 == 1 || i2 == 0) {
                synchronized (sLock) {
                    if ((appLog.mAllowPushSet.contains(Integer.valueOf(i)) && i2 == 0) || (!appLog.mAllowPushSet.contains(Integer.valueOf(i)) && i2 == 1)) {
                        if (i2 == 1) {
                            appLog.mAllowPushSet.add(Integer.valueOf(i));
                        } else {
                            appLog.mAllowPushSet.remove(Integer.valueOf(i));
                        }
                        appLog.notifyConfigUpdate();
                    }
                }
            }
        }
    }

    public static void setHttpMonitorPort(int i) {
        AppLog appLog = sInstance;
        if (appLog != null) {
            synchronized (sLock) {
                if (appLog.mHttpMonitorPort != i) {
                    appLog.mHttpMonitorPort = i;
                    appLog.notifyConfigUpdate();
                }
            }
        }
    }

    public static void setAppTrack(JSONObject jSONObject) {
        AppLog appLog = sInstance;
        if (appLog != null) {
            synchronized (sLock) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = appLog.mHeader;
                    if (jSONObject2 != null) {
                        jSONObject2.put(KEY_APP_TRACK, jSONObject);
                    }
                    appLog.saveAppTrack(jSONObject.toString());
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void getSSIDs(Map<String, String> map) {
        AppLog appLog;
        synchronized (sLock) {
            appLog = !sStopped ? sInstance : null;
        }
        if (appLog == null) {
            return;
        }
        DeviceRegisterManager.getSSIDs(map);
        String valueOf = String.valueOf(sUserId.get());
        if (valueOf != null) {
            map.put("user_id", valueOf);
        }
    }

    @Deprecated
    public static void setCustomerHeader(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.size() <= 0) {
                    return;
                }
                AppLog appLog = sInstance;
                if (appLog != null) {
                    appLog.addCustomerHeader(bundle);
                } else {
                    Bundle bundle2 = sCustomBundle;
                    synchronized (bundle2) {
                        bundle2.putAll(bundle);
                    }
                }
                DeviceRegisterManager.addCustomerHeaser(bundle);
            } catch (Throwable unused) {
            }
        }
    }

    void addCustomerHeader(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bundle);
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.CUSTOMER_HEADER_UPDATE);
            actionQueueItem.obj = bundle2;
            enqueue(actionQueueItem);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Deprecated
    public static String getInstallId() {
        if (sInstance != null) {
            return DeviceRegisterManager.getInstallId();
        }
        return null;
    }

    @Deprecated
    public static void setSessionKey(String str) {
        sSessionKey = str;
    }

    @Deprecated
    public static String getSessionKey() {
        return sSessionKey;
    }

    public static int getAppId() {
        return e.getAppId();
    }

    public static String getUserId() {
        return String.valueOf(sUserId.get());
    }

    public static String getRomInfo() {
        return sRomInfo;
    }

    @Deprecated
    public static String getClientId() {
        if (sInstance != null) {
            return DeviceRegisterManager.getClientUDID();
        }
        return null;
    }

    @Deprecated
    public static String getServerDeviceId() {
        if (sInstance != null) {
            return DeviceRegisterManager.getDeviceId();
        }
        return null;
    }

    public static long getLastActiveTime() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            return appLog.doGetLastActivteTime();
        }
        return 0L;
    }

    static boolean isInForeground() {
        AppLog appLog = sInstance;
        return (appLog == null || Looper.myLooper() != Looper.getMainLooper() || appLog.mActivityRecord == null) ? false : true;
    }

    public static boolean isBadDeviceId(String str) {
        return NetUtil.isBadId(str);
    }

    public static int getHttpMonitorPort() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            return appLog.mHttpMonitorPort;
        }
        return 0;
    }

    public static String getVersion(Context context) {
        String versionName = sInstance != null ? e.getVersionName() : null;
        if (com.bytedance.common.utility.o.isEmpty(versionName) && context != null) {
            try {
                versionName = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception unused) {
            }
        }
        return versionName == null ? "" : versionName;
    }

    @Deprecated
    public static void setDefaultUserAgent(String str) {
        AppLog appLog = sInstance;
        if (appLog != null) {
            String userAgent = sInstance.getUserAgent();
            if (com.bytedance.common.utility.o.isEmpty(str) || str.equals(userAgent)) {
                return;
            }
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.UA_UPDATE);
            actionQueueItem.obj = str;
            appLog.enqueue(actionQueueItem);
        }
    }

    private String getUserAgent() {
        return e.getUserAgent(this.mContext);
    }

    public static void setUserId(long j) {
        sUserId.set(j);
        AppLog appLog = sInstance;
        if (appLog != null) {
            appLog.notifyConfigUpdate();
        }
    }

    @Deprecated
    public static void setGoogleAId(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return;
        }
        com.ss.android.c.setGoogleAID(str);
        AppLog appLog = sInstance;
        if (appLog != null) {
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.UPDATE_GOOGLE_AID);
            actionQueueItem.obj = str;
            appLog.enqueue(actionQueueItem);
        }
    }

    public static void setAppLanguageAndRegion(String str, String str2) {
        if (com.bytedance.common.utility.o.isEmpty(str) && com.bytedance.common.utility.o.isEmpty(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (!com.bytedance.common.utility.o.isEmpty(str)) {
            com.ss.android.c.setAppLanguage(str);
            try {
                jSONObject.put("app_language", str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (!com.bytedance.common.utility.o.isEmpty(str2)) {
            com.ss.android.c.setAppRegion(str2);
            try {
                jSONObject.put("app_region", str2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        AppLog appLog = sInstance;
        if (appLog != null) {
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.UPDATE_APP_LANGUAGE_REGION);
            actionQueueItem.obj = jSONObject;
            appLog.enqueue(actionQueueItem);
        }
    }

    public static void setAppId(int i) {
        DeviceRegisterManager.setAppId(i);
    }

    @Deprecated
    public static void setChannel(String str) {
        if (sInitGuard) {
            throw new IllegalStateException("please call before init");
        }
        DeviceRegisterManager.setChannel(str);
    }

    public static void setCustomVersion(String str) {
        DeviceRegisterManager.setCustomVersion(str);
    }

    public static String getCustomVersion() {
        return e.getCustomVersion();
    }

    public static void setReleaseBuild(String str) {
        e.setReleaseBuild(str);
    }

    @Deprecated
    public static void setSessionHook(ILogSessionHook iLogSessionHook) {
        addSessionHook(iLogSessionHook);
    }

    public static void addSessionHook(ILogSessionHook iLogSessionHook) {
        if (iLogSessionHook == null) {
            return;
        }
        List<ILogSessionHook> list = sSessionHookList;
        synchronized (list) {
            if (list.contains(iLogSessionHook)) {
                return;
            }
            list.add(iLogSessionHook);
        }
    }

    public static void removeSessionHook(ILogSessionHook iLogSessionHook) {
        if (iLogSessionHook == null) {
            return;
        }
        List<ILogSessionHook> list = sSessionHookList;
        synchronized (list) {
            list.remove(iLogSessionHook);
        }
    }

    public static void setLogEncryptConfig(ILogEncryptConfig iLogEncryptConfig) {
        sLogEncryptCfg = iLogEncryptConfig;
    }

    public static void setCustomInfo(ICustomInfo iCustomInfo) {
        sCustomInfo = iCustomInfo;
        DeviceRegisterManager.setCustomMonitor(iCustomInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getLogEncryptSwitch() {
        ILogEncryptConfig iLogEncryptConfig = sLogEncryptCfg;
        if (iLogEncryptConfig != null) {
            return iLogEncryptConfig.getEncryptSwitch();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getEventV3Switch() {
        ILogEncryptConfig iLogEncryptConfig = sLogEncryptCfg;
        if (iLogEncryptConfig != null) {
            return iLogEncryptConfig.getEventV3Switch();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getLogRecoverySwitch() {
        ILogEncryptConfig iLogEncryptConfig = sLogEncryptCfg;
        if (iLogEncryptConfig != null) {
            return iLogEncryptConfig.getRecoverySwitch();
        }
        return true;
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        AppLogMonitor.recordEvent(str, c.EnumC0066c.init);
        appendParamsToEvent(jSONObject);
        AppLog appLog = sInstance;
        if (appLog == null) {
            AppLogCache.getCacheInstance().cacheEvent(str, str2, str3, j, j2, z, jSONObject);
            com.ss.android.common.util.b.w("onEvent before init, event: " + str2);
            return;
        }
        if (com.bytedance.common.utility.o.isEmpty(str) || com.bytedance.common.utility.o.isEmpty(str2)) {
            LogTrace.notifyLogTrace(1, 0, null);
            AppLogMonitor.recordEvent(str, c.EnumC0066c.f_block);
        } else if (appLog != null) {
            appLog.onEvent(str, str2, str3, j, j2, z, jSONObject);
        }
    }

    public static String getCurrentSessionId() {
        if (sInstance == null || sInstance.mSession == null) {
            return null;
        }
        return sInstance.mSession.value;
    }

    private static void appendParamsToEvent(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.has(KEY_AB_SDK_VERSION) || TextUtils.isEmpty(sAbSDKVersion)) {
            return;
        }
        try {
            jSONObject.put(KEY_AB_SDK_VERSION, sAbSDKVersion);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        onEvent(context, str, str2, str3, j, j2, false, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z) {
        onEvent(context, str, str2, str3, j, j2, z, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, false, null);
    }

    public static void onEvent(Context context, String str, String str2) {
        onEvent(context, "event_v1", str, str2, 0L, 0L, false, null);
    }

    public static void onEvent(Context context, String str) {
        onEvent(context, "event_v1", str, null, 0L, 0L, false, null);
    }

    public static void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        AppLogMonitor.record(c.a.log_data, c.EnumC0066c.init);
        if (sStopped || com.bytedance.common.utility.o.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_block);
            return;
        }
        AppLog appLog = sInstance;
        if (appLog != null) {
            try {
                if (EventVerify.inst().isEnable()) {
                    jSONObject.put("log_type", str);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject);
                    EventVerify.inst().putEvent("log_data", jSONArray);
                }
            } catch (Exception unused) {
            }
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.SAVE_MISC_LOG);
            actionQueueItem.strArg = str;
            actionQueueItem.obj = jSONObject;
            appLog.enqueue(actionQueueItem);
            return;
        }
        AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_not_init);
    }

    @Deprecated
    public static void onImageSuccess() {
        AppLog appLog;
        if (sStopped || (appLog = sInstance) == null) {
            return;
        }
        appLog.incImageSuccessCount();
    }

    @Deprecated
    public static void onImageFailure() {
        AppLog appLog;
        if (sStopped || (appLog = sInstance) == null) {
            return;
        }
        appLog.incImageFailureCount();
    }

    @Deprecated
    public static void onImageFailure(String str, int i, int i2) {
        AppLog appLog;
        if (sStopped || (appLog = sInstance) == null || !appLog.mAllowOldImageSample) {
            return;
        }
        appLog.onEvent("image", "fail", str, i, i2, true, (JSONObject) null);
    }

    @Deprecated
    public static void onImageSample(String str, int i, long j) {
        AppLog appLog;
        if (sStopped || (appLog = sInstance) == null) {
            return;
        }
        appLog.doOnImageSample(str, i, j);
    }

    static void saveDnsReportTime(long j) {
        AppLog appLog = sInstance;
        if (j <= 0 || appLog == null) {
            return;
        }
        ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.SAVE_DNS_REPORT);
        actionQueueItem.arg = j;
        appLog.enqueue(actionQueueItem);
    }

    public static void setAliYunHanlder(IAliYunHandler iAliYunHandler) {
        NetUtil.setAliYunHanlder(iAliYunHandler);
    }

    public static void tryWaitDeviceInit() {
        DeviceRegisterManager.tryWaitDeviceIdInit();
    }

    public static int checkHttpRequestException(Throwable th, String[] strArr) {
        return NetUtil.checkHttpRequestException(th, strArr);
    }

    @Deprecated
    public static String addCommonParams(String str, boolean z) {
        return NetUtil.addCommonParams(str, z);
    }

    @Deprecated
    public static void appendCommonParams(StringBuilder sb, boolean z) {
        NetUtil.appendCommonParams(sb, z);
    }

    public static void onQuit() {
        synchronized (sLock) {
            if (sStopped) {
                return;
            }
            sStopped = true;
            if (sInstance != null) {
                sInstance.stop();
            }
        }
    }

    public static void onResume(Context context) {
        if (context instanceof Activity) {
            onResume(context, context.getClass().getName(), context.hashCode());
        }
        if (sHasManualInvokeActiveUser) {
            return;
        }
        activeUserInvokeInternal(context.getApplicationContext());
    }

    public static void onResume(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sLastResumeActivityName = str;
        sLastResumeActivityNameAndTime = sLastResumeActivityName + "(" + String.valueOf(System.currentTimeMillis()) + ")";
        ActivityRecord activityRecord = new ActivityRecord(str, i);
        AppLog appLog = getInstance(context);
        if (appLog != null) {
            appLog.onActivityResume(activityRecord);
        }
        DeviceRegisterManager.onResume();
    }

    public static void onPause(Context context) {
        if (context instanceof Activity) {
            onPause(context, context.getClass().getName(), context.hashCode());
        }
    }

    public static void onPause(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ActivityRecord activityRecord = new ActivityRecord(str, i);
        AppLog appLog = getInstance(context);
        if (appLog != null) {
            appLog.onActivityPause(activityRecord);
        }
        DeviceRegisterManager.onPause();
    }

    public static void onActivityCreate(Context context) {
        if (context instanceof Activity) {
            sLastCreateActivityName = context.getClass().getName();
            sLastCreateActivityNameAndTime = sLastCreateActivityName + "(" + String.valueOf(System.currentTimeMillis()) + ")";
        }
    }

    public static void onActivityCreate(String str) {
        sLastCreateActivityName = str;
        sLastCreateActivityNameAndTime = sLastCreateActivityName + "(" + String.valueOf(System.currentTimeMillis()) + ")";
    }

    public static AppLog getInstance(Context context) {
        synchronized (sLock) {
            if (sStopped) {
                return null;
            }
            if (sInstance == null) {
                sInstance = new AppLog(context);
                com.ss.android.common.util.b.d(" AppLog = " + sInstance.toString() + " pid = " + Process.myPid());
            }
            return sInstance;
        }
    }

    private boolean initHeader(JSONObject jSONObject, Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            if (sMiPushInclude) {
                jSONArray.put(1);
            }
            if (sMyPushInclude) {
                jSONArray.put(2);
            }
            if (sHwPushInclude) {
                jSONArray.put(7);
            }
            if (sMzPushInclude) {
                jSONArray.put(8);
            }
            if (sAliyunPushInclude) {
                jSONArray.put(9);
            }
            jSONObject.put(KEY_PUSH_SDK, jSONArray);
            String userUniqueId = getUserUniqueId();
            if (!TextUtils.isEmpty(userUniqueId)) {
                jSONObject.put(KEY_USER_UNIQUE_ID, userUniqueId);
            }
            loadHarmonyInfo(jSONObject);
        } catch (Exception unused) {
        }
        return e.getHeader(context, jSONObject, sChildMode);
    }

    private void loadHarmonyInfo(JSONObject jSONObject) {
        boolean isHarmonyUI = com.ss.android.deviceregister.utils.e.isHarmonyUI();
        try {
            jSONObject.put(KEY_PLATFORM, isHarmonyUI ? "Harmony" : Constants.ANDROID);
        } catch (JSONException e) {
            com.ss.android.common.util.b.e("loadHarmonyInfo ", e);
        }
        if (isHarmonyUI) {
            try {
                jSONObject.put(KEY_HARMONY_OS_API, h.get("hw_sc.build.os.apiversion"));
                jSONObject.put(KEY_HARMONY_OS_VERSION, h.get("hw_sc.build.platform.version"));
                jSONObject.put(KEY_HARMONY_RELEASE_TYPE, h.get("hw_sc.build.os.releasetype"));
            } catch (Throwable th) {
                com.ss.android.common.util.b.e("loadHarmonyInfo ", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String formatDate(long j) {
        return sDateFormat.format(new Date(j));
    }

    private void initDataFromSp(Context context) {
        loadSSIDs();
        loadGlobalEventIndex();
        this.mForbidReportPhoneDetailInfo = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).getInt(FORBID_REPORT_PHONE_DETAIL_INFO, 0) > 0;
    }

    private AppLog(Context context) {
        this.mInitOk = false;
        DeviceRegisterManager.setSDKVersion(SDK_VERSION);
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        DeviceRegisterManager.setContext(applicationContext);
        this.mHeader = new JSONObject();
        initDataFromSp(context);
        this.mInitOk = true;
        new ActionReaper().start();
        this.mNetWorkMonitor = new com.bytedance.common.utility.a(applicationContext);
    }

    void enqueue(ActionQueueItem actionQueueItem) {
        if (actionQueueItem == null) {
            return;
        }
        synchronized (this.mQueue) {
            if (sStopped) {
                monitorActionQueue(actionQueueItem, c.EnumC0066c.f_stop);
                return;
            }
            if (this.mQueue.size() >= 2000) {
                monitorActionQueue(this.mQueue.poll(), c.EnumC0066c.f_overflow);
            }
            this.mQueue.add(actionQueueItem);
            this.mQueue.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ss.android.common.applog.AppLog$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType;

        static {
            int[] iArr = new int[ActionQueueType.values().length];
            $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType = iArr;
            try {
                iArr[ActionQueueType.EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.PAGE_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.PAGE_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.SAVE_MISC_LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.IMAGE_SAMPLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.API_SAMPLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.CONFIG_UPDATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.UA_UPDATE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.SAVE_ANR_TAG.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.SAVE_DNS_REPORT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.CUSTOMER_HEADER_UPDATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.DEVICE_ID_UPDATE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.UPDATE_GOOGLE_AID.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.UPDATE_APP_LANGUAGE_REGION.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.CLEAR_WHEN_SWITCH_CHILD_MODE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.RESET_WHEN_SWITCH_CHILD_MODE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.FLUSH_EVENT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[ActionQueueType.UPDATE_USER_UNIQUE_ID.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private void monitorActionQueue(ActionQueueItem actionQueueItem, c.EnumC0066c enumC0066c) {
        LogEvent logEvent;
        if (actionQueueItem != null) {
            int i = AnonymousClass4.$SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[actionQueueItem.type.ordinal()];
            if (i == 1) {
                if (!(actionQueueItem.obj instanceof LogEvent) || (logEvent = (LogEvent) actionQueueItem.obj) == null) {
                    return;
                }
                AppLogMonitor.recordEvent(logEvent.category, enumC0066c);
                return;
            }
            if (i == 2) {
                AppLogMonitor.record(c.a.launch, enumC0066c);
            } else if (i == 3) {
                AppLogMonitor.record(c.a.terminate, enumC0066c);
            } else {
                if (i != 4) {
                    return;
                }
                AppLogMonitor.record(c.a.log_data, enumC0066c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enqueue(LogQueueItem logQueueItem) {
        if (logQueueItem == null) {
            return;
        }
        this.mHeartbeatTime = System.currentTimeMillis();
        synchronized (this.mLogQueue) {
            if (this.mLogQueue.size() >= 2000 && this.mLogQueue.poll() != null) {
                AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_log_overflow);
            }
            this.mLogQueue.add(logQueueItem);
            this.mLogQueue.notify();
        }
    }

    void sendHeartbeat() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mHeartbeatTime > 60000) {
            this.mHeartbeatTime = currentTimeMillis;
            synchronized (this.mLogQueue) {
                this.mLogQueue.notify();
            }
        }
    }

    void stop() {
        this.mNetWorkMonitor.onDestroy();
        synchronized (this.mQueue) {
            this.mQueue.clear();
            this.mQueue.notify();
        }
        this.mStopFlag.set(true);
        synchronized (this.mLogQueue) {
            this.mLogQueue.clear();
            this.mLogQueue.notifyAll();
        }
        DBHelper.closeDB();
    }

    void onEvent(String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject) {
        com.ss.android.common.applog.filter.a aVar;
        String str4;
        JSONObject jSONObject2 = jSONObject;
        if (!this.mInitOk) {
            LogTrace.notifyLogTrace(1, 3, null);
            AppLogMonitor.recordEvent(str, c.EnumC0066c.f_not_init);
            return;
        }
        try {
            if (getLogRecoverySwitch()) {
                if ("event_v3".equalsIgnoreCase(str)) {
                    ConcurrentHashMap<String, String> concurrentHashMap = this.mBlockV3;
                    if (concurrentHashMap != null && concurrentHashMap.size() > 0 && !com.bytedance.common.utility.o.isEmpty(str2) && this.mBlockV3.containsKey(str2)) {
                        LogTrace.notifyLogTrace(1, 2, null);
                        AppLogMonitor.recordEvent(str, c.EnumC0066c.f_filter);
                        return;
                    }
                } else {
                    ConcurrentHashMap<String, String> concurrentHashMap2 = this.mBlockV1;
                    if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                        if (com.bytedance.common.utility.o.isEmpty(str3)) {
                            str4 = str2;
                        } else {
                            str4 = str2 + str3;
                        }
                        if (this.mBlockV1.containsKey(str4)) {
                            com.ss.android.common.util.b.d("hit block event v1: " + str4);
                            LogTrace.notifyLogTrace(1, 2, null);
                            AppLogMonitor.recordEvent(str, c.EnumC0066c.f_filter);
                            return;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (sEventFilterEnable > 0 && "event_v3".equalsIgnoreCase(str) && (aVar = sEventFilter) != null && !aVar.filter(str2, jSONObject2)) {
            AppLogMonitor.recordEvent(str, c.EnumC0066c.f_filter);
            return;
        }
        com.ss.android.common.applog.filter.a aVar2 = sEventFilterFromClient;
        if (aVar2 != null && !aVar2.filter(str2, jSONObject2)) {
            return;
        }
        LogEvent logEvent = new LogEvent();
        logEvent.category = str;
        logEvent.tag = str2;
        logEvent.label = str3;
        logEvent.value = j;
        logEvent.ext_value = j2;
        l.b networkType = this.mNetWorkMonitor.getNetworkType();
        if (networkType != null) {
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            try {
                jSONObject2.put("nt", networkType.getValue());
            } catch (Exception unused2) {
            }
        }
        JSONObject jSONObject3 = jSONObject2;
        long j3 = sUserId.get();
        if (!sEnableEventUserId) {
            logEvent.user_id = j3;
        } else if (j3 > 0) {
            logEvent.user_is_login = 1;
            logEvent.user_is_auth = 1;
            logEvent.user_type = 12;
            logEvent.user_id = j3;
        } else if (sUserIsLoginFromResp == 0) {
            logEvent.user_is_login = sUserIsLoginFromResp;
            logEvent.user_is_auth = sUserIsAuthFromResp;
            logEvent.user_type = sUserTypeFromResp;
            logEvent.user_id = sUserIdFromResp;
        }
        if (jSONObject3 != null && jSONObject3.has(AppLogNewUtils.EVENT_RESERVED_FIELD_TIME_STAMP)) {
            try {
                logEvent.timestamp = jSONObject3.getLong(AppLogNewUtils.EVENT_RESERVED_FIELD_TIME_STAMP);
            } catch (Throwable th) {
                th.printStackTrace();
                logEvent.timestamp = System.currentTimeMillis();
            }
            jSONObject3.remove(AppLogNewUtils.EVENT_RESERVED_FIELD_TIME_STAMP);
        } else {
            logEvent.timestamp = System.currentTimeMillis();
        }
        if (jSONObject3 != null) {
            try {
                try {
                    logEvent.ext_json = jSONObject3.toString();
                } catch (ConcurrentModificationException unused3) {
                    logEvent.ext_json = jSONObject3.toString();
                }
            } catch (Throwable th2) {
                throw new RuntimeException("ext json exception tag: " + str2 + ", label: " + str3, th2);
            }
        }
        if (logEvent.ext_json != null && logEvent.ext_json.length() > 50000) {
            LogTrace.notifyLogTrace(5, 0, new Object[]{str, str2, str3, Integer.valueOf(logEvent.ext_json.length())});
            AppLogMonitor.recordEvent(str, c.EnumC0066c.f_log_size_limit);
        }
        logEvent.instant_only = z;
        logEvent.mHasTimelySend = false;
        try {
            if (EventVerify.inst().isEnable()) {
                EventVerify.inst().putEvent(str, str2, str3, j, j2, logEvent.user_id, logEvent.timestamp, jSONObject3);
            }
        } catch (Exception unused4) {
        }
        ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.EVENT);
        actionQueueItem.obj = logEvent;
        enqueue(actionQueueItem);
    }

    private long doGetLastActivteTime() {
        if (this.mActivityRecord != null) {
            return System.currentTimeMillis();
        }
        return this.mActivityTime;
    }

    void onActivityResume(ActivityRecord activityRecord) {
        if (!this.mInitOk || activityRecord == null) {
            return;
        }
        if (this.mActivityRecord != null) {
            com.ss.android.common.util.b.w("onPause not call on " + this.mActivityRecord.mActivityClassName);
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.mActivityTime = currentTimeMillis;
        this.mActivityRecord = activityRecord;
        com.ss.android.common.util.b.d("onResume " + activityRecord.mActivityClassName);
        ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.PAGE_START);
        actionQueueItem.arg = currentTimeMillis;
        enqueue(actionQueueItem);
    }

    void onActivityPause(ActivityRecord activityRecord) {
        if (!this.mInitOk || activityRecord == null) {
            return;
        }
        String str = activityRecord.mActivityClassName;
        long currentTimeMillis = System.currentTimeMillis();
        ActivityRecord activityRecord2 = this.mActivityRecord;
        if (activityRecord2 == null || (activityRecord2 != null && activityRecord2.mHashcode != activityRecord.mHashcode)) {
            com.ss.android.common.util.b.w("unmatched onPause: " + str + " " + (activityRecord2 != null ? activityRecord2.mActivityClassName : "(null)"));
            this.mActivityTime = currentTimeMillis - 1010;
        }
        this.mActivityRecord = null;
        int i = (int) ((currentTimeMillis - this.mActivityTime) / 1000);
        if (i <= 0) {
            i = 1;
        }
        this.mActivityTime = currentTimeMillis;
        com.ss.android.common.util.b.v("onPause " + i + " " + str);
        LogPage logPage = new LogPage();
        logPage.name = str;
        logPage.duration = i;
        ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.PAGE_END);
        actionQueueItem.obj = logPage;
        actionQueueItem.arg = currentTimeMillis;
        enqueue(actionQueueItem);
    }

    void updateUserAgentString(String str) {
        e.setUserAgent(this.mContext, str);
    }

    void doSaveDnsReportTime(long j) {
        SharedPreferences.Editor edit = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit();
        edit.putLong(KEY_DNS_REPORT_TIME, j);
        edit.commit();
    }

    void doRecordMiscLog(String str, JSONObject jSONObject) {
        try {
            LogSession logSession = this.mSession;
            long j = logSession != null ? logSession.id : 0L;
            if (this.mInitOk && j > 0 && !com.bytedance.common.utility.o.isEmpty(str) && jSONObject != null) {
                String jSONObject2 = jSONObject.toString();
                long insertMiscLog = DBHelper.getInstance(this.mContext).insertMiscLog(j, str, jSONObject2);
                if (jSONObject2 != null && jSONObject2.length() > 50000) {
                    LogTrace.notifyLogTrace(5, 0, new Object[]{"misc", str, "", Integer.valueOf(jSONObject2.length())});
                    AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_log_size_limit);
                }
                if (insertMiscLog < 0) {
                    AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_db_insert);
                    return;
                }
                return;
            }
            if (!this.mInitOk) {
                AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_not_init);
            } else {
                AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_block);
            }
        } catch (Exception unused) {
        }
    }

    void incImageSuccessCount() {
        this.mImageSuccessCount.incrementAndGet();
    }

    void incImageFailureCount() {
        this.mImageFailureCount.incrementAndGet();
    }

    void doOnImageSample(String str, int i, long j) {
        if (this.mAllowOldImageSample) {
            ImageSample imageSample = new ImageSample(str, i, j, System.currentTimeMillis());
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.IMAGE_SAMPLE);
            actionQueueItem.obj = imageSample;
            enqueue(actionQueueItem);
        }
    }

    void processItem(ActionQueueItem actionQueueItem) {
        long j;
        LogEvent logEvent;
        LogEvent logEvent2;
        if (sIsTouristMode && !sEnableEventInTouristMode && (ActionQueueType.PAGE_START == actionQueueItem.type || ActionQueueType.PAGE_END == actionQueueItem.type || ActionQueueType.EVENT == actionQueueItem.type || ActionQueueType.SAVE_MISC_LOG == actionQueueItem.type)) {
            return;
        }
        if (!this.mInitOk) {
            if (actionQueueItem == null || !(actionQueueItem.obj instanceof LogEvent) || (logEvent2 = (LogEvent) actionQueueItem.obj) == null) {
                return;
            }
            AppLogMonitor.recordEvent(logEvent2.category, c.EnumC0066c.f_not_init);
            return;
        }
        if (sStopped) {
            if (actionQueueItem == null || !(actionQueueItem.obj instanceof LogEvent) || (logEvent = (LogEvent) actionQueueItem.obj) == null) {
                return;
            }
            AppLogMonitor.recordEvent(logEvent.category, c.EnumC0066c.f_stop);
            return;
        }
        boolean z = false;
        switch (AnonymousClass4.$SwitchMap$com$ss$android$common$applog$AppLog$ActionQueueType[actionQueueItem.type.ordinal()]) {
            case 1:
                if (actionQueueItem.obj instanceof LogEvent) {
                    handleEvent((LogEvent) actionQueueItem.obj);
                    return;
                }
                return;
            case 2:
                tryExtendSession(actionQueueItem.arg, false);
                long j2 = actionQueueItem.arg;
                LogSession logSession = this.mSession;
                com.ss.android.common.applog.task.c.inst(this.mContext).onExitBg(j2, logSession != null ? logSession.value : "");
                sendHeartbeat();
                return;
            case 3:
                long j3 = actionQueueItem.arg;
                LogSession logSession2 = this.mSession;
                com.ss.android.common.applog.task.c.inst(this.mContext).onEnterBg(j3, logSession2 != null ? logSession2.value : "");
                if (actionQueueItem.obj instanceof LogPage) {
                    handlePageEnd((LogPage) actionQueueItem.obj, actionQueueItem.arg);
                }
                sendHeartbeat();
                return;
            case 4:
                if (com.bytedance.common.utility.o.isEmpty(actionQueueItem.strArg) || !(actionQueueItem.obj instanceof JSONObject)) {
                    return;
                }
                doRecordMiscLog(actionQueueItem.strArg, (JSONObject) actionQueueItem.obj);
                return;
            case 5:
                if (actionQueueItem.obj instanceof ImageSample) {
                    handleImageSample((ImageSample) actionQueueItem.obj);
                    return;
                }
                return;
            case 6:
            case 9:
            default:
                return;
            case 7:
                if (actionQueueItem.obj instanceof JSONObject) {
                    try {
                        z = Boolean.valueOf(actionQueueItem.strArg).booleanValue();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    handleConfigUpdate((JSONObject) actionQueueItem.obj, z);
                }
                notifyRemoteConfigUpdate(true);
                return;
            case 8:
                if (actionQueueItem.obj instanceof String) {
                    updateUserAgentString((String) actionQueueItem.obj);
                    return;
                }
                return;
            case 10:
                if (actionQueueItem.arg > 0) {
                    doSaveDnsReportTime(actionQueueItem.arg);
                    return;
                }
                return;
            case 11:
                if (actionQueueItem.obj instanceof Bundle) {
                    updateCustomerHeader((Bundle) actionQueueItem.obj);
                    return;
                }
                return;
            case 12:
                if (actionQueueItem.obj instanceof JSONObject) {
                    updateDid((JSONObject) actionQueueItem.obj);
                    return;
                }
                return;
            case 13:
                if (actionQueueItem.obj instanceof String) {
                    updateGoogleAID((String) actionQueueItem.obj);
                    return;
                }
                return;
            case 14:
                if (actionQueueItem.obj instanceof JSONObject) {
                    updateAppLanguageAndRegion((JSONObject) actionQueueItem.obj);
                    return;
                }
                return;
            case 15:
                doClearWhenSwitchChildMode(actionQueueItem.arg > 0);
                if (actionQueueItem.countDownLatch != null) {
                    actionQueueItem.countDownLatch.countDown();
                    return;
                }
                return;
            case 16:
                n nVar = null;
                if (actionQueueItem.obj instanceof Pair) {
                    nVar = (n) ((Pair) actionQueueItem.obj).first;
                    j = ((Long) ((Pair) actionQueueItem.obj).second).longValue();
                } else {
                    j = 0;
                }
                doResetWhenSwitchChildMode(actionQueueItem.arg > 0, j, nVar);
                if (actionQueueItem.countDownLatch != null) {
                    actionQueueItem.countDownLatch.countDown();
                    return;
                }
                return;
            case 17:
                forceFlushEvent();
                return;
            case 18:
                updateUserUniqueId((String) actionQueueItem.obj);
                return;
        }
    }

    private void updateGoogleAID(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str) || this.mLogReaper == null) {
            return;
        }
        try {
            if (str.equals(this.mHeader.optString("google_aid", null))) {
                return;
            }
            if (!sChildMode) {
                this.mHeader.put("google_aid", str);
                if (this.mLogReaper != null) {
                    this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
                }
            }
            this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit().putString("google_aid", str).commit();
        } catch (Throwable unused) {
        }
    }

    private void updateAppLanguageAndRegion(JSONObject jSONObject) {
        if (updateAppLanguage(jSONObject.optString("app_language", null)) || updateAppRegion(jSONObject.optString("app_region", null))) {
            DeviceRegisterManager.updateDeviceInfo();
            com.ss.android.common.util.b.d("updateDeviceInfo call device_register");
        }
    }

    private boolean updateAppLanguage(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.equals(this.mHeader.optString("app_language", null))) {
                this.mHeader.put("app_language", str);
                if (this.mLogReaper != null) {
                    this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
                }
                this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit().putString("app_language", str).commit();
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean updateAppRegion(String str) {
        if (com.bytedance.common.utility.o.isEmpty(str)) {
            return false;
        }
        try {
            if (!str.equals(this.mHeader.optString("app_region", null))) {
                this.mHeader.put("app_region", str);
                if (this.mLogReaper != null) {
                    this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
                }
                this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit().putString("app_region", str).commit();
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private void updateCustomerHeader(Bundle bundle) {
        if (bundle == null || bundle.size() <= 0 || this.mLogReaper == null) {
            return;
        }
        try {
            JSONObject optJSONObject = this.mHeader.optJSONObject("custom");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            for (String str : bundle.keySet()) {
                optJSONObject.put(str, bundle.get(str));
            }
            this.mHeader.put("custom", optJSONObject);
            if (this.mLogReaper != null) {
                this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
            }
            ensureHeaderCopy();
        } catch (Throwable unused) {
        }
    }

    private void updateDid(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        boolean isBadDeviceId = isBadDeviceId(this.mHeader.optString("device_id", null));
        String optString = jSONObject.optString("device_id", null);
        String optString2 = jSONObject.optString("install_id", null);
        if (!com.bytedance.common.utility.o.isEmpty(optString)) {
            try {
                this.mHeader.put("device_id", optString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (!com.bytedance.common.utility.o.isEmpty(optString2)) {
            try {
                this.mHeader.put("install_id", optString2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        if (this.mLogReaper != null) {
            try {
                this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        ensureHeaderCopy();
        tryUpdateConfig(true, true, isBadDeviceId);
    }

    void checkSessionEnd() {
        LogSession logSession = this.mSession;
        if (logSession == null || logSession.non_page) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.mSession.active || currentTimeMillis - this.mSession.pausetime < this.mSessionInterval) {
            return;
        }
        LogSession logSession2 = this.mSession;
        onSessionEnd();
        this.mSession = null;
        LogQueueSwitchSession logQueueSwitchSession = new LogQueueSwitchSession();
        logQueueSwitchSession.old = logSession2;
        enqueue(logQueueSwitchSession);
    }

    void onSessionEnd() {
        LogSession logSession = this.mSession;
        if (logSession == null) {
            return;
        }
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        int i = 0;
        int andSet = this.mImageSuccessCount.getAndSet(0);
        int andSet2 = this.mImageFailureCount.getAndSet(0);
        if (logSession != null && logSession.id > 0) {
            if (andSet > 0 || andSet2 > 0) {
                LogEvent logEvent = new LogEvent();
                logEvent.category = "image";
                logEvent.tag = "stats";
                logEvent.value = andSet;
                logEvent.ext_value = andSet2;
                logEvent.timestamp = logSession.pausetime;
                logEvent.session_id = logSession.id;
                dBHelper.insertEvent(logEvent);
            }
            if (!this.mAllowOldImageSample) {
                this.mSamples.clear();
            }
            Iterator<ImageSample> it = this.mSamples.iterator();
            while (it.hasNext()) {
                ImageSample next = it.next();
                LogEvent logEvent2 = new LogEvent();
                logEvent2.category = "image";
                logEvent2.tag = "sample";
                logEvent2.label = next.url;
                logEvent2.value = next.networktype;
                logEvent2.ext_value = next.time;
                logEvent2.timestamp = next.timestamp;
                logEvent2.session_id = logSession.id;
                dBHelper.insertEvent(logEvent2);
                i++;
                if (i >= 5) {
                    break;
                }
            }
        }
        this.mSamples.clear();
    }

    void tryExtendSession(long j, boolean z) {
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        LogSession logSession = this.mSession;
        if (!(logSession == null || (!logSession.active && j - this.mSession.pausetime >= this.mSessionInterval) || (this.mSession.non_page && !z))) {
            if (z) {
                return;
            }
            this.mSession.active = true;
            this.mSession.pausetime = j;
            return;
        }
        onSessionEnd();
        LogSession logSession2 = this.mSession;
        LogSession logSession3 = new LogSession();
        logSession3.value = genSession();
        logSession3.timestamp = j;
        resetEventIndex();
        logSession3.eventIndex = this.mGlobalEventIndexMatrix.getAndIncrement();
        logSession3.pausetime = logSession3.timestamp;
        logSession3.duration = 0;
        logSession3.app_version = e.getVersionName();
        logSession3.version_code = e.getVersionCode();
        logSession3.non_page = z;
        if (!z) {
            logSession3.active = true;
        }
        long insertSession = dBHelper.insertSession(logSession3);
        if (insertSession > 0) {
            logSession3.id = insertSession;
            this.mSession = logSession3;
            com.ss.android.common.util.b.i("start new session " + logSession3.value);
            notifySessionStart(insertSession);
        } else {
            this.mSession = null;
        }
        if (logSession2 == null && this.mSession == null) {
            return;
        }
        LogQueueSwitchSession logQueueSwitchSession = new LogQueueSwitchSession();
        logQueueSwitchSession.old = logSession2;
        if (mLaunchFrom <= 0) {
            mLaunchFrom = 6;
        }
        LogSession logSession4 = this.mSession;
        if (logSession4 != null && !logSession4.non_page) {
            logQueueSwitchSession.launch_session = this.mSession;
        }
        enqueue(logQueueSwitchSession);
    }

    private void notifySessionStart(long j) {
        List<ILogSessionHook> list = sSessionHookList;
        if (list == null) {
            return;
        }
        synchronized (list) {
            Iterator<ILogSessionHook> it = list.iterator();
            while (it.hasNext()) {
                it.next().onLogSessionStart(j);
            }
        }
    }

    void handlePageEnd(LogPage logPage, long j) {
        LogSession logSession = this.mSession;
        if (logSession == null) {
            com.ss.android.common.util.b.w("no session when onPause: " + logPage.name);
            return;
        }
        if (logSession.non_page) {
            com.ss.android.common.util.b.w("non-page session when onPause: " + logPage.name);
            return;
        }
        this.mSession.active = false;
        this.mSession.pausetime = j;
        logPage.session_id = this.mSession.id;
        DBHelper.getInstance(this.mContext).insertPage(logPage, j);
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.mImageSuccessCount.get();
            int i2 = this.mImageFailureCount.get();
            jSONObject.put("session_id", this.mSession.value);
            jSONObject.put(KEY_CNT_SUCCESS, i);
            jSONObject.put(KEY_CNT_FAILURE, i2);
            JSONArray jSONArray = new JSONArray();
            Iterator<ImageSample> it = this.mSamples.iterator();
            while (it.hasNext()) {
                ImageSample next = it.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", next.url);
                jSONObject2.put(KEY_NETWORKTYPE, next.networktype);
                jSONObject2.put("time", next.time);
                jSONObject2.put("timestamp", next.timestamp);
                jSONArray.put(jSONObject2);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put(KEY_SAMPLES, jSONArray);
            }
            SharedPreferences.Editor edit = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit();
            edit.putString(SP_KEY_STATS_VALUE, jSONObject.toString());
            edit.commit();
        } catch (Exception unused) {
        }
    }

    private void loadGlobalEventIndex() {
        this.mGlobalEventIndexMatrix.set(0L);
        this.mGlobalEventIndexMatrixV1.set(0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void tryPutEventIndex(JSONObject jSONObject) {
        if (sInstance != null) {
            try {
                jSONObject.put(KEY_EVENT_INDEX, sInstance.mGlobalEventIndexMatrix.getAndIncrement());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    static void resetEventIndex() {
        if (sInstance != null) {
            sInstance.mGlobalEventIndexMatrix.set(0L);
            sInstance.mGlobalEventIndexMatrixV1.set(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long genEventIndex() {
        if (sInstance != null) {
            return sInstance.mGlobalEventIndexMatrix.getAndIncrement();
        }
        return -1L;
    }

    void handleEvent(LogEvent logEvent) {
        notifyOnEvent(logEvent);
        tryExtendSession(logEvent.timestamp, true);
        if (this.mSession == null) {
            LogTrace.notifyLogTrace(1, 4, null);
            AppLogMonitor.recordEvent(logEvent.category, c.EnumC0066c.f_no_session);
            return;
        }
        if ("event_v3".equalsIgnoreCase(logEvent.category)) {
            logEvent.teaEventIndex = this.mGlobalEventIndexMatrix.getAndIncrement();
        } else {
            logEvent.teaEventIndex = this.mGlobalEventIndexMatrixV1.getAndIncrement();
        }
        logEvent.session_id = this.mSession.id;
        if (handleEventTimely(logEvent)) {
            return;
        }
        long insertEvent = DBHelper.getInstance(this.mContext).insertEvent(logEvent);
        if (insertEvent > 0) {
            logEvent.id = insertEvent;
            sendHeartbeat();
        }
        if (insertEvent < 0) {
            AppLogMonitor.recordEvent(logEvent.category, c.EnumC0066c.f_db_insert);
        }
    }

    private void notifyOnEvent(LogEvent logEvent) {
        GlobalEventCallback globalEventCallback = sGlobalEventCallback;
        if (globalEventCallback != null) {
            globalEventCallback.onEvent(logEvent.category, logEvent.tag, logEvent.label, logEvent.value, logEvent.ext_value, logEvent.instant_only, logEvent.ext_json);
        }
    }

    private boolean handleEventTimely(final LogEvent logEvent) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if (logEvent != null && !logEvent.mHasTimelySend && currentTimeMillis - this.mStartWaitSendTimely >= 900000 && "event_v3".equalsIgnoreCase(logEvent.category) && (concurrentHashMap = this.mEventTimely) != null && concurrentHashMap.size() > 0 && !com.bytedance.common.utility.o.isEmpty(logEvent.tag) && this.mEventTimely.containsKey(logEvent.tag) && !com.bytedance.common.utility.o.isEmpty(logEvent.ext_json)) {
                JSONObject jSONObject = new JSONObject(logEvent.ext_json);
                if (jSONObject.optInt(AppLogNewUtils.EVENT_SIGN, 0) == 1) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONObject.has("nt")) {
                        jSONObject3.put("nt", jSONObject.optInt("nt"));
                    }
                    if (logEvent.user_id > 0) {
                        jSONObject3.put("user_id", logEvent.user_id);
                        jSONObject3.put(KEY_USER_IS_LOGIN, logEvent.user_is_login);
                        jSONObject3.put(KEY_USER_TYPE, logEvent.user_type);
                        jSONObject3.put(KEY_USER_IS_AUTH, logEvent.user_is_auth);
                    }
                    jSONObject.remove("nt");
                    jSONObject.remove(AppLogNewUtils.EVENT_SIGN);
                    jSONObject3.put("event", logEvent.tag);
                    jSONObject3.put(NativeProtocol.WEB_DIALOG_PARAMS, jSONObject);
                    jSONObject3.put("session_id", logEvent.session_id);
                    jSONObject3.put(KEY_DATETIME, formatDate(logEvent.timestamp));
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(jSONObject3);
                    jSONObject2.put("event_v3", jSONArray);
                    JSONObject jSONObject4 = this.mTimeSync;
                    if (jSONObject4 != null) {
                        jSONObject2.put(KEY_TIME_SYNC, jSONObject4);
                    }
                    jSONObject2.put(KEY_MAGIC_TAG, MAGIC_TAG);
                    jSONObject2.put("header", ApplogHeaderUtils.updateEventTimelyHeader(this.mContext, this.mHeader));
                    jSONObject2.put(KEY_GEN_TIME, System.currentTimeMillis());
                    final String jSONObject5 = jSONObject2.toString();
                    new com.bytedance.common.utility.concurrent.e() { // from class: com.ss.android.common.applog.AppLog.1
                        @Override // com.bytedance.common.utility.concurrent.e, java.lang.Runnable
                        public void run() {
                            super.run();
                            try {
                                if (!AppLog.this.sendTimelyEvent(jSONObject5)) {
                                    LogEvent logEvent2 = new LogEvent();
                                    logEvent2.category = logEvent.category;
                                    logEvent2.tag = logEvent.tag;
                                    logEvent2.label = logEvent.label;
                                    logEvent2.value = logEvent.value;
                                    logEvent2.ext_value = logEvent.ext_value;
                                    logEvent2.mHasTimelySend = true;
                                    logEvent2.user_id = logEvent.user_id;
                                    logEvent2.user_is_login = logEvent.user_is_login;
                                    logEvent2.user_type = logEvent.user_type;
                                    logEvent2.user_is_auth = logEvent.user_is_auth;
                                    logEvent2.ext_json = logEvent.ext_json;
                                    logEvent2.instant_only = logEvent.instant_only;
                                    logEvent2.timestamp = logEvent.timestamp;
                                    ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.EVENT);
                                    actionQueueItem.obj = logEvent2;
                                    AppLog.this.enqueue(actionQueueItem);
                                    AppLogMonitor.record(c.a.real_event, c.EnumC0066c.f_net);
                                } else {
                                    AppLogMonitor.record(c.a.real_event, c.EnumC0066c.success);
                                    AppLogMonitor.record(c.a.event_v3, c.EnumC0066c.success);
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }.start();
                    AppLogMonitor.record(c.a.real_event, c.EnumC0066c.init);
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #0 {all -> 0x00c6, blocks: (B:3:0x0005, B:5:0x0025, B:7:0x002c, B:9:0x0034, B:11:0x0050, B:14:0x0056, B:17:0x0067, B:19:0x0098, B:25:0x009f, B:27:0x00b2, B:37:0x006e, B:40:0x0085), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean sendTimelyEvent(String str) {
        int responseCode;
        String sendRawLog;
        JSONObject jSONObject;
        try {
            com.ss.android.common.util.b.d("send realtime event: " + str);
            byte[] bytes = str.getBytes("UTF-8");
            if (APPLOG_TIMELY_URL() != null && APPLOG_TIMELY_URL().length != 0) {
                for (String str2 : APPLOG_TIMELY_URL()) {
                    String filterQuery = NetUtil.filterQuery(NetUtil.addCommonParams(str2, true), NetUtil.KEYS_REPORT_QUERY);
                    byte[] bArr = (byte[]) bytes.clone();
                    Map<String, String> logHttpHeader = getLogHttpHeader();
                    if (this.mContext != null && getLogEncryptSwitch()) {
                        try {
                            try {
                                sendRawLog = NetUtil.sendEncryptLog(filterQuery, bArr, this.mContext, false, null, str, logHttpHeader, false, true);
                            } catch (RuntimeException unused) {
                                AppLogMonitor.record(c.a.real_event, c.EnumC0066c.f_to_bytes);
                                sendRawLog = NetUtil.sendRawLog(filterQuery, bytes, true, CONTENT_TYPE, false, logHttpHeader, false, true);
                                if (sendRawLog != null) {
                                    jSONObject = new JSONObject(sendRawLog);
                                    if (MAGIC_TAG.equals(jSONObject.optString(KEY_MAGIC_TAG))) {
                                    }
                                }
                            }
                        } catch (RuntimeException unused2) {
                        }
                    } else {
                        sendRawLog = NetUtil.sendRawLog(filterQuery, bytes, true, CONTENT_TYPE, false, logHttpHeader, false, true);
                    }
                    if (sendRawLog != null && sendRawLog.length() != 0) {
                        jSONObject = new JSONObject(sendRawLog);
                        if (MAGIC_TAG.equals(jSONObject.optString(KEY_MAGIC_TAG))) {
                            return false;
                        }
                        return "success".equals(jSONObject.optString("message"));
                    }
                }
            }
        } catch (Throwable th) {
            if ((th instanceof d) && (responseCode = th.getResponseCode()) >= 500 && responseCode < 600) {
                this.mStartWaitSendTimely = System.currentTimeMillis();
            }
            com.ss.android.common.util.b.e("send realtime event exception: ", th);
        }
        return false;
    }

    void handleImageSample(ImageSample imageSample) {
        if (this.mSamples.size() >= 5) {
            this.mSamples.removeFirst();
        }
        this.mSamples.add(imageSample);
    }

    private void saveAppTrack(String str) {
        DeviceRegisterManager.saveAppTrack(this.mContext, str);
    }

    private static boolean isApiSuccess(JSONObject jSONObject) {
        return "success".equals(jSONObject.optString("message"));
    }

    private static boolean optBoolean(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null || jSONObject.isNull(str)) {
            return z;
        }
        int optInt = jSONObject.optInt(str, -1);
        if (optInt >= 1) {
            return true;
        }
        if (optInt == 0) {
            return false;
        }
        return jSONObject.optBoolean(str, z);
    }

    public static JSONObject getHeaderCopy() {
        return sHeaderCopy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void ensureHeaderCopy() {
        try {
            sHeaderCopy = new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:4|(3:5|6|(2:8|(1:10)))|12|(1:14)|15|(3:16|17|(3:19|56|24))|29|(1:31)(1:129)|32|(2:36|(30:38|39|(3:43|(3:45|(1:47)(1:49)|48)|50)|51|(1:127)|55|(1:57)|58|(3:60|(1:62)|63)|64|(1:126)(1:68)|69|(1:71)(1:125)|72|(1:74)(1:124)|75|(1:77)|78|(4:80|(1:82)(1:86)|83|(1:85))|(1:88)|(1:90)|(1:92)|(1:94)|(1:96)|97|98|99|(1:121)(4:103|(3:105|(2:107|108)(1:110)|109)|111|112)|113|(1:119)(2:117|118)))|128|39|(4:41|43|(0)|50)|51|(1:53)|127|55|(0)|58|(0)|64|(1:66)|126|69|(0)(0)|72|(0)(0)|75|(0)|78|(0)|(0)|(0)|(0)|(0)|(0)|97|98|99|(1:101)|121|113|(2:115|119)(1:120)) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0233, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0234, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void handleConfigUpdate(JSONObject jSONObject, boolean z) {
        boolean z2;
        boolean z3;
        long optLong;
        long optLong2;
        int optInt;
        int optInt2;
        boolean z4;
        boolean z5;
        boolean z6;
        int optInt3;
        SharedPreferences.Editor edit;
        JSONArray optJSONArray;
        if (jSONObject == null) {
            return;
        }
        this.mUpdateConfigTime = System.currentTimeMillis();
        this.mLastConfigVersion = this.mVersionCode;
        try {
            long optLong3 = jSONObject.optLong(KEY_SERVER_TIME);
            if (optLong3 > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(KEY_SERVER_TIME, optLong3);
                jSONObject2.put(KEY_LOCAL_TIME, System.currentTimeMillis() / 1000);
                this.mTimeSync = jSONObject2;
                if (this.mLogReaper != null) {
                    this.mLogReaper.setTimeSync(this.mTimeSync);
                }
            }
        } catch (Exception unused) {
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("config");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        String str = null;
        try {
            JSONArray optJSONArray2 = optJSONObject.optJSONArray(KEY_ALLOW_PUSH_LIST);
            if (optJSONArray2 != null) {
                synchronized (sLock) {
                    parseIntSet(this.mAllowPushSet, optJSONArray2);
                }
                str = optJSONArray2.toString();
                this.mAllowPushListJsonStr = str;
            }
        } catch (Exception unused2) {
        }
        boolean optBoolean = optBoolean(optJSONObject, KEY_ALLOW_OLD_IMAGE_SAMPLE, false);
        if (optBoolean != this.mAllowOldImageSample) {
            this.mAllowOldImageSample = optBoolean;
            z2 = true;
        } else {
            z2 = false;
        }
        long optLong4 = optJSONObject.optLong(KEY_SESSION_INTERVAL, 0L);
        if (optLong4 >= 15 && optLong4 <= 300) {
            long j = optLong4 * 1000;
            if (j != this.mSessionInterval) {
                this.mSessionInterval = j;
                z3 = true;
                optLong = optJSONObject.optLong(KEY_BATCH_EVENT_INTERVAL, 60L) * 1000;
                if (checkValidInterval(optLong) && optLong != this.mBatchEventInterval) {
                    this.mBatchEventInterval = optLong;
                    if (this.mLogReaper != null) {
                        this.mLogReaper.setBatchEventInterval(checkValidInterval(sBatchEventInterval) ? sBatchEventInterval : this.mBatchEventInterval);
                    }
                    z3 = true;
                }
                optLong2 = optJSONObject.optLong(KEY_LOG_SETTING_INTERVAL, INTERVAL_LOG_SETTING_DEFAULT) * 1000;
                if (optLong2 >= 1800000 || optLong2 > 172800000) {
                    optLong2 = 21600000;
                }
                if (optLong2 != this.mLogSettingInterval) {
                    this.mLogSettingInterval = optLong2;
                    z3 = true;
                }
                optInt = optJSONObject.optInt(KEY_SEND_LAUNCH_TIMELY);
                if (optInt != this.mSendLaunchTimely) {
                    this.mSendLaunchTimely = optInt;
                    if (this.mLogReaper != null) {
                        this.mLogReaper.setSendLaunchTimely(this.mSendLaunchTimely);
                    }
                    z3 = true;
                }
                optInt2 = optJSONObject.optInt(KEY_HTTP_MONITOR_PORT);
                if (optInt2 > 0 || optInt2 == this.mHttpMonitorPort) {
                    z4 = false;
                } else {
                    this.mHttpMonitorPort = optInt2;
                    z4 = true;
                }
                z5 = optJSONObject.optInt(KEY_DEVICE_REGISTER_THROTTLE, 0) == 0;
                com.ss.android.common.util.b.d("get_deviceRegisterThrottle: " + z5);
                if (z5 == com.ss.android.deviceregister.core.e.sThrottleByAppLogConfig) {
                    com.ss.android.common.util.b.d("change_deviceRegisterThrottle: " + com.ss.android.deviceregister.core.e.sThrottleByAppLogConfig);
                    com.ss.android.deviceregister.core.e.sThrottleByAppLogConfig = z5;
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (sEventFilterEnable > 0) {
                    sEventFilter = com.ss.android.common.applog.filter.a.parseFilterFromServer(this.mContext, optJSONObject);
                }
                optInt3 = optJSONObject.optInt(FORBID_REPORT_PHONE_DETAIL_INFO, -1);
                edit = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit();
                if (optInt3 >= 0) {
                    edit.putInt(FORBID_REPORT_PHONE_DETAIL_INFO, optInt3);
                    boolean z7 = optInt3 > 0;
                    this.mForbidReportPhoneDetailInfo = z7;
                    DeviceRegisterManager.setForbidReportPhoneDetailInfo(z7);
                    e.filterHeader(this.mHeader);
                    ensureHeaderCopy();
                    if (this.mLogReaper != null) {
                        this.mLogReaper.filterHeader();
                    }
                }
                if (z3) {
                    edit.putLong(KEY_SESSION_INTERVAL, this.mSessionInterval);
                    edit.putLong(KEY_BATCH_EVENT_INTERVAL, this.mBatchEventInterval);
                    edit.putLong(KEY_LOG_SETTING_INTERVAL, this.mLogSettingInterval);
                    edit.putInt(KEY_SEND_LAUNCH_TIMELY, this.mSendLaunchTimely);
                }
                if (str != null) {
                    edit.putString(KEY_ALLOW_PUSH_LIST, str);
                }
                if (z2) {
                    edit.putBoolean(KEY_ALLOW_OLD_IMAGE_SAMPLE, this.mAllowOldImageSample);
                }
                if (z4) {
                    edit.putInt(KEY_HTTP_MONITOR_PORT, this.mHttpMonitorPort);
                }
                if (z6) {
                    com.ss.android.common.util.b.d("save_deviceRegisterThrottle: " + z5);
                    edit.putBoolean(KEY_DEVICE_REGISTER_THROTTLE, z5);
                }
                edit.putLong(KEY_APP_LOG_CONFIG_LAST_CONFIG_TIME, this.mUpdateConfigTime);
                edit.putInt(KEY_APP_LOG_CONFIG_LAST_CONFIG_VERSION, this.mLastConfigVersion);
                optJSONArray = optJSONObject.optJSONArray(EVENT_TIMELY);
                this.mEventTimely.clear();
                if (optJSONArray == null && optJSONArray.length() > 0) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = optJSONArray.getString(i);
                        if (!com.bytedance.common.utility.o.isEmpty(string)) {
                            this.mEventTimely.put(string, "timely");
                        }
                    }
                    edit.putString(EVENT_TIMELY, optJSONArray.toString());
                } else {
                    edit.remove(EVENT_TIMELY);
                }
                edit.commit();
                handleConfigUpdate(optJSONObject);
                notifyConfigUpdate();
                if (z || this.mHasTryResendConfig) {
                }
                this.mHasTryResendConfig = true;
                tryUpdateConfig(true, true, false);
                return;
            }
        }
        z3 = false;
        optLong = optJSONObject.optLong(KEY_BATCH_EVENT_INTERVAL, 60L) * 1000;
        if (checkValidInterval(optLong)) {
            this.mBatchEventInterval = optLong;
            if (this.mLogReaper != null) {
            }
            z3 = true;
        }
        optLong2 = optJSONObject.optLong(KEY_LOG_SETTING_INTERVAL, INTERVAL_LOG_SETTING_DEFAULT) * 1000;
        if (optLong2 >= 1800000) {
        }
        optLong2 = 21600000;
        if (optLong2 != this.mLogSettingInterval) {
        }
        optInt = optJSONObject.optInt(KEY_SEND_LAUNCH_TIMELY);
        if (optInt != this.mSendLaunchTimely) {
        }
        optInt2 = optJSONObject.optInt(KEY_HTTP_MONITOR_PORT);
        if (optInt2 > 0) {
        }
        z4 = false;
        if (optJSONObject.optInt(KEY_DEVICE_REGISTER_THROTTLE, 0) == 0) {
        }
        com.ss.android.common.util.b.d("get_deviceRegisterThrottle: " + z5);
        if (z5 == com.ss.android.deviceregister.core.e.sThrottleByAppLogConfig) {
        }
        if (sEventFilterEnable > 0) {
        }
        optInt3 = optJSONObject.optInt(FORBID_REPORT_PHONE_DETAIL_INFO, -1);
        edit = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit();
        if (optInt3 >= 0) {
        }
        if (z3) {
        }
        if (str != null) {
        }
        if (z2) {
        }
        if (z4) {
        }
        if (z6) {
        }
        edit.putLong(KEY_APP_LOG_CONFIG_LAST_CONFIG_TIME, this.mUpdateConfigTime);
        edit.putInt(KEY_APP_LOG_CONFIG_LAST_CONFIG_VERSION, this.mLastConfigVersion);
        optJSONArray = optJSONObject.optJSONArray(EVENT_TIMELY);
        this.mEventTimely.clear();
        if (optJSONArray == null) {
        }
        edit.remove(EVENT_TIMELY);
        edit.commit();
        handleConfigUpdate(optJSONObject);
        notifyConfigUpdate();
        if (z) {
        }
    }

    private void notifyConfigUpdate() {
        ConfigUpdateListener configUpdateListener;
        WeakReference<ConfigUpdateListener> weakReference = sConfigUpdateListener;
        if (weakReference == null || (configUpdateListener = weakReference.get()) == null) {
            return;
        }
        try {
            configUpdateListener.onConfigUpdate();
        } catch (Exception unused) {
        }
    }

    private void handleConfigUpdate(JSONObject jSONObject) {
        WeakReference<ConfigUpdateListener> weakReference = sConfigUpdateListener;
        if (weakReference != null) {
            ConfigUpdateListener configUpdateListener = weakReference.get();
            if (configUpdateListener instanceof ConfigUpdateListenerEnhanced) {
                try {
                    ((ConfigUpdateListenerEnhanced) configUpdateListener).handleConfigUpdate(jSONObject);
                } catch (Exception unused) {
                }
            }
        }
    }

    private void notifyRemoteConfigUpdate(boolean z) {
        ConfigUpdateListener configUpdateListener;
        WeakReference<ConfigUpdateListener> weakReference = sConfigUpdateListener;
        if (weakReference == null || (configUpdateListener = weakReference.get()) == null) {
            return;
        }
        try {
            configUpdateListener.onRemoteConfigUpdate(z);
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public static void setConfigUpdateListener(ConfigUpdateListener configUpdateListener) {
        if (configUpdateListener == null) {
            sConfigUpdateListener = null;
        } else {
            sConfigUpdateListener = new WeakReference<>(configUpdateListener);
        }
    }

    public static void setConfigUpdateListener(ConfigUpdateListenerEnhanced configUpdateListenerEnhanced) {
        if (configUpdateListenerEnhanced == null) {
            sConfigUpdateListener = null;
        } else {
            sConfigUpdateListener = new WeakReference<>(configUpdateListenerEnhanced);
        }
    }

    void parseIntSet(HashSet<Integer> hashSet, JSONArray jSONArray) {
        if (hashSet == null || jSONArray == null) {
            return;
        }
        hashSet.clear();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = jSONArray.getInt(i);
            if (i2 > 0) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
    }

    HashSet<Integer> parseIntSet(JSONArray jSONArray) {
        HashSet<Integer> hashSet = new HashSet<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            int i2 = jSONArray.getInt(i);
            if (i2 > 0) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        return hashSet;
    }

    public static String genSession() {
        return UUID.randomUUID().toString();
    }

    public static boolean isValidUDID(String str) {
        int length;
        if (str == null || (length = str.length()) < 13 || length > 160) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && ((charAt < 'A' || charAt > 'F') && charAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    void loadSSIDs() {
        try {
            a aVar = sAppContext;
            if (aVar != null) {
                this.mVersionCode = aVar.getVersionCode();
            }
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0);
            int i = sharedPreferences.getInt(KEY_APP_LOG_CONFIG_LAST_CONFIG_VERSION, 0);
            this.mLastConfigVersion = i;
            if (i == this.mVersionCode) {
                long j = sharedPreferences.getLong(KEY_APP_LOG_CONFIG_LAST_CONFIG_TIME, 0L);
                if (j <= currentTimeMillis) {
                    currentTimeMillis = j;
                }
                this.mUpdateConfigTime = currentTimeMillis;
            }
            try {
                String string = sharedPreferences.getString(KEY_ALLOW_PUSH_LIST, null);
                this.mAllowPushListJsonStr = string;
                if (string != null) {
                    synchronized (sLock) {
                        parseIntSet(this.mAllowPushSet, new JSONArray(string));
                    }
                }
            } catch (Exception e) {
                com.ss.android.common.util.b.e("load allow_push_list exception: ", e);
            }
            this.mAllowOldImageSample = sharedPreferences.getBoolean(KEY_ALLOW_OLD_IMAGE_SAMPLE, false);
            try {
                String string2 = sharedPreferences.getString(EVENT_TIMELY, null);
                if (com.bytedance.common.utility.o.isEmpty(string2)) {
                    return;
                }
                JSONArray jSONArray = new JSONArray(string2);
                if (jSONArray.length() > 0) {
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String string3 = jSONArray.getString(i2);
                        if (!com.bytedance.common.utility.o.isEmpty(string3)) {
                            this.mEventTimely.put(string3, "timely");
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Exception unused) {
        }
    }

    void loadStats(LogSession logSession) {
        JSONObject jSONObject;
        String optString;
        try {
            this.mSamples.clear();
            SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0);
            long j = sharedPreferences.getLong(KEY_SESSION_INTERVAL, 30000L);
            if (j >= r.APP_START_MAX_LIMIT_MS && j <= 300000) {
                this.mSessionInterval = j;
            }
            this.mBatchEventInterval = sharedPreferences.getLong(KEY_BATCH_EVENT_INTERVAL, 60000L);
            if (checkValidInterval(sBatchEventInterval)) {
                long j2 = this.mBatchEventInterval;
                long j3 = sBatchEventInterval;
                if (j2 != j3) {
                    this.mBatchEventInterval = j3;
                }
            }
            this.mSendLaunchTimely = sharedPreferences.getInt(KEY_SEND_LAUNCH_TIMELY, 1);
            sEventFilterEnable = sharedPreferences.getInt(KEY_ENABLE_EVENT_FILTER, 0);
            this.mLogSettingInterval = sharedPreferences.getLong(KEY_LOG_SETTING_INTERVAL, 21600000L);
            this.mHttpMonitorPort = sharedPreferences.getInt(KEY_HTTP_MONITOR_PORT, 0);
            com.ss.android.deviceregister.core.e.sThrottleByAppLogConfig = sharedPreferences.getBoolean(KEY_DEVICE_REGISTER_THROTTLE, false);
            if (logSession == null) {
                return;
            }
            String string = sharedPreferences.getString(SP_KEY_STATS_VALUE, null);
            if (!com.bytedance.common.utility.o.isEmpty(string) && (optString = (jSONObject = new JSONObject(string)).optString("session_id", null)) != null && optString.equals(logSession.value)) {
                int optInt = jSONObject.optInt(KEY_CNT_SUCCESS, 0);
                int optInt2 = jSONObject.optInt(KEY_CNT_FAILURE, 0);
                if (optInt > 0) {
                    this.mImageSuccessCount.addAndGet(optInt);
                }
                if (optInt2 > 0) {
                    this.mImageFailureCount.addAndGet(optInt2);
                }
                if (jSONObject.isNull(KEY_SAMPLES)) {
                    return;
                }
                JSONArray jSONArray = jSONObject.getJSONArray(KEY_SAMPLES);
                int length = jSONArray.length();
                if (length > 5) {
                    length = 5;
                }
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String optString2 = jSONObject2.optString("url", null);
                    int i2 = jSONObject2.getInt(KEY_NETWORKTYPE);
                    long j4 = jSONObject2.getLong("time");
                    long j5 = jSONObject2.getLong("timestamp");
                    if (!com.bytedance.common.utility.o.isEmpty(optString2)) {
                        this.mSamples.add(new ImageSample(optString2, i2, j4, j5));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    boolean updateConfig(String str, boolean z, long j) {
        sIsConfigThread.set(Boolean.TRUE);
        boolean doUpdateConfig = doUpdateConfig(str, z);
        if (doUpdateConfig) {
            long currentTimeMillis = System.currentTimeMillis();
            if (sConfigStartTime > 0) {
                AppLogMonitor.recordTime(c.a.config, c.EnumC0066c.total_success, currentTimeMillis - sConfigStartTime);
                sConfigStartTime = 0L;
            }
            AppLogMonitor.recordTime(c.a.config, c.EnumC0066c.success, currentTimeMillis - j);
        }
        Object obj = sLogConfigLock;
        synchronized (obj) {
            this.mLoadingOnlineConfig = false;
            try {
                obj.notifyAll();
            } catch (Exception unused) {
            }
        }
        sIsConfigThread.remove();
        if (!doUpdateConfig) {
            notifyRemoteConfigUpdate(false);
        }
        return doUpdateConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x011f, code lost:
    
        r11 = r17 + 1;
        r0 = true;
        r14 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0158 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:3:0x0003, B:6:0x003f, B:9:0x0048, B:11:0x0055, B:12:0x0059, B:57:0x00d8, B:58:0x00df, B:60:0x00e3, B:66:0x00f3, B:67:0x011c, B:69:0x011f, B:71:0x0125, B:30:0x012a, B:33:0x0131, B:35:0x0158, B:38:0x0160, B:40:0x0174), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0160 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:3:0x0003, B:6:0x003f, B:9:0x0048, B:11:0x0055, B:12:0x0059, B:57:0x00d8, B:58:0x00df, B:60:0x00e3, B:66:0x00f3, B:67:0x011c, B:69:0x011f, B:71:0x0125, B:30:0x012a, B:33:0x0131, B:35:0x0158, B:38:0x0160, B:40:0x0174), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean doUpdateConfig(String str, boolean z) {
        String str2;
        JSONObject jSONObject;
        int i;
        int responseCode;
        String doPost;
        String str3;
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            String[] fillKeyIvForEncryptResp = fillKeyIvForEncryptResp(jSONObject2, false);
            String jSONObject3 = jSONObject2.toString();
            com.ss.android.common.util.b.d("app_log_config: " + jSONObject3);
            byte[] bytes = jSONObject3.getBytes("UTF-8");
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = true;
            boolean z3 = currentTimeMillis - mLastGetAppConfigTime < 600000;
            mLastGetAppConfigTime = currentTimeMillis;
            String str4 = null;
            boolean z4 = false;
            int i2 = 0;
            while (i2 < 2) {
                byte[] bArr = (byte[]) bytes.clone();
                String APPLOG_CONFIG_URL = APPLOG_CONFIG_URL();
                if (z4) {
                    APPLOG_CONFIG_URL = APPLOG_CONFIG_URL_FALLBACK();
                }
                String filterQuery = NetUtil.filterQuery(NetUtil.addCommonParams(APPLOG_CONFIG_URL, z2), NetUtil.KEYS_CONFIG_QUERY);
                try {
                    try {
                        if (this.mContext != null && getLogEncryptSwitch()) {
                            try {
                                str3 = "&config_retry=b";
                            } catch (RuntimeException unused) {
                                str3 = "&config_retry=b";
                            }
                            try {
                                doPost = NetUtil.sendEncryptLog(filterQuery, bArr, this.mContext, z3, fillKeyIvForEncryptResp, null, null, false, false);
                            } catch (RuntimeException unused2) {
                                AppLogMonitor.record(c.a.config, c.EnumC0066c.f_to_bytes);
                                if (z3) {
                                    filterQuery = filterQuery + str3;
                                }
                                doPost = NetUtil.doPost(filterQuery, bytes, true, CONTENT_TYPE, false, false, false);
                                str4 = doPost;
                                str2 = str4;
                                if (str2 != null) {
                                    com.ss.android.common.util.b.v("app_log_config response: " + str2);
                                    jSONObject = new JSONObject(str2);
                                    if (MAGIC_TAG.equals(jSONObject.optString(KEY_MAGIC_TAG))) {
                                    }
                                }
                                AppLogMonitor.record(c.a.config, c.EnumC0066c.f_resp_error);
                                return false;
                            }
                        } else {
                            if (z3) {
                                filterQuery = filterQuery + "&config_retry=b";
                            }
                            doPost = NetUtil.doPost(filterQuery, bytes, true, CONTENT_TYPE, false, false, false);
                        }
                        str4 = doPost;
                        break;
                    } catch (Throwable th) {
                        th = th;
                        if (i == 0) {
                            AppLogMonitor.record(c.a.config, c.EnumC0066c.f_net);
                        }
                        if ((th instanceof d) && (responseCode = th.getResponseCode()) >= 500 && responseCode < 600) {
                            this.mUpdateConfigTime = System.currentTimeMillis();
                            this.mLastConfigVersion = this.mVersionCode;
                            SharedPreferences.Editor edit = this.mContext.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit();
                            edit.putLong(KEY_APP_LOG_CONFIG_LAST_CONFIG_TIME, this.mUpdateConfigTime);
                            edit.putInt(KEY_APP_LOG_CONFIG_LAST_CONFIG_VERSION, this.mLastConfigVersion);
                            edit.commit();
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = i2;
                }
            }
            str2 = str4;
            if (str2 != null && str2.length() != 0) {
                com.ss.android.common.util.b.v("app_log_config response: " + str2);
                jSONObject = new JSONObject(str2);
                if (MAGIC_TAG.equals(jSONObject.optString(KEY_MAGIC_TAG))) {
                    AppLogMonitor.record(c.a.config, c.EnumC0066c.f_resp_error);
                    return false;
                }
                ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.CONFIG_UPDATE);
                actionQueueItem.obj = jSONObject;
                actionQueueItem.strArg = String.valueOf(z);
                enqueue(actionQueueItem);
                return true;
            }
            AppLogMonitor.record(c.a.config, c.EnumC0066c.f_resp_error);
            return false;
        } catch (Throwable th3) {
            AppLogMonitor.record(c.a.config, c.EnumC0066c.f_exception);
            com.ss.android.common.util.b.e("updateConfig exception: ", th3);
            return false;
        }
    }

    public static String packJsonObject(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        return packString(jSONObject.toString());
    }

    public static String packString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (bytes[i] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception unused) {
            return null;
        }
    }

    void tryUpdateConfig(boolean z, boolean z2) {
        tryUpdateConfig(z, false, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryUpdateConfig(boolean z, boolean z2, final boolean z3) {
        JSONObject jSONObject;
        FreeSpaceCollector freeSpaceCollector;
        JSONObject freeSpace;
        if (this.mLoadingOnlineConfig || (jSONObject = this.mHeader) == null || isBadDeviceId(jSONObject.optString("device_id", null)) || com.bytedance.common.utility.o.isEmpty(this.mHeader.optString("install_id", null))) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mLogSettingInterval;
        boolean z4 = this.mLastConfigVersion == this.mVersionCode;
        if (!sInitWithActivity && this.mActivityTime < 0 && z4) {
            j = 2 * this.mLogSettingInterval;
        }
        long j2 = z4 ? 180000L : 60000L;
        if (z2) {
            if (this.mTryUpdateConfigTime > this.mUpdateConfigTime && currentTimeMillis - this.mTryUpdateConfigTime < j2) {
                return;
            }
        } else {
            if (currentTimeMillis - this.mUpdateConfigTime < j) {
                return;
            }
            if (currentTimeMillis - this.mTryUpdateConfigTime < j2) {
                com.ss.android.common.util.b.d("next query time : " + DateFormat.getDateTimeInstance().format(new Date(this.mTryUpdateConfigTime + j2)));
                return;
            }
        }
        try {
            final long currentTimeMillis2 = System.currentTimeMillis();
            if (sConfigStartTime <= 0) {
                sConfigStartTime = currentTimeMillis2;
            }
            if (sInterceptLogSetting) {
                return;
            }
            if (!l.isNetworkAvailable(this.mContext)) {
                AppLogMonitor.record(c.a.config, c.EnumC0066c.f_no_network);
                return;
            }
            this.mTryUpdateConfigTime = currentTimeMillis;
            this.mLoadingOnlineConfig = true;
            JSONObject jSONObject2 = new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS);
            String userAgent = e.getUserAgent(this.mContext);
            if (!com.bytedance.common.utility.o.isEmpty(userAgent)) {
                jSONObject2.put(com.ss.android.deviceregister.base.a.KEY_USER_AGENT, userAgent);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(KEY_MAGIC_TAG, MAGIC_TAG);
            jSONObject3.put("header", jSONObject2);
            jSONObject3.put(KEY_GEN_TIME, System.currentTimeMillis());
            if (mCollectFreeSpace && (freeSpaceCollector = mFreeSpaceCollector) != null && (freeSpace = freeSpaceCollector.getFreeSpace()) != null) {
                jSONObject3.put("photoinfo", freeSpace);
            }
            final String jSONObject4 = jSONObject3.toString();
            if (z) {
                new Thread() { // from class: com.ss.android.common.applog.AppLog.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        AppLog.this.updateConfig(jSONObject4, z3, currentTimeMillis2);
                    }
                }.start();
            } else {
                updateConfig(jSONObject4, z3, currentTimeMillis2);
            }
        } catch (Exception unused) {
        }
    }

    boolean trySetupLogReaper() {
        synchronized (this.mHeader) {
            if (this.mHasSetup) {
                return this.mSetupOk;
            }
            boolean z = setupLogReaper();
            this.mSetupOk = z;
            this.mHasSetup = true;
            return z;
        }
    }

    public static String getSigHash(Context context) {
        return DeviceRegisterManager.getSigHash(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setupLogReaper() {
        try {
            try {
                DeviceRegisterInitiator.init(this.mContext, this.mForbidReportPhoneDetailInfo, new com.ss.android.deviceregister.base.d() { // from class: com.ss.android.common.applog.AppLog.3
                    @Override // com.ss.android.deviceregister.base.d
                    public void onDeviceRegisterEvent(String str, JSONObject jSONObject) {
                        AppLogNewUtils.onEventV3(str, jSONObject);
                    }
                }, sAnonymous, sInitWithActivity, sChildMode, sIgnoreMigration);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mInitOk = initHeader(this.mHeader, this.mContext);
            DBHelper dBHelper = DBHelper.getInstance(this.mContext);
            LogSession session = dBHelper.getSession(0L);
            this.mSession = session;
            loadStats(session);
            notifyConfigUpdate();
            if (this.mSession != null) {
                com.ss.android.common.util.b.i("start with last session " + this.mSession.value);
                LogQueueCleanSession logQueueCleanSession = new LogQueueCleanSession();
                logQueueCleanSession.max_session = this.mSession.id;
                enqueue(logQueueCleanSession);
            }
            try {
                Bundle bundle = new Bundle();
                Bundle bundle2 = sCustomBundle;
                synchronized (bundle2) {
                    bundle.putAll(bundle2);
                }
                if (bundle.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : bundle.keySet()) {
                        jSONObject.put(str, bundle.get(str));
                    }
                    this.mHeader.put("custom", jSONObject);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.mLogReaper = new LogReaper(this.mContext, new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS), this.mLogQueue, this.mStopFlag, sSessionHookList, this.mSession, this.mBlockV1, this.mBlockV3);
            this.mLogReaper.setBatchEventInterval(this.mBatchEventInterval);
            this.mLogReaper.setSendLaunchTimely(this.mSendLaunchTimely);
            this.mLogReaper.start();
            if (sEventFilterEnable > 0) {
                if (this.mLastConfigVersion == this.mVersionCode) {
                    sEventFilter = com.ss.android.common.applog.filter.a.parseFilterFromLocal(this.mContext);
                } else {
                    this.mUpdateConfigTime = 0L;
                    sEventFilter = com.ss.android.common.applog.filter.a.parseFilterFromServer(this.mContext, null);
                }
            }
            dBHelper.recordDbSize();
            return true;
        } catch (Exception e2) {
            if (e2 instanceof SQLiteException) {
                AppLogMonitor.record(c.a.database, c.EnumC0066c.f_exception);
            }
            com.ss.android.common.util.b.e("failed to start LogReaper: ", e2);
            return false;
        }
    }

    /* loaded from: classes3.dex */
    private class ActionReaper extends Thread implements DeviceRegisterManager.a {
        private boolean mCheckEnd;

        public ActionReaper() {
            super(AppLog.THREAD_NAME_ACTIONREAPER);
            this.mCheckEnd = false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
        
            if (r0 == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
        
            r5.this$0.processItem(r0);
            r5.mCheckEnd = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
        
            if (r5.mCheckEnd == false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0085, code lost:
        
            r5.mCheckEnd = false;
            r5.this$0.checkSessionEnd();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            tryPrepareUpdateConfig();
            if (AppLog.this.setupLogReaper()) {
                AppLog.this.ensureHeaderCopy();
                AppLog.this.checkSessionEnd();
                while (true) {
                    ActionQueueItem actionQueueItem = null;
                    synchronized (AppLog.this.mQueue) {
                        if (!AppLog.sStopped) {
                            if (AppLog.this.mQueue.isEmpty()) {
                                try {
                                    if (this.mCheckEnd) {
                                        AppLog.this.mQueue.wait(AppLog.this.mSessionInterval);
                                    } else {
                                        AppLog.this.mQueue.wait();
                                    }
                                } catch (InterruptedException unused) {
                                }
                                if (!AppLog.sStopped) {
                                    if (!AppLog.this.mQueue.isEmpty()) {
                                        actionQueueItem = AppLog.this.mQueue.poll();
                                    }
                                }
                            } else {
                                actionQueueItem = AppLog.this.mQueue.poll();
                            }
                        }
                    }
                    AppLog.this.tryUpdateConfig(true, false);
                }
                com.ss.android.common.util.b.w("ActionReadper quit");
                return;
            }
            com.ss.android.common.util.b.w("can not setup LogReaper");
        }

        private void tryPrepareUpdateConfig() {
            DeviceRegisterManager.addOnDeviceConfigUpdateListener(this);
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.a
        public void onDeviceRegistrationInfoChanged(String str, String str2) {
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.DEVICE_ID_UPDATE);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("device_id", str);
                jSONObject.put("install_id", str2);
                actionQueueItem.obj = jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
            }
            AppLog.this.enqueue(actionQueueItem);
            AppLog.this.mHasUpdateConfig = true;
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.a
        public void onRemoteConfigUpdate(boolean z, boolean z2) {
            if (AppLog.this.mHasUpdateConfig) {
                AppLog.this.mHasUpdateConfig = false;
            } else if (z) {
                AppLog.this.tryUpdateConfig(false, true, z2);
            }
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.a
        public void onDidLoadLocally(boolean z) {
            boolean unused = AppLog.sHasLoadDid = true;
            if (AppLog.sPendingActiveUser) {
                AppLog.activeUserInvokeInternal(AppLog.this.mContext);
            }
        }
    }

    public JSONObject getTimeSync() {
        return this.mTimeSync;
    }

    public static String getAllowPushListJsonStr() {
        return sInstance == null ? "" : sInstance.mAllowPushListJsonStr;
    }

    public static void setAccount(Context context, Account account) {
        DeviceRegisterManager.setAccount(context, account);
    }

    public static void setIsNotRequestSender(boolean z) {
        sIsNotRequestSender = z;
    }

    public static void setNeedAntiCheating(boolean z) {
        DeviceRegisterManager.setAntiCheatingSwitch(z);
    }

    public void setNewUserMode(boolean z) {
        DeviceRegisterManager.setNewUserMode(this.mContext, z);
    }

    public boolean isNewUserMode() {
        return DeviceRegisterManager.isNewUserMode(this.mContext);
    }

    public com.ss.android.deviceregister.newusermode.b newUserMode() {
        return com.ss.android.deviceregister.newusermode.b.getInstance(this.mContext);
    }

    public static void activeUser(Context context) {
        sHasManualInvokeActiveUser = true;
        activeUserInvokeInternal(context.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void activeUserInvokeInternal(Context context) {
        if (!sHasLoadDid) {
            synchronized (AppLog.class) {
                if (!sHasLoadDid) {
                    sPendingActiveUser = true;
                    return;
                }
            }
        }
        sPendingActiveUser = false;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - sFetchActiveTime < 900000 || !l.isNetworkAvailable(context)) {
            return;
        }
        sFetchActiveTime = currentTimeMillis;
        com.ss.android.common.active.a.requestActive(context, ACTIVE_USER_URL(), sChildMode, sActiveOnce);
    }

    public static void onAppQuit() {
        sFetchActiveTime = 0L;
    }

    public static void clearDidAndIid(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DeviceRegisterManager.clearDidAndIid(context, str);
    }

    @Deprecated
    public static void setUseGoogleAdId(boolean z) {
        if (sInitGuard) {
            throw new IllegalStateException("please call before init");
        }
        DeviceRegisterManager.setUseGoogleAdId(z);
    }

    public static void userProfileCheck(UserProfileHelper.UserProfileCheckCallback userProfileCheckCallback) {
        Context context;
        AppLog appLog = sInstance;
        if (appLog != null && (context = appLog.mContext) != null) {
            String serverDeviceId = getServerDeviceId();
            int appId = getAppId();
            String USER_PROFILE_URL = USER_PROFILE_URL();
            if (!TextUtils.isEmpty(serverDeviceId) && appId != 0 && !TextUtils.isEmpty(USER_PROFILE_URL)) {
                if (userProfileCheckCallback != null) {
                    userProfileCheckCallback.onCheckSuccess(String.valueOf(appId), context, serverDeviceId, USER_PROFILE_URL);
                    return;
                }
                return;
            }
        }
        if (userProfileCheckCallback != null) {
            userProfileCheckCallback.onCheckFail();
        }
    }

    public static void registerAbSdkVersionCallback(IAbSdkVersion iAbSdkVersion) {
        sIAbSdkVersion = iAbSdkVersion;
    }

    public static void setAbSDKVersion(String str) {
        sAbSDKVersion = str;
    }

    public static String getAbSDKVersion() {
        IAbSdkVersion iAbSdkVersion = sIAbSdkVersion;
        if (iAbSdkVersion != null) {
            return iAbSdkVersion.getAbSdkVersion(sUserId.toString());
        }
        return sAbSDKVersion;
    }

    public static void registerGlobalEventCallback(GlobalEventCallback globalEventCallback) {
        sGlobalEventCallback = globalEventCallback;
    }

    public static void registerHeaderCustomCallback(b bVar) {
        sIHeaderCustomTimelyCallback = bVar;
    }

    public static b getIHeaderCustomTimelyCallback() {
        return sIHeaderCustomTimelyCallback;
    }

    public static String getAppVersionMinor() {
        return DeviceRegisterManager.getAppVersionMinor();
    }

    public static void setAppVersionMinor(String str) {
        DeviceRegisterManager.setAppVersionMinor(str);
    }

    public static void clearValue(Context context, String str) {
        if (!sInitGuard || TextUtils.isEmpty(str) || context == null) {
            return;
        }
        DeviceRegisterManager.clearValue(context, str);
    }

    public static String getUserUniqueId() {
        return sUserUniqueId;
    }

    public static void setUserUniqueId(String str) {
        if ((!TextUtils.isEmpty(str) || TextUtils.isEmpty(sUserUniqueId)) && (TextUtils.isEmpty(str) || TextUtils.equals(str, sUserUniqueId))) {
            return;
        }
        sUserUniqueId = str;
        AppLog appLog = sInstance;
        if (appLog != null) {
            ActionQueueItem actionQueueItem = new ActionQueueItem(ActionQueueType.UPDATE_USER_UNIQUE_ID);
            actionQueueItem.obj = str;
            appLog.enqueue(actionQueueItem);
        }
    }

    private void updateUserUniqueId(String str) {
        if (this.mLogReaper != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    this.mHeader.remove(KEY_USER_UNIQUE_ID);
                } else {
                    this.mHeader.put(KEY_USER_UNIQUE_ID, str);
                }
                this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
            } catch (Exception unused) {
            }
        }
    }

    public static void setBatchEventInterval(long j) {
        sBatchEventInterval = j;
    }

    public static void setEventFilterEnable(Context context, int i) {
        sEventFilterEnable = i;
        context.getSharedPreferences(com.ss.android.deviceregister.base.a.getSPName(), 0).edit().putInt(KEY_ENABLE_EVENT_FILTER, sEventFilterEnable).commit();
    }

    public static void setChildModeBeforeInit(boolean z) {
        sChildMode = z;
        DeviceRegisterManager.setChildModeBeforeInit(z);
    }

    public static void clearWhenSwitchChildMode(boolean z) {
        clearOrResetWhenSwitchChildMode(z, ActionQueueType.CLEAR_WHEN_SWITCH_CHILD_MODE, 0L, null);
    }

    public static void resetDidWhenSwitchChildMode(Context context, boolean z, long j, n nVar) {
        clearOrResetWhenSwitchChildMode(z, ActionQueueType.RESET_WHEN_SWITCH_CHILD_MODE, j, nVar);
    }

    private static void clearOrResetWhenSwitchChildMode(boolean z, ActionQueueType actionQueueType, long j, n nVar) {
        sChildMode = z;
        AppLog appLog = sInstance;
        if (appLog != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ActionQueueItem actionQueueItem = new ActionQueueItem(actionQueueType);
            actionQueueItem.arg = z ? 1L : 0L;
            actionQueueItem.obj = new Pair(nVar, Long.valueOf(j));
            actionQueueItem.countDownLatch = countDownLatch;
            appLog.enqueue(actionQueueItem);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                com.ss.android.common.util.b.e("clearOrResetWhenSwitchChildMode", e);
            }
        }
    }

    private void doClearWhenSwitchChildMode(boolean z) {
        DeviceRegisterManager.clearWhenSwitchChildMode(z);
        if (z) {
            this.mHeader.remove("openudid");
            this.mHeader.remove("google_aid");
            this.mHeader.remove("device_id");
            this.mHeader.remove("install_id");
        }
        updateHeader(this.mContext, z);
        DBHelper.getInstance(this.mContext).clearAllEvents();
        LogSession logSession = this.mSession;
        boolean z2 = logSession != null ? logSession.non_page : true;
        this.mSession = null;
        tryExtendSession(System.currentTimeMillis(), z2);
    }

    private void doResetWhenSwitchChildMode(boolean z, long j, n nVar) {
        com.ss.android.common.active.a.requestActive(this.mContext, ACTIVE_USER_URL(), z, false);
        DeviceRegisterManager.resetDidWhenSwitchChildMode(z, j, nVar);
        updateHeader(this.mContext, z);
    }

    private void updateHeader(Context context, boolean z) {
        e.getHeader(context, this.mHeader, z);
        if (this.mLogReaper != null) {
            try {
                this.mLogReaper.updateHeader(new JSONObject(this.mHeader, ApplogHeaderUtils.HEADER_KEYS));
            } catch (JSONException e) {
                com.ss.android.common.util.b.e("updateHeader", e);
            }
        }
    }

    public static void setEventFilterByClient(List<String> list, boolean z) {
        sEventFilterFromClient = com.ss.android.common.applog.filter.a.parseFilterFromClient(list, z);
    }

    public static void addLogHttpHeader(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            sLogHttpHeader.remove(str);
        } else {
            sLogHttpHeader.put(str, str2);
        }
    }

    public static Map<String, String> getLogHttpHeader() {
        return sLogHttpHeader;
    }

    public static void flush() {
        AppLog appLog = sInstance;
        if (appLog != null) {
            appLog.enqueue(new ActionQueueItem(ActionQueueType.FLUSH_EVENT));
        }
    }

    private void forceFlushEvent() {
        if (this.mSession != null) {
            LogQueueSwitchSession logQueueSwitchSession = new LogQueueSwitchSession();
            logQueueSwitchSession.old = this.mSession;
            logQueueSwitchSession.isFlush = true;
            enqueue(logQueueSwitchSession);
        }
    }

    public static void setLogDbSizeLimit(long j) {
        if (j > 0) {
            sLogDbSizeLimit = j;
        }
    }

    public static void setInterceptLogSetting(boolean z) {
        sInterceptLogSetting = z;
    }

    public static void setInterceptAppLog(boolean z) {
        sInterceptAppLog = z;
    }

    public static void setActiveOnce(boolean z) {
        sActiveOnce = z;
    }

    public static void setEnableEventUserId(boolean z) {
        sEnableEventUserId = z;
    }

    public static boolean getEnableEventUserId() {
        return sEnableEventUserId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] fillKeyIvForEncryptResp(JSONObject jSONObject, boolean z) {
        boolean z2;
        String[] strArr = null;
        try {
            if (z) {
                if (sEnableEventUserId) {
                    jSONObject.put(KEY_EVENT_UID_ENABLE, 1);
                    z2 = true;
                }
                z2 = false;
            } else {
                if (sEventFilterEnable > 0) {
                    jSONObject.put(KEY_ENABLE_EVENT_FILTER, sEventFilterEnable);
                    z2 = true;
                }
                z2 = false;
            }
            if (z2 && getLogEncryptSwitch()) {
                strArr = com.ss.android.deviceregister.core.cache.internal.c.genRandomKeyAndIv();
                if (com.ss.android.deviceregister.core.cache.internal.c.isValidKeyIv(strArr)) {
                    jSONObject.put(KEY_ENCRYPT_RESP_KEY, strArr[0]);
                    jSONObject.put(KEY_ENCRYPT_RESP_IV, strArr[1]);
                }
            }
        } catch (JSONException e) {
            com.ss.android.common.util.b.e("fillKeyIvForEncryptResp", e);
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean getAdjustTerminate() {
        return sAdjustTerminate;
    }

    public static void setAdjustTerminate(boolean z) {
        sAdjustTerminate = z;
    }

    public static void setTouristMode(boolean z) {
        sIsTouristMode = z;
        DeviceRegisterManager.setTouristMode(z);
    }

    public static void setsGaidTimeOut(long j) {
        DeviceRegisterManager.setGaidTimeOut(j);
    }

    public static boolean isTouristMode() {
        return sIsTouristMode;
    }

    public static void setEnableEventInTouristMode(boolean z) {
        sEnableEventInTouristMode = z;
    }

    public static boolean isEnableEventInTouristMode() {
        return sEnableEventInTouristMode;
    }

    public static void setParamsFilter(com.bytedance.bdinstall.intf.b bVar) {
        NetUtil.setParamsFilter(bVar);
    }

    public static void setLogExpireTime(long j) {
        if (j > LOG_EXPIRE_TIME) {
            sLogExpireTime = j;
        }
    }

    public static void setLogRetryMaxCount(int i) {
        if (i > 10) {
            sLogRetryMaxCount = i;
        }
    }

    public static void setLogger(com.ss.android.common.util.a aVar) {
        com.ss.android.common.util.b.setLogger(aVar);
    }

    public static void setAbortPackMiscIfException(boolean z) {
        sAbortPackMiscIfException = z;
    }

    public static boolean getAbortPackMiscIfException() {
        return sAbortPackMiscIfException;
    }

    public static void setExtendCursorWindowIfOverflow(boolean z) {
        sExtendCursorWindowIfOverflow = z;
    }

    public static boolean getExtendCursorWindowIfOverflow() {
        return sExtendCursorWindowIfOverflow;
    }

    public static void setIgnoreMigration(boolean z) {
        sIgnoreMigration = z;
    }
}
