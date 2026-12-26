package com.bytedance.apm.battery.dao.tmp;

import android.content.ContentValues;
import com.bytedance.apm.battery.dao.a;
import com.bytedance.apm.entity.b;
import java.util.List;

/* compiled from: BatteryTmpLogDao.java */
/* loaded from: classes.dex */
public class a extends com.bytedance.apm.battery.dao.a<b> implements a.InterfaceC0046a<b> {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f595b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f596c = "_id <= ? ";
    private static final String[] d = {"_id", "front", "type", "timestamp", com.bytedance.apm.battery.dao.b.BATTERY_COL_ACCUMULATION, com.bytedance.apm.battery.dao.b.COL_VERSION_ID, "source", "status", "scene", "process", "main_process", "sid"};
    private static String e = "main_process = 1 AND delete_flag = 0";
    private static String f = "main_process = 0 AND delete_flag = 0 AND timestamp <= ? ";

    @Override // com.bytedance.apm.battery.dao.a
    public String getTableName() {
        return com.bytedance.apm.battery.dao.b.T_BATTERY;
    }

    private a() {
    }

    public static a getInstance() {
        if (f595b == null) {
            synchronized (a.class) {
                if (f595b == null) {
                    f595b = new a();
                }
            }
        }
        return f595b;
    }

    @Override // com.bytedance.apm.battery.dao.a
    public String[] getColumns() {
        return d;
    }

    @Override // com.bytedance.apm.battery.dao.a
    public ContentValues getContentValues(b bVar) {
        if (bVar == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("front", Integer.valueOf(bVar.isFront() ? 1 : 0));
        contentValues.put("source", bVar.getSource());
        contentValues.put("type", bVar.getType());
        contentValues.put("timestamp", Long.valueOf(bVar.getTime()));
        contentValues.put(com.bytedance.apm.battery.dao.b.BATTERY_COL_ACCUMULATION, Long.valueOf(bVar.getAccumulation()));
        contentValues.put(com.bytedance.apm.battery.dao.b.COL_VERSION_ID, Long.valueOf(bVar.getVersionId()));
        contentValues.put("status", Integer.valueOf(bVar.isStatus() ? 1 : 0));
        contentValues.put("scene", bVar.getScene());
        contentValues.put("main_process", Integer.valueOf(bVar.isMainProcess() ? 1 : 0));
        contentValues.put("process", bVar.getProcessName());
        contentValues.put("sid", bVar.getStartUuid());
        return contentValues;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.apm.battery.dao.a.InterfaceC0046a
    public b get(a.b bVar) {
        long j = bVar.getLong("_id");
        long j2 = bVar.getLong("front");
        String string = bVar.getString("type");
        long j3 = bVar.getLong("timestamp");
        long j4 = bVar.getLong(com.bytedance.apm.battery.dao.b.BATTERY_COL_ACCUMULATION);
        long j5 = bVar.getLong(com.bytedance.apm.battery.dao.b.COL_VERSION_ID);
        String string2 = bVar.getString("source");
        long j6 = bVar.getLong("status");
        String string3 = bVar.getString("scene");
        int i = bVar.getInt("main_process");
        String string4 = bVar.getString("process");
        b bVar2 = new b(j2 != 0, j3, string, j6 != 0, string3, j4, string2);
        bVar2.setProcessName(string4);
        bVar2.setId(j);
        bVar2.setVersionId(j5);
        bVar2.setMainProcess(i == 1);
        bVar2.setStartUuid(bVar.getString("sid"));
        return bVar2;
    }

    public synchronized long saveLog(b bVar) {
        if (bVar == null) {
            return -1L;
        }
        try {
            ContentValues contentValues = new ContentValues();
            int i = 1;
            contentValues.put("front", Integer.valueOf(bVar.isFront() ? 1 : 0));
            contentValues.put("source", bVar.getSource());
            contentValues.put("type", bVar.getType());
            contentValues.put("timestamp", Long.valueOf(bVar.getTime()));
            contentValues.put(com.bytedance.apm.battery.dao.b.BATTERY_COL_ACCUMULATION, Long.valueOf(bVar.getAccumulation()));
            contentValues.put(com.bytedance.apm.battery.dao.b.COL_VERSION_ID, Long.valueOf(bVar.getVersionId()));
            contentValues.put("status", Integer.valueOf(bVar.isStatus() ? 1 : 0));
            contentValues.put("scene", bVar.getScene());
            if (!bVar.isMainProcess()) {
                i = 0;
            }
            contentValues.put("main_process", Integer.valueOf(i));
            contentValues.put("process", bVar.getProcessName());
            contentValues.put("sid", bVar.getStartUuid());
            return insert(contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public synchronized List<b> getLogs(boolean z, long j) {
        List<b> query;
        if (z) {
            query = query(e, null, "_id", this);
        } else {
            query = query(f, new String[]{String.valueOf(j)}, "_id", this);
        }
        return query;
    }

    public synchronized void updateDeleteFlag(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(com.bytedance.apm.battery.dao.b.COL_DELETE, (Integer) 1);
        update(contentValues, f596c, new String[]{String.valueOf(j)});
    }
}
