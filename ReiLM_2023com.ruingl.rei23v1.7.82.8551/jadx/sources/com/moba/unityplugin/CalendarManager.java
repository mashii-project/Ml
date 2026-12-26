package com.moba.unityplugin;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.icu.util.TimeZone;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.format.Time;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class CalendarManager {
    private static final String TAG = "CalendarManager";
    private static CalendarManager mInstance;
    private String CALENDER_URL = "content://com.android.calendar/calendars";
    private String CALENDER_EVENT_URL = "content://com.android.calendar/events";
    private String CALENDER_REMINDER_URL = "content://com.android.calendar/reminders";
    private String CALENDARS_NAME = "mobilelegends";
    private String CALENDARS_ACCOUNT_NAME = "mobilelegends@moontoncom";
    private String CALENDARS_ACCOUNT_TYPE = com.unity3d.player.BuildConfig.APPLICATION_ID;
    private String CALENDARS_DISPLAY_NAME = "MobileLegends";

    public static CalendarManager getInstance() {
        if (mInstance == null) {
            mInstance = new CalendarManager();
        }
        return mInstance;
    }

    private int checkAndAddCalendarAccount(Context context) {
        int checkCalendarAccount = checkCalendarAccount(context);
        if (checkCalendarAccount >= 0) {
            return checkCalendarAccount;
        }
        if (addCalendarAccount(context) >= 0) {
            return checkCalendarAccount(context);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        r0 = r9.getInt(r9.getColumnIndex("_id"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int checkCalendarAccount(Context context) {
        Cursor query = context.getContentResolver().query(Uri.parse(this.CALENDER_URL), new String[]{"_id", "name"}, null, null, null);
        int i = -1;
        if (query == null) {
            return -1;
        }
        try {
            if (query.getCount() <= 0) {
                if (query != null) {
                    query.close();
                }
                return -1;
            }
            query.moveToFirst();
            while (true) {
                if (query.isAfterLast()) {
                    break;
                }
                if (this.CALENDARS_NAME.equals(query.getString(query.getColumnIndex("name")))) {
                    break;
                }
                query.moveToNext();
            }
            if (query != null) {
                query.close();
            }
            return i;
        } finally {
            if (query != null) {
                query.close();
            }
        }
    }

    private long addCalendarAccount(Context context) {
        String currentTimezone;
        if (Build.VERSION.SDK_INT >= 24) {
            currentTimezone = TimeZone.getDefault().getID();
        } else {
            currentTimezone = Time.getCurrentTimezone();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.CALENDARS_NAME);
        contentValues.put("account_name", this.CALENDARS_ACCOUNT_NAME);
        contentValues.put("account_type", this.CALENDARS_ACCOUNT_TYPE);
        contentValues.put("calendar_displayName", this.CALENDARS_DISPLAY_NAME);
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_color", (Integer) (-16776961));
        contentValues.put("calendar_access_level", (Integer) 800);
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("calendar_timezone", currentTimezone);
        contentValues.put("ownerAccount", this.CALENDARS_ACCOUNT_NAME);
        contentValues.put("canOrganizerRespond", (Integer) 1);
        contentValues.put("account_name", this.CALENDARS_ACCOUNT_NAME);
        contentValues.put("account_type", "LOCAL");
        contentValues.put("isPrimary", (Integer) 1);
        Uri insert = context.getContentResolver().insert(Uri.parse(this.CALENDER_URL).buildUpon().appendQueryParameter("caller_is_syncadapter", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE).appendQueryParameter("account_name", this.CALENDARS_ACCOUNT_NAME).appendQueryParameter("account_type", this.CALENDARS_ACCOUNT_TYPE).build(), contentValues);
        if (insert == null) {
            return -1L;
        }
        return ContentUris.parseId(insert);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:8|9|10|(1:12)(1:69)|13|(1:15)|16|17|(16:62|63|20|(2:55|56)|22|23|24|25|26|(1:28)|29|(1:31)(1:42)|32|(1:34)(1:41)|35|(1:37)(2:38|40))|19|20|(0)|22|23|24|25|26|(0)|29|(0)(0)|32|(0)(0)|35|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
    
        com.moba.unityplugin.Utile.LogError(com.moba.unityplugin.CalendarManager.TAG, "shareContent, allDay, error: " + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
    
        if (com.moba.unityplugin.Utile.isDebug() != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b0, code lost:
    
        com.moba.unityplugin.Utile.LogError(com.moba.unityplugin.CalendarManager.TAG, "shareContent, alarmBeforeStartTime, error: " + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c8, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fa A[Catch: all -> 0x01c4, TryCatch #1 {all -> 0x01c4, blocks: (B:9:0x001d, B:12:0x0025, B:13:0x002d, B:15:0x0033, B:16:0x0039, B:20:0x006c, B:51:0x00aa, B:53:0x00b0, B:45:0x00d5, B:47:0x00db, B:26:0x00f4, B:28:0x00fa, B:29:0x0126, B:31:0x012c, B:32:0x0139, B:35:0x017b, B:38:0x018f, B:42:0x0135, B:59:0x007e, B:61:0x0084, B:66:0x004d, B:68:0x0053, B:25:0x00c9, B:23:0x009c, B:63:0x0041, B:56:0x0072), top: B:8:0x001d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012c A[Catch: all -> 0x01c4, TryCatch #1 {all -> 0x01c4, blocks: (B:9:0x001d, B:12:0x0025, B:13:0x002d, B:15:0x0033, B:16:0x0039, B:20:0x006c, B:51:0x00aa, B:53:0x00b0, B:45:0x00d5, B:47:0x00db, B:26:0x00f4, B:28:0x00fa, B:29:0x0126, B:31:0x012c, B:32:0x0139, B:35:0x017b, B:38:0x018f, B:42:0x0135, B:59:0x007e, B:61:0x0084, B:66:0x004d, B:68:0x0053, B:25:0x00c9, B:23:0x009c, B:63:0x0041, B:56:0x0072), top: B:8:0x001d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x018f A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #1 {all -> 0x01c4, blocks: (B:9:0x001d, B:12:0x0025, B:13:0x002d, B:15:0x0033, B:16:0x0039, B:20:0x006c, B:51:0x00aa, B:53:0x00b0, B:45:0x00d5, B:47:0x00db, B:26:0x00f4, B:28:0x00fa, B:29:0x0126, B:31:0x012c, B:32:0x0139, B:35:0x017b, B:38:0x018f, B:42:0x0135, B:59:0x007e, B:61:0x0084, B:66:0x004d, B:68:0x0053, B:25:0x00c9, B:23:0x009c, B:63:0x0041, B:56:0x0072), top: B:8:0x001d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0135 A[Catch: all -> 0x01c4, TryCatch #1 {all -> 0x01c4, blocks: (B:9:0x001d, B:12:0x0025, B:13:0x002d, B:15:0x0033, B:16:0x0039, B:20:0x006c, B:51:0x00aa, B:53:0x00b0, B:45:0x00d5, B:47:0x00db, B:26:0x00f4, B:28:0x00fa, B:29:0x0126, B:31:0x012c, B:32:0x0139, B:35:0x017b, B:38:0x018f, B:42:0x0135, B:59:0x007e, B:61:0x0084, B:66:0x004d, B:68:0x0053, B:25:0x00c9, B:23:0x009c, B:63:0x0041, B:56:0x0072), top: B:8:0x001d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addCalendar(Context context, HashMap<String, String> hashMap) {
        int checkAndAddCalendarAccount;
        long parseLong;
        String currentTimezone;
        Uri insert;
        if (context == null || hashMap == null || (checkAndAddCalendarAccount = checkAndAddCalendarAccount(context)) < 0) {
            return;
        }
        try {
            String str = hashMap.containsKey("title") ? hashMap.get("title") : "";
            String str2 = hashMap.containsKey("description") ? hashMap.get("description") : "";
            long j = 0;
            if (hashMap.containsKey("startTime")) {
                try {
                    parseLong = Long.parseLong(hashMap.get("startTime"));
                } catch (Throwable th) {
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "addCalendar, startTime, error: " + th.toString());
                    }
                }
                if (hashMap.containsKey("endTime")) {
                    try {
                        j = Long.parseLong(hashMap.get("endTime"));
                    } catch (Throwable th2) {
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "addCalendar, endTime, error: " + th2.toString());
                        }
                    }
                }
                int i = Integer.parseInt(hashMap.get("alarmBeforeStartTime"));
                boolean z = Boolean.parseBoolean(hashMap.get("allDay"));
                if (Utile.isDebug()) {
                    Utile.LogWarn(TAG, "shareContent, title: " + str + ", description: " + str2 + ", startTime: " + parseLong + ", endTime: " + j);
                }
                if (Build.VERSION.SDK_INT < 24) {
                    currentTimezone = TimeZone.getDefault().getID();
                } else {
                    currentTimezone = Time.getCurrentTimezone();
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", str);
                contentValues.put("description", str2);
                contentValues.put("calendar_id", Integer.valueOf(checkAndAddCalendarAccount));
                contentValues.put("dtstart", Long.valueOf(parseLong * 1000));
                contentValues.put("dtend", Long.valueOf(j * 1000));
                contentValues.put("hasAlarm", (Integer) 1);
                contentValues.put("eventTimezone", currentTimezone);
                contentValues.put("allDay", !z ? "1" : "0");
                insert = context.getContentResolver().insert(Uri.parse(this.CALENDER_EVENT_URL), contentValues);
                if (insert != null) {
                    return;
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(ContentUris.parseId(insert)));
                contentValues2.put("minutes", Integer.valueOf(i / 60));
                contentValues2.put(FirebaseAnalytics.Param.METHOD, (Integer) 1);
                context.getContentResolver().insert(Uri.parse(this.CALENDER_REMINDER_URL), contentValues2);
                return;
            }
            parseLong = 0;
            if (hashMap.containsKey("endTime")) {
            }
            int i2 = Integer.parseInt(hashMap.get("alarmBeforeStartTime"));
            boolean z2 = Boolean.parseBoolean(hashMap.get("allDay"));
            if (Utile.isDebug()) {
            }
            if (Build.VERSION.SDK_INT < 24) {
            }
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("title", str);
            contentValues3.put("description", str2);
            contentValues3.put("calendar_id", Integer.valueOf(checkAndAddCalendarAccount));
            contentValues3.put("dtstart", Long.valueOf(parseLong * 1000));
            contentValues3.put("dtend", Long.valueOf(j * 1000));
            contentValues3.put("hasAlarm", (Integer) 1);
            contentValues3.put("eventTimezone", currentTimezone);
            contentValues3.put("allDay", !z2 ? "1" : "0");
            insert = context.getContentResolver().insert(Uri.parse(this.CALENDER_EVENT_URL), contentValues3);
            if (insert != null) {
            }
        } catch (Throwable th3) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "addCalendar, error: " + th3.toString());
            }
        }
    }

    public void deleteCalendarEvent(Context context, String str) {
        if (context == null) {
            return;
        }
        Cursor query = context.getContentResolver().query(Uri.parse(this.CALENDER_EVENT_URL), null, null, null, null);
        if (query == null) {
            if (query != null) {
                return;
            } else {
                return;
            }
        }
        try {
            if (query.getCount() > 0) {
                query.moveToFirst();
                while (!query.isAfterLast()) {
                    String string = query.getString(query.getColumnIndex("title"));
                    if (!TextUtils.isEmpty(str) && str.equals(string)) {
                        if (context.getContentResolver().delete(ContentUris.withAppendedId(Uri.parse(this.CALENDER_EVENT_URL), query.getInt(query.getColumnIndex("_id"))), null, null) == -1) {
                            if (query != null) {
                                query.close();
                                return;
                            }
                            return;
                        }
                    }
                    query.moveToNext();
                }
            }
            if (query != null) {
                query.close();
            }
        } finally {
            if (query != null) {
                query.close();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0165, code lost:
    
        if (r7 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0189, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0187, code lost:
    
        if (r7 != null) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3 A[Catch: all -> 0x0168, Exception -> 0x016a, TryCatch #0 {Exception -> 0x016a, blocks: (B:11:0x002c, B:13:0x0034, B:14:0x003a, B:18:0x006d, B:20:0x009d, B:22:0x00a3, B:23:0x00c7, B:25:0x00cd, B:26:0x00d0, B:28:0x00d6, B:33:0x0103, B:35:0x0109, B:47:0x0160, B:53:0x0126, B:55:0x012c, B:60:0x0144, B:62:0x014a, B:74:0x007f, B:76:0x0085, B:81:0x004e, B:83:0x0054), top: B:10:0x002c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd A[Catch: all -> 0x0168, Exception -> 0x016a, TryCatch #0 {Exception -> 0x016a, blocks: (B:11:0x002c, B:13:0x0034, B:14:0x003a, B:18:0x006d, B:20:0x009d, B:22:0x00a3, B:23:0x00c7, B:25:0x00cd, B:26:0x00d0, B:28:0x00d6, B:33:0x0103, B:35:0x0109, B:47:0x0160, B:53:0x0126, B:55:0x012c, B:60:0x0144, B:62:0x014a, B:74:0x007f, B:76:0x0085, B:81:0x004e, B:83:0x0054), top: B:10:0x002c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean checkCalendarEvent(Context context, HashMap<String, String> hashMap) {
        long parseLong;
        if (context == null) {
            return false;
        }
        Cursor query = context.getContentResolver().query(Uri.parse(this.CALENDER_EVENT_URL), null, null, null, null);
        if (query == null) {
            if (query != null) {
                query.close();
            }
            return false;
        }
        try {
            try {
                String str = hashMap.containsKey("title") ? hashMap.get("title") : "";
                long j = 0;
                if (hashMap.containsKey("startTime")) {
                    try {
                        parseLong = Long.parseLong(hashMap.get("startTime"));
                    } catch (Throwable th) {
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "addCalendar, startTime, error: " + th.toString());
                        }
                    }
                    if (hashMap.containsKey("endTime")) {
                        try {
                            j = Long.parseLong(hashMap.get("endTime"));
                        } catch (Throwable th2) {
                            if (Utile.isDebug()) {
                                Utile.LogError(TAG, "addCalendar, endTime, error: " + th2.toString());
                            }
                        }
                    }
                    if (Utile.isDebug()) {
                        Utile.LogWarn(TAG, "shareContent, title: " + str + ", startTime: " + parseLong + ", endTime: " + j);
                    }
                    if (query.getCount() > 0) {
                        query.moveToFirst();
                        while (!query.isAfterLast()) {
                            String string = query.getString(query.getColumnIndex("title"));
                            query.getString(query.getColumnIndex("description"));
                            try {
                                long parseLong2 = Long.parseLong(query.getString(query.getColumnIndex("dtstart")));
                                try {
                                    long parseLong3 = Long.parseLong(query.getString(query.getColumnIndex("dtend")));
                                    if (!TextUtils.isEmpty(str) && str.equals(string) && parseLong2 == parseLong * 1000 && parseLong3 == 1000 * j) {
                                        if (query != null) {
                                            query.close();
                                        }
                                        return true;
                                    }
                                } catch (Exception e) {
                                    if (Utile.isDebug()) {
                                        Utile.LogError(TAG, "checkCalendarEvent, error: " + e.toString());
                                    }
                                }
                            } catch (Exception e2) {
                                if (Utile.isDebug()) {
                                    Utile.LogError(TAG, "checkCalendarEvent, error: " + e2.toString());
                                }
                            }
                            query.moveToNext();
                        }
                    }
                }
                parseLong = 0;
                if (hashMap.containsKey("endTime")) {
                }
                if (Utile.isDebug()) {
                }
                if (query.getCount() > 0) {
                }
            } catch (Exception e3) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "checkCalendarEvent, error: " + e3.toString());
                }
            }
        } catch (Throwable th3) {
            if (query != null) {
                query.close();
            }
            throw th3;
        }
    }
}
