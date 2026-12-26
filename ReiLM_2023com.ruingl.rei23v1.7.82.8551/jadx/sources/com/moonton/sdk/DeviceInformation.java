package com.moonton.sdk;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class DeviceInformation {
    private static final String TAG = "DeviceInformation";
    private static Map<String, String> mDeviceParameters;
    private static Map<String, String> mOtherParameters = new HashMap();
    private static boolean mIsInited = false;
    private static ReentrantLock mThreadLock = new ReentrantLock();
    private static RunnableThread mRunnableThread = null;
    public static Activity mStaticContext = null;

    public static void FatchWifiStateInfo(Context context) {
        DeviceUtil.reloadNonPlayIds(context);
        try {
            mOtherParameters.put("mac_md5", DeviceUtil.macShortMd5);
            mOtherParameters.put("android_id", DeviceUtil.androidId);
        } catch (Throwable th) {
            Log.e(TAG, "FatchWifiStateInfo, Throwable: " + th.toString());
        }
        FillOtherParameters();
    }

    public static void SetParams(Map<String, String> map) {
        mThreadLock.lock();
        mDeviceParameters = map;
        mThreadLock.unlock();
        FillOtherParameters();
    }

    public static void addString(Map<String, String> map, String str, String str2) {
        mThreadLock.lock();
        try {
            if (str2 == null) {
                map.put(str, "");
            } else {
                map.put(str, str2);
            }
        } catch (Exception unused) {
        }
        mThreadLock.unlock();
    }

    public static void addBoolean(Map<String, String> map, String str, Boolean bool) {
        if (bool == null) {
            addString(map, str, "");
        } else {
            addLong(map, str, bool.booleanValue() ? 1L : 0L);
        }
    }

    public static void addLong(Map<String, String> map, String str, long j) {
        if (j < 0) {
            addString(map, str, "");
        } else {
            addString(map, str, Long.toString(j));
        }
    }

    public static void Init(Context context, Activity activity) {
        mStaticContext = activity;
        if (true == mIsInited) {
            return;
        }
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(1);
        RunnableThread runnableThread = new RunnableThread(context);
        mRunnableThread = runnableThread;
        newFixedThreadPool.execute(runnableThread);
        mIsInited = true;
    }

    public static String GetParams(String str) {
        String str2 = "";
        if (!mIsInited) {
            Log.e(TAG, "GetParams, must init first");
            return "";
        }
        if (mDeviceParameters == null) {
            Log.e(TAG, "GetParams, please wait util thread finish");
            return "";
        }
        if (str == null || str.isEmpty()) {
            Log.e(TAG, "GetParams, param must not be nil or empty");
            return "";
        }
        mThreadLock.lock();
        if (mDeviceParameters.containsKey(str)) {
            str2 = mDeviceParameters.get(str);
        } else {
            Log.e(TAG, "GetParams, don't have key: " + str);
        }
        mThreadLock.unlock();
        return str2;
    }

    public static boolean IsFinished() {
        mThreadLock.lock();
        boolean z = mDeviceParameters != null;
        mThreadLock.unlock();
        return z;
    }

    public static String LazyGetAll() {
        String str = "";
        if (!mIsInited) {
            Log.e(TAG, "LazyGetAll, must init first");
            return "";
        }
        if (mDeviceParameters == null) {
            Log.e(TAG, "LazyGetAll, please wait util thread finish");
            return "";
        }
        mThreadLock.lock();
        for (Map.Entry<String, String> entry : mDeviceParameters.entrySet()) {
            String str2 = entry.getKey() + "=" + entry.getValue();
            if (!str.isEmpty()) {
                str2 = str + "&" + str2;
            }
            str = str2;
        }
        mThreadLock.unlock();
        return str;
    }

    private static void FillOtherParameters() {
        mThreadLock.lock();
        if (mDeviceParameters != null) {
            try {
                Map<String, String> map = mOtherParameters;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        try {
                            mDeviceParameters.put(entry.getKey(), entry.getValue());
                        } catch (Throwable th) {
                            Log.e(TAG, "FillOtherParameters, Throwable 1: " + th.toString());
                        }
                    }
                }
            } catch (Throwable th2) {
                Log.e(TAG, "FillOtherParameters, Throwable 2: " + th2.toString());
            }
        }
        mThreadLock.unlock();
    }
}
