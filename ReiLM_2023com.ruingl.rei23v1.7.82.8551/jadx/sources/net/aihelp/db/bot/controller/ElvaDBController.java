package net.aihelp.db.bot.controller;

import android.database.Cursor;
import android.text.TextUtils;
import net.aihelp.common.API;
import net.aihelp.common.Const;
import net.aihelp.common.UserProfile;
import net.aihelp.db.bot.ConversationSQLiteHelper;
import net.aihelp.db.bot.tables.ElvaBotTable;
import net.aihelp.db.util.ContentValuesUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ElvaDBController {
    private final ConversationSQLiteHelper dbHelper;

    private ElvaDBController() {
        this.dbHelper = ConversationSQLiteHelper.getInstance();
    }

    public void storeElvaBotMsg(long j, String str) {
        try {
            this.dbHelper.getWritableDatabase().insert(ElvaBotTable.TABLE_NAME, null, ContentValuesUtil.getElvaBotContentValues(j, str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void clearElvaMsg() {
        if (!TextUtils.isEmpty(UserProfile.USER_ID)) {
            try {
                this.dbHelper.getWritableDatabase().delete(ElvaBotTable.TABLE_NAME, "uid=?", new String[]{UserProfile.USER_ID});
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        if (r1 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r1 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray getElvaMsgArray() {
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        try {
            try {
                cursor = this.dbHelper.getReadableDatabase().query(ElvaBotTable.TABLE_NAME, null, "uid = ? AND app_id = ? AND app_server = ?", new String[]{UserProfile.USER_ID, Const.APP_ID, API.HOST_URL}, null, null, null);
                if (cursor != null && cursor.getCount() > 0 && cursor.moveToFirst()) {
                    while (!cursor.isAfterLast()) {
                        jSONArray.put(new JSONObject(cursor.getString(cursor.getColumnIndex(ElvaBotTable.Columns.RAW_RESPONSE))));
                        cursor.moveToNext();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* loaded from: classes3.dex */
    private static final class LazyHolder {
        static final ElvaDBController INSTANCE = new ElvaDBController();

        private LazyHolder() {
        }
    }

    public static ElvaDBController getInstance() {
        return LazyHolder.INSTANCE;
    }
}
