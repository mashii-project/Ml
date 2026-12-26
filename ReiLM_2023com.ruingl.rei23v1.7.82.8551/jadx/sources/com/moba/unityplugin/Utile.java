package com.moba.unityplugin;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.content.pm.Signature;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserHandle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.bytedance.apm.battery.config.c;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.entity.b;
import com.google.android.gms.drive.DriveFile;
import com.moonton.sdk.DeviceInformation;
import gsdk.impl.webview.isolate.at;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.UByte;

/* loaded from: classes.dex */
public class Utile {
    public static final String ACTIVITY_TAG = "__ACTIVITY_TAG_";
    public static final String DEEP_LINK_TAG = "__DEEP_LINK_TAG_";
    public static final String DISABLE_WEBVIEW_FLAG = "_DISABLE_WEBVIEW_FLAG_";
    public static final String ENABLE_VIRTUAL_MEMORY = "_ENABLE_VIRTUAL_MEMORY_";
    public static final float GB = 9.313226E-10f;
    public static final float KB = 9.765625E-4f;
    public static final float MB = 9.536743E-7f;
    public static final String MULTITHREAD_RENDING_KEY = "_MULTITHREAD_RENDING_";
    public static final int PHOTOHRAPH = 11;
    public static final int PHOTONONE = 0;
    public static final int PHOTORESULT = 13;
    public static final int PHOTOZOOM = 12;
    public static final int REQUEST_ACCOUNT_PICKER = 32;
    public static final int REQUEST_AUTHORIZATION = 33;
    public static final int REQUEST_GMS_ERROR_DIALOG = 31;
    public static final int REQUEST_GOOGLEPLAY_ACCOUNT_PICKER = 38;
    public static final int REQUEST_GOOGLE_PLAY_SERVICES = 30;
    public static final int REQUEST_SOCIAL_SHARE_IMAGE = 36;
    public static final int REQUEST_SOCIAL_SHARE_IMAGES = 37;
    public static final int REQUEST_SOCIAL_SHARE_TEXT = 35;
    public static final int REQUEST_SOCIAL_SHARE_VIDEO = 39;
    public static final int REQUEST_STREAMER = 34;
    public static final int REQ_RESOLVE_SERVICE_MISSING = 22;
    public static final int REQ_START_STANDALONE_PLAYER = 21;
    private static final String TAG = "MobaGameUtile";
    public static String Z7RESOURCE_NAME = "Resources.dat";
    private static boolean debug;
    public static int kZ7RESOURCE_COUNT;
    private static String mCPU;
    private static Handler mDebugHandler;
    private static ActivityManager.MemoryInfo mMemoryInfo;
    private static PowerManager.WakeLock mWakeLock;
    private static ReentrantLock mThreadLock = new ReentrantLock();
    private static String sCPUType = "";

    /* loaded from: classes2.dex */
    public interface OnPackageSizeCallback {
        void onStats(long j, long j2, long j3);
    }

