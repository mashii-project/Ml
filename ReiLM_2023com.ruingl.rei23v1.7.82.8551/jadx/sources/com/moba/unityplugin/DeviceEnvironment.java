package com.moba.unityplugin;

import android.content.SharedPreferences;
import android.os.Environment;
import java.io.File;

/* loaded from: classes2.dex */
public class DeviceEnvironment {
    private static final String TAG = "DeviceEnvironment";
    private static String mPersistentDataPath = "";

    public static native int NativeGetCPUArchitecture();

    public static native int NativeGetIL2CPPVersion();

    public static boolean checkSDCardStatus() {
        return Environment.getExternalStorageState() == "mounted";
    }

    public static boolean IsPathWriteable(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                File file = new File(str, "____x_y_z____");
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                file.delete();
                return true;
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, th.toString());
                }
            }
        }
        return false;
    }

    private static void SavePersistentDataPathToSharedPreferences(SharedPreferences sharedPreferences, String str, String str2) {
        if (sharedPreferences == null || str == null || str2 == null || str.isEmpty() || str2.isEmpty()) {
            return;
        }
        try {
            sharedPreferences.edit().putString(str, str2).apply();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, th.toString());
            }
        }
    }

    public static void ClearPersistentDataPathCache() {
        mPersistentDataPath = "";
    }

    public static String GetPersistentDataPath() {
        if (!mPersistentDataPath.isEmpty()) {
            return mPersistentDataPath;
        }
        SharedPreferences sharedPreferences = null;
        try {
            sharedPreferences = ActivityInstanceManager.GetCurrentActivity().getSharedPreferences("DeviceSettings", 0);
            String string = sharedPreferences.getString("__x__PersistPath_x__KEY__", "");
            if (!string.isEmpty() && IsPathWriteable(string)) {
                mPersistentDataPath = string;
                return string;
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, th.toString());
            }
        }
        try {
            String absolutePath = ActivityInstanceManager.GetCurrentActivity().getExternalFilesDir("").getAbsolutePath();
            if (!absolutePath.isEmpty() && IsPathWriteable(absolutePath)) {
                mPersistentDataPath = absolutePath;
                SavePersistentDataPathToSharedPreferences(sharedPreferences, "__x__PersistPath_x__KEY__", absolutePath);
                return mPersistentDataPath;
            }
        } catch (Throwable th2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, th2.toString());
            }
        }
        String absolutePath2 = ActivityInstanceManager.GetCurrentActivity().getFilesDir().getAbsolutePath();
        mPersistentDataPath = absolutePath2;
        SavePersistentDataPathToSharedPreferences(sharedPreferences, "__x__PersistPath_x__KEY__", absolutePath2);
        return mPersistentDataPath;
    }

    public static String GetPersistentAssetsDataPath() {
        return GetPersistentDataPath() + "/dragon2017/assets/";
    }
}
