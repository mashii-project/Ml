package com.bytedance.framwork.core.sdklog;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LogQueueManager.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    static final String[] f2351a = {"_id", "value", "type", "timestamp", com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, com.bytedance.framwork.core.sdklib.a.COL_RETRY_TIME};

    /* renamed from: b, reason: collision with root package name */
    private static final String f2352b = "_id = ?";

    /* renamed from: c, reason: collision with root package name */
    private static e f2353c;
    private SQLiteDatabase d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a(Context context) {
        if (f2353c == null) {
            synchronized (e.class) {
                if (f2353c == null) {
                    f2353c = new e(context);
                }
            }
        }
        return f2353c;
    }

    private e(Context context) {
        if (context == null) {
            return;
        }
        try {
            this.d = com.bytedance.framwork.core.sdklib.a.getInstance(context).getWritableDatabase();
        } catch (Throwable unused) {
        }
    }

    synchronized boolean a() {
        SQLiteDatabase sQLiteDatabase = this.d;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            return true;
        }
        d.a("db not establish and open");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long a(String str) {
        long j = 0;
        if (!a()) {
            return 0L;
        }
        Cursor cursor = null;
        try {
            String str2 = "select count(*) from queue";
            if (!TextUtils.isEmpty(str)) {
                str2 = "select count(*) from queue " + str;
            }
            cursor = this.d.rawQuery(str2, null);
            if (cursor.moveToNext()) {
                j = cursor.getLong(0);
            }
        } catch (Throwable unused) {
        }
        a(cursor);
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b() {
        try {
            if (a()) {
                this.d.close();
                this.d = null;
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized long a(String str, byte[] bArr) {
        if (a() && bArr != null && bArr.length > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", bArr);
            contentValues.put("type", str);
            contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, (Integer) 0);
            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_TIME, (Long) 0L);
            return this.d.insert(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, null, contentValues);
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c() {
        if (a()) {
            try {
                this.d.execSQL("DROP TABLE IF EXISTS queue");
                this.d.execSQL(com.bytedance.framwork.core.sdklib.a.CREATE_TABLE_QUEUE);
            } catch (Exception e) {
                d.a("recreateTableQueue db exception " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(String str, int i, long j) {
        String str2;
        String[] strArr;
        if (a()) {
            long currentTimeMillis = System.currentTimeMillis() - j;
            if (TextUtils.isEmpty(str)) {
                str2 = "timestamp <= ? ";
                strArr = new String[]{String.valueOf(currentTimeMillis)};
            } else {
                String str3 = "(timestamp <= ? OR retry_count > " + i + ") and type = ?";
                String[] strArr2 = {String.valueOf(currentTimeMillis), str};
                str2 = str3;
                strArr = strArr2;
            }
            try {
                this.d.delete(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, str2, strArr);
            } catch (Exception e) {
                d.a("delete expire log error:" + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized b a(long j) {
        b bVar;
        Cursor cursor = null;
        b bVar2 = null;
        cursor = null;
        if (!a()) {
            return null;
        }
        try {
            try {
                Cursor query = this.d.query(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, f2351a, "_id > ?", new String[]{String.valueOf(j)}, null, null, "_id ASC", "1");
                try {
                    try {
                        if (query.moveToNext()) {
                            bVar = new b();
                            try {
                                bVar.id = query.getLong(0);
                                bVar.value = query.getBlob(1);
                                bVar.type = query.getString(2);
                                bVar.timestamp = query.getLong(3);
                                bVar.retryCount = query.getInt(4);
                                bVar.retryTime = query.getLong(5);
                                bVar2 = bVar;
                            } catch (Exception e) {
                                e = e;
                                cursor = query;
                                d.a("getLog exception " + e);
                                a(cursor);
                                bVar2 = bVar;
                                return bVar2;
                            }
                        }
                        a(query);
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        a(cursor);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    bVar = null;
                }
            } catch (Exception e3) {
                e = e3;
                bVar = null;
            }
            return bVar2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(long j, boolean z, long j2, int i) {
        if (a() && j > 0) {
            boolean z2 = true;
            String[] strArr = {String.valueOf(j)};
            if (!z) {
                Cursor cursor = null;
                try {
                    try {
                        cursor = this.d.query(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, new String[]{"timestamp", com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT}, f2352b, strArr, null, null, null);
                        if (!cursor.moveToNext()) {
                            return false;
                        }
                        long j3 = cursor.getLong(0);
                        int i2 = cursor.getInt(1);
                        long currentTimeMillis = System.currentTimeMillis();
                        if (currentTimeMillis - j3 < j2 && i2 < i) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, Integer.valueOf(i2 + 1));
                            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_TIME, Long.valueOf(currentTimeMillis));
                            this.d.update(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, contentValues, f2352b, strArr);
                            return true;
                        }
                    } catch (Exception e) {
                        d.a("onLogSent exception: " + e);
                        a(cursor);
                        z2 = false;
                    }
                } finally {
                    a(cursor);
                }
            }
            if (!z2) {
                return false;
            }
            try {
                this.d.delete(com.bytedance.framwork.core.sdklib.a.TABLE_QUEUE, f2352b, strArr);
            } catch (Throwable unused) {
            }
            d.a("delete app_log: " + j);
            return false;
        }
        return false;
    }

    static void a(Cursor cursor) {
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
}
