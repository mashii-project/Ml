package com.ss.android.common.applog;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.apm.constant.l;
import com.bytedance.applog.monitor.c;
import com.bytedance.common.utility.o;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.b;
import java.io.File;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class DBHelper {
    static final String COL_APP_VERSION = "app_version";
    static final String COL_CATEGORY = "category";
    static final String COL_DURATION = "duration";
    static final String COL_EVENT_DATE = "event_date";
    static final String COL_EVENT_FAIL_CNT = "event_fail_cnt";
    static final String COL_EVENT_NAME = "event_name";
    static final String COL_EXT_JSON = "ext_json";
    static final String COL_EXT_VALUE = "ext_value";
    static final String COL_FAIL_REASON = "event_fail_reason";
    static final String COL_ID = "_id";
    static final String COL_LABEL = "label";
    static final String COL_LOG_TYPE = "log_type";
    static final String COL_NAME = "name";
    static final String COL_RETRY_COUNT = "retry_count";
    static final String COL_RETRY_TIME = "retry_time";
    static final String COL_SESSION_ID = "session_id";
    static final String COL_TAG = "tag";
    static final String COL_TIMESTAMP = "timestamp";
    static final String COL_USER_ID = "user_id";
    static final String COL_USER_IS_AUTH = "user_is_auth";
    static final String COL_USER_IS_LOGIN = "user_is_login";
    static final String COL_USER_TYPE = "user_type";
    static final String COL_VALUE = "value";
    static final String COL_VERSION_CODE = "version_code";
    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS ";
    static volatile String DB_NAME = "ss_app_log.db";
    static final int DB_VERSION = 11;
    static final int MAX_EVENT_PER_REQUEST = 200;
    static final int MAX_LOG_PER_REQUEST = 100;
    static final int MAX_PAGES = 500;
    static final String TABLE_EVENT = "event";
    static final String TABLE_QUEUE = "queue";
    private static DBHelper mInstance = null;
    private static final String whereId = "_id = ?";
    private static final String whereSession = "session_id = ?";
    private final Context mContext;
    private SQLiteDatabase mDb;
    final Set<Long> mSendTimelyLaunchSet = new HashSet();
    final Set<Long> mSendTimelySuccessLaunchSet = new HashSet();
    static final String TABLE_PAGE = "page";
    static final String TABLE_SESSION = "session";
    static final String TABLE_MISC_LOG = "misc_log";
    static final String TABLE_SUCC_RATE = "succ_rate";
    private static final String[] ALL_TABLE = {"event", TABLE_PAGE, TABLE_SESSION, TABLE_MISC_LOG, TABLE_SUCC_RATE, "queue"};
    static final String[] PAGE_COLS = {"_id", "name", "duration", "session_id"};
    static final String COL_IS_CRASH = "is_crash";
    static final String[] QUEUE_COLS = {"_id", "value", COL_IS_CRASH, "timestamp", "retry_count", "retry_time", "log_type"};
    static final String COL_NON_PAGE = "non_page";
    static final String COL_PAUSETIME = "pausetime";
    static final String COL_LAUNCH_SENT = "launch_sent";
    static final String COL_EVENT_INDEX = "event_index";
    static final String[] SESSION_COLS = {"_id", "value", "timestamp", "duration", COL_NON_PAGE, "app_version", "version_code", COL_PAUSETIME, COL_LAUNCH_SENT, COL_EVENT_INDEX};
    static final String[] EVENT_COLS = {"_id", "category", "tag", "label", "value", "ext_value", "ext_json", "user_id", "timestamp", "session_id", COL_EVENT_INDEX, "user_type", "user_is_login", "user_is_auth"};
    static final String[] MISC_LOG_COLS = {"_id", "log_type", "value", "session_id"};
    static final String[] MON_LOG_COLS = {"_id", "log_type", "value"};
    private static final Object mLock = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setDBName(String str) {
        if (o.isEmpty(str)) {
            return;
        }
        DB_NAME = str;
    }

    public static DBHelper getInstance(Context context) {
        synchronized (mLock) {
            if (mInstance == null) {
                mInstance = new DBHelper(context.getApplicationContext());
            }
        }
        return mInstance;
    }

    public static void closeDB() {
        synchronized (mLock) {
            DBHelper dBHelper = mInstance;
            if (dBHelper != null) {
                dBHelper.closeDatabase();
            }
        }
    }

    protected static void safeCloseCursor(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    protected static void safeCloseCursorAndEndTX(Cursor cursor, SQLiteDatabase sQLiteDatabase) {
        safeCloseCursor(cursor);
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Exception unused) {
            }
        }
    }

    private DBHelper(Context context) {
        this.mDb = new OpenHelper(context).getWritableDatabase();
        this.mContext = context;
    }

    private synchronized void closeDatabase() {
        try {
            SQLiteDatabase sQLiteDatabase = this.mDb;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDb.close();
                this.mDb = null;
            }
        } finally {
        }
    }

    public synchronized long insertEvent(LogEvent logEvent) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("category", logEvent.category);
            contentValues.put("tag", logEvent.tag);
            if (!o.isEmpty(logEvent.label)) {
                contentValues.put("label", logEvent.label);
            }
            contentValues.put("value", Long.valueOf(logEvent.value));
            contentValues.put("ext_value", Long.valueOf(logEvent.ext_value));
            if (!o.isEmpty(logEvent.ext_json)) {
                contentValues.put("ext_json", logEvent.ext_json);
            }
            contentValues.put("user_id", Long.valueOf(logEvent.user_id));
            contentValues.put("timestamp", Long.valueOf(logEvent.timestamp));
            contentValues.put("session_id", Long.valueOf(logEvent.session_id));
            contentValues.put(COL_EVENT_INDEX, Long.valueOf(logEvent.teaEventIndex));
            contentValues.put("user_type", Integer.valueOf(logEvent.user_type));
            contentValues.put("user_is_login", Integer.valueOf(logEvent.user_is_login));
            contentValues.put("user_is_auth", Integer.valueOf(logEvent.user_is_auth));
            return this.mDb.insert("event", null, contentValues);
        }
        b.w("insertEvent db not establish and open");
        return -1L;
    }

    public synchronized boolean deleteEvent(long j) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            return this.mDb.delete("event", whereId, new String[]{String.valueOf(j)}) > 0;
        }
        b.w("deleteEvent db not establish and open");
        return false;
    }

    public synchronized long insertPage(LogPage logPage, long j) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            b.w("insertPage db not establish and open");
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_PAUSETIME, Long.valueOf(j));
            this.mDb.update(TABLE_SESSION, contentValues, whereId, new String[]{String.valueOf(logPage.session_id)});
        } catch (Exception e) {
            b.e("update session pausetime exception: ", e);
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("name", logPage.name);
            contentValues2.put("duration", Integer.valueOf(logPage.duration));
            contentValues2.put("session_id", Long.valueOf(logPage.session_id));
            return this.mDb.insert(TABLE_PAGE, null, contentValues2);
        } catch (Exception e2) {
            b.e("insert page exception: ", e2);
            return 0L;
        }
    }

    public synchronized long insertSession(LogSession logSession) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            boolean z = logSession.non_page;
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", logSession.value);
            contentValues.put("timestamp", Long.valueOf(logSession.timestamp));
            contentValues.put("duration", Integer.valueOf(logSession.duration));
            contentValues.put(COL_NON_PAGE, Integer.valueOf(z ? 1 : 0));
            contentValues.put("app_version", logSession.app_version);
            contentValues.put("version_code", Integer.valueOf(logSession.version_code));
            contentValues.put(COL_EVENT_INDEX, Long.valueOf(logSession.eventIndex));
            return this.mDb.insert(TABLE_SESSION, null, contentValues);
        }
        b.w("insertSession db not establish and open");
        return -1L;
    }

    private long insertLog(String str) {
        return insertLog(str, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long insertLog(String str, int i) {
        ContentValues contentValues;
        contentValues = new ContentValues();
        contentValues.put("value", str);
        contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        contentValues.put("retry_time", (Long) 0L);
        contentValues.put("log_type", Integer.valueOf(i));
        return this.mDb.insert("queue", null, contentValues);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void updateLogData(long j, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("value", str);
        this.mDb.update("queue", contentValues, whereId, new String[]{String.valueOf(j)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long insertMiscLog(long j, String str, String str2) {
        ContentValues contentValues;
        contentValues = new ContentValues();
        contentValues.put("log_type", str);
        contentValues.put("value", str2);
        contentValues.put("session_id", Long.valueOf(j));
        return this.mDb.insert(TABLE_MISC_LOG, null, contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0006, B:13:0x0017, B:19:0x0046, B:27:0x0084, B:31:0x0089, B:34:0x00a4, B:48:0x00e0, B:57:0x009c, B:58:0x009f, B:53:0x0097, B:60:0x00f6, B:17:0x0023, B:22:0x004b, B:24:0x005f, B:26:0x0063, B:52:0x0092), top: B:2:0x0001, inners: #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean onLogSent(long j, boolean z) {
        boolean z2;
        boolean z3;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        boolean z4 = false;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            b.w("onLogSent db not establish and open");
            return false;
        }
        if (j <= 0) {
            return false;
        }
        String[] strArr = {String.valueOf(j)};
        if (!z) {
            Cursor cursor = null;
            try {
                try {
                    cursor = this.mDb.query("queue", new String[]{"timestamp", "retry_count", "retry_time"}, whereId, strArr, null, null, null);
                } catch (Exception e) {
                    b.e("onLogSent excepiton: ", e);
                    safeCloseCursor(cursor);
                    z2 = false;
                }
                if (!cursor.moveToNext()) {
                    return false;
                }
                long j2 = cursor.getLong(0);
                int i = cursor.getInt(1);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - j2 < AppLog.sLogExpireTime && i < AppLog.sLogRetryMaxCount) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("retry_count", Integer.valueOf(i + 1));
                    contentValues.put("retry_time", Long.valueOf(currentTimeMillis));
                    this.mDb.update("queue", contentValues, whereId, strArr);
                    return false;
                }
                z2 = true;
                z3 = true;
                if (z3) {
                    LogDebugUtil.trackLogDiscard(this.mContext, j);
                }
                if (z2) {
                    try {
                        int delete = this.mDb.delete("queue", whereId, strArr);
                        try {
                            b.i("delete app_log: " + j + ", " + delete);
                            if (delete <= 0) {
                                AppLogMonitor.record(c.a.pack, c.EnumC0066c.f_db_delete);
                            }
                            z4 = true;
                        } catch (Throwable th) {
                            th = th;
                            z4 = true;
                            b.e("delete app_log: " + j, th);
                            return z4;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return z4;
            } finally {
                safeCloseCursor(cursor);
            }
        }
        z2 = true;
        z3 = false;
        if (z3) {
        }
        if (z2) {
        }
        return z4;
    }

    public synchronized void cleanExpireLog(long j) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                b.i("delete expire log: " + this.mDb.delete("queue", "timestamp <= ? OR retry_count > " + AppLog.sLogRetryMaxCount, new String[]{String.valueOf(System.currentTimeMillis() - j)}));
            } catch (Exception e) {
                b.e("delete expire log error:", e);
            }
            return;
        }
        b.w("cleanExpireLog db not establish and open");
    }

    public void cleanExpireLog() {
        cleanExpireLog(AppLog.sLogExpireTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized LogItem getLog(long j) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        Cursor cursor2 = null;
        LogItem logItem = null;
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    try {
                        cursor = this.mDb.query("queue", QUEUE_COLS, "_id > ?", new String[]{String.valueOf(j)}, null, null, "_id ASC", "1");
                        try {
                            if (cursor.moveToNext()) {
                                LogItem logItem2 = new LogItem();
                                logItem2.id = cursor.getInt(0);
                                logItem2.value = cursor.getString(1);
                                logItem2.timestamp = cursor.getLong(3);
                                logItem2.retry_count = cursor.getInt(4);
                                logItem2.retry_time = cursor.getLong(5);
                                logItem2.type = cursor.getInt(6);
                                logItem = logItem2;
                            }
                            safeCloseCursor(cursor);
                            return logItem;
                        } catch (Exception e) {
                            e = e;
                            b.e("getLog exception ", e);
                            safeCloseCursor(cursor);
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = null;
                    } catch (Throwable th) {
                        th = th;
                        safeCloseCursor(cursor2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = j;
            }
        }
        b.w("getLog db not establish and open");
        return null;
    }

    public synchronized LogSession getSession(long j) {
        String str;
        String[] strArr;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        Cursor cursor2 = null;
        LogSession logSession = null;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            b.w("getSession db not establish and open");
            return null;
        }
        boolean z = true;
        if (j > 0) {
            try {
                str = "_id < ?";
                strArr = new String[]{String.valueOf(j)};
            } catch (Exception e) {
                e = e;
                cursor = null;
                try {
                    b.e("getLastSession exception ", e);
                    safeCloseCursor(cursor);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    safeCloseCursor(cursor2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                safeCloseCursor(cursor2);
                throw th;
            }
        } else {
            str = null;
            strArr = null;
        }
        Cursor query = this.mDb.query(TABLE_SESSION, SESSION_COLS, str, strArr, null, null, "_id DESC", "1");
        try {
            if (query.moveToNext()) {
                LogSession logSession2 = new LogSession();
                logSession2.id = query.getInt(0);
                logSession2.value = query.getString(1);
                logSession2.timestamp = query.getLong(2);
                logSession2.non_page = query.getInt(4) > 0;
                logSession2.app_version = query.getString(5);
                logSession2.version_code = query.getInt(6);
                logSession2.pausetime = query.getInt(7);
                if (query.getInt(8) <= 0) {
                    z = false;
                }
                logSession2.launch_sent = z;
                logSession2.eventIndex = query.getLong(9);
                logSession2.active = false;
                logSession = logSession2;
            }
            safeCloseCursor(query);
            return logSession;
        } catch (Exception e2) {
            cursor = query;
            e = e2;
            b.e("getLastSession exception ", e);
            safeCloseCursor(cursor);
            return null;
        } catch (Throwable th3) {
            cursor2 = query;
            th = th3;
            safeCloseCursor(cursor2);
            throw th;
        }
    }

    public synchronized void setSessionLaunchSent(long j) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            b.w("setSessionLaunchSent db not establish and open");
            return;
        }
        try {
            String[] strArr = {String.valueOf(j)};
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_LAUNCH_SENT, (Integer) 1);
            this.mDb.update(TABLE_SESSION, contentValues, "_id=?", strArr);
        } catch (Exception e) {
            b.e("setSessionLaunchSent exception: ", e);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0a9d: INVOKE (r14 I:android.database.Cursor), (r3 I:android.database.sqlite.SQLiteDatabase) STATIC call: com.ss.android.common.applog.DBHelper.safeCloseCursorAndEndTX(android.database.Cursor, android.database.sqlite.SQLiteDatabase):void A[Catch: all -> 0x0aab, MD:(android.database.Cursor, android.database.sqlite.SQLiteDatabase):void (m)], block:B:582:0x0a9b */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    public synchronized long batchSession(com.ss.android.common.applog.LogSession r54, com.ss.android.common.applog.LogSession r55, org.json.JSONObject r56, boolean r57, long[] r58, java.lang.String[] r59, java.util.List<com.ss.android.common.applog.AppLog.ILogSessionHook> r60, boolean r61, org.json.JSONObject r62) {
        /*
            Method dump skipped, instructions count: 2740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.common.applog.DBHelper.batchSession(com.ss.android.common.applog.LogSession, com.ss.android.common.applog.LogSession, org.json.JSONObject, boolean, long[], java.lang.String[], java.util.List, boolean, org.json.JSONObject):long");
    }

    private void notifySessionBatchEvent(List<AppLog.ILogSessionHook> list, long j, String str, JSONObject jSONObject) {
        if (list == null) {
            return;
        }
        synchronized (list) {
            Iterator<AppLog.ILogSessionHook> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onLogSessionBatchEvent(j, str, jSONObject);
                } catch (Exception e) {
                    b.e("onLogSessionBatchEvent exception: ", e);
                }
            }
        }
    }

    private void notifySessionTerminate(List<AppLog.ILogSessionHook> list, long j, String str, JSONObject jSONObject) {
        if (list == null) {
            return;
        }
        synchronized (list) {
            Iterator<AppLog.ILogSessionHook> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onLogSessionTerminate(j, str, jSONObject);
                } catch (Exception e) {
                    b.e("onLogSessionTerminate exception: ", e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x014a A[Catch: all -> 0x013c, TryCatch #9 {all -> 0x013c, blocks: (B:3:0x002a, B:6:0x004f, B:43:0x0141, B:45:0x014a, B:47:0x0150, B:56:0x015a, B:59:0x0160), top: B:2:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160 A[EDGE_INSN: B:58:0x0160->B:59:0x0160 BREAK  A[LOOP:0: B:2:0x002a->B:51:0x016c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSONArray packMiscLog(boolean z, long j, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String[] strArr;
        JSONArray jSONArray;
        String[] strArr2;
        String str2;
        Cursor query;
        long j2;
        boolean z2;
        String[] strArr3 = new String[2];
        char c2 = 0;
        strArr3[0] = "0";
        strArr3[1] = String.valueOf(j);
        String str3 = "_id<= ? ";
        String[] strArr4 = {"0"};
        JSONArray jSONArray2 = null;
        Cursor cursor = null;
        long j3 = 0;
        while (true) {
            try {
                try {
                    strArr3[c2] = String.valueOf(j3);
                    jSONArray = new JSONArray();
                    strArr2 = strArr4;
                    str2 = str3;
                    try {
                        query = this.mDb.query(TABLE_MISC_LOG, MISC_LOG_COLS, "_id > ? AND session_id=?", strArr3, null, null, "_id ASC", "100");
                        try {
                            try {
                                query.getCount();
                                j2 = 0;
                                while (query.moveToNext()) {
                                    try {
                                        long j4 = query.getLong(0);
                                        if (j4 > 0) {
                                            if (j4 > j2) {
                                                j2 = j4;
                                            }
                                            String string = query.getString(1);
                                            String string2 = query.getString(2);
                                            if (!o.isEmpty(string2) && !o.isEmpty(string)) {
                                                try {
                                                    JSONObject jSONObject3 = new JSONObject(string2);
                                                    jSONObject3.put(l.KEY_LOG_ID, j4);
                                                    if (!o.isEmpty(string)) {
                                                        jSONObject3.put("log_type", string);
                                                    }
                                                    jSONArray.put(jSONObject3);
                                                } catch (Exception unused) {
                                                    AppLogMonitor.record(c.a.log_data, c.EnumC0066c.f_to_pack);
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        cursor = query;
                                        strArr = strArr2;
                                        str3 = str2;
                                        b.e("pack misc log", e);
                                        if (e instanceof SQLiteBlobTooBigException) {
                                        }
                                        if (AppLog.getAbortPackMiscIfException()) {
                                        }
                                        safeCloseCursor(cursor);
                                        strArr4 = strArr;
                                        c2 = 0;
                                    }
                                }
                                if (j3 == 0) {
                                    jSONArray2 = jSONArray;
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                strArr = strArr2;
                                str3 = str2;
                                cursor = query;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = query;
                            safeCloseCursor(cursor);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    strArr = strArr4;
                }
                if (j3 >= j2) {
                    safeCloseCursor(query);
                    break;
                }
                try {
                    strArr = strArr2;
                } catch (Exception e5) {
                    e = e5;
                    strArr = strArr2;
                }
                try {
                    strArr[0] = String.valueOf(j2);
                    str3 = str2;
                } catch (Exception e6) {
                    e = e6;
                    str3 = str2;
                    cursor = query;
                    j3 = j2;
                    b.e("pack misc log", e);
                    if ((e instanceof SQLiteBlobTooBigException) || !AppLog.getExtendCursorWindowIfOverflow()) {
                        if (AppLog.getAbortPackMiscIfException()) {
                            AppLogMonitor.record(c.a.pack, c.EnumC0066c.break_pack_misc_other_exception);
                            safeCloseCursor(cursor);
                            return jSONArray2;
                        }
                        safeCloseCursor(cursor);
                        strArr4 = strArr;
                        c2 = 0;
                    } else {
                        if (tryIncreaseCursorWindowSize()) {
                            safeCloseCursor(cursor);
                            return jSONArray2;
                        }
                        safeCloseCursor(cursor);
                        strArr4 = strArr;
                        c2 = 0;
                    }
                }
                try {
                    this.mDb.delete(TABLE_MISC_LOG, str3, strArr);
                    if (z2 && jSONArray.length() > 0) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("magic_tag", "ss_app_log");
                        if (jSONObject2 != null) {
                            jSONObject4.put("time_sync", jSONObject2);
                        }
                        jSONObject4.put(EventVerify.TYPE_LOG_DATA, jSONArray);
                        if (jSONObject != null) {
                            jSONObject4.put("header", jSONObject);
                        }
                        jSONObject4.put("_gen_time", System.currentTimeMillis());
                        if (insertLog(jSONObject4.toString()) < 0) {
                            AppLogMonitor.recordCount(c.a.log_data, c.EnumC0066c.f_db_insert, jSONArray.length());
                        }
                    }
                    safeCloseCursor(query);
                    cursor = query;
                    j3 = j2;
                } catch (Exception e7) {
                    e = e7;
                    cursor = query;
                    j3 = j2;
                    b.e("pack misc log", e);
                    if (e instanceof SQLiteBlobTooBigException) {
                    }
                    if (AppLog.getAbortPackMiscIfException()) {
                    }
                    safeCloseCursor(cursor);
                    strArr4 = strArr;
                    c2 = 0;
                }
                strArr4 = strArr;
                c2 = 0;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return jSONArray2;
    }

    private boolean tryIncreaseCursorWindowSize() {
        boolean z = false;
        try {
            Field declaredField = CursorWindow.class.getDeclaredField("sCursorWindowSize");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(null);
            if (i > 0 && i <= 8388608) {
                declaredField.setInt(null, i * 2);
                AppLogMonitor.record(c.a.pack, c.EnumC0066c.increase_cursor_window_size);
            } else if (i > 8388608) {
                try {
                    AppLogMonitor.record(c.a.pack, c.EnumC0066c.cursor_window_size_overflow);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    b.e("tryIncreaseCursorWindowSize", th);
                    return z;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getDbSize() {
        File databasePath = this.mContext.getDatabasePath(DB_NAME);
        if (databasePath != null) {
            return databasePath.length();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void clearAllEvents() {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            for (String str : ALL_TABLE) {
                try {
                    this.mDb.delete(str, null, null);
                } catch (Throwable th) {
                    b.e("delete table failed, " + str, th);
                }
            }
            return;
        }
        b.w("clearAllEvents db not establish and open");
    }

    public void recordDbSize() {
        File databasePath = this.mContext.getDatabasePath(DB_NAME);
        if (databasePath != null) {
            AppLogMonitor.recordTime(c.a.database, c.EnumC0066c.init, databasePath.length());
        }
    }

    /* loaded from: classes3.dex */
    private static class OpenHelper extends SQLiteOpenHelper {
        static final String createTableEvent = "CREATE TABLE IF NOT EXISTS event ( _id INTEGER PRIMARY KEY AUTOINCREMENT, category VARCHAR, tag VARCHAR, label VARCHAR, value INTEGER, ext_value INTEGER, ext_json TEXT, user_id INTEGER, timestamp INTEGER, session_id INTEGER, event_index INTEGER NOT NULL DEFAULT 0, user_type INTEGER NOT NULL DEFAULT 0, user_is_login INTEGER NOT NULL DEFAULT 0, user_is_auth INTEGER NOT NULL DEFAULT 0 )";
        static final String createTableMiscLog = "CREATE TABLE IF NOT EXISTS misc_log ( _id INTEGER PRIMARY KEY AUTOINCREMENT, log_type VARCHAR, value TEXT, session_id INTEGER  )";
        static final String createTablePage = "CREATE TABLE IF NOT EXISTS page ( _id INTEGER PRIMARY KEY AUTOINCREMENT, name VARCHAR, duration INTEGER, session_id INTEGER )";
        static final String createTableQueue = "CREATE TABLE IF NOT EXISTS queue ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value TEXT, is_crash INTEGER NOT NULL DEFAULT 0, log_type INTEGER NOT NULL DEFAULT 0, timestamp INTEGER, retry_count INTEGER, retry_time INTEGER )";
        static final String createTableSession = "CREATE TABLE IF NOT EXISTS session ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value VARCHAR NOT NULL, timestamp INTEGER, duration INTEGER, non_page INTEGER, app_version VARCHAR, version_code INTEGER, pausetime INTEGER,launch_sent INTEGER NOT NULL DEFAULT 0, event_index INTEGER NOT NULL DEFAULT 0  )";
        static final String createTableSuccRate = "CREATE TABLE IF NOT EXISTS succ_rate ( _id INTEGER PRIMARY KEY AUTOINCREMENT, event_name VARCHAR, event_fail_reason INTEGER, event_fail_cnt INTEGER NOT NULL DEFAULT 0, event_date INTEGER )";

        public OpenHelper(Context context) {
            super(context, DBHelper.DB_NAME, (SQLiteDatabase.CursorFactory) null, 11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(createTableSession);
                sQLiteDatabase.execSQL(createTableEvent);
                sQLiteDatabase.execSQL(createTablePage);
                sQLiteDatabase.execSQL(createTableQueue);
                sQLiteDatabase.execSQL(createTableMiscLog);
                sQLiteDatabase.execSQL(createTableSuccRate);
            } catch (Exception e) {
                b.e("create db exception ", e);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i < 2) {
                sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN user_id INTEGER");
            }
            if (i < 3) {
                sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN launch_sent INTEGER NOT NULL DEFAULT 0");
            }
            if (i < 4) {
                sQLiteDatabase.execSQL("ALTER TABLE queue ADD COLUMN is_crash INTEGER NOT NULL DEFAULT 0");
            }
            if (i < 5) {
                sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN ext_json TEXT");
            }
            if (i < 6) {
                sQLiteDatabase.execSQL("ALTER TABLE queue ADD COLUMN log_type INTEGER NOT NULL DEFAULT 0");
            }
            if (i < 7) {
                sQLiteDatabase.execSQL(createTableMiscLog);
            }
            if (i < 8) {
                sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN event_index INTEGER NOT NULL DEFAULT 0");
            }
            if (i < 9) {
                sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN event_index INTEGER NOT NULL DEFAULT 0");
            }
            if (i < 10) {
                sQLiteDatabase.execSQL(createTableSuccRate);
            }
            if (i < 11) {
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN user_type INTEGER NOT NULL DEFAULT 0");
                    sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN user_is_login INTEGER NOT NULL DEFAULT 0");
                    sQLiteDatabase.execSQL("ALTER TABLE event ADD COLUMN user_is_auth INTEGER NOT NULL DEFAULT 0");
                } catch (Throwable th) {
                    b.e("alter table add column failed", th);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            for (String str : DBHelper.ALL_TABLE) {
                try {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                } catch (Throwable th) {
                    b.e("drop table failed, " + str, th);
                }
            }
            onCreate(sQLiteDatabase);
        }
    }
}
