package com.ss.android.common.applog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.monitor.c;
import com.bytedance.common.utility.l;
import com.bytedance.common.utility.o;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.task.d;
import com.ss.android.common.util.b;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.base.a;
import com.ss.android.deviceregister.base.e;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class LogReaper extends Thread {
    static final String CONTENT_TYPE = "application/octet-stream;tt-data=b";
    static final int NOT_ALLOW_SEND = -1;
    static final int SEND_ERROR = 0;
    static final int SEND_SUCCESS = 200;
    private AtomicLong mBatchEventInterval;
    private final ConcurrentHashMap<String, String> mBlockV1;
    private final ConcurrentHashMap<String, String> mBlockV3;
    private final Context mContext;
    private final SimpleDateFormat mDateFormat;
    private final DisasterRecovery mDisasterRecovery;
    private volatile long mExternalBatchEventInterval;
    private final JSONObject mHeader;
    private long mLastBatchEventTime;
    private volatile long mLatestForgroundSessionTime;
    private long mMinLog;
    private final LinkedList<LogQueueItem> mQueue;
    private volatile long mScanInterval;
    private long mScanTime;
    private int mSendLaunchTimely;
    private LogSession mSession;
    private final List<AppLog.ILogSessionHook> mSessionHookList;
    private final AtomicBoolean mStopFlag;
    private volatile JSONObject mTimeSync;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LogReaper(Context context, JSONObject jSONObject, LinkedList<LogQueueItem> linkedList, AtomicBoolean atomicBoolean, List<AppLog.ILogSessionHook> list, LogSession logSession, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        super("LogReaper");
        this.mDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        this.mMinLog = 0L;
        this.mScanTime = 0L;
        this.mLastBatchEventTime = 0L;
        this.mBatchEventInterval = new AtomicLong();
        this.mExternalBatchEventInterval = 60000L;
        this.mSendLaunchTimely = 1;
        this.mTimeSync = null;
        this.mScanInterval = 120000L;
        this.mContext = context;
        this.mHeader = jSONObject;
        this.mQueue = linkedList;
        this.mStopFlag = atomicBoolean;
        this.mSessionHookList = list;
        updateSession(logSession);
        this.mBlockV1 = concurrentHashMap;
        this.mBlockV3 = concurrentHashMap2;
        this.mDisasterRecovery = new DisasterRecovery(context);
        for (String str : AppLog.APPLOG_URL()) {
            this.mDisasterRecovery.registerUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBatchEventInterval(long j) {
        this.mExternalBatchEventInterval = j;
        this.mBatchEventInterval.set(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSendLaunchTimely(int i) {
        this.mSendLaunchTimely = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setTimeSync(JSONObject jSONObject) {
        this.mTimeSync = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void updateHeader(JSONObject jSONObject) {
        try {
            for (String str : ApplogHeaderUtils.HEADER_KEYS) {
                this.mHeader.put(str, jSONObject.opt(str));
            }
        } catch (Exception e) {
            b.e("updateHeader exception: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void filterHeader() {
        e.filterHeader(this.mHeader);
    }

    private synchronized void processItem(LogQueueItem logQueueItem) {
        d dVar;
        if (logQueueItem == null) {
            return;
        }
        if (!AppLog.isTouristMode() || AppLog.isEnableEventInTouristMode()) {
            if (logQueueItem instanceof LogQueueSwitchSession) {
                LogQueueSwitchSession logQueueSwitchSession = (LogQueueSwitchSession) logQueueItem;
                if (logQueueSwitchSession.isFlush) {
                    switchSession(logQueueSwitchSession.old, null, true, logQueueSwitchSession.min_event, false, true);
                    trimLogDb();
                } else {
                    switchSession(logQueueSwitchSession.old, logQueueSwitchSession.launch_session, logQueueSwitchSession.event_only, logQueueSwitchSession.min_event);
                    updateSession(logQueueSwitchSession.launch_session);
                    this.mLastBatchEventTime = System.currentTimeMillis();
                }
            } else if (logQueueItem instanceof LogQueueCleanSession) {
                batchSession(((LogQueueCleanSession) logQueueItem).max_session);
            } else if ((logQueueItem instanceof LogQueueSaveAndSendTaskSession) && (dVar = ((LogQueueSaveAndSendTaskSession) logQueueItem).taskSession) != null) {
                JSONObject jSONObject = new JSONObject();
                e.copy(this.mHeader, jSONObject);
                Pair<Long, String> saveTaskSession = TaskSessionDao.inst(this.mContext).saveTaskSession(dVar, jSONObject);
                if (saveTaskSession != null) {
                    long longValue = ((Long) saveTaskSession.first).longValue();
                    String str = (String) saveTaskSession.second;
                    if (longValue > 0) {
                        trySendLog(str, longValue);
                    }
                }
            }
        }
    }

    private void trySendLog(String str, long j) {
        int sendBatchLog;
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        if (l.isNetworkAvailable(this.mContext)) {
            boolean z = false;
            try {
                b.i("begin to trySendLog");
                sendBatchLog = sendBatchLog(AppLog.APPLOG_URL(), str, true);
            } catch (Throwable th) {
                b.e("trySendLog exception: ", th);
            }
            if (sendBatchLog == -1) {
                return;
            }
            if (sendBatchLog == 200) {
                z = true;
            }
            AppLogMonitor.recordPack(str, z ? c.EnumC0066c.success : c.EnumC0066c.f_net);
            LogItem log = dBHelper.getLog(j - 1);
            boolean onLogSent = dBHelper.onLogSent(j, z);
            if (z || !onLogSent) {
                return;
            }
            AppLogMonitor.recordPack(log.value, c.EnumC0066c.f_expire);
        }
    }

    private void batchSession(long j) {
        if (j <= 0) {
            return;
        }
        b.d("try to batch session  id < " + j);
        LogSession session = DBHelper.getInstance(this.mContext).getSession(j);
        if (session != null) {
            switchSession(session, null, false, 0L);
            LogQueueCleanSession logQueueCleanSession = new LogQueueCleanSession();
            logQueueCleanSession.max_session = session.id;
            synchronized (this.mQueue) {
                this.mQueue.add(logQueueCleanSession);
            }
        }
    }

    private void switchSession(LogSession logSession, LogSession logSession2, boolean z, long j) {
        switchSession(logSession, logSession2, z, j, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012d  */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void switchSession(LogSession logSession, LogSession logSession2, boolean z, long j, boolean z2, boolean z3) {
        int i;
        boolean z4;
        List<Long> teaEventIndexFromData;
        int sendBatchLog;
        if (!AppLog.isTouristMode() || AppLog.isEnableEventInTouristMode()) {
            long waitDid = AppLog.getWaitDid();
            if (waitDid != -1) {
                com.ss.android.deviceregister.core.e.tryWaitDeviceInit(this.mContext, waitDid);
                if (!existDid()) {
                    String deviceId = DeviceRegisterManager.getDeviceId();
                    if (!NetUtil.isBadId(deviceId)) {
                        synchronized (this) {
                            try {
                                this.mHeader.put("device_id", deviceId);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            DBHelper dBHelper = DBHelper.getInstance(this.mContext);
            if (logSession == null && logSession2 == null) {
                return;
            }
            if (logSession != null) {
                if (existDid()) {
                    long[] jArr = new long[1];
                    if (z) {
                        jArr[0] = j;
                    } else {
                        jArr[0] = 0;
                    }
                    List<AppLog.ILogSessionHook> list = this.mSessionHookList;
                    String[] strArr = new String[1];
                    JSONObject jSONObject = new JSONObject();
                    synchronized (this) {
                        e.copy(this.mHeader, jSONObject);
                    }
                    com.service.middleware.applog.b iHeaderCustomTimelyCallback = AppLog.getIHeaderCustomTimelyCallback();
                    if (iHeaderCustomTimelyCallback != null) {
                        iHeaderCustomTimelyCallback.updateHeader(jSONObject);
                    }
                    long batchSession = dBHelper.batchSession(logSession, logSession2, jSONObject, z, jArr, strArr, list, z2, this.mTimeSync);
                    if (batchSession > 0) {
                        String str = strArr[0];
                        if (jArr[0] <= j || !(z2 || z3)) {
                            i = 1;
                        } else {
                            LogQueueSwitchSession logQueueSwitchSession = new LogQueueSwitchSession();
                            logQueueSwitchSession.old = logSession;
                            logQueueSwitchSession.launch_session = logSession2;
                            i = 1;
                            logQueueSwitchSession.event_only = true;
                            logQueueSwitchSession.min_event = jArr[0];
                            logQueueSwitchSession.isFlush = z3;
                            synchronized (this.mQueue) {
                                this.mQueue.add(logQueueSwitchSession);
                            }
                        }
                        if (AppLog.getAdjustTerminate()) {
                            LogItem logItem = new LogItem();
                            logItem.id = batchSession;
                            logItem.value = str;
                            logItem.type = 0;
                            boolean checkHistoryTerminate = checkHistoryTerminate(logItem);
                            String str2 = logItem.value;
                            if (!checkHistoryTerminate) {
                                return;
                            } else {
                                str = str2;
                            }
                        }
                        if (l.isNetworkAvailable(this.mContext)) {
                            try {
                                b.i("switchSession begin to send batch logs");
                                sendBatchLog = sendBatchLog(AppLog.APPLOG_URL(), str, i);
                            } catch (Throwable th) {
                                th = th;
                                z4 = false;
                            }
                            if (sendBatchLog == -1) {
                                return;
                            }
                            boolean z5 = sendBatchLog == 200;
                            if (z5 && logSession2 != null) {
                                try {
                                    if (existDid()) {
                                        logSession2.launch_sent = i;
                                        dBHelper.setSessionLaunchSent(logSession2.id);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z4 = z5;
                                    b.e("switchSession send batch logs exception: ", th);
                                    z5 = z4;
                                    teaEventIndexFromData = getTeaEventIndexFromData(str);
                                    AppLogMonitor.recordPack(str, !z5 ? c.EnumC0066c.success : c.EnumC0066c.f_net);
                                    boolean onLogSent = dBHelper.onLogSent(batchSession, z5);
                                    if (!z5) {
                                        Object[] objArr = new Object[i];
                                        objArr[0] = teaEventIndexFromData;
                                        LogTrace.notifyLogTrace(3, 0, objArr);
                                        Object[] objArr2 = new Object[i];
                                        objArr2[0] = getTerminateSessionIdFromData(str);
                                        LogTrace.notifyLogTrace(4, 0, objArr2);
                                        AppLogMonitor.recordPack(str, c.EnumC0066c.f_expire);
                                    }
                                    if (z5) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            }
                            teaEventIndexFromData = getTeaEventIndexFromData(str);
                            AppLogMonitor.recordPack(str, !z5 ? c.EnumC0066c.success : c.EnumC0066c.f_net);
                            boolean onLogSent2 = dBHelper.onLogSent(batchSession, z5);
                            if (!z5 && onLogSent2) {
                                Object[] objArr3 = new Object[i];
                                objArr3[0] = teaEventIndexFromData;
                                LogTrace.notifyLogTrace(3, 0, objArr3);
                                Object[] objArr22 = new Object[i];
                                objArr22[0] = getTerminateSessionIdFromData(str);
                                LogTrace.notifyLogTrace(4, 0, objArr22);
                                AppLogMonitor.recordPack(str, c.EnumC0066c.f_expire);
                            }
                            if (z5 || this.mMinLog >= 0) {
                                return;
                            }
                            this.mMinLog = batchSession;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (logSession2 == null || !l.isNetworkAvailable(this.mContext) || this.mSendLaunchTimely <= 0 || logSession2.non_page) {
                return;
            }
            try {
                if (existDid()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("magic_tag", "ss_app_log");
                    JSONObject jSONObject3 = new JSONObject();
                    synchronized (this) {
                        e.copy(this.mHeader, jSONObject3);
                    }
                    ApplogHeaderUtils.updateAppLogHeader(this.mContext, jSONObject3);
                    com.service.middleware.applog.b iHeaderCustomTimelyCallback2 = AppLog.getIHeaderCustomTimelyCallback();
                    if (iHeaderCustomTimelyCallback2 != null) {
                        iHeaderCustomTimelyCallback2.updateHeader(jSONObject3);
                    }
                    jSONObject2.put("header", jSONObject3);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(AppLog.KEY_DATETIME, AppLog.formatDate(logSession2.timestamp));
                    jSONObject4.put("session_id", logSession2.value);
                    jSONObject4.put(AppLog.KEY_LOCAL_TIME_MS, logSession2.timestamp);
                    jSONObject4.put(AppLog.KEY_EVENT_INDEX, logSession2.eventIndex);
                    if (logSession2.non_page) {
                        jSONObject4.put(com.bytedance.crash.entity.b.IS_BACKGROUND, true);
                    }
                    if (!TextUtils.isEmpty(AppLog.getAbSDKVersion())) {
                        jSONObject4.put(AppLog.KEY_AB_SDK_VERSION, AppLog.getAbSDKVersion());
                    }
                    jSONArray.put(jSONObject4);
                    jSONObject2.put(EventVerify.TYPE_LAUNCH, jSONArray);
                    AppLog.fillKeyIvForEncryptResp(jSONObject2, true);
                    AppLogMonitor.record(c.a.launch, c.EnumC0066c.init);
                    b.i("send launch: " + logSession2.toString());
                    if (200 == sendBatchLog(AppLog.APPLOG_URL(), jSONObject2.toString(), true)) {
                        logSession2.launch_sent = true;
                        dBHelper.setSessionLaunchSent(logSession2.id);
                        dBHelper.mSendTimelySuccessLaunchSet.add(Long.valueOf(logSession2.id));
                        AppLogMonitor.record(c.a.launch, c.EnumC0066c.success);
                    } else {
                        AppLogMonitor.record(c.a.launch, c.EnumC0066c.f_net);
                    }
                    dBHelper.mSendTimelyLaunchSet.add(Long.valueOf(logSession2.id));
                    AppLogMonitor.record(c.a.launch, c.EnumC0066c.is_first_launch);
                    if (EventVerify.inst().isEnable()) {
                        EventVerify.inst().putEvent(EventVerify.TYPE_LAUNCH, jSONArray);
                    }
                }
            } catch (Throwable th3) {
                AppLogMonitor.record(c.a.launch, c.EnumC0066c.f_exception);
                b.e("send launch exception: ", th3);
            }
        }
    }

    private boolean existDid() {
        try {
            return !o.isEmpty(this.mHeader.optString("device_id", ""));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (com.ss.android.deviceregister.core.cache.internal.c.isValidKeyIv(r8) == false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0102 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd A[Catch: all -> 0x0212, TryCatch #2 {all -> 0x0212, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001e, B:11:0x0022, B:12:0x002e, B:15:0x0037, B:18:0x005d, B:20:0x0061, B:31:0x0089, B:33:0x00bd, B:37:0x00c5, B:39:0x00ec, B:103:0x0102, B:105:0x010a, B:43:0x011e, B:45:0x0124, B:46:0x0144, B:48:0x0152, B:49:0x016b, B:51:0x016f, B:90:0x0200, B:92:0x0206, B:94:0x020a, B:99:0x0158, B:101:0x0164, B:111:0x0099, B:116:0x00ad), top: B:2:0x000e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0124 A[Catch: all -> 0x0212, TryCatch #2 {all -> 0x0212, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001e, B:11:0x0022, B:12:0x002e, B:15:0x0037, B:18:0x005d, B:20:0x0061, B:31:0x0089, B:33:0x00bd, B:37:0x00c5, B:39:0x00ec, B:103:0x0102, B:105:0x010a, B:43:0x011e, B:45:0x0124, B:46:0x0144, B:48:0x0152, B:49:0x016b, B:51:0x016f, B:90:0x0200, B:92:0x0206, B:94:0x020a, B:99:0x0158, B:101:0x0164, B:111:0x0099, B:116:0x00ad), top: B:2:0x000e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0152 A[Catch: all -> 0x0212, TryCatch #2 {all -> 0x0212, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001e, B:11:0x0022, B:12:0x002e, B:15:0x0037, B:18:0x005d, B:20:0x0061, B:31:0x0089, B:33:0x00bd, B:37:0x00c5, B:39:0x00ec, B:103:0x0102, B:105:0x010a, B:43:0x011e, B:45:0x0124, B:46:0x0144, B:48:0x0152, B:49:0x016b, B:51:0x016f, B:90:0x0200, B:92:0x0206, B:94:0x020a, B:99:0x0158, B:101:0x0164, B:111:0x0099, B:116:0x00ad), top: B:2:0x000e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016f A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #2 {all -> 0x0212, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001e, B:11:0x0022, B:12:0x002e, B:15:0x0037, B:18:0x005d, B:20:0x0061, B:31:0x0089, B:33:0x00bd, B:37:0x00c5, B:39:0x00ec, B:103:0x0102, B:105:0x010a, B:43:0x011e, B:45:0x0124, B:46:0x0144, B:48:0x0152, B:49:0x016b, B:51:0x016f, B:90:0x0200, B:92:0x0206, B:94:0x020a, B:99:0x0158, B:101:0x0164, B:111:0x0099, B:116:0x00ad), top: B:2:0x000e, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0178 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:53:0x0172, B:55:0x0178, B:57:0x017e, B:60:0x0197, B:62:0x019d, B:64:0x01a4, B:66:0x01ae, B:68:0x01b3, B:71:0x01b6, B:73:0x01c2, B:75:0x01c8, B:77:0x01cf, B:79:0x01d9, B:81:0x01de, B:84:0x01e1, B:86:0x01ee, B:87:0x01f3, B:89:0x01fb), top: B:52:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0158 A[Catch: all -> 0x0212, TryCatch #2 {all -> 0x0212, blocks: (B:3:0x000e, B:5:0x0014, B:7:0x0018, B:9:0x001e, B:11:0x0022, B:12:0x002e, B:15:0x0037, B:18:0x005d, B:20:0x0061, B:31:0x0089, B:33:0x00bd, B:37:0x00c5, B:39:0x00ec, B:103:0x0102, B:105:0x010a, B:43:0x011e, B:45:0x0124, B:46:0x0144, B:48:0x0152, B:49:0x016b, B:51:0x016f, B:90:0x0200, B:92:0x0206, B:94:0x020a, B:99:0x0158, B:101:0x0164, B:111:0x0099, B:116:0x00ad), top: B:2:0x000e, inners: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int sendLog(int i, String[] strArr, String str, boolean z) {
        DisasterRecovery disasterRecovery;
        String filterQuery;
        byte[] bytes;
        byte[] bArr;
        Map<String, String> logHttpHeader;
        String sendRawLog;
        boolean z2;
        long optLong;
        DisasterRecovery disasterRecovery2;
        DisasterRecovery disasterRecovery3;
        String[] strArr2;
        String[] strArr3;
        DisasterRecovery disasterRecovery4;
        String str2 = strArr[i];
        try {
            if (AppLog.getLogRecoverySwitch() && (disasterRecovery4 = this.mDisasterRecovery) != null && !disasterRecovery4.isCanSend(str2)) {
                if (AppLog.sCustomInfo != null) {
                    AppLog.sCustomInfo.monitorEvent("service_monitor", "applog_send_tuibi", 0, null, null);
                }
                AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_congestion_control);
                return -1;
            }
            filterQuery = NetUtil.filterQuery(NetUtil.addCommonParams(str2, true), NetUtil.KEYS_REPORT_QUERY);
            bytes = str.getBytes("UTF-8");
            bArr = (byte[]) bytes.clone();
            logHttpHeader = AppLog.getLogHttpHeader();
            if (!o.isEmpty(filterQuery) && z && this.mContext != null && AppLog.getLogEncryptSwitch()) {
                strArr2 = null;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    strArr3 = new String[]{jSONObject.optString(AppLog.KEY_ENCRYPT_RESP_KEY), jSONObject.optString(AppLog.KEY_ENCRYPT_RESP_IV)};
                } catch (Throwable unused) {
                }
            } else {
                sendRawLog = NetUtil.sendRawLog(filterQuery, bytes, true, CONTENT_TYPE, false, logHttpHeader, false, true);
            }
            if (sendRawLog != null && sendRawLog.length() != 0) {
                b.d("app_log response: " + sendRawLog);
                JSONObject jSONObject2 = new JSONObject(sendRawLog);
                z2 = !"ss_app_log".equals(jSONObject2.optString("magic_tag")) && "success".equals(jSONObject2.optString("message"));
                if (z2) {
                    try {
                        long optLong2 = jSONObject2.optLong("server_time");
                        if (optLong2 > 0) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("server_time", optLong2);
                            jSONObject3.put("local_time", System.currentTimeMillis() / 1000);
                            this.mTimeSync = jSONObject3;
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (AppLog.getEnableEventUserId()) {
                    AppLog.sUserIdFromResp = jSONObject2.optLong("user_id");
                    AppLog.sUserTypeFromResp = jSONObject2.optInt(AppLog.KEY_USER_TYPE);
                    AppLog.sUserIsLoginFromResp = jSONObject2.optInt(AppLog.KEY_USER_IS_LOGIN);
                    AppLog.sUserIsAuthFromResp = jSONObject2.optInt(AppLog.KEY_USER_IS_AUTH);
                }
                optLong = jSONObject2.optLong("batch_event_interval", 0L) * 1000;
                if (!AppLog.checkValidInterval(optLong)) {
                    this.mBatchEventInterval.set(optLong);
                } else if (this.mExternalBatchEventInterval != this.mBatchEventInterval.get()) {
                    this.mBatchEventInterval.set(this.mExternalBatchEventInterval);
                }
                disasterRecovery2 = this.mDisasterRecovery;
                if (disasterRecovery2 != null) {
                    disasterRecovery2.updateRatioDowngradeParams(jSONObject2);
                }
                try {
                    if (AppLog.getLogRecoverySwitch()) {
                        if (jSONObject2.optJSONObject("blocklist") != null) {
                            b.d(jSONObject2.optJSONObject("blocklist").toString());
                            JSONArray optJSONArray = jSONObject2.optJSONObject("blocklist").optJSONArray("v1");
                            if (optJSONArray != null && optJSONArray.length() > 0) {
                                int length = optJSONArray.length();
                                for (int i2 = 0; i2 < length; i2++) {
                                    String string = optJSONArray.getString(i2);
                                    if (!o.isEmpty(string)) {
                                        this.mBlockV1.put(string, "block");
                                    }
                                }
                            }
                            JSONArray optJSONArray2 = jSONObject2.optJSONObject("blocklist").optJSONArray("v3");
                            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                                int length2 = optJSONArray2.length();
                                for (int i3 = 0; i3 < length2; i3++) {
                                    String string2 = optJSONArray2.getString(i3);
                                    if (!o.isEmpty(string2)) {
                                        this.mBlockV3.put(string2, "block");
                                    }
                                }
                            }
                        } else {
                            b.d("block list is empty");
                            if (!this.mBlockV1.isEmpty()) {
                                this.mBlockV1.clear();
                            }
                            if (!this.mBlockV3.isEmpty()) {
                                this.mBlockV3.clear();
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                if (AppLog.getLogRecoverySwitch() && (disasterRecovery3 = this.mDisasterRecovery) != null) {
                    disasterRecovery3.handleSuccess(i, strArr);
                }
                return !z2 ? 200 : 0;
            }
            return 0;
            strArr2 = strArr3;
            try {
                sendRawLog = NetUtil.sendEncryptLog(filterQuery, bArr, this.mContext, false, strArr2, str, logHttpHeader, false, true);
            } catch (RuntimeException unused4) {
                AppLogMonitor.recordPack(str, c.EnumC0066c.f_to_bytes);
                sendRawLog = NetUtil.sendRawLog(filterQuery, bytes, true, CONTENT_TYPE, false, logHttpHeader, false, true);
            }
            if (sendRawLog != null) {
                return 0;
            }
            b.d("app_log response: " + sendRawLog);
            JSONObject jSONObject22 = new JSONObject(sendRawLog);
            if ("ss_app_log".equals(jSONObject22.optString("magic_tag"))) {
            }
            if (z2) {
            }
            if (AppLog.getEnableEventUserId()) {
            }
            optLong = jSONObject22.optLong("batch_event_interval", 0L) * 1000;
            if (!AppLog.checkValidInterval(optLong)) {
            }
            disasterRecovery2 = this.mDisasterRecovery;
            if (disasterRecovery2 != null) {
            }
            if (AppLog.getLogRecoverySwitch()) {
            }
            if (AppLog.getLogRecoverySwitch()) {
                disasterRecovery3.handleSuccess(i, strArr);
            }
            if (!z2) {
            }
            sendRawLog = NetUtil.sendEncryptLog(filterQuery, bArr, this.mContext, false, strArr2, str, logHttpHeader, false, true);
            if (sendRawLog != null) {
            }
        } catch (Throwable th) {
            if (AppLog.getLogRecoverySwitch() && (disasterRecovery = this.mDisasterRecovery) != null) {
                disasterRecovery.handleException(i, strArr, th);
            }
            throw th;
        }
    }

    static List<Long> getTeaEventIndexFromData(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray optJSONArray = jSONObject.optJSONArray("event_v3");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(Long.valueOf(optJSONArray.getJSONObject(i).getLong(AppLog.KEY_EVENT_INDEX)));
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("event");
                if (optJSONArray2 != null) {
                    int length2 = optJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        arrayList.add(Long.valueOf(optJSONArray2.getJSONObject(i2).getLong(AppLog.KEY_EVENT_INDEX)));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> getTerminateSessionIdFromData(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONArray optJSONArray = new JSONObject(str).optJSONArray(EventVerify.TYPE_TERMINATE);
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String optString = optJSONArray.getJSONObject(i).optString("session_id", "");
                        if (!TextUtils.isEmpty(optString)) {
                            arrayList.add(optString);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return arrayList;
    }

    private void cleanLog() {
        DBHelper.getInstance(this.mContext).cleanExpireLog();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean scanLog() {
        int i;
        boolean z;
        if ((AppLog.isTouristMode() && !AppLog.isEnableEventInTouristMode()) || !l.isNetworkAvailable(this.mContext)) {
            return false;
        }
        if (this.mMinLog < 0 && System.currentTimeMillis() - this.mScanTime > this.mScanInterval) {
            this.mMinLog = 0L;
            cleanLog();
            this.mScanTime = System.currentTimeMillis();
        }
        if (this.mMinLog < 0) {
            return false;
        }
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        LogItem log = dBHelper.getLog(this.mMinLog);
        if (log == null) {
            this.mMinLog = -1L;
            return false;
        }
        if (this.mMinLog < log.id) {
            this.mMinLog = log.id;
        } else {
            this.mMinLog++;
        }
        if (log.value == null || log.value.length() == 0 || (AppLog.getAdjustTerminate() && !checkHistoryTerminate(log))) {
            return true;
        }
        if (AppLog.getWaitDid() != -1) {
            try {
                JSONObject jSONObject = new JSONObject(log.value);
                JSONObject optJSONObject = jSONObject.optJSONObject("header");
                String optString = this.mHeader.optString("device_id");
                if (optJSONObject == null) {
                    if (NetUtil.isBadId(optString)) {
                        return false;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    synchronized (this) {
                        e.copy(this.mHeader, jSONObject2);
                    }
                    jSONObject.put("header", jSONObject2);
                    log.value = jSONObject.toString();
                } else if (NetUtil.isBadId(optJSONObject.optString("device_id"))) {
                    if (NetUtil.isBadId(optString)) {
                        return false;
                    }
                    optJSONObject.put("device_id", optString);
                    jSONObject.put("header", optJSONObject);
                    log.value = jSONObject.toString();
                }
            } catch (Throwable unused) {
            }
        }
        try {
            if (log.type == 0) {
                printScanLogInfo(log);
                i = sendBatchLog(AppLog.APPLOG_URL(), log.value, true);
            } else {
                i = 200;
            }
        } catch (Throwable th) {
            b.e("scanLog send exception: ", th);
            i = 0;
        }
        if (i == 200) {
            z = true;
            if (i != -1) {
                return true;
            }
            AppLogMonitor.recordPack(log.value, z ? c.EnumC0066c.success : c.EnumC0066c.f_net);
            List<Long> teaEventIndexFromData = log.type == 0 ? getTeaEventIndexFromData(log.value) : null;
            String str = log.value;
            boolean onLogSent = dBHelper.onLogSent(log.id, z);
            if (!z && onLogSent && log.type == 0) {
                if (teaEventIndexFromData != null) {
                    LogTrace.notifyLogTrace(3, 0, new Object[]{teaEventIndexFromData});
                }
                LogTrace.notifyLogTrace(4, 0, new Object[]{getTerminateSessionIdFromData(str)});
                AppLogMonitor.recordPack(str, c.EnumC0066c.f_expire);
            }
            return true;
        }
        z = false;
        if (i != -1) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00cf A[EDGE_INSN: B:94:0x00cf->B:55:0x00cf BREAK  A[LOOP:1: B:3:0x001a->B:93:0x001a], SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        LogQueueItem logQueueItem;
        long j;
        LogQueueItem poll;
        long j2;
        b.i("LogReaper start");
        cleanLog();
        this.mScanTime = System.currentTimeMillis();
        this.mLastBatchEventTime = System.currentTimeMillis();
        LogQueueItem logQueueItem2 = null;
        loop0: while (true) {
            int i = 0;
            while (true) {
                if (logQueueItem2 == null) {
                    synchronized (this.mQueue) {
                        if (this.mStopFlag.get()) {
                            break loop0;
                        } else if (!this.mQueue.isEmpty()) {
                            logQueueItem2 = this.mQueue.poll();
                        }
                    }
                }
                logQueueItem = logQueueItem2;
                if (logQueueItem != null) {
                    processItem(logQueueItem);
                    logQueueItem2 = null;
                } else {
                    long j3 = this.mBatchEventInterval.get();
                    long j4 = j3 < 10000 ? j3 <= 0 ? 0L : 10000L : j3;
                    LogSession logSession = this.mSession;
                    long j5 = (logSession == null || logSession.non_page) ? 0L : logSession.id;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (j4 > 0 && j5 > 0) {
                        if (currentTimeMillis - this.mLastBatchEventTime <= j4) {
                            j2 = j4;
                        } else if (l.isNetworkAvailable(this.mContext)) {
                            this.mLastBatchEventTime = currentTimeMillis;
                            b.i("batch event by interval: " + j4);
                            j2 = j4;
                            switchSession(logSession, null, true, 0L, false, false);
                        }
                        j = j2;
                        if (!scanLog()) {
                            break;
                        }
                        if (AppLog.getLogRecoverySwitch() && (i = i + 1) > 4) {
                            this.mMinLog = -1L;
                            break;
                        }
                        logQueueItem2 = logQueueItem;
                    }
                    j = 0;
                    if (!scanLog()) {
                    }
                }
            }
            synchronized (this.mQueue) {
                if (this.mQueue.isEmpty()) {
                    if (j > 0) {
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            long j6 = this.mLastBatchEventTime;
                            long j7 = currentTimeMillis2 - j6;
                            if (j6 != 0) {
                                if (j7 >= j) {
                                    j = 0;
                                } else if (j7 >= 0) {
                                    j -= j7;
                                }
                            }
                            b.v("wait for batch event " + j);
                            if (j != 0) {
                                this.mQueue.wait(j);
                            }
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        this.mQueue.wait();
                    }
                    if (this.mStopFlag.get()) {
                        break;
                    } else {
                        poll = logQueueItem;
                    }
                } else {
                    poll = this.mQueue.poll();
                }
            }
            logQueueItem2 = poll;
        }
        b.d("LogReaper quit");
    }

    private int sendBatchLog(String[] strArr, String str, boolean z) {
        int checkRatioDowngrade;
        if (AppLog.sInterceptAppLog) {
            checkRatioDowngrade = -1;
        } else {
            DisasterRecovery disasterRecovery = this.mDisasterRecovery;
            checkRatioDowngrade = disasterRecovery != null ? disasterRecovery.checkRatioDowngrade(this.mBatchEventInterval.get()) : 0;
        }
        if (-1 == checkRatioDowngrade) {
            AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_backoff_ratio);
            return -1;
        }
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < strArr.length && (checkRatioDowngrade = sendLog(i, strArr, str, z)) != 200; i++) {
            }
        }
        return checkRatioDowngrade;
    }

    private void updateSession(LogSession logSession) {
        this.mSession = logSession;
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(a.getSPName(), 0);
        this.mLatestForgroundSessionTime = sharedPreferences.getLong("latest_forground_session_time", 0L);
        StringBuilder sb = new StringBuilder();
        sb.append("updateSession last session time: ");
        sb.append(this.mLatestForgroundSessionTime);
        sb.append(", ");
        sb.append(logSession == null ? "null" : logSession.toString());
        b.i(sb.toString());
        if (logSession == null || logSession.non_page) {
            return;
        }
        this.mLatestForgroundSessionTime = logSession.timestamp;
        sharedPreferences.edit().putLong("latest_forground_session_time", this.mLatestForgroundSessionTime).apply();
    }

    private boolean checkHistoryTerminate(LogItem logItem) {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        JSONObject jSONObject2;
        long j;
        String format = this.mDateFormat.format(new Date(System.currentTimeMillis()));
        if (format.equals(this.mDateFormat.format(Long.valueOf(this.mLatestForgroundSessionTime)))) {
            return true;
        }
        try {
            jSONObject = new JSONObject(logItem.value);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null || jSONObject.isNull(EventVerify.TYPE_TERMINATE) || (optJSONArray = jSONObject.optJSONArray(EventVerify.TYPE_TERMINATE)) == null || optJSONArray.length() <= 0 || (optJSONObject = optJSONArray.optJSONObject(0)) == null) {
            return true;
        }
        String optString = optJSONObject.optString(AppLog.KEY_DATETIME);
        if (TextUtils.isEmpty(optString) || optString.startsWith(format)) {
            return true;
        }
        try {
            jSONObject2 = jSONObject;
            j = (optJSONObject.optInt(AppLog.KEY_DURATION) * 1000) + AppLog.sDateFormat.parse(optString).getTime();
        } catch (ParseException e) {
            jSONObject2 = jSONObject;
            b.e("checkHistoryTerminate", e);
            j = 0;
        }
        if (format.equals(this.mDateFormat.format(new Date(j)))) {
            return true;
        }
        JSONObject jSONObject3 = jSONObject2;
        if (jSONObject3.isNull("event") && jSONObject3.isNull("event_v3") && jSONObject3.isNull(EventVerify.TYPE_LOG_DATA) && jSONObject3.isNull(EventVerify.TYPE_ITEM_IMPRESSION) && jSONObject3.isNull(EventVerify.TYPE_LAUNCH)) {
            AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_filter_terminate);
            return false;
        }
        try {
            DBHelper dBHelper = DBHelper.getInstance(this.mContext);
            jSONObject3.remove(EventVerify.TYPE_TERMINATE);
            String jSONObject4 = jSONObject3.toString();
            logItem.value = jSONObject4;
            dBHelper.updateLogData(logItem.id, jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(EventVerify.TYPE_TERMINATE, optJSONArray);
            jSONObject5.put("magic_tag", "ss_app_log");
            if (!jSONObject3.isNull("time_sync")) {
                jSONObject5.put("time_sync", jSONObject3.optJSONObject("time_sync"));
            }
            jSONObject5.put("header", jSONObject3.optJSONObject("header"));
            jSONObject5.put("_gen_time", jSONObject3.optLong("_gen_time"));
            dBHelper.insertLog(jSONObject5.toString(), 0);
            AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_split_terminate);
            return true;
        } catch (Throwable th) {
            b.e("checkHistoryTerminate", th);
            return true;
        }
    }

    private void printScanLogInfo(LogItem logItem) {
        StringBuilder sb = new StringBuilder("scan log: ");
        if (logItem == null) {
            sb.append("null");
        } else {
            sb.append(logItem.id);
            sb.append(",");
            sb.append(logItem.timestamp);
            sb.append(",");
            sb.append(logItem.retry_count);
            sb.append(",");
            sb.append(logItem.retry_time);
            sb.append(";");
            String str = logItem.value;
            if (TextUtils.isEmpty(str)) {
                sb.append(0);
            } else {
                sb.append(str.length());
                sb.append(";");
                JSONObject jSONObject = null;
                try {
                    jSONObject = new JSONObject(str);
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    sb.append("null");
                } else {
                    JSONArray optJSONArray = jSONObject.optJSONArray(EventVerify.TYPE_TERMINATE);
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                            if (optJSONObject != null) {
                                sb.append("terminate: ");
                                sb.append(optJSONObject.optString("session_id"));
                                sb.append(",");
                                sb.append(optJSONObject.optString(AppLog.KEY_DATETIME));
                                sb.append(",");
                                sb.append(optJSONObject.optLong(AppLog.KEY_LOCAL_TIME_MS));
                                sb.append(",");
                                sb.append(optJSONObject.optInt(AppLog.KEY_DURATION));
                                sb.append(";");
                            }
                        }
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("event");
                    if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                        sb.append("event: ");
                        sb.append(optJSONArray2.length());
                        sb.append(";");
                    }
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("event_v3");
                    if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                        sb.append("eventV3: ");
                        sb.append(optJSONArray3.length());
                        sb.append(";");
                    }
                    JSONArray optJSONArray4 = jSONObject.optJSONArray(EventVerify.TYPE_LAUNCH);
                    if (optJSONArray4 != null && optJSONArray4.length() > 0) {
                        for (int i2 = 0; i2 < optJSONArray4.length(); i2++) {
                            JSONObject optJSONObject2 = optJSONArray4.optJSONObject(i2);
                            if (optJSONObject2 != null) {
                                sb.append("launch: ");
                                sb.append(optJSONObject2.optString("session_id"));
                                sb.append(",");
                                sb.append(optJSONObject2.optString(AppLog.KEY_DATETIME));
                                sb.append(",");
                                sb.append(optJSONObject2.optLong(AppLog.KEY_LOCAL_TIME_MS));
                                sb.append(",");
                                sb.append(optJSONObject2.optBoolean(com.bytedance.crash.entity.b.IS_BACKGROUND));
                                sb.append(";");
                            }
                        }
                    }
                    JSONArray optJSONArray5 = jSONObject.optJSONArray(EventVerify.TYPE_LOG_DATA);
                    if (optJSONArray5 != null && optJSONArray5.length() > 0) {
                        sb.append("misc: ");
                        sb.append(optJSONArray5.length());
                        sb.append(";");
                    }
                    JSONArray optJSONArray6 = jSONObject.optJSONArray(EventVerify.TYPE_ITEM_IMPRESSION);
                    if (optJSONArray6 != null && optJSONArray6.length() > 0) {
                        sb.append("impr: ");
                        sb.append(optJSONArray6.length());
                        sb.append(";");
                    }
                }
            }
        }
        b.i(sb.toString());
    }

    private void trimLogDb() {
        cleanLog();
        if (AppLog.sLogDbSizeLimit <= 0) {
            return;
        }
        DBHelper dBHelper = DBHelper.getInstance(this.mContext);
        long dbSize = dBHelper.getDbSize();
        if (dbSize > 0 && dbSize > AppLog.sLogDbSizeLimit) {
            dBHelper.cleanExpireLog(86400000L);
        }
        long dbSize2 = dBHelper.getDbSize();
        if (dbSize2 <= 0 || dbSize2 <= AppLog.sLogDbSizeLimit * 2) {
            return;
        }
        dBHelper.clearAllEvents();
    }
}
