package com.bytedance.crash.util;

import android.content.Context;
import android.os.Build;
import android.os.StatFs;
import com.bytedance.crash.NpthBus;
import java.io.File;
import org.json.JSONObject;

/* compiled from: Storage.java */
/* loaded from: classes.dex */
public class af {
    public static final String INNER_APP_USED = "inner_app_used";
    public static final String INNER_FREE = "inner_free";
    public static final String INNER_FREE_REAL = "inner_free_real";
    public static final String SDCARD_APP_USED = "sdcard_app_used";
    public static final String SDCARD_FREE = "sdcard_free";

    /* renamed from: a, reason: collision with root package name */
    private static final String f2225a = "sdcard_total";

    /* renamed from: b, reason: collision with root package name */
    private static final String f2226b = "inner_total";

    /* renamed from: c, reason: collision with root package name */
    private static final String f2227c = "inner_total_real";

    private static long a(long j) {
        return j;
    }

    private af() {
    }

    public static JSONObject getStorageData(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(INNER_FREE_REAL, a(getInnerFreeSizeReal()));
            jSONObject.put(f2227c, a(a()));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static long getInnerFreeSizeReal() {
        return b(NpthBus.getApplicationContext().getFilesDir());
    }

    private static long a() {
        return a(NpthBus.getApplicationContext().getFilesDir());
    }

    private static long a(File file) {
        try {
            StatFs statFs = new StatFs(file.getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                return statFs.getTotalBytes();
            }
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static long b(File file) {
        try {
            StatFs statFs = new StatFs(file.getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                return statFs.getFreeBytes();
            }
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
