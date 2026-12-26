package net.aihelp.core.db;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes3.dex */
public interface IMigrateContract {
    void migrate(SQLiteDatabase sQLiteDatabase) throws Exception;
}
