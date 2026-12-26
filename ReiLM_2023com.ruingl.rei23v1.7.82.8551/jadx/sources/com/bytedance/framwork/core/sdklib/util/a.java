package com.bytedance.framwork.core.sdklib.util;

import android.database.Cursor;

/* compiled from: DbUtils.java */
/* loaded from: classes.dex */
public class a {
    public static void safeCloseCursor(Cursor cursor) {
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