    public static byte[] longToByteArray(long j) {
        return new byte[]{(byte) ((j >> 56) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 8) & 255), (byte) (j & 255)};
    }

    public static void SetDebug(boolean z) {
        if (z) {
            Log.d(TAG, "SetDebug: true");
        }
        debug = z;
    }

    public static boolean isDebug() {
        return SDKReportClientBridge.IsDebugMode();
    }

    private static void WriteToFile(final String str, final String str2) {
        try {
            if (DeviceInformation.mStaticContext != null && SDKReportClientBridge.IsDebugMode()) {
                DeviceInformation.mStaticContext.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.Utile.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Utile.mThreadLock.lock();
                        try {
                            File file = new File(Utile.GetCacheDir(DeviceInformation.mStaticContext, "ML-Logcats"));
                            if (!file.exists()) {
                                file.mkdir();
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "MLLog.log"), true);
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream));
                            bufferedWriter.write(str + " : " + str2 + "\r\n");
                            bufferedWriter.close();
                            fileOutputStream.close();
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        Utile.mThreadLock.unlock();
                    }
                });
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void LogDebug(String str, String str2) {
        if (isDebug()) {
            WriteToFile(str, str2);
            Log.v(str, str2);
        }
    }

    public static void LogWarn(String str, String str2) {
        if (isDebug()) {
            WriteToFile(str, str2);
            Log.w(str, str2);
        }
    }

    public static void LogError(String str, String str2) {
        if (isDebug()) {
            WriteToFile(str, str2);
            Log.e(str, str2);
        }
    }

    public static void LogDebug(String str) {
        if (isDebug()) {
            WriteToFile(TAG, str);
            Log.v(TAG, str);
        }
    }

    public static void LogWarn(String str) {
        if (isDebug()) {
            WriteToFile(TAG, str);
            Log.w(TAG, str);
        }
    }

    public static void LogError(String str) {
        if (isDebug()) {
            WriteToFile(TAG, str);
            Log.e(TAG, str);
        }
    }

    public static String GetCPUType() {
        String str = sCPUType;
        if (str == null || str.isEmpty()) {
            try {
                Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
                String str2 = (String) method.invoke(null, "ro.product.model", "");
                if (str2.equals("WAS-AL00")) {
                    String str3 = (String) method.invoke(null, "ro.config.cpu_info_display", "");
                    if (str3 != null && !str3.isEmpty()) {
                        sCPUType = str3;
                    }
                } else if (!str2.equals("HUAWEI TAG-AL00") && ((String) method.invoke(null, "ro.product.brand", "")).equals("HUAWEI")) {
                    sCPUType = (String) method.invoke(null, "ro.product.vendor.device", "");
                }
                String str4 = sCPUType;
                if (str4 == null || str4.isEmpty()) {
                    sCPUType = (String) method.invoke(null, "ro.board.platform", "");
                }
            } catch (Throwable th) {
                Log.w("CPUTest", "GetCPUType, Throwable: " + th.toString());
            }
        }
        String str5 = sCPUType;
        return (str5 == null || str5.isEmpty()) ? "" : str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String GetCPU() {
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        String str = mCPU;
        if (str == null || str.isEmpty()) {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    bufferedReader = new BufferedReader(fileReader, 4096);
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            if (readLine.toLowerCase().indexOf(Header.HARDWARE) != -1) {
                                mCPU = readLine;
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (isDebug()) {
                                LogError(TAG, "GetCPU, Exception: " + th.toString());
                            }
                            if (bufferedReader != null) {
                            }
                            if (fileReader != null) {
                            }
                            if (mCPU == null) {
                            }
                            return mCPU;
                        }
                    }
                    if (mCPU == null) {
                        mCPU = "";
                    }
                    mCPU += "&" + Build.HARDWARE;
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                fileReader = null;
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
            }
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (Throwable unused2) {
                }
            }
        }
        if (mCPU == null) {
            mCPU = "";
        }
        return mCPU;
    }

    public static String getABI() {
        String str;
        try {
            String[] supportedABIs = getSupportedABIs();
            if (supportedABIs != null && supportedABIs.length > 0) {
                str = supportedABIs[0];
            } else {
                str = getCPUABI();
            }
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "getABI, Throwable: " + th.toString());
            }
            str = "";
        }
        return str == null ? "" : str;
    }

    private static String[] getSupportedABIs() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS;
        }
        return null;
    }

    private static String getCPUABI() {
        if (Build.VERSION.SDK_INT < 21) {
            return Build.CPU_ABI;
        }
        return null;
    }

    public static int GetAndroidVersionCode() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (!isDebug()) {
                return 0;
            }
            LogError(TAG, ", getAndroidVersionCode, Throwable: " + th.toString());
            return 0;
        }
    }

    public static int GetPackageVersionCode(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, ", getAndroidVersionCode, Throwable: " + th.toString());
            }
            return 0;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:8|9|(7:14|15|16|17|(1:19)|21|22)|29|15|16|17|(0)|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if (isDebug() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        android.util.Log.e(com.moba.unityplugin.Utile.TAG, "GetCacheDir, mkdir Throwable: " + r5.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:17:0x0047, B:19:0x004d), top: B:16:0x0047, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String GetCacheDir(Context context, String str) {
        String path;
        File file;
        if (context == null) {
            if (isDebug()) {
                Log.e(TAG, "GetCacheDir, context is null");
            }
            context = getApplicationContext();
        }
        String str2 = "";
        try {
            if (!"mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
                path = context.getApplicationContext().getCacheDir().getPath();
                str2 = path;
                file = new File(str2, str);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file.getAbsolutePath();
            }
            path = context.getApplicationContext().getExternalCacheDir().getPath();
            str2 = path;
            file = new File(str2, str);
            if (!file.exists()) {
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            if (isDebug()) {
                Log.e(TAG, "GetCacheDir, Throwable: " + th.toString());
            }
            return str2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:7|8|(7:13|14|15|16|(1:18)|20|21)|28|14|15|16|(0)|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (isDebug() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        LogError(com.moba.unityplugin.Utile.TAG, "GetFilesDir, mkdir Throwable: " + r5.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:16:0x0047, B:18:0x004d), top: B:15:0x0047, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String GetFilesDir(Context context, String str) {
        String path;
        File file;
        String str2 = "";
        if (context == null) {
            if (isDebug()) {
                LogWarn(TAG, "GetFilesDir, context is null");
            }
            context = getApplicationContext();
        }
        try {
            if (!"mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
                path = context.getApplicationContext().getFilesDir().getPath();
                str2 = path;
                file = new File(str2, str);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file.getAbsolutePath();
            }
            path = context.getApplicationContext().getExternalFilesDir("").getPath();
            str2 = path;
            file = new File(str2, str);
            if (!file.exists()) {
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetFilesDir, Throwable: " + th.toString());
            }
            return str2;
        }
    }

    public static Uri UriFromFile(Activity activity, String str) {
        Uri fromFile;
        try {
            File file = new File(str);
            if (Build.VERSION.SDK_INT >= 24) {
                fromFile = FileProvider.getUriForFile(activity, activity.getPackageName() + ".fileprovider", file);
            } else {
                fromFile = Uri.fromFile(file);
            }
            return fromFile;
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "UriFromFile, Throwable: " + th.toString());
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean CopyFile(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        boolean z = false;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.flush();
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    if (isDebug()) {
                        LogError(TAG, "CopyFile, Throwable: " + th.toString());
                    }
                    fileInputStream = fileInputStream2;
                    if (fileOutputStream != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    return z;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th4) {
                if (isDebug()) {
                    LogError(TAG, "CopyFile, close Throwable: " + th4.toString());
                }
            }
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th5) {
                if (isDebug()) {
                    LogError(TAG, "CopyFile, close Throwable: " + th5.toString());
                }
            }
        }
        return z;
    }

    public static void DeleteDir(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.isFile()) {
                    try {
                        file2.delete();
                    } catch (Throwable th) {
                        if (isDebug()) {
                            LogWarn(TAG, "DeleteDir, Throwable: " + th.toString());
                        }
                    }
                } else if (file2.isDirectory()) {
                    DeleteDir(file2);
                }
            }
            try {
                file.delete();
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogWarn(TAG, "DeleteDir, Throwable: " + th2.toString());
                }
            }
        }
    }

    public static boolean tryDeleteDirectory(String str, String str2) {
        if (str == null) {
            str = TAG;
        }
        try {
            return tryDeleteDirectory(str, new File(str2));
        } catch (Throwable th) {
            String str3 = str + ", tryDeleteDirectory, Throwable: " + th.toString();
            Log.e(TAG, str3);
            SDKReportClientBridge.SendError(str3);
            return false;
        }
    }

    public static boolean tryDeleteDirectory(String str, File file) {
        int i = 0;
        while (i < 10) {
            try {
                DirectoryUtil.DeleteDirectory(file);
                return true;
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(", tryDeleteDirectory, i: ");
                i++;
                sb.append(i);
                sb.append(", Throwable: ");
                sb.append(th.toString());
                String sb2 = sb.toString();
                Log.e(TAG, sb2);
                SDKReportClientBridge.SendError(sb2);
            }
        }
        return false;
    }

    public static boolean tryCopyDirectory(String str, File file, File file2) {
        int i = 0;
        while (i < 10) {
            try {
                DirectoryUtil.CopyDirectory(file, file2);
                return true;
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(", tryCopyDirectory, i: ");
                i++;
                sb.append(i);
                sb.append(", Throwable: ");
                sb.append(th.toString());
                String sb2 = sb.toString();
                Log.e(TAG, sb2);
                SDKReportClientBridge.SendError(sb2);
            }
        }
        return false;
    }

    public static void DeleteFile(File file) {
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            if (isDebug()) {
                LogWarn(TAG, "DeleteFile, Throwable: " + th.toString());
            }
        }
    }

    public static void tryDeleteFile(String str, String str2) {
        try {
            File file = new File(str2);
            if (file.exists()) {
                for (int i = 0; i < 10; i++) {
                    try {
                    } catch (Throwable th) {
                        String str3 = str + ", tryDeleteFile, delete, i: " + (i + 1) + ", Throwable: " + th.toString();
                        Log.e(TAG, str3);
                        SDKReportClientBridge.SendError(str3);
                    }
                    if (file.delete()) {
                        String str4 = str + ", tryDeleteFile, i: " + (i + 1) + ", filePath: " + str2;
                        if (isDebug()) {
                            Log.d(TAG, str4);
                        }
                        SDKReportClientBridge.SendError(str4);
                        return;
                    }
                    continue;
                }
            }
        } catch (Throwable th2) {
            String str5 = str + ", tryDeleteFile, Throwable: " + th2.toString();
            Log.e(TAG, str5);
            SDKReportClientBridge.SendError(str5);
        }
    }

    public static int GetTotalPSS(Activity activity) {
        try {
            return (int) (((ActivityManager) activity.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPss() * 9.765625E-4f);
        } catch (Throwable th) {
            Log.e(TAG, "GetTotalPSS, Throwable: " + th.toString());
            return 0;
        }
    }

    public static ActivityManager.MemoryInfo GetMemoryInfo(Context context) {
        if (context == null) {
            if (isDebug()) {
                LogWarn(TAG, "GetMemoryInfo, context is null");
            }
            context = getApplicationContext();
        }
        ActivityManager activityManager = null;
        try {
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetMemoryInfo(Context), Throwable: " + th.toString());
            }
        }
        return GetMemoryInfo(activityManager);
    }

    public static ActivityManager.MemoryInfo GetMemoryInfo(ActivityManager activityManager) {
        if (mMemoryInfo == null) {
            mMemoryInfo = new ActivityManager.MemoryInfo();
        }
        try {
            activityManager.getMemoryInfo(mMemoryInfo);
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetMemoryInfo(ActivityManager), Throwable: " + th.toString());
            }
            ActivityManager.MemoryInfo memoryInfo = mMemoryInfo;
            long round = Math.round(1.07374182E9f);
            memoryInfo.threshold = round;
            memoryInfo.availMem = round;
            if (Build.VERSION.SDK_INT >= 16) {
                ActivityManager.MemoryInfo memoryInfo2 = mMemoryInfo;
                memoryInfo2.totalMem = memoryInfo2.availMem;
            }
            mMemoryInfo.lowMemory = false;
        }
        return mMemoryInfo;
    }

    public static HashMap<String, String> StatsMemory(Context context, HashMap<String, String> hashMap) {
        if (hashMap == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (context == null) {
            if (isDebug()) {
                LogWarn(TAG, "StatsMemory, context is null");
            }
            context = getApplicationContext();
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            try {
                ActivityManager.MemoryInfo GetMemoryInfo = GetMemoryInfo(activityManager);
                long j = GetMemoryInfo.availMem;
                hashMap.put("totalMem(MB)", String.valueOf(Math.round(((float) (Build.VERSION.SDK_INT >= 16 ? GetMemoryInfo.totalMem : j)) * 9.536743E-7f)));
                hashMap.put("availMem(MB)", String.valueOf(Math.round(((float) j) * 9.536743E-7f)));
                hashMap.put("threshold(MB)", String.valueOf(Math.round(((float) GetMemoryInfo.threshold) * 9.536743E-7f)));
                hashMap.put("lowMemory", String.valueOf(GetMemoryInfo.lowMemory));
            } catch (Throwable th) {
                if (isDebug()) {
                    LogError(TAG, "StatsMemory, MemoryInfo Throwable: " + th.toString());
                }
            }
            try {
                Runtime runtime = Runtime.getRuntime();
                if (runtime != null) {
                    long maxMemory = runtime.maxMemory();
                    long j2 = runtime.totalMemory();
                    long freeMemory = runtime.freeMemory();
                    float f = ((float) maxMemory) * 9.536743E-7f;
                    float f2 = ((float) j2) * 9.536743E-7f;
                    float f3 = ((float) freeMemory) * 9.536743E-7f;
                    hashMap.put("runtimeUsedMemory(MB)", String.valueOf(Math.round(((float) (j2 - freeMemory)) * 9.536743E-7f)));
                    hashMap.put("runtimeFree", String.valueOf(Math.round((100.0f * f3) / f2)) + "%");
                    hashMap.put("runtimeFreeMemory(MB)", String.valueOf(Math.round(f3)));
                    hashMap.put("runtimeTotalMemory(MB)", String.valueOf(Math.round(f2)));
                    hashMap.put("runtimeMaxMemory(MB)", String.valueOf(Math.round(f)));
                    try {
                        hashMap.put("memoyClass(MB)", String.valueOf(activityManager.getMemoryClass()));
                        hashMap.put("largeMemoryClass(MB)", String.valueOf(activityManager.getLargeMemoryClass()));
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogError(TAG, "StatsMemory, Runtime Throwable: " + th2.toString());
                }
            }
            hashMap.put("elapsedTime(ms)", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        } catch (Throwable unused2) {
        }
        return hashMap;
    }

    public static StringBuilder DumpDeviceMemoryInfo(ActivityManager activityManager, StringBuilder sb) {
        if (sb == null) {
            return null;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            ActivityManager.MemoryInfo GetMemoryInfo = GetMemoryInfo(activityManager);
            float f = ((float) GetMemoryInfo.availMem) * 9.536743E-7f;
            float f2 = Build.VERSION.SDK_INT >= 16 ? ((float) GetMemoryInfo.totalMem) * 9.536743E-7f : f;
            sb.append("\n");
            sb.append("device, usedMemory: ");
            sb.append(Math.round(f2 - f));
            sb.append(" MB");
            sb.append(", free: ");
            sb.append(Math.round((100.0f * f) / f2));
            sb.append("%");
            sb.append(" (");
            sb.append(Math.round(f));
            sb.append(" MB");
            sb.append(" / ");
            sb.append(Math.round(f2));
            sb.append(" MB");
            sb.append(")");
            sb.append(", threshold: ");
            sb.append(Math.round(((float) GetMemoryInfo.threshold) * 9.536743E-7f));
            sb.append(" MB");
            sb.append(", lowMemory: ");
            sb.append(GetMemoryInfo.lowMemory);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            sb.append("\n");
            sb.append("device memory info elapsedTime: ");
            sb.append(currentTimeMillis2);
            sb.append(" ms");
        } catch (Throwable unused) {
        }
        return sb;
    }

    public static StringBuilder DumpRuntimeMemoryInfo(ActivityManager activityManager, StringBuilder sb) {
        if (sb == null) {
            return null;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Runtime runtime = Runtime.getRuntime();
            if (runtime != null) {
                long maxMemory = runtime.maxMemory();
                long j = runtime.totalMemory();
                long freeMemory = runtime.freeMemory();
                long j2 = j - freeMemory;
                float f = ((float) j) * 9.536743E-7f;
                float f2 = ((float) freeMemory) * 9.536743E-7f;
                sb.append("\n");
                sb.append("runtime, usedMemory: ");
                sb.append(Math.round(((float) j2) * 9.536743E-7f));
                sb.append(" MB");
                sb.append(", free: ");
                sb.append(Math.round((100.0f * f2) / f));
                sb.append("%");
                sb.append(" (");
                sb.append(Math.round(f2));
                sb.append(" MB");
                sb.append(" / ");
                sb.append(Math.round(f));
                sb.append(" MB");
                sb.append(")");
                sb.append(", maxMemory: ");
                sb.append(Math.round(((float) maxMemory) * 9.536743E-7f));
                sb.append(" MB");
                try {
                    sb.append(", memoyClass: ");
                    sb.append(activityManager.getMemoryClass());
                    sb.append(" MB");
                    sb.append(", largeMemoryClass: ");
                    sb.append(activityManager.getLargeMemoryClass());
                    sb.append(" MB");
                } catch (Throwable unused) {
                }
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                sb.append("\n");
                sb.append("runtime memory info elapsedTime: ");
                sb.append(currentTimeMillis2);
                sb.append(" ms");
            }
        } catch (Throwable unused2) {
        }
        return sb;
    }

    public static StringBuilder DumpProcessMemoryInfo(Context context, ActivityManager activityManager, StringBuilder sb) {
        if (sb == null) {
            return null;
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                int i = 1;
                int size = runningAppProcesses.size() - 1;
                while (size >= 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(size);
                    if (runningAppProcessInfo.processName.contains(context.getPackageName())) {
                        sb.append("\n");
                        sb.append("process: ");
                        sb.append(runningAppProcessInfo.processName);
                        sb.append(", pid: ");
                        sb.append(runningAppProcessInfo.pid);
                        sb.append(", uid: ");
                        sb.append(runningAppProcessInfo.uid);
                        try {
                            long currentTimeMillis2 = System.currentTimeMillis();
                            int[] iArr = new int[i];
                            iArr[0] = runningAppProcessInfo.pid;
                            try {
                                if (activityManager.getProcessMemoryInfo(iArr) != null) {
                                    long currentTimeMillis3 = System.currentTimeMillis();
                                    sb.append(", totalPss: ");
                                    sb.append(Math.round(r12[0].getTotalPss() * 9.765625E-4f));
                                    sb.append(" MB");
                                    sb.append(", totalPrivateDirty: ");
                                    sb.append(Math.round(r12[0].getTotalPrivateDirty() * 9.765625E-4f));
                                    sb.append(" MB");
                                    sb.append(", totalSharedDirty: ");
                                    sb.append(Math.round(r12[0].getTotalSharedDirty() * 9.765625E-4f));
                                    sb.append(" MB");
                                    long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis;
                                    sb.append("\n");
                                    sb.append("process memory info elapsedTime: ");
                                    sb.append(currentTimeMillis3 - currentTimeMillis2);
                                    sb.append(" ms");
                                    sb.append(" / ");
                                    sb.append(currentTimeMillis4);
                                    sb.append(" ms");
                                }
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                        }
                        size--;
                        i = 1;
                    }
                    size--;
                    i = 1;
                }
            }
        } catch (Throwable unused3) {
        }
        return sb;
    }

    public static String GetDataPath() {
        try {
            return Environment.getDataDirectory().getPath();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetDataPath, Throwable: " + th.toString());
            }
            return "";
        }
    }

    public static String GetDataAbsolutePath() {
        try {
            return Environment.getDataDirectory().getAbsolutePath();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetDataAbsolutePath, Throwable: " + th.toString());
            }
            return "";
        }
    }

    public static String GetSDPath() {
        try {
            return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null).toString();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetSDPath, Throwable: " + th.toString());
            }
            return "";
        }
    }

    public static String GetSDAbsolutePath() {
        try {
            return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null).getAbsolutePath();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetSDAbsolutePath, Throwable: " + th.toString());
            }
            return "";
        }
    }

    public static void WakeLock(Context context) {
        try {
            if (mWakeLock == null) {
                mWakeLock = ((PowerManager) context.getApplicationContext().getSystemService(c.BATTERY_POWER_LOCK)).newWakeLock(536870922, TAG);
            }
            if (mWakeLock.isHeld()) {
                return;
            }
            mWakeLock.acquire();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "WakeLock, Throwable: " + th.toString());
            }
        }
    }

    public static void WakeUnLock() {
        try {
            PowerManager.WakeLock wakeLock = mWakeLock;
            if (wakeLock == null || !wakeLock.isHeld()) {
                return;
            }
            mWakeLock.release();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "WakeUnLock, Throwable: " + th.toString());
            }
        }
    }

    public static void SendTag2Activity(Activity activity, int i, Class<?> cls) {
        SendTag2Activity(activity, i, cls, null);
    }

    public static void SendTag2Activity(Activity activity, int i, Class<?> cls, String str) {
        SendTag2ActivityWithIntent(activity, i, cls, null, str);
    }

    public static void SendTag2ActivityWithIntent(Activity activity, int i, Class<?> cls, Intent intent) {
        SendTag2ActivityWithIntent(activity, i, cls, intent, null);
    }

    public static void SendTag2ActivityWithIntent(Activity activity, int i, Class<?> cls, Intent intent, String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SendTag2ActivityWithIntent, act: ");
            sb.append(activity.toString());
            sb.append(", tag: ");
            sb.append(i);
            sb.append(", clazz: ");
            sb.append(cls.getSimpleName());
            sb.append(", extraTags: ");
            sb.append(str != null ? str : "null");
            Log.d(TAG, sb.toString());
        } catch (Throwable unused) {
        }
        try {
            Intent intent2 = new Intent(activity, cls);
            intent2.addFlags(DriveFile.MODE_READ_WRITE);
            intent2.putExtra(ACTIVITY_TAG, i);
            if (str != null && str.length() != 0) {
                Log.d(TAG, "SendTag2ActivityWithIntent with extraTags: " + str);
                intent2.putExtra(str, true);
            }
            if (intent != null) {
                Uri data = intent.getData();
                intent.setData(null);
                if (data != null) {
                    intent2.putExtra(DEEP_LINK_TAG, data.toString());
                }
                Bundle bundleExtra = intent.getBundleExtra(NotificationClickReceiver.BUNDLE);
                if (bundleExtra != null) {
                    String string = bundleExtra.getString("name", "");
                    if (isDebug()) {
                        LogDebug(NotificationClickReceiver.TAG, "SendTag2ActivityWithIntent, hasExtra: " + string);
                    }
                    PushNotification.getInstance().setLaunchNotification(string);
                }
            }
            activity.startActivity(intent2);
        } catch (Throwable th) {
            if (isDebug()) {
                LogError("SendTag2ActivityWithIntent, Throwable: " + th.toString());
            }
        }
    }

    public static int GetBuddleTag(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras == null || !extras.containsKey(ACTIVITY_TAG)) {
                return 0;
            }
            int i = extras.getInt(ACTIVITY_TAG);
            extras.clear();
            return i;
        } catch (Throwable th) {
            if (!isDebug()) {
                return 0;
            }
            LogError(TAG, "GetBuddleTag(Intent), Throwable: " + th.toString());
            return 0;
        }
    }

    public static int GetBuddleTag(Activity activity) {
        try {
            return GetBuddleTag(activity.getIntent());
        } catch (Throwable th) {
            if (!isDebug()) {
                return 0;
            }
            LogError(TAG, "GetBuddleTag(Activity), Throwable: " + th.toString());
            return 0;
        }
    }

    public static void ResetBuddleTag(Activity activity) {
        Bundle extras;
        try {
            Intent intent = activity.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return;
            }
            extras.putInt(ACTIVITY_TAG, -1);
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "ResetBuddleTag(Activity), Throwable: " + th.toString());
            }
        }
    }

    public static void onExit(Activity activity) {
        try {
            setCloseTime(activity, System.currentTimeMillis(), "tmpCloseTime.dat");
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "onExit, setCloseTime, Throwable: " + th.toString());
            }
        }
    }

    public static boolean canRestart(Activity activity) {
        return System.currentTimeMillis() > getCloseTime(activity, "tmpCloseTime.dat") + 1000;
    }

    public static long getCloseTime(Context context, String str) {
        long j = 0;
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = context.getApplicationContext().openFileInput(str);
            byte[] bArr = new byte[8];
            fileInputStream.read(bArr, 0, 8);
            j = byteArrayToLong(bArr);
            if (isDebug()) {
                LogDebug(TAG, "getCloseTime: " + j);
            }
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "getCloseTime: " + j + ", Throwable: " + th.toString());
            }
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogError(TAG, "getCloseTime, close Throwable: " + th2.toString());
                }
            }
        }
        return j;
    }

    public static void setCloseTime(Context context, long j, String str) {
        FileOutputStream fileOutputStream = null;
        try {
            byte[] longToByteArray = longToByteArray(j);
            fileOutputStream = context.getApplicationContext().openFileOutput(str, 0);
            fileOutputStream.write(longToByteArray, 0, longToByteArray.length);
            fileOutputStream.flush();
            if (isDebug()) {
                LogDebug(TAG, "setCloseTime: " + j);
            }
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "setCloseTime: " + j + ", Throwable: " + th.toString());
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogError(TAG, "setCloseTime, close Throwable: " + th2.toString());
                }
            }
        }
    }

    public static long byteArrayToLong(byte[] bArr) {
        return (bArr[7] & UByte.MAX_VALUE) | ((bArr[6] & UByte.MAX_VALUE) << 8) | ((bArr[5] & UByte.MAX_VALUE) << 16) | ((bArr[4] & UByte.MAX_VALUE) << 24) | ((bArr[3] & UByte.MAX_VALUE) << 32) | ((bArr[2] & UByte.MAX_VALUE) << 40) | ((bArr[1] & UByte.MAX_VALUE) << 48) | ((bArr[0] & UByte.MAX_VALUE) << 56);
    }

    public static String toHexString(byte[] bArr) {
        try {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (byte b2 : bArr) {
                sb.append(cArr[(b2 >> 4) & 15]);
                sb.append(cArr[b2 & 15]);
            }
            return sb.toString();
        } catch (Throwable th) {
            Log.e(TAG, "toHexString, Throwable: " + th.toString());
            return "";
        }
    }

    public static String MD5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return toHexString(messageDigest.digest());
        } catch (Throwable th) {
            Log.e(TAG, "MD5, Throwable: " + th.toString());
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String FileMD5(String str, byte[] bArr) {
        String str2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (bArr == null) {
                    bArr = new byte[16384];
                }
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, read);
                }
                str2 = toHexString(messageDigest.digest());
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                Log.e(TAG, "FileMD5, Throwable: " + th.toString());
                str2 = "";
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                }
                return str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable unused) {
            }
        }
        return str2;
    }

    public static Application getApplication() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (Application) cls.getMethod("getApplication", new Class[0]).invoke(cls.getMethod("currentActivityThread", new Class[0]).invoke(null, (Object[]) null), (Object[]) null);
        } catch (Throwable th) {
            if (!isDebug()) {
                return null;
            }
            LogError(TAG, "getApplication, Throwable: " + th.toString());
            return null;
        }
    }

    public static Context getApplicationContext() {
        try {
            return getApplication().getApplicationContext();
        } catch (Throwable th) {
            if (!isDebug()) {
                return null;
            }
            LogError(TAG, "getApplicationContext, Throwable: " + th.toString());
            return null;
        }
    }

    public static String readFromFile(Context context, String str) {
        String str2;
        if (context == null) {
            if (isDebug()) {
                LogWarn(TAG, "readFromFile, context is null");
            }
            context = getApplicationContext();
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = context.getApplicationContext().openFileInput(str);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            str2 = new String(bArr);
        } catch (Throwable th) {
            if (isDebug()) {
                LogWarn(TAG, "readFromFile, read Throwable: " + th.toString());
            }
            str2 = "";
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogError(TAG, "readFromFile, close Throwable: " + th2.toString());
                }
            }
        }
        return str2;
    }

    public static boolean writeToFile(Context context, String str, String str2) {
        if (context == null) {
            if (isDebug()) {
                LogWarn(TAG, "writeToFile, context is null");
            }
            context = getApplicationContext();
        }
        FileOutputStream fileOutputStream = null;
        boolean z = false;
        try {
            fileOutputStream = context.getApplicationContext().openFileOutput(str, 0);
            fileOutputStream.write(str2.getBytes());
            fileOutputStream.flush();
            z = true;
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "writeToFile, write Throwable: " + th.toString());
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                if (isDebug()) {
                    LogError(TAG, "writeToFile, close Throwable: " + th2.toString());
                }
            }
        }
        return z;
    }

    public static void toastMakeText(final Context context, final String str) {
        if (!debug || context == null || str == null || str.isEmpty()) {
            return;
        }
        try {
            if (mDebugHandler == null) {
                mDebugHandler = new Handler(Looper.getMainLooper());
            }
            mDebugHandler.post(new Runnable() { // from class: com.moba.unityplugin.Utile.2
                @Override // java.lang.Runnable
                public void run() {
                    Toast.makeText(context, str, 1).show();
                }
            });
        } catch (Throwable th) {
            if (isDebug()) {
                LogError("toastMakeText, Throwable: " + th.toString());
            }
        }
    }

    public static boolean checkAppReplacingState(Context context, boolean z) {
        try {
            if (context.getApplicationContext().getResources() == null) {
                if (z) {
                    if (isDebug()) {
                        LogWarn("checkAppReplacingState, kill process...");
                        toastMakeText(context, "checkAppReplacingState, kill process...");
                    }
                    Process.killProcess(Process.myPid());
                } else {
                    if (!isDebug()) {
                        return true;
                    }
                    LogWarn("checkAppReplacingState: true");
                    toastMakeText(context, "checkAppReplacingState: true");
                    return true;
                }
            }
        } catch (Throwable th) {
            if (isDebug()) {
                LogError("checkAppReplacingState, Throwable: " + th.toString());
                toastMakeText(context, "checkAppReplacingState, Throwable: " + th.toString());
            }
        }
        if (!isDebug()) {
            return false;
        }
        LogDebug("checkAppReplacingState: false");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getStackTrace(Throwable th) {
        PrintWriter printWriter;
        String str;
        StringWriter stringWriter;
        StringWriter stringWriter2 = null;
        try {
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
                try {
                    th.printStackTrace(printWriter);
                    str = stringWriter.toString();
                } catch (Throwable th2) {
                    th = th2;
                    stringWriter2 = stringWriter;
                    if (isDebug()) {
                        LogError("getStackTrace, Throwable: " + th.toString());
                    }
                    str = "";
                    stringWriter = stringWriter2;
                    if (printWriter != null) {
                    }
                    if (stringWriter != null) {
                    }
                    return str;
                }
            } catch (Throwable th3) {
                th = th3;
                printWriter = null;
            }
        } catch (Throwable th4) {
            th = th4;
            printWriter = null;
        }
        if (printWriter != null) {
            try {
                printWriter.close();
            } catch (Throwable th5) {
                if (isDebug()) {
                    LogError("getStackTrace, close PrintWriter Throwable: " + th5.toString());
                }
            }
        }
        if (stringWriter != null) {
            try {
                stringWriter.close();
            } catch (Throwable th6) {
                if (isDebug()) {
                    LogError("getStackTrace, close Writer Throwable: " + th6.toString());
                }
            }
        }
        return str;
    }

    public static String getANRTrace() {
        String th;
        Process process = null;
        try {
            process = Runtime.getRuntime().exec("cat /data/anr/traces.txt");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (!readLine.isEmpty()) {
                        sb.append(readLine);
                        sb.append("\n");
                    }
                } catch (Throwable th2) {
                    if (isDebug()) {
                        LogError("getANRTrace, readLine Throwable: " + th2.toString());
                    }
                }
            }
            th = sb.toString();
        } catch (Throwable th3) {
            if (isDebug()) {
                LogError("getANRTrace, Throwable: " + th3.toString());
            }
            th = th3.toString();
        }
        if (process != null) {
            try {
                process.destroy();
            } catch (Throwable th4) {
                if (isDebug()) {
                    LogError("getANRTrace, destroy process Throwable: " + th4.toString());
                }
            }
        }
        if (isDebug()) {
            LogWarn("getANRTrace, trace: " + th);
        }
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getLogcat(boolean z, String str) {
        FileOutputStream fileOutputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        String th;
        Process process;
        FileOutputStream fileOutputStream2 = null;
        try {
            Process exec = Runtime.getRuntime().exec("logcat -d");
            try {
                inputStreamReader = new InputStreamReader(exec.getInputStream());
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        StringBuilder sb = new StringBuilder();
                        if (z) {
                            if (str == null || str.isEmpty()) {
                                str = "ML-Logcat-" + System.currentTimeMillis() + ".txt";
                            }
                            try {
                                File file = new File(GetCacheDir(null, "ML-Logcats"));
                                if (!file.exists()) {
                                    file.mkdir();
                                }
                                fileOutputStream2 = new FileOutputStream(new File(file, str));
                            } catch (Throwable th2) {
                                if (isDebug()) {
                                    LogError("getLogcat, saveToFile Throwable: " + th2.toString());
                                }
                            }
                        }
                        while (true) {
                            try {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                if (!readLine.isEmpty() && !readLine.contains("Unable to find libmoba") && !readLine.contains("UnityEngineDebug.cpp") && !readLine.contains(".cpp Line:")) {
                                    sb.append(readLine);
                                    sb.append("\n");
                                    if (z && fileOutputStream2 != null) {
                                        try {
                                            fileOutputStream2.write((readLine + "\n").getBytes());
                                            fileOutputStream2.flush();
                                        } catch (Throwable th3) {
                                            if (isDebug()) {
                                                LogError("getLogcat, saveToFile write Throwable: " + th3.toString());
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                if (isDebug()) {
                                    LogError("getLogcat, readLine Throwable: " + th4.toString());
                                }
                            }
                        }
                        th = sb.toString();
                        process = exec;
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = fileOutputStream2;
                        fileOutputStream2 = exec;
                        if (isDebug()) {
                            LogError("getLogcat, Throwable: " + th.toString());
                        }
                        th = th.toString();
                        process = fileOutputStream2;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (inputStreamReader != null) {
                        }
                        if (process != 0) {
                        }
                        return th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = null;
                    bufferedReader = null;
                }
            } catch (Throwable th7) {
                th = th7;
                fileOutputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable th8) {
            th = th8;
            fileOutputStream = null;
            inputStreamReader = null;
            bufferedReader = null;
        }
        if (fileOutputStream2 != null) {
            try {
                fileOutputStream2.close();
            } catch (Throwable th9) {
                if (isDebug()) {
                    LogError("getLogcat, close FileOutputStream Throwable: " + th9.toString());
                }
            }
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable th10) {
                if (isDebug()) {
                    LogError("getLogcat, close BufferedReader Throwable: " + th10.toString());
                }
            }
        }
        if (inputStreamReader != null) {
            try {
                inputStreamReader.close();
            } catch (Throwable th11) {
                if (isDebug()) {
                    LogError("getLogcat, close InputStreamReader Throwable: " + th11.toString());
                }
            }
        }
        if (process != 0) {
            try {
                process.destroy();
            } catch (Throwable th12) {
                if (isDebug()) {
                    LogError("getLogcat, destroy process Throwable: " + th12.toString());
                }
            }
        }
        return th;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void saveToCacheFile(Context context, String str, String str2) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(GetCacheDir(context, "ML-Logcats"));
            try {
                if (!file.exists()) {
                    file.mkdir();
                }
            } catch (Throwable th) {
                if (isDebug()) {
                    LogWarn(TAG, "saveToCacheFile, mkdir Throwable: " + th.toString());
                }
            }
            fileOutputStream = new FileOutputStream(new File(file, str2));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            if (isDebug()) {
                LogWarn(TAG, "saveToCacheFile, write Throwable: " + th.toString());
            }
            fileOutputStream = fileOutputStream2;
            if (fileOutputStream == null) {
            }
        }
        if (fileOutputStream == null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th4) {
                if (isDebug()) {
                    LogWarn(TAG, "saveToCacheFile, close Throwable: " + th4.toString());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFromCacheFile(Context context, String str, boolean z) {
        String str2 = "";
        FileInputStream fileInputStream = null;
        try {
            File file = new File(GetCacheDir(context, "ML-Logcats"), str);
            if (file.exists()) {
                StringBuilder sb = new StringBuilder();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                        sb.append("\n");
                    }
                    str2 = sb.toString();
                    try {
                        bufferedReader.close();
                    } catch (Throwable th) {
                        if (isDebug()) {
                            LogWarn(TAG, "readFromCacheFile, close BufferedReader Throwable: " + th.toString());
                        }
                    }
                    if (z) {
                        try {
                            if (!file.delete() && isDebug()) {
                                LogWarn(TAG, "readFromCacheFile, can't delete");
                            }
                        } catch (Throwable th2) {
                            if (isDebug()) {
                                LogWarn(TAG, "readFromCacheFile, delete Throwable: " + th2.toString());
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    if (isDebug()) {
                        LogWarn(TAG, "readFromCacheFile, read Throwable: " + th.toString());
                    }
                    if (fileInputStream != null) {
                    }
                    return str2;
                }
            } else if (isDebug()) {
                LogDebug(TAG, "readFromCacheFile, can not find file at path: " + file.getAbsolutePath());
            }
        } catch (Throwable th4) {
            th = th4;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th5) {
                if (isDebug()) {
                    LogWarn(TAG, "readFromCacheFile, close FileInputStream Throwable: " + th5.toString());
                }
            }
        }
        return str2;
    }

    public static boolean isAppInForeground(Context context, String str) {
        ActivityManager activityManager;
        try {
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "isAppInForeground, Throwable: " + th.toString());
            }
        }
        if (activityManager == null) {
            if (isDebug()) {
                LogError(TAG, "isAppInForeground, getSystemService is null");
            }
            return false;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            if (isDebug()) {
                LogError(TAG, "isAppInForeground, getRunningAppProcesses is null");
            }
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.contains(str) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static String getApplicationName(Context context) {
        try {
            return ((Activity) context).getApplication().getClass().getName();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "getApplicationName, Throwable: " + th.toString());
            }
            return "";
        }
    }

    public static String getSignature(Context context, String str) {
        MessageDigest messageDigest;
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr == null || signatureArr.length <= 0) {
                return "";
            }
            Signature signature = signatureArr[0];
            if (signature == null || (messageDigest = MessageDigest.getInstance(str)) == null) {
                return "";
            }
            messageDigest.update(signature.toByteArray());
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & UByte.MAX_VALUE) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Throwable th) {
            if (!isDebug()) {
                return "";
            }
            LogError(TAG, "getSignature, Throwable: " + th.toString());
            return "";
        }
    }

    public static int isGooglePlayServicesAvailable(Context context) {
        Method method;
        Object invoke;
        Method method2;
        try {
            Class<?> cls = Class.forName("com.google.android.gms.common.GoogleApiAvailability");
            if (cls == null || (method = cls.getMethod("getInstance", new Class[0])) == null || (invoke = method.invoke(null, new Object[0])) == null || (method2 = cls.getMethod("isGooglePlayServicesAvailable", Context.class)) == null) {
                return -1;
            }
            return Integer.valueOf(method2.invoke(invoke, context).toString()).intValue();
        } catch (Throwable th) {
            if (!isDebug()) {
                return -1;
            }
            LogError(TAG, "getGoogleApiAvailability, Throwable: " + th.toString());
            return -1;
        }
    }

    public static String getGoogleApiAvailability(int i) {
        return i == 0 ? at.f4117a : i == 1 ? "SERVICE_MISSING" : i == 2 ? "SERVICE_VERSION_UPDATE_REQUIRED" : i == 3 ? "SERVICE_DISABLED" : i == 4 ? "SIGN_IN_REQUIRED" : i == 5 ? "INVALID_ACCOUNT" : i == 6 ? "RESOLUTION_REQUIRED" : i == 7 ? "NETWORK_ERROR" : i == 8 ? "INTERNAL_ERROR" : i == 9 ? "SERVICE_INVALID" : i == 10 ? "DEVELOPER_ERROR" : i == 11 ? "LICENSE_CHECK_FAILED" : i == 13 ? "CANCELED" : i == 14 ? "TIMEOUT" : i == 15 ? "INTERRUPTED" : i == 16 ? "API_UNAVAILABLE" : i == 17 ? "SIGN_IN_FAILED" : i == 18 ? "SERVICE_UPDATING" : i == 19 ? "SERVICE_MISSING_PERMISSION" : String.valueOf(i);
    }

    public static void SetSharedPreferences(Context context, String str, String str2) {
        SetSharedPreferences(context, str, str2, false);
    }

    public static void SetSharedPreferences(Context context, String str, String str2, boolean z) {
        Context applicationContext;
        try {
            if (context == null) {
                applicationContext = getApplicationContext();
            } else {
                applicationContext = context.getApplicationContext();
            }
            SharedPreferences.Editor edit = applicationContext.getSharedPreferences("__SharedPreference__", 0).edit();
            edit.putString(str, str2);
            if (z) {
                if (edit.commit()) {
                    return;
                }
                edit.apply();
                if (isDebug()) {
                    LogWarn(TAG, "SetSharedPreferences, context: " + context.toString() + ", key: " + str + ", value: , commit failed");
                    return;
                }
                return;
            }
            edit.apply();
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "SetSharedPreferences, context: " + context.toString() + ", key: " + str + ", value: , Throwable: " + th.toString());
            }
        }
    }

    public static String GetSharedPreferences(Context context, String str) {
        return GetSharedPreferences(context, str, "0");
    }

    public static String GetSharedPreferences(Context context, String str, String str2) {
        Context applicationContext;
        if (str2 == null) {
            str2 = "0";
        }
        try {
            if (context == null) {
                applicationContext = getApplicationContext();
            } else {
                applicationContext = context.getApplicationContext();
            }
            return applicationContext.getSharedPreferences("__SharedPreference__", 0).getString(str, str2);
        } catch (Throwable th) {
            if (!isDebug()) {
                return "";
            }
            LogError(TAG, "GetSharedPreferences, context: " + context.toString() + ", key: , Throwable: " + th.toString());
            return "";
        }
    }

    public static long getAppFirstInstallTime(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096).firstInstallTime;
        } catch (Throwable th) {
            if (!isDebug()) {
                return 0L;
            }
            LogError(TAG, "getAppFirstInstallTime, Throwable: " + th.toString());
            return 0L;
        }
    }

    public static long getAppLastUpdateTime(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096).lastUpdateTime;
        } catch (Throwable th) {
            if (!isDebug()) {
                return 0L;
            }
            LogError(TAG, "getAppLastUpdateTime, Throwable: " + th.toString());
            return 0L;
        }
    }

    public static void SetUnzipTimestamp(Activity activity, long j) {
        writeToFile(activity.getApplicationContext(), "__Resources_UnzipTimestamp__", String.valueOf(j));
    }

    public static long GetUnzipTimestamp(Activity activity) {
        try {
            return Long.parseLong(readFromFile(activity.getApplicationContext(), "__Resources_UnzipTimestamp__"));
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetUnzipTimestamp, Throwable: " + th.toString());
            }
            return 0L;
        }
    }

    public static float GetVideoDuration(String str) {
        try {
            new MediaMetadataRetriever().setDataSource(str);
            return Integer.parseInt(r0.extractMetadata(9));
        } catch (Exception e) {
            if (isDebug()) {
                LogError(TAG, "GetVideoDuration, Exception: " + e.toString());
            }
            return 0.0f;
        }
    }

    public static int GetVideoWidth(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetVideoWidth, Throwable: " + th.toString());
            }
            return 0;
        }
    }

    public static int GetVideoHeight(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
        } catch (Throwable th) {
            if (isDebug()) {
                LogError(TAG, "GetVideoHeight, Throwable: " + th.toString());
            }
            return 0;
        }
    }

    public static String GetOSVersion() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            if (!isDebug()) {
                return "";
            }
            LogError(TAG, ", GetOSVersion, Throwable: " + th.toString());
            return "";
        }
    }

    public static void QueryPackageSize(Activity activity, String str, final OnPackageSizeCallback onPackageSizeCallback) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                StorageStatsManager storageStatsManager = (StorageStatsManager) activity.getSystemService("storagestats");
                List<StorageVolume> storageVolumes = ((StorageManager) activity.getSystemService(b.STORAGE)).getStorageVolumes();
                UserHandle myUserHandle = Process.myUserHandle();
                Iterator<StorageVolume> it = storageVolumes.iterator();
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                long j4 = 0;
                while (it.hasNext()) {
                    try {
                        String uuid = it.next().getUuid();
                        StorageStats queryStatsForPackage = storageStatsManager.queryStatsForPackage(uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid), str, myUserHandle);
                        j2 = queryStatsForPackage.getAppBytes();
                        j3 = queryStatsForPackage.getDataBytes();
                        j4 = queryStatsForPackage.getCacheBytes();
                    } catch (Throwable th) {
                        Log.e(TAG, "QueryPackageSize, Throwable 1: " + th.toString());
                    }
                    if (j2 + j3 + j4 > j) {
                        break;
                    } else {
                        j = 0;
                    }
                }
                long j5 = j3;
                long j6 = j4;
                Log.d("QueryPackageSize", "appSize: " + (((float) j2) * 9.536743E-7f) + " MB, dataSize: " + (((float) j5) * 9.536743E-7f) + " MB, cacheSize: " + (((float) j6) * 9.536743E-7f));
                if (onPackageSizeCallback != null) {
                    onPackageSizeCallback.onStats(j2, j5, j6);
                    return;
                }
                return;
            }
            PackageManager packageManager = activity.getPackageManager();
            packageManager.getClass().getMethod("getPackageSizeInfo", String.class, IPackageStatsObserver.class).invoke(packageManager, str, new IPackageStatsObserver.Stub() { // from class: com.moba.unityplugin.Utile.3
                @Override // android.content.pm.IPackageStatsObserver
                public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
                    try {
                        long j7 = packageStats.codeSize + packageStats.externalCodeSize;
                        long j8 = packageStats.dataSize + packageStats.externalDataSize;
                        long j9 = packageStats.cacheSize + packageStats.externalCacheSize;
                        Log.d("QueryPackageSize", "appSize: " + (((float) j7) * 9.536743E-7f) + " MB, dataSize: " + (((float) j8) * 9.536743E-7f) + " MB, cacheSize: " + (((float) j9) * 9.536743E-7f));
                        OnPackageSizeCallback onPackageSizeCallback2 = OnPackageSizeCallback.this;
                        if (onPackageSizeCallback2 != null) {
                            onPackageSizeCallback2.onStats(j7, j8, j9);
                        }
                    } catch (Throwable th2) {
                        Log.e(Utile.TAG, "QueryPackageSize, Throwable 2: " + th2.toString());
                    }
                }
            });
        } catch (Throwable th2) {
            Log.e(TAG, "QueryPackageSize, Throwable: " + th2.toString());
        }
    }

    public static File GetLibFile(Context context, String str) {
        String str2;
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getApplicationInfo();
            if (applicationInfo != null) {
                if (Build.VERSION.SDK_INT > 8) {
                    str2 = applicationInfo.nativeLibraryDir;
                } else {
                    str2 = "/data/data/" + applicationInfo.packageName + "/lib/";
                }
                if (str2 != null && !str2.isEmpty()) {
                    File file = new File(str2, str);
                    if (file.exists()) {
                        return file;
                    }
                    SDKReportClientBridge.SendError("GetLibFile, " + str + " is not exists in path: " + file.getAbsolutePath());
                    return null;
                }
                SDKReportClientBridge.SendError("GetLibFile, nativeLibraryDir is null or empty");
                return null;
            }
            SDKReportClientBridge.SendError("GetLibFile, applicationInfo is null");
            return null;
        } catch (Throwable th) {
            if (isDebug()) {
                LogWarn(TAG, "GetLibFile, Throwable: " + th.toString());
            }
            SDKReportClientBridge.SendError("GetLibFile, Throwable: " + th.toString());
            return null;
        }
    }
}
