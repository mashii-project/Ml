package com.google.ads.conversiontracking;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.util.Log;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2847a = String.format(Locale.US, "CREATE TABLE IF NOT EXISTS %s ( %s INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, %s TEXT NOT NULL, %s TEXT, %s INTEGER, %s INTEGER, %s TEXT, %s INTEGER, %s INTEGER,%s INTEGER);", "conversiontracking", "conversion_ping_id", "string_url", "preference_key", "is_repeatable", "parameter_is_null", "preference_name", "record_time", com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, "last_retry_time");

    /* renamed from: b, reason: collision with root package name */
    private final a f2848b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f2849c = new Object();

    public f(Context context) {
        this.f2848b = new a(context, "google_conversion_tracking.db");
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return;
            }
            a2.delete("conversiontracking", String.format(Locale.US, "%s = %d", "conversion_ping_id", Long.valueOf(dVar.h)), null);
        }
    }

    public SQLiteDatabase a() {
        try {
            return this.f2848b.getWritableDatabase();
        } catch (SQLiteException unused) {
            Log.w("GoogleConversionReporter", "Error opening writable conversion tracking database");
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r11.moveToFirst() != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r1.add(a(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r11.moveToNext() != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r11 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<d> a(long j) {
        synchronized (this.f2849c) {
            LinkedList linkedList = new LinkedList();
            if (j <= 0) {
                return linkedList;
            }
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return linkedList;
            }
            Cursor cursor = null;
            try {
                try {
                    cursor = a2.query("conversiontracking", null, null, null, null, null, "last_retry_time ASC", String.valueOf(j));
                } catch (SQLiteException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("GoogleConversionReporter", valueOf.length() != 0 ? "Error extracing ping Info: ".concat(valueOf) : new String("Error extracing ping Info: "));
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    public void b(d dVar) {
        if (dVar == null) {
            return;
        }
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("string_url", dVar.f2838g);
            contentValues.put("preference_key", dVar.f);
            int i = 1;
            contentValues.put("is_repeatable", Integer.valueOf(dVar.f2836b ? 1 : 0));
            if (!dVar.f2835a) {
                i = 0;
            }
            contentValues.put("parameter_is_null", Integer.valueOf(i));
            contentValues.put("preference_name", dVar.e);
            contentValues.put("record_time", Long.valueOf(dVar.d));
            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, (Integer) 0);
            contentValues.put("last_retry_time", Long.valueOf(dVar.d));
            dVar.h = a2.insert("conversiontracking", null, contentValues);
            b();
            if (c() > 20000) {
                d();
            }
        }
    }

    public void b() {
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return;
            }
            a2.delete("conversiontracking", String.format(Locale.US, "(%s > %d) or (%s < %d and %s > 0)", com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, 9000L, "record_time", Long.valueOf(g.a() - 43200000), com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT), null);
        }
    }

    public void c(d dVar) {
        if (dVar == null) {
            return;
        }
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("last_retry_time", Long.valueOf(g.a()));
            contentValues.put(com.bytedance.framwork.core.sdklib.a.COL_RETRY_COUNT, Integer.valueOf(dVar.f2837c + 1));
            a2.update("conversiontracking", contentValues, String.format(Locale.US, "%s = %d", "conversion_ping_id", Long.valueOf(dVar.h)), null);
            b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0024, code lost:
    
        if (r3 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r3 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int c() {
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return 0;
            }
            Cursor cursor = null;
            try {
                try {
                    cursor = a2.rawQuery("select count(*) from conversiontracking", null);
                    if (cursor.moveToFirst()) {
                        return cursor.getInt(0);
                    }
                } catch (SQLiteException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("GoogleConversionReporter", valueOf.length() != 0 ? "Error getting record count".concat(valueOf) : new String("Error getting record count"));
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0052, code lost:
    
        if (r10 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d() {
        synchronized (this.f2849c) {
            SQLiteDatabase a2 = a();
            if (a2 == null) {
                return;
            }
            Cursor cursor = null;
            try {
                try {
                    cursor = a2.query("conversiontracking", null, null, null, null, null, "record_time ASC", "1");
                    if (cursor != null && cursor.moveToFirst()) {
                        a(a(cursor));
                    }
                } catch (SQLiteException e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("GoogleConversionReporter", valueOf.length() != 0 ? "Error remove oldest record".concat(valueOf) : new String("Error remove oldest record"));
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    public d a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        int i = cursor.getInt(7);
        String string = cursor.getString(1);
        if (i > 0) {
            string = Uri.parse(string).buildUpon().appendQueryParameter("retry", Integer.toString(i)).build().toString();
        }
        return new d(cursor.getLong(0), string, cursor.getString(2), cursor.getInt(3) > 0, cursor.getInt(4) > 0, cursor.getString(5), cursor.getLong(6), i);
    }

    /* loaded from: classes2.dex */
    public class a extends SQLiteOpenHelper {
        public a(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 5);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(f.f2847a);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("Database updated from version ");
            sb.append(i);
            sb.append(" to version ");
            sb.append(i2);
            Log.i("GoogleConversionReporter", sb.toString());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS conversiontracking");
            onCreate(sQLiteDatabase);
        }
    }
}
