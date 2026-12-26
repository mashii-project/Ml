package com.benchmark.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.benchmark.runtime.ByteBenchContext;

/* loaded from: classes.dex */
public class DefaultSharedpreference {
    private static final String TAG = "DefaultSharedpreference";
    private static DefaultSharedpreference sInstance;
    private String sFileName;

    public void setFileName(String str) {
        this.sFileName = str;
    }

    public static DefaultSharedpreference getInstance() {
        if (sInstance == null) {
            synchronized (DefaultSharedpreference.class) {
                if (sInstance == null) {
                    sInstance = new DefaultSharedpreference();
                }
            }
        }
        return sInstance;
    }

    private DefaultSharedpreference() {
        setFileName("default_config");
    }

    public void setString(Context context, String str, String str2, String str3) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor edit = sp.edit();
        edit.putString(str2, str3);
        edit.apply();
    }

    public void setString(Context context, String str, String str2) {
        setString(context, this.sFileName, str, str2);
    }

    public String getString(Context context, String str, String str2, String str3) {
        SharedPreferences sp = getSp(context, str);
        return sp == null ? str3 : sp.getString(str2, str3);
    }

    public String getString(Context context, String str, String str2) {
        return getString(context, this.sFileName, str, str2);
    }

    public String getString(Context context, String str) {
        return getString(context, this.sFileName, str, "");
    }

    public boolean contains(Context context, String str, String str2) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return false;
        }
        return sp.contains(str2);
    }

    public void setInt(Context context, String str, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences(this.sFileName, 0).edit();
        edit.putInt(str, i);
        edit.apply();
    }

    public int getInt(Context context, String str, int i) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return 0;
        }
        return sp.getInt(str, i);
    }

    public int getInt(Context context, String str) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return 0;
        }
        return sp.getInt(str, 0);
    }

    public void setFloat(Context context, String str, String str2, float f) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor edit = sp.edit();
        edit.putFloat(str2, f);
        edit.apply();
    }

    public void setFloat(Context context, String str, float f) {
        setFloat(context, this.sFileName, str, f);
    }

    public float getFloat(Context context, String str, float f) {
        return getFloat(context, this.sFileName, str, f);
    }

    public float getFloat(Context context, String str) {
        return getFloat(context, this.sFileName, str, 0.0f);
    }

    public float getFloat(Context context, String str, String str2, float f) {
        SharedPreferences sp = getSp(context, str);
        return sp == null ? f : sp.getFloat(str2, f);
    }

    public void setBoolean(Context context, String str, boolean z) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor edit = sp.edit();
        edit.putBoolean(str, z);
        edit.apply();
    }

    public void setBoolean(Context context, String str, String str2, boolean z) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor edit = sp.edit();
        edit.putBoolean(str2, z);
        edit.apply();
    }

    public boolean getBoolean(Context context, String str, String str2, boolean z) {
        SharedPreferences sp = getSp(context, str);
        return sp == null ? z : sp.getBoolean(str2, z);
    }

    public boolean getBoolean(Context context, String str, boolean z) {
        return getBoolean(context, this.sFileName, str, z);
    }

    public boolean getBoolean(Context context, String str) {
        return getBoolean(context, this.sFileName, str, false);
    }

    public void setLong(Context context, String str, long j) {
        setLong(context, this.sFileName, str, j);
    }

    public void setLong(Context context, String str, String str2, long j) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor edit = sp.edit();
        edit.putLong(str2, j);
        edit.apply();
    }

    public long getLong(Context context, String str, String str2, long j) {
        SharedPreferences sp = getSp(context, str);
        return sp == null ? j : sp.getLong(str2, j);
    }

    public long getLong(Context context, String str, long j) {
        return getLong(context, this.sFileName, str, j);
    }

    public long getLong(Context context, String str) {
        return getLong(context, this.sFileName, str, 0L);
    }

    private SharedPreferences getSp(Context context, String str) {
        if (context != null && checkFileName(str)) {
            return context.getSharedPreferences(str, 0);
        }
        return null;
    }

    private boolean checkFileName() {
        return !TextUtils.isEmpty(this.sFileName);
    }

    private boolean checkFileName(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static void storeString(String str, String str2, String str3) {
        Context context = ByteBenchContext.getInstance().getContext();
        BXLogUtils.d(TAG, "storeString key: " + str2 + ",value: " + str3);
        getInstance().setString(context, str, str2, str3);
    }

    public static String getString(String str, String str2, String str3) {
        String string = getInstance().getString(ByteBenchContext.getInstance().getContext(), str, str2, str3);
        BXLogUtils.d(TAG, "getString key: " + str2 + ",value: " + string);
        return string;
    }

    public static boolean Contains(String str, String str2) {
        boolean contains = getInstance().contains(ByteBenchContext.getInstance().getContext(), str, str2);
        BXLogUtils.d(TAG, "getString key: " + str2 + ",value: " + contains);
        return contains;
    }

    public static void storeFloat(String str, String str2, float f) {
        Context context = ByteBenchContext.getInstance().getContext();
        BXLogUtils.d(TAG, "storeFloat key: " + str2 + ",value: " + f);
        getInstance().setFloat(context, str, str2, f);
    }

    public static float getFloat(String str, String str2, float f) {
        float f2 = getInstance().getFloat(ByteBenchContext.getInstance().getContext(), str, str2, f);
        BXLogUtils.d(TAG, "getFloat key: " + str2 + ",value: " + f2);
        return f2;
    }

    public static void storeLong(String str, String str2, long j) {
        Context context = ByteBenchContext.getInstance().getContext();
        BXLogUtils.d(TAG, "storeFloat key: " + str2 + ",value: " + j);
        getInstance().setLong(context, str, str2, j);
    }

    public static long getLong(String str, String str2, long j) {
        long j2 = getInstance().getLong(ByteBenchContext.getInstance().getContext(), str, str2, j);
        BXLogUtils.d(TAG, "getFloat key: " + str2 + ",value: " + j2);
        return j2;
    }

    public static void storeBoolean(String str, String str2, boolean z) {
        Context context = ByteBenchContext.getInstance().getContext();
        BXLogUtils.d(TAG, "storeFloat key: " + str2 + ",value: " + z);
        getInstance().setBoolean(context, str, str2, z);
    }

    public static boolean getBoolean(String str, String str2, boolean z) {
        boolean z2 = getInstance().getBoolean(ByteBenchContext.getInstance().getContext(), str, str2, z);
        BXLogUtils.d(TAG, "getFloat key: " + str2 + ",value: " + z2);
        return z2;
    }
}
