package com.bytedance.framwork.core.sdklib;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.framwork.core.sdkmonitor.i;

/* compiled from: DBHelper.java */
/* loaded from: classes.dex */
public class a extends SQLiteOpenHelper {
    public static final String COL_AID = "aid";
    public static final String COL_DATA = "data";
    public static final String COL_DATA2 = "data2";
    public static final String COL_DATA3 = "data3";
    public static final String COL_ID = "_id";
    public static final String COL_RETRY_COUNT = "retry_count";
    public static final String COL_RETRY_TIME = "retry_time";
    public static final String COL_TIME = "time";
    public static final String COL_TIMESTAMP = "timestamp";
    public static final String COL_TYPE = "type";
    public static final String COL_TYPE2 = "type2";
    public static final String COL_VALUE = "value";
    public static final String CREATE_TABLE_QUEUE = "CREATE TABLE queue ( _id INTEGER PRIMARY KEY AUTOINCREMENT, value BLOB, type TEXT, timestamp INTEGER, retry_count INTEGER, retry_time INTEGER )";
    public static final String DB_NAME_SUFFIX = "sdkmon_v2.db";
    public static final int DB_VERSION = 1;
    public static final String SQL_CREATE_LOCAL_MONITOR_TABLE = "CREATE TABLE monitor_log ( _id Integer PRIMARY KEY AUTOINCREMENT, aid Integer, type VARCHAR, type2 VARCHAR, time Integer, data TEXT, data2 TEXT, data3 TEXT  )";
    public static final String TABLE_QUEUE = "queue";
    public static final String T_LOCAL_LOG = "monitor_log";

    /* renamed from: a, reason: collision with root package name */
    private static final String f2286a = "DBHelper";

    /* renamed from: b, reason: collision with root package name */
    private static a f2287b;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public static a getInstance(Context context) {
        if (f2287b == null) {
            synchronized (a.class) {
                if (f2287b == null) {
                    f2287b = new a(context, i.getShortProcessName(context) + DB_NAME_SUFFIX);
                }
            }
        }
        return f2287b;
    }

    public a(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(SQL_CREATE_LOCAL_MONITOR_TABLE);
            sQLiteDatabase.execSQL(CREATE_TABLE_QUEUE);
        } catch (Exception unused) {
        }
    }
}
