package net.aihelp.core.util.logger.controller;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.regex.Pattern;
import net.aihelp.core.util.logger.LoggerDBHelper;
import net.aihelp.core.util.logger.table.LoggerTable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LoggerDBController {
    private static final int MAX_ROWS = 100;
    private static final String TAG = "LoggerDBController";
    private static final Object syncLock = new Object();
    private final LoggerDBHelper loggerDBHelper;

    private String getLogLevel(int i) {
        return i != 1 ? i != 2 ? "warn" : "error" : "fatal";
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007b, code lost:
    
        if (r3 != null) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[Catch: all -> 0x00b3, TryCatch #11 {, blocks: (B:20:0x006f, B:15:0x007d, B:16:0x00aa, B:23:0x0074, B:33:0x009b, B:36:0x00a0, B:45:0x00af, B:41:0x00bf, B:42:0x00c2, B:48:0x00b6), top: B:4:0x0004, inners: #6, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[Catch: all -> 0x00b3, SYNTHETIC, TryCatch #11 {, blocks: (B:20:0x006f, B:15:0x007d, B:16:0x00aa, B:23:0x0074, B:33:0x009b, B:36:0x00a0, B:45:0x00af, B:41:0x00bf, B:42:0x00c2, B:48:0x00b6), top: B:4:0x0004, inners: #6, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void insert(int i, String str, String str2, long j) {
        Cursor cursor;
        synchronized (syncLock) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                SQLiteDatabase writableDatabase = this.loggerDBHelper.getWritableDatabase();
                try {
                    try {
                        try {
                            writableDatabase.beginTransaction();
                            try {
                                cursor = writableDatabase.rawQuery("SELECT rowid FROM LOG_MESSAGES", null);
                                if (cursor != null) {
                                    try {
                                        if (cursor.getCount() >= 100) {
                                            cursor.moveToFirst();
                                            writableDatabase.delete(LoggerTable.TABLE_NAME, "rowid = ?", new String[]{String.valueOf(cursor.getInt(0))});
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        try {
                                            Log.w(TAG, "Error in rotation of logs + " + e.getMessage());
                                            writableDatabase.delete(LoggerTable.TABLE_NAME, (String) null, (String[]) null);
                                            writableDatabase.insert(LoggerTable.TABLE_NAME, (String) null, toContentValues(i, str, str2, j));
                                            writableDatabase.setTransactionSuccessful();
                                            if (writableDatabase != null) {
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            sQLiteDatabase = writableDatabase;
                                            try {
                                                Log.e(TAG, "Error inserting log : ", e);
                                                if (sQLiteDatabase != null) {
                                                    try {
                                                        sQLiteDatabase.endTransaction();
                                                    } catch (Exception e3) {
                                                        Log.e(TAG, "Error inserting log inside finally block: ", e3);
                                                    }
                                                }
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                if (sQLiteDatabase != null) {
                                                }
                                                if (cursor != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                cursor = null;
                            }
                            writableDatabase.insert(LoggerTable.TABLE_NAME, (String) null, toContentValues(i, str, str2, j));
                            writableDatabase.setTransactionSuccessful();
                            if (writableDatabase != null) {
                                try {
                                    writableDatabase.endTransaction();
                                } catch (Exception e5) {
                                    Log.e(TAG, "Error inserting log inside finally block: ", e5);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e6) {
                                    Log.e(TAG, "Error inserting log inside finally block: ", e6);
                                }
                            }
                            if (cursor != null) {
                                cursor.close();
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = null;
                        sQLiteDatabase = writableDatabase;
                        if (sQLiteDatabase != null) {
                        }
                        if (cursor != null) {
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    cursor = null;
                }
            } catch (Exception e8) {
                e = e8;
                cursor = null;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
        }
    }

    public JSONArray getCachedLogs() {
        JSONArray fromCursor;
        synchronized (syncLock) {
            Cursor cursor = null;
            try {
                try {
                    cursor = this.loggerDBHelper.getReadableDatabase().rawQuery("SELECT * FROM LOG_MESSAGES", null);
                    fromCursor = fromCursor(cursor);
                } catch (Exception e) {
                    Log.e(TAG, "Error getting all log messages : ", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return new JSONArray();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        return fromCursor;
    }

    public void deleteAll() {
        synchronized (syncLock) {
            try {
                this.loggerDBHelper.getWritableDatabase().execSQL("DELETE FROM LOG_MESSAGES");
            } catch (Exception e) {
                Log.e(TAG, "Error deleting all logs from db", e);
            }
        }
    }

    private ContentValues toContentValues(int i, String str, String str2, long j) {
        ContentValues contentValues = new ContentValues();
        try {
            if (!TextUtils.isEmpty(str) && str.length() > 5000) {
                str = str.substring(0, 5000);
            }
            if (!TextUtils.isEmpty(str2) && str2.length() > 5000) {
                str2 = str2.substring(0, 5000);
            }
            contentValues.put(LoggerTable.Columns.LEVEL, Integer.valueOf(i));
            contentValues.put(LoggerTable.Columns.TIMESTAMP, Long.valueOf(j));
            contentValues.put(LoggerTable.Columns.MESSAGE, str);
            contentValues.put(LoggerTable.Columns.STACKTRACE, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return contentValues;
    }

    private JSONArray fromCursor(Cursor cursor) {
        JSONArray jSONArray = new JSONArray();
        if (cursor != null) {
            try {
                if (cursor.moveToFirst()) {
                    while (!cursor.isAfterLast()) {
                        JSONObject jSONObject = new JSONObject();
                        String logLevel = getLogLevel(cursor.getInt(cursor.getColumnIndex(LoggerTable.Columns.LEVEL)));
                        String string = cursor.getString(cursor.getColumnIndex(LoggerTable.Columns.TIMESTAMP));
                        String string2 = cursor.getString(cursor.getColumnIndex(LoggerTable.Columns.MESSAGE));
                        String string3 = cursor.getString(cursor.getColumnIndex(LoggerTable.Columns.STACKTRACE));
                        jSONObject.put(FirebaseAnalytics.Param.LEVEL, logLevel);
                        jSONObject.put("timestamp", Pattern.matches("[1-9]*", string) ? Long.parseLong(string) : 0L);
                        jSONObject.put("message", string2);
                        jSONObject.put("stacktrace", string3);
                        jSONArray.put(jSONObject);
                        cursor.moveToNext();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class LazyHolder {
        static final LoggerDBController INSTANCE = new LoggerDBController();

        private LazyHolder() {
        }
    }

    public static LoggerDBController getInstance() {
        return LazyHolder.INSTANCE;
    }

    private LoggerDBController() {
        this.loggerDBHelper = LoggerDBHelper.getInstance();
    }
}
