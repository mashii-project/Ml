package com.alibaba.sdk.android.httpdns.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class b extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private SQLiteDatabase f190a;

    /* renamed from: c, reason: collision with root package name */
    private String f191c;
    private Object lock;

    public b(Context context, String str) {
        super(context, "aliclound_httpdns_" + str + ".db", (SQLiteDatabase.CursorFactory) null, 2);
        this.lock = new Object();
        this.f191c = str;
    }

    private SQLiteDatabase a() {
        if (this.f190a == null) {
            try {
                this.f190a = getWritableDatabase();
            } catch (Exception unused) {
            }
        }
        return this.f190a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b4, code lost:
    
        if (r2 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b6, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d3, code lost:
    
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<a> a(String str) {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                try {
                    cursor = a().query("host", null, "region = ?", new String[]{str}, null, null, null);
                    if (cursor != null && cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        do {
                            a aVar = new a();
                            aVar.b(cursor.getLong(cursor.getColumnIndex("id")));
                            aVar.setRegion(cursor.getString(cursor.getColumnIndex("region")));
                            aVar.setHost(cursor.getString(cursor.getColumnIndex("host")));
                            aVar.a(com.alibaba.sdk.android.httpdns.j.a.m43c(cursor.getString(cursor.getColumnIndex("ips"))));
                            aVar.setType(cursor.getInt(cursor.getColumnIndex("type")));
                            aVar.a(cursor.getInt(cursor.getColumnIndex("ttl")));
                            aVar.a(cursor.getLong(cursor.getColumnIndex("time")));
                            aVar.a(cursor.getString(cursor.getColumnIndex("extra")));
                            aVar.b(cursor.getString(cursor.getColumnIndex("cache_key")));
                            aVar.a(true);
                            arrayList.add(aVar);
                        } while (cursor.moveToNext());
                    }
                } catch (Exception e) {
                    HttpDnsLog.w("read from db fail " + this.f191c, e);
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r1 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        r1.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r1 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(List<a> list) {
        synchronized (this.lock) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    sQLiteDatabase = a();
                    sQLiteDatabase.beginTransaction();
                    Iterator<a> it = list.iterator();
                    while (it.hasNext()) {
                        sQLiteDatabase.delete("host", "id = ? ", new String[]{String.valueOf(it.next().getId())});
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Exception e) {
                    HttpDnsLog.w("delete record fail " + this.f191c, e);
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        }
    }

    public void b(List<a> list) {
        SQLiteDatabase a2;
        synchronized (this.lock) {
            SQLiteDatabase sQLiteDatabase = null;
            try {
                try {
                    try {
                        a2 = a();
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception unused) {
            }
            try {
                a2.beginTransaction();
                for (a aVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("region", aVar.getRegion());
                    contentValues.put("host", aVar.getHost());
                    contentValues.put("ips", com.alibaba.sdk.android.httpdns.j.a.a(aVar.getIps()));
                    contentValues.put("cache_key", aVar.m8a());
                    contentValues.put("extra", aVar.getExtra());
                    contentValues.put("time", Long.valueOf(aVar.m7a()));
                    contentValues.put("type", Integer.valueOf(aVar.getType()));
                    contentValues.put("ttl", Integer.valueOf(aVar.a()));
                    if (aVar.getId() != -1) {
                        a2.update("host", contentValues, "id = ?", new String[]{String.valueOf(aVar.getId())});
                    } else {
                        aVar.b(a2.insert("host", null, contentValues));
                    }
                }
                a2.setTransactionSuccessful();
                if (a2 != null) {
                    a2.endTransaction();
                }
            } catch (Exception e2) {
                e = e2;
                sQLiteDatabase = a2;
                HttpDnsLog.w("insertOrUpdate record fail " + this.f191c, e);
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = a2;
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        }
    }

    protected void finalize() {
        SQLiteDatabase sQLiteDatabase = this.f190a;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            }
        }
        super.finalize();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE host (id INTEGER PRIMARY KEY,region TEXT,host TEXT,ips TEXT,type INTEGER,time INTEGER,ttl INTEGER,extra TEXT,cache_key TEXT,sp TEXT);");
        } catch (Exception e) {
            HttpDnsLog.w("create db fail " + this.f191c, e);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i != i2) {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS host;");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                onCreate(sQLiteDatabase);
            } catch (Exception e) {
                HttpDnsLog.w("upgrade db fail " + this.f191c, e);
            }
        }
    }
}
