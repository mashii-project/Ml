package com.bytedance.framwork.core.sdklib;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: LogStoreManager.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    static boolean f2292a = false;

    /* renamed from: b, reason: collision with root package name */
    static boolean f2293b = false;

    /* renamed from: c, reason: collision with root package name */
    static long f2294c = 5000;
    static final int d = 500;
    static final String[] e = {"_id", "data"};

    /* renamed from: g, reason: collision with root package name */
    private static final String f2295g = "LogStoreManager";
    private static final String j = "_id ASC ";
    private static final String k = "aid= ?";
    private static c n = null;
    private static String o = "SELECT count(*) FROM monitor_log WHERE aid = ?";
    private static String p = "SELECT count(*) FROM monitor_log";
    private Context l;
    private SQLiteDatabase m;
    private Map<String, Integer> h = new HashMap(2);
    private int i = 0;
    String f = "INSERT INTO monitor_log(aid,type,type2,time,data) VALUES ( ?, ?, ?, ?, ?)";

    public static c getInstance(Context context) {
        if (n == null) {
            synchronized (a.class) {
                if (n == null) {
                    n = new c(context);
                }
            }
        }
        return n;
    }

    private c(Context context) {
        this.l = context;
        this.m = a.getInstance(context).getWritableDatabase();
    }

    public synchronized void insertLocalLogBatch(String str, List<com.bytedance.framwork.core.sdklib.model.a> list) {
        SQLiteDatabase sQLiteDatabase;
        if (this.m != null && !com.bytedance.framwork.core.sdklib.util.d.isEmpty(list)) {
            c();
            this.m.beginTransaction();
            try {
                try {
                    SQLiteStatement compileStatement = this.m.compileStatement(this.f);
                    for (com.bytedance.framwork.core.sdklib.model.a aVar : list) {
                        compileStatement.bindString(1, String.valueOf(aVar.aid));
                        compileStatement.bindString(2, aVar.type == null ? "" : aVar.type);
                        compileStatement.bindString(3, aVar.type2 == null ? "" : aVar.type2);
                        compileStatement.bindLong(4, aVar.createTime);
                        compileStatement.bindString(5, aVar.data == null ? "" : aVar.data);
                        compileStatement.executeInsert();
                    }
                    this.m.setTransactionSuccessful();
                    a(str, list.size());
                    sQLiteDatabase = this.m;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    sQLiteDatabase = this.m;
                }
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                this.m.endTransaction();
                throw th;
            }
        }
    }

    private void a(String str, int i) {
        if (!this.h.containsKey(str) && i > 0) {
            this.h.put(str, Integer.valueOf(i));
        } else {
            this.h.put(str, Integer.valueOf(Math.max(0, i + this.h.get(str).intValue())));
        }
    }

    public List<com.bytedance.framwork.core.sdklib.model.a> getLogsLimit(int i, int i2) {
        Cursor cursor = null;
        try {
            Cursor query = this.m.query(a.T_LOCAL_LOG, e, k, new String[]{String.valueOf(i)}, null, null, j, i2 + "");
            try {
                if (query.getCount() != 0) {
                    LinkedList linkedList = new LinkedList();
                    while (query.moveToNext()) {
                        linkedList.add(new com.bytedance.framwork.core.sdklib.model.a(query.getLong(query.getColumnIndex("_id")), query.getString(query.getColumnIndex("data"))));
                    }
                    a(query);
                    return linkedList;
                }
                a(query);
                return null;
            } catch (Throwable unused) {
                cursor = query;
                a(cursor);
                return Collections.emptyList();
            }
        } catch (Throwable unused2) {
        }
    }

    public synchronized int deleteLogs(String str, long j2) {
        if (this.m != null && j2 >= 0) {
            int delete = this.m.delete(a.T_LOCAL_LOG, "aid = ? AND _id<= ? ", new String[]{str, String.valueOf(j2)});
            a(str, delete * (-1));
            return delete;
        }
        return -1;
    }

    private synchronized int a(String str) {
        SQLiteDatabase sQLiteDatabase = this.m;
        int i = -1;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = this.m.rawQuery(o, new String[]{str});
            if (cursor.moveToNext()) {
                i = cursor.getInt(0);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a(cursor);
            throw th;
        }
        a(cursor);
        return i;
    }

    private synchronized int b() {
        SQLiteDatabase sQLiteDatabase = this.m;
        int i = -1;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = this.m.rawQuery(p, null);
            if (cursor.moveToNext()) {
                i = cursor.getInt(0);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            a(cursor);
            throw th;
        }
        a(cursor);
        return i;
    }

    public synchronized int getLogCount(String str) {
        int i;
        if (this.i <= 10 && this.h.containsKey(str)) {
            i = this.h.get(str).intValue();
            this.i++;
        }
        int a2 = a(str);
        this.h.put(str, Integer.valueOf(a2));
        this.i = 0;
        i = a2;
        return i;
    }

    private synchronized void c() {
        if (!f2293b) {
            f2293b = true;
            if (b() >= f2294c) {
                weedOutOldLogs(500L);
            }
        }
        if (!f2292a) {
            f2292a = true;
            d();
        }
    }

    public synchronized void weedOutOldLogs(long j2) {
        if (this.m == null || j2 <= 0) {
            return;
        }
        try {
            this.m.execSQL(" DELETE FROM monitor_log WHERE _id IN (SELECT _id FROM monitor_log ORDER BY _id ASC LIMIT " + j2 + ")");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    protected static void a(Cursor cursor) {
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

    synchronized boolean a() {
        return true;
    }

    private void d() {
        b("psdkmon");
    }

    private void b(String str) {
        try {
            File databasePath = this.l.getDatabasePath(str + ".db");
            if (databasePath.exists()) {
                databasePath.delete();
            }
        } catch (Exception unused) {
        }
    }
}
