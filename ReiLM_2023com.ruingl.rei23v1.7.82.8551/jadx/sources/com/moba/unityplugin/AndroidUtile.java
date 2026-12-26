package com.moba.unityplugin;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.NotificationManager;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.UserHandle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import com.bytedance.apm.constant.d;
import com.bytedance.crash.entity.b;
import com.facebook.appevents.integrity.IntegrityManager;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moba.unityplugin.MyAppSetIdInterface;
import com.qiniu.android.http.Client;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AndroidUtile {
    public static final String ACTIVITY_THANOS_TAG = "__ACTIVITY_THANOS_TAG_";
    private static final String SP_KEY_ML_UNITY_LAST_BOOT_MEMORY_ALLOCATOR = "useMemoryAllocatorLast";
    private static final String SP_KEY_ML_UNITY_MEMORY_ALLOCATOR = "useMemoryAllocator";
    private static final String SP_ML_UNITY = "__ML_Unity__";
    private static final String TAG = "MobaGame-AndroidUtile";
    public static final String THANOS_RESTART_TAG = "com.bytedance.thanos.extra_restart_flag";
    private static IntentFilter mBatteryChangedIntentFilter = null;
    private static String mBatteryInfoGameObjectName = "";
    private static JSONObject mBatteryInfoJson = null;
    public static String mConfigChangedFuncName = null;
    public static String mConfigChangedGameObjectName = null;
    private static boolean mHasDisplayCutoutAndroidP = false;
    private static PowerConnectionReceiver mPowerConnectionReceiver = null;
    private static long mTotalMemory = 0;
    static LocalServerSocket serverSocket = null;
    private static int tempBatteryLevel = 100;
    private static int tempBatteryStatus = 1;
    static Thread testThread;
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.moba.unityplugin.AndroidUtile.4
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (name.charAt(i) < '0' || name.charAt(i) > '9') {
                    return false;
                }
            }
            return true;
        }
    };
    private static int mMaxCPUFreq = 0;
    static LocalSocket localSocket = new LocalSocket();
    static LocalSocket receiveSocket = new LocalSocket();
    static String SOCKET_ADDRESS = "perfsdkmon";
    static int LOCALSERVER_BUFFER_SIZE = 2048;
    private static List<NetworkStateChangedCallback> mNetworkStateChangedCallbackList = new ArrayList();
    static String[] CPUTypeTemplate = {"mtktscpu", "tsens_tz_sensor", "exynos", "cluster0"};
    static Status sStatus = new Status();
    public static boolean CURRENT_USE_MEMORYALLOCATOR = false;
    public static boolean LAST_USE_MEMORYALLOCATOR = false;
    private static boolean SET_USEMEMORYALLOCATORLAST_CALLED = false;
    private static String appSetID = "";

    public static String GetAllTask(Activity activity, boolean z) {
        return "";
    }

    public static String GetMacAddress(Activity activity) {
        return "";
    }

    public static String GetTelephonyDeviceID(Activity activity) {
        return "";
    }

    static /* synthetic */ long access$100() {
        return getTotalCpuTime();
    }

    static /* synthetic */ long access$200() {
        return getAppCpuTime();
    }

    public static void SetDebug(boolean z) {
        Utile.SetDebug(z);
    }

    public static long GetTelPhoneDevice(Activity activity) {
        return Utile.GetMemoryInfo(activity).availMem;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getMaxCpuFreq() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        FileNotFoundException e2;
        int i = 1600000;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    i = Integer.parseInt(bufferedReader.readLine().trim());
                } catch (FileNotFoundException e3) {
                    e2 = e3;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "getMaxCpuFreq, FileNotFoundException: " + e2.toString());
                    }
                    if (bufferedReader != null) {
                    }
                    if (fileReader != null) {
                    }
                    return i;
                } catch (IOException e4) {
                    e = e4;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "getMaxCpuFreq, IOException: " + e.toString());
                    }
                    if (bufferedReader != null) {
                    }
                    if (fileReader != null) {
                    }
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "getMaxCpuFreq, Throwable: " + th.toString());
                    }
                    if (bufferedReader != null) {
                    }
                    if (fileReader != null) {
                    }
                    return i;
                }
            } catch (FileNotFoundException e5) {
                e2 = e5;
                bufferedReader = null;
            } catch (IOException e6) {
                e = e6;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (FileNotFoundException e7) {
            fileReader = null;
            e2 = e7;
            bufferedReader = null;
        } catch (IOException e8) {
            fileReader = null;
            e = e8;
            bufferedReader = null;
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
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
        return i;
    }

    public static long GetFreeMemory(Activity activity) {
        return Math.round(((float) Utile.GetMemoryInfo(activity).availMem) * 9.536743E-7f);
    }

    public static long GetTotalMemory(Activity activity) {
        if (mTotalMemory <= 0) {
            ActivityManager.MemoryInfo GetMemoryInfo = Utile.GetMemoryInfo(activity);
            if (Build.VERSION.SDK_INT >= 16) {
                mTotalMemory = Math.round(((float) GetMemoryInfo.totalMem) * 9.536743E-7f);
            }
        }
        return mTotalMemory;
    }

    public static String getCurrentLanguage() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getCountry() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void ExitGame(Activity activity) {
        AndroidUtileInterface.ExitGame(activity);
    }

    public static void ReStart(Activity activity, int i) {
        AndroidUtileInterface.ReStart(activity, i);
    }

    public static void ReStartByThanos(Activity activity, int i) {
        AndroidUtileInterface.ReStartByThanos(activity, i);
    }

    public static long GetFreeDiskSpace() {
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                availableBlocks = statFs.getAvailableBytes();
            } else {
                availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
            return Math.round(((float) availableBlocks) * 9.536743E-7f);
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 1024L;
            }
            Utile.LogError(TAG, ", GetFreeDiskSpace, Throwable: " + th.toString());
            return 1024L;
        }
    }

    public static long GetTotalDiskSpace() {
        long blockCount;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                blockCount = statFs.getTotalBytes();
            } else {
                blockCount = statFs.getBlockCount() * statFs.getBlockSize();
            }
            return Math.round(((float) blockCount) * 9.536743E-7f);
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 1024L;
            }
            Utile.LogError(TAG, ", GetTotalDiskSpace, Throwable: " + th.toString());
            return 1024L;
        }
    }

    public static int GetScreenWidth(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getWidth();
            if (Build.VERSION.SDK_INT >= 19) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                return point.x;
            }
            if (Build.VERSION.SDK_INT >= 13) {
                Point point2 = new Point();
                defaultDisplay.getSize(point2);
                return point2.x;
            }
            return defaultDisplay.getWidth();
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, ", GetScreenWidth, Throwable: " + th.toString());
            return 0;
        }
    }

    public static int GetScreenHeight(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getHeight();
            if (Build.VERSION.SDK_INT >= 19) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                return point.y;
            }
            if (Build.VERSION.SDK_INT >= 13) {
                Point point2 = new Point();
                defaultDisplay.getSize(point2);
                return point2.y;
            }
            return defaultDisplay.getHeight();
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, ", GetScreenHeight, Throwable: " + th.toString());
            return 0;
        }
    }

    public static int GetStatusBarHeight(Context context) {
        int i;
        int i2 = 38;
        try {
            try {
                Class<?> cls = Class.forName("com.android.internal.R$dimen");
                i2 = Resources.getSystem().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
                i = px2dip(context, i2);
            } catch (Exception e) {
                e.printStackTrace();
                i = i2;
            }
            Utile.LogError(TAG, ", GetStatusBarHeight, status_bar_height: " + i);
            return i;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, ", GetStatusBarHeight, error: " + th.toString());
            return 0;
        }
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static float GetScreenDensity(Context context) {
        float f;
        try {
            f = context.getResources().getDisplayMetrics().density;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, ", GetScreenDensity, error: " + th.toString());
            }
        }
        if (f > 0.0f) {
            return f;
        }
        return 0.0f;
    }

    public static void sendEmail(final String str, final String str2, final Activity activity) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(MailTo.MAILTO_SCHEME + str));
                        intent.putExtra("android.intent.extra.TEXT", str2);
                        activity.startActivity(intent);
                    } catch (Throwable th) {
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, "sendEmail, error: " + th.toString());
                        }
                    }
                }
            });
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "sendEmail, error: " + e.toString());
            }
        }
    }

    public static void OpenBrowser(final Activity activity, final String str, final String str2, final String str3) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                        intent.setClassName(str2, str3);
                        activity.startActivity(intent);
                    } catch (Throwable th) {
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, "OpenBrowser, error: " + th.toString());
                        }
                    }
                }
            });
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "OpenBrowser, error: " + e.toString());
            }
        }
    }

    public static void CopyTextToClipboard(final Activity activity, final String str) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.3
                @Override // java.lang.Runnable
                public void run() {
                    ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("data", str));
                }
            });
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "CopyTextToClipboard, error: " + th.toString());
            }
        }
    }

    public static int GetGooglePlayServicesVersionCode(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, ", GetGooglePlayServicesVersionCode, error: " + th.toString());
            }
            return 0;
        }
    }

    public static String getAndroidVersion() {
        return Utile.GetOSVersion();
    }

    public static String getAndroidBuildVersion() {
        try {
            return Build.ID;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, ", getAndroidVersion, error: " + th.toString());
            return "";
        }
    }

    public static String GetAPKVersionName(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int GetAPKVersionCode(Activity activity) {
        try {
            return activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getAndroidVersionCode() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, ", getAndroidVersionCode, error: " + th.toString());
            return 0;
        }
    }

    public static void ChangeSoundVolume(Activity activity, int i, int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 > 100) {
            i2 = 100;
        }
        try {
            AudioManager audioManager = (AudioManager) activity.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (i == 1) {
                audioManager.setStreamVolume(0, (int) (((audioManager.getStreamMaxVolume(0) * i2) / 100.0f) + 0.5f), 4);
                return;
            }
            if (i == 2) {
                audioManager.setStreamVolume(1, (int) (((audioManager.getStreamMaxVolume(1) * i2) / 100.0f) + 0.5f), 4);
                return;
            }
            if (i == 3) {
                audioManager.setStreamVolume(2, (int) (((audioManager.getStreamMaxVolume(2) * i2) / 100.0f) + 0.5f), 4);
            } else if (i == 4) {
                audioManager.setStreamVolume(3, (int) (((audioManager.getStreamMaxVolume(3) * i2) / 100.0f) + 0.5f), 4);
            } else {
                if (i != 5) {
                    return;
                }
                audioManager.setStreamVolume(4, (int) (((audioManager.getStreamMaxVolume(4) * i2) / 100.0f) + 0.5f), 4);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "ChangeSoundVolume, Exception: " + th.toString());
            }
        }
    }

    public static float GetSoundVolume(Activity activity, int i) {
        int i2;
        int streamVolume;
        try {
            AudioManager audioManager = (AudioManager) activity.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            int i3 = 100;
            if (i != 1) {
                if (i == 2) {
                    streamVolume = audioManager.getStreamVolume(1);
                    i3 = audioManager.getStreamMaxVolume(1);
                } else if (i == 3) {
                    streamVolume = audioManager.getStreamVolume(2);
                    i3 = audioManager.getStreamMaxVolume(2);
                } else if (i == 4) {
                    streamVolume = audioManager.getStreamVolume(3);
                    i3 = audioManager.getStreamMaxVolume(3);
                } else if (i != 5) {
                    i2 = -1;
                } else {
                    streamVolume = audioManager.getStreamVolume(4);
                    i3 = audioManager.getStreamMaxVolume(4);
                }
                i2 = streamVolume;
            } else {
                int streamVolume2 = audioManager.getStreamVolume(0);
                i3 = audioManager.getStreamMaxVolume(0);
                i2 = streamVolume2;
            }
            if (i3 > 0) {
                return i2 / i3;
            }
            return 0.0f;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0.0f;
            }
            Utile.LogError(TAG, "GetSoundVolume, Exception: " + th.toString());
            return 0.0f;
        }
    }

    public static boolean filterApp(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 128) != 0 || (applicationInfo.flags & 1) == 0;
    }

    public static String GetCPU(Activity activity) {
        return Utile.GetCPU();
    }

    public static String GetABI(Activity activity) {
        return Utile.getABI();
    }

    public static float GetMemory(Activity activity) {
        try {
            return ((ActivityManager) activity.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPrivateDirty() * 9.765625E-4f;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetMemory, Exception: " + th.toString());
            }
            return -1.0f;
        }
    }

    public static int getNumberOfCPUCores() {
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
        } catch (NullPointerException e) {
            if (!Utile.isDebug()) {
                return 1;
            }
            Utile.LogError(TAG, "getNumberOfCPUCores, NullPointerException: " + e.toString());
            return 1;
        } catch (SecurityException e2) {
            if (!Utile.isDebug()) {
                return 1;
            }
            Utile.LogError(TAG, "getNumberOfCPUCores, SecurityException: " + e2.toString());
            return 1;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 1;
            }
            Utile.LogError(TAG, "getNumberOfCPUCores, Throwable: " + th.toString());
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long[] GetCpusAllCoreFreq() {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        FileNotFoundException e2;
        int numberOfCPUCores = getNumberOfCPUCores();
        long[] jArr = new long[numberOfCPUCores];
        for (int i = 0; i < numberOfCPUCores; i++) {
            File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
            if (!file.exists()) {
                break;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder("/system/bin/cat", file.getPath()).start().getInputStream()));
                try {
                    jArr[i] = Long.parseLong(bufferedReader.readLine().trim());
                } catch (FileNotFoundException e3) {
                    e2 = e3;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "GetCpusAllCoreFreq, FileNotFoundException: " + e2.toString());
                    }
                    if (bufferedReader == null) {
                    }
                } catch (IOException e4) {
                    e = e4;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "GetCpusAllCoreFreq, IOException: " + e.toString());
                    }
                    if (bufferedReader == null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (Utile.isDebug()) {
                        Utile.LogError(TAG, "GetCpusAllCoreFreq, Throwable: " + th.toString());
                    }
                    if (bufferedReader == null) {
                    }
                }
            } catch (FileNotFoundException e5) {
                bufferedReader = null;
                e2 = e5;
            } catch (IOException e6) {
                bufferedReader = null;
                e = e6;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
            if (bufferedReader == null) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
            }
        }
        return jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int GetMaxCpusFreq() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        FileNotFoundException e2;
        if (mMaxCPUFreq <= 0) {
            int i = 1000000;
            int numberOfCPUCores = getNumberOfCPUCores();
            for (int i2 = 0; i2 < numberOfCPUCores; i2++) {
                String str = "/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq";
                if (!new File(str).exists()) {
                    break;
                }
                try {
                    fileReader = new FileReader(str);
                    try {
                        bufferedReader = new BufferedReader(fileReader);
                    } catch (FileNotFoundException e3) {
                        e2 = e3;
                        bufferedReader = null;
                    } catch (IOException e4) {
                        e = e4;
                        bufferedReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = null;
                    }
                    try {
                        int parseInt = Integer.parseInt(bufferedReader.readLine().trim());
                        if (parseInt > i) {
                            i = parseInt;
                        }
                    } catch (FileNotFoundException e5) {
                        e2 = e5;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "GetMaxCpusFreq, FileNotFoundException: " + e2.toString());
                        }
                        if (bufferedReader != null) {
                        }
                        if (fileReader == null) {
                        }
                    } catch (IOException e6) {
                        e = e6;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "GetMaxCpusFreq, IOException: " + e.toString());
                        }
                        if (bufferedReader != null) {
                        }
                        if (fileReader == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "GetMaxCpusFreq, Throwable: " + th.toString());
                        }
                        if (bufferedReader != null) {
                        }
                        if (fileReader == null) {
                        }
                    }
                } catch (FileNotFoundException e7) {
                    fileReader = null;
                    e2 = e7;
                    bufferedReader = null;
                } catch (IOException e8) {
                    fileReader = null;
                    e = e8;
                    bufferedReader = null;
                } catch (Throwable th4) {
                    fileReader = null;
                    th = th4;
                    bufferedReader = null;
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                if (fileReader == null) {
                    try {
                        fileReader.close();
                    } catch (Throwable unused2) {
                    }
                }
            }
            mMaxCPUFreq = i;
        }
        return mMaxCPUFreq;
    }

    public static double[] GetCpusAllCoreMaxFreq() {
        int numberOfCPUCores = getNumberOfCPUCores();
        double[] dArr = new double[numberOfCPUCores];
        for (int i = 0; i < numberOfCPUCores; i++) {
            dArr[i] = GetCpuCoreMaxFreq(i);
        }
        return dArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double GetCpuCoreMaxFreq(int i) {
        Throwable th;
        BufferedReader bufferedReader;
        IOException e;
        FileNotFoundException e2;
        String str = "/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq";
        boolean exists = new File(str).exists();
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (!exists) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(str));
        } catch (FileNotFoundException e3) {
            e2 = e3;
            bufferedReader = null;
        } catch (IOException e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        try {
            d = 0.001d * Double.parseDouble(bufferedReader.readLine().trim());
        } catch (FileNotFoundException e5) {
            e2 = e5;
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetCpuCoreMaxFreq, FileNotFoundException: " + e2.toString());
            }
            if (bufferedReader != null) {
            }
            return d;
        } catch (IOException e6) {
            e = e6;
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetCpuCoreMaxFreq, IOException: " + e.toString());
            }
            if (bufferedReader != null) {
            }
            return d;
        } catch (Throwable th3) {
            th = th3;
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetCpuCoreMaxFreq, Throwable: " + th.toString());
            }
            if (bufferedReader != null) {
            }
            return d;
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused) {
            }
        }
        return d;
    }

    public static double[] GetCpusAllCoreCurFreq() {
        int numberOfCPUCores = getNumberOfCPUCores();
        double[] dArr = new double[numberOfCPUCores];
        for (int i = 0; i < numberOfCPUCores; i++) {
            dArr[i] = GetCpuCoreCurFreq(i);
        }
        return dArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double GetCpuCoreCurFreq(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        IOException e;
        FileNotFoundException e2;
        File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/scaling_cur_freq");
        boolean exists = file.exists();
        double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (!exists) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder("/system/bin/cat", file.getPath()).start().getInputStream()));
            try {
                d = 0.001d * Double.parseDouble(bufferedReader.readLine().trim());
            } catch (FileNotFoundException e3) {
                e2 = e3;
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetCpusAllCoreCurFreq, FileNotFoundException: " + e2.toString());
                }
                if (bufferedReader != null) {
                }
                return d;
            } catch (IOException e4) {
                e = e4;
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetCpusAllCoreCurFreq, IOException: " + e.toString());
                }
                if (bufferedReader != null) {
                }
                return d;
            } catch (Throwable th2) {
                th = th2;
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetCpusAllCoreCurFreq, Throwable: " + th.toString());
                }
                if (bufferedReader != null) {
                }
                return d;
            }
        } catch (FileNotFoundException e5) {
            bufferedReader = null;
            e2 = e5;
        } catch (IOException e6) {
            bufferedReader = null;
            e = e6;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Throwable unused) {
            }
        }
        return d;
    }

    public static void WakeLock(Context context) {
        Utile.WakeLock(context);
    }

    public static void UNLock() {
        Utile.WakeUnLock();
    }

    public static int GetBatteryLevel(Activity activity) {
        try {
            if (mBatteryChangedIntentFilter == null) {
                mBatteryChangedIntentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            }
            return activity.registerReceiver(null, mBatteryChangedIntentFilter).getIntExtra(FirebaseAnalytics.Param.LEVEL, 0);
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return 0;
            }
            Utile.LogError(TAG, "GetBatteryLevel, Exception: " + th.toString());
            return 0;
        }
    }

    public static boolean GetBatteryChargingState(Activity activity) {
        try {
            if (mBatteryChangedIntentFilter == null) {
                mBatteryChangedIntentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            }
            int intExtra = activity.registerReceiver(null, mBatteryChangedIntentFilter).getIntExtra("status", 0);
            return intExtra == 2 || intExtra == 5;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "GetBatteryChargingState, Exception: " + th.toString());
            return false;
        }
    }

    public static void OnRegiesterBatteryInfoReceiver(Context context, String str) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "OnRegiesterBatteryInfoReceiver, gameObjectName: " + str);
        }
        try {
            if (mPowerConnectionReceiver == null) {
                mPowerConnectionReceiver = new PowerConnectionReceiver();
                if (mBatteryChangedIntentFilter == null) {
                    mBatteryChangedIntentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                }
                context.registerReceiver(mPowerConnectionReceiver, mBatteryChangedIntentFilter);
            }
            mBatteryInfoGameObjectName = str;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "OnRegiesterBatteryInfoReceiver, Exception: " + th.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void OnReceiveBatteryInfo(Context context, Intent intent) {
        boolean z;
        int i;
        String str = mBatteryInfoGameObjectName;
        if (str == null || str.isEmpty()) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "OnReceiveBatteryInfo, gameObjectName is null or empty");
                return;
            }
            return;
        }
        try {
            int intExtra = intent.getIntExtra("status", 0);
            int intExtra2 = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0);
            int i2 = tempBatteryStatus;
            boolean z2 = true;
            if (i2 != 1 && i2 == intExtra) {
                z = false;
                i = tempBatteryLevel;
                if (i != 100 && Math.abs(i - intExtra2) < 5 && ((intExtra2 != 20 && intExtra2 != 21) || tempBatteryLevel == intExtra2)) {
                    z2 = z;
                    if (z2) {
                        return;
                    }
                    try {
                        if (mBatteryInfoJson == null) {
                            mBatteryInfoJson = new JSONObject();
                        }
                        mBatteryInfoJson.put("status", String.valueOf(intExtra));
                        mBatteryInfoJson.put(FirebaseAnalytics.Param.LEVEL, String.valueOf(intExtra2));
                        int intExtra3 = intent.getIntExtra("scale", 0);
                        int intExtra4 = intent.getIntExtra(IntegrityManager.INTEGRITY_TYPE_HEALTH, 0);
                        int intExtra5 = intent.getIntExtra("plugged", 0);
                        mBatteryInfoJson.put("scale", String.valueOf(intExtra3));
                        mBatteryInfoJson.put(IntegrityManager.INTEGRITY_TYPE_HEALTH, String.valueOf(intExtra4));
                        mBatteryInfoJson.put("plugged", String.valueOf(intExtra5));
                    } catch (Throwable th) {
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "OnReceiveBatteryInfo, Exception: " + th.toString());
                        }
                    }
                    JSONObject jSONObject = mBatteryInfoJson;
                    String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
                    if (jSONObject2 == null) {
                        jSONObject2 = "";
                    }
                    UnityBridge.sendMessage(mBatteryInfoGameObjectName, "OnReceiveBatteryInfo", jSONObject2);
                    return;
                }
                tempBatteryLevel = intExtra2;
                if (z2) {
                }
            }
            tempBatteryStatus = intExtra;
            z = true;
            i = tempBatteryLevel;
            if (i != 100) {
                z2 = z;
                if (z2) {
                }
            }
            tempBatteryLevel = intExtra2;
            if (z2) {
            }
        } catch (Throwable th2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "OnReceiveBatteryInfo, Exception: " + th2.toString());
            }
        }
    }

    public static String GetDataPath() {
        return Utile.GetDataPath();
    }

    public static String GetDataAbsolutePath() {
        return Utile.GetDataAbsolutePath();
    }

    public static String GetSDPath() {
        return Utile.GetSDPath();
    }

    public static String GetSDAbsolutePath() {
        return Utile.GetSDAbsolutePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String GetDataStatFs() {
        String str;
        long j;
        Throwable th;
        String str2;
        boolean z;
        String str3;
        String str4 = "";
        long j2 = 0;
        try {
            File dataDirectory = Environment.getDataDirectory();
            str = dataDirectory.getPath();
            try {
                str2 = dataDirectory.getAbsolutePath();
                try {
                    StatFs statFs = new StatFs(str);
                    if (Build.VERSION.SDK_INT >= 18) {
                        j = statFs.getAvailableBytes();
                        try {
                            j2 = statFs.getTotalBytes();
                        } catch (Throwable th2) {
                            th = th2;
                            if (Utile.isDebug()) {
                                Utile.LogError(TAG, "GetDataStatFs, Throwable: " + th.toString());
                            }
                            str4 = th.toString();
                            z = false;
                            if (z) {
                            }
                            if (Utile.isDebug()) {
                            }
                            return str3;
                        }
                    } else {
                        long blockSize = statFs.getBlockSize();
                        long availableBlocks = statFs.getAvailableBlocks() * blockSize;
                        try {
                            j2 = statFs.getBlockCount() * blockSize;
                            j = availableBlocks;
                        } catch (Throwable th3) {
                            th = th3;
                            j = availableBlocks;
                            if (Utile.isDebug()) {
                            }
                            str4 = th.toString();
                            z = false;
                            if (z) {
                            }
                            if (Utile.isDebug()) {
                            }
                            return str3;
                        }
                    }
                    z = true;
                } catch (Throwable th4) {
                    th = th4;
                    j = 0;
                }
            } catch (Throwable th5) {
                j = 0;
                str2 = "";
                th = th5;
            }
        } catch (Throwable th6) {
            str = "";
            j = 0;
            th = th6;
            str2 = str;
        }
        if (z) {
            str3 = ((("state:|path:" + str) + "|absolutePath:" + str2) + "|availableBytes:" + j) + "|totalBytes:" + j2;
        } else {
            str3 = "state:|throwable:" + str4;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetDataStatFs, stat: " + str3);
        }
        return str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String GetSDStatFs() {
        String str;
        String str2;
        long j;
        Throwable th;
        String str3;
        long j2;
        String str4;
        String str5 = "";
        long j3 = 0;
        boolean z = false;
        try {
            str3 = Environment.getExternalStorageState();
            try {
                if (str3.equals("mounted")) {
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    str2 = externalStorageDirectory.getPath();
                    try {
                        str = externalStorageDirectory.getAbsolutePath();
                        try {
                            StatFs statFs = new StatFs(str2);
                            if (Build.VERSION.SDK_INT >= 18) {
                                j = statFs.getAvailableBytes();
                                try {
                                    j3 = j;
                                    j2 = statFs.getTotalBytes();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (Utile.isDebug()) {
                                        Utile.LogError(TAG, "GetSDStatFs, Throwable: " + th.toString());
                                    }
                                    str5 = th.toString();
                                    j3 = j;
                                    j2 = 0;
                                    if (z) {
                                    }
                                    if (Utile.isDebug()) {
                                    }
                                    return str4;
                                }
                            } else {
                                long blockSize = statFs.getBlockSize();
                                long availableBlocks = statFs.getAvailableBlocks() * blockSize;
                                try {
                                    j2 = statFs.getBlockCount() * blockSize;
                                    j3 = availableBlocks;
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = availableBlocks;
                                    if (Utile.isDebug()) {
                                    }
                                    str5 = th.toString();
                                    j3 = j;
                                    j2 = 0;
                                    if (z) {
                                    }
                                    if (Utile.isDebug()) {
                                    }
                                    return str4;
                                }
                            }
                            z = true;
                        } catch (Throwable th4) {
                            th = th4;
                            j = 0;
                        }
                    } catch (Throwable th5) {
                        j = 0;
                        str = "";
                        th = th5;
                    }
                } else {
                    str = "";
                    str2 = str;
                    j2 = 0;
                }
            } catch (Throwable th6) {
                str2 = "";
                j = 0;
                th = th6;
                str = str2;
            }
        } catch (Throwable th7) {
            str = "";
            str2 = str;
            j = 0;
            th = th7;
            str3 = str2;
        }
        if (z) {
            str4 = (((("state:" + str3) + "|path:" + str2) + "|absolutePath:" + str) + "|availableBytes:" + j3) + "|totalBytes:" + j2;
        } else {
            str4 = ("state:" + str3) + "|throwable:" + str5;
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetSDStatFs, stat: " + str4);
        }
        return str4;
    }

    public static String GetLogcat(boolean z, String str) {
        return Utile.getLogcat(z, str);
    }

    public static void CheckInetAddressReachableAsync(Context context, String str, int i, String str2, String str3) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || str3 == null || str3.isEmpty()) {
            return;
        }
        InetAddressChecker inetAddressChecker = new InetAddressChecker(context, str, i);
        inetAddressChecker.SetUnityGameObjectName(str2);
        inetAddressChecker.SetUnityGameObjectMethodName(str3);
        inetAddressChecker.check();
    }

    public static void RuntimeExecAsync(Context context, final String str, final String str2, final String str3) {
        Thread thread = new Thread() { // from class: com.moba.unityplugin.AndroidUtile.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str4;
                StringBuffer stringBuffer = new StringBuffer();
                Process process = null;
                try {
                    process = Runtime.getRuntime().exec(str);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        stringBuffer.append(readLine);
                        stringBuffer.append("\n");
                    }
                } catch (Throwable th) {
                    if (Utile.isDebug()) {
                        Utile.LogWarn(AndroidUtile.TAG, "RuntimeExecAsync, command: " + str + ", error: " + th.toString());
                    }
                }
                if (process != null) {
                    process.destroy();
                }
                String stringBuffer2 = stringBuffer.toString();
                String str5 = str2;
                if (str5 == null || str5.isEmpty() || (str4 = str3) == null || str4.isEmpty()) {
                    return;
                }
                UnityBridge.sendMessage(str2, str3, stringBuffer2);
            }
        };
        thread.setName("MobaGame-AndroidUtile-RuntimeExecAsync");
        thread.start();
    }

    public static boolean ConnectLocalSocket(String str) {
        try {
            SOCKET_ADDRESS = str;
            if (localSocket.isConnected()) {
                return true;
            }
            localSocket.connect(new LocalSocketAddress(SOCKET_ADDRESS));
            return true;
        } catch (IOException e) {
            if (!Utile.isDebug()) {
                return false;
            }
            Utile.LogError(TAG, "localSocket:ConnectLocalSocket,error" + e.toString());
            return false;
        }
    }

    public static boolean writeLocalSocket(String str) throws IOException {
        try {
            if (!localSocket.isConnected()) {
                return false;
            }
            localSocket.getOutputStream().write(str.getBytes());
            return true;
        } catch (IOException e) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "localSocket:writeLocalSocket,error" + e.toString());
            }
            return false;
        }
    }

    public static void closeLocalSocket(String str) {
        try {
            LocalSocket localSocket2 = localSocket;
            if (localSocket2 != null && !localSocket2.isClosed()) {
                localSocket.close();
            }
        } catch (IOException unused) {
        }
    }

    public static boolean ConnectServerSocket(String str) {
        SOCKET_ADDRESS = str;
        try {
            LocalServerSocket localServerSocket = new LocalServerSocket(str);
            serverSocket = localServerSocket;
            try {
                LocalSocket accept = localServerSocket.accept();
                receiveSocket = accept;
                accept.setReceiveBufferSize(LOCALSERVER_BUFFER_SIZE);
                receiveSocket.setSendBufferSize(LOCALSERVER_BUFFER_SIZE);
                return true;
            } catch (IOException e) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "localSocket:ConnectServerSocket4,error" + e.toString());
                }
                return false;
            }
        } catch (IOException e2) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "localSocket:ConnectServerSocket2,error" + e2.toString());
            }
            return false;
        }
    }

    public static String getTelModel() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "localSocket:getTelModel,error" + th.toString());
            return "";
        }
    }

    public static String getManufacturer() {
        try {
            return Build.MANUFACTURER;
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "localSocket:getManufacturer,error" + th.toString());
            return "";
        }
    }

    public static int getMainThreadID() {
        try {
            return (int) Thread.currentThread().getId();
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "localSocket:getMainThreadID,error" + th.toString());
            }
            return 0;
        }
    }

    public static void GetPackageTotalSize(Activity activity, String str, final String str2) {
        if (str2 == null || str2.isEmpty()) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetPacakgeTotalSize, gameObjectName is null or empty");
                return;
            }
            return;
        }
        if (str == null || str.isEmpty()) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetPacakgeTotalSize, pkgName is null or empty");
                return;
            }
            return;
        }
        if (activity == null) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetPacakgeTotalSize, activity is null");
                return;
            }
            return;
        }
        if (activity.getPackageName() != null && !activity.getPackageName().equals(str)) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetPacakgeTotalSize, query other package size is unsupported");
            }
        } else {
            if (Build.VERSION.SDK_INT >= 26) {
                getPackageTotalSizeAndroidGtO(activity, str, str2);
                return;
            }
            PackageManager packageManager = activity.getPackageManager();
            try {
                packageManager.getClass().getMethod("getPackageSizeInfo", String.class, IPackageStatsObserver.class).invoke(packageManager, str, new IPackageStatsObserver.Stub() { // from class: com.moba.unityplugin.AndroidUtile.6
                    @Override // android.content.pm.IPackageStatsObserver
                    public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
                        try {
                            String str3 = Math.round(((float) packageStats.cacheSize) * 9.536743E-7f) + "|" + Math.round(((float) packageStats.dataSize) * 9.536743E-7f) + "|" + Math.round(((float) packageStats.codeSize) * 9.536743E-7f) + "|" + Math.round(((float) packageStats.externalCacheSize) * 9.536743E-7f) + "|" + Math.round(((float) packageStats.externalDataSize) * 9.536743E-7f) + "|" + Math.round(((float) packageStats.externalCodeSize) * 9.536743E-7f);
                            UnityBridge.sendMessage(str2, "OnReceivePkgSize", str3);
                            if (Utile.isDebug()) {
                                Utile.LogWarn(AndroidUtile.TAG, "package info:" + str3);
                            }
                        } catch (Throwable th) {
                            UnityBridge.sendMessage(str2, "OnReceivePkgSize", "");
                            if (Utile.isDebug()) {
                                Utile.LogError(AndroidUtile.TAG, "GetPacakgeTotalSize:onGetStatsCompleted,error" + th.toString());
                            }
                        }
                    }
                });
            } catch (Throwable th) {
                UnityBridge.sendMessage(str2, "OnReceivePkgSize", "");
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "GetPacakgeTotalSize,error" + th.toString());
                }
            }
        }
    }

    private static void getPackageTotalSizeAndroidGtO(final Activity activity, final String str, final String str2) {
        AsyncTask.execute(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.7
            @Override // java.lang.Runnable
            public void run() {
                StorageStats queryStatsForPackage;
                long round;
                StorageStatsManager storageStatsManager = (StorageStatsManager) activity.getSystemService("storagestats");
                List<StorageVolume> storageVolumes = ((StorageManager) activity.getSystemService(b.STORAGE)).getStorageVolumes();
                UserHandle myUserHandle = Process.myUserHandle();
                Iterator<StorageVolume> it = storageVolumes.iterator();
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        String uuid = it.next().getUuid();
                        queryStatsForPackage = storageStatsManager.queryStatsForPackage(uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid), str, myUserHandle);
                        round = Math.round(((float) queryStatsForPackage.getCacheBytes()) * 9.536743E-7f);
                    } catch (PackageManager.NameNotFoundException e) {
                        e = e;
                    } catch (IOException e2) {
                        e = e2;
                    } catch (Exception e3) {
                        e = e3;
                    }
                    try {
                        j2 = Math.round(((float) queryStatsForPackage.getDataBytes()) * 9.536743E-7f);
                        j3 = Math.round(((float) queryStatsForPackage.getAppBytes()) * 9.536743E-7f);
                    } catch (PackageManager.NameNotFoundException e4) {
                        e = e4;
                        j = round;
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, "getPackageTotalSizeAndroidGtO,error" + e.toString());
                        }
                    } catch (IOException e5) {
                        e = e5;
                        j = round;
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, "getPackageTotalSizeAndroidGtO,error" + e.toString());
                        }
                    } catch (Exception e6) {
                        e = e6;
                        j = round;
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, "getPackageTotalSizeAndroidGtO,error" + e.toString());
                        }
                    }
                    if (j3 != 0) {
                        j = round;
                        break;
                    }
                    j = round;
                }
                final String str3 = j + "|" + j2 + "|" + j3 + "|0|0|0";
                activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        UnityBridge.sendMessage(str2, "OnReceivePkgSize", str3);
                    }
                });
            }
        });
    }

    public static boolean IsWIFIConnected() {
        return NetworkStateReceiver.isWIFIConnected();
    }

    public static boolean IsMobileConnected() {
        return NetworkStateReceiver.isMobileConnected();
    }

    public static boolean IsVPNConnected() {
        return NetworkStateReceiver.isVPNConnected();
    }

    public static void RegisterNetworkStateChangedCallback(Context context, String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= mNetworkStateChangedCallbackList.size()) {
                break;
            }
            NetworkStateChangedCallback networkStateChangedCallback = mNetworkStateChangedCallbackList.get(i);
            if (networkStateChangedCallback.GetGameObjectName().contentEquals(str) && networkStateChangedCallback.GetMethodName().contentEquals(str2)) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return;
        }
        NetworkStateChangedCallback networkStateChangedCallback2 = new NetworkStateChangedCallback(str, str2);
        mNetworkStateChangedCallbackList.add(networkStateChangedCallback2);
        NetworkStateReceiver.AddListener(networkStateChangedCallback2);
    }

    public static void UnRegisterNetworkStateChangedCallback(Context context, String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        NetworkStateChangedCallback networkStateChangedCallback = null;
        int i = 0;
        while (true) {
            if (i >= mNetworkStateChangedCallbackList.size()) {
                break;
            }
            NetworkStateChangedCallback networkStateChangedCallback2 = mNetworkStateChangedCallbackList.get(i);
            if (networkStateChangedCallback2.GetGameObjectName().contentEquals(str) && networkStateChangedCallback2.GetMethodName().contentEquals(str2)) {
                networkStateChangedCallback = networkStateChangedCallback2;
                break;
            }
            i++;
        }
        if (networkStateChangedCallback == null) {
            return;
        }
        mNetworkStateChangedCallbackList.remove(networkStateChangedCallback);
        NetworkStateReceiver.RemoveListener(networkStateChangedCallback);
    }

    public static void HttpVerify(Context context, final String str, final String str2, final String str3, final String str4) {
        if (str == null || str.isEmpty()) {
            return;
        }
        Thread thread = new Thread() { // from class: com.moba.unityplugin.AndroidUtile.8
            /* JADX WARN: Removed duplicated region for block: B:35:0x00fc A[Catch: all -> 0x011d, TryCatch #4 {all -> 0x011d, blocks: (B:71:0x00dd, B:33:0x00e0, B:35:0x00fc, B:36:0x0118), top: B:70:0x00dd }] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x017b  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x019b  */
            /* JADX WARN: Removed duplicated region for block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:77:0x00a9 A[Catch: all -> 0x0120, TryCatch #1 {all -> 0x0120, blocks: (B:3:0x000b, B:5:0x0010, B:31:0x00ce, B:75:0x00a3, B:77:0x00a9), top: B:2:0x000b }] */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                HttpURLConnection httpURLConnection;
                String str5;
                String str6;
                String str7;
                int i;
                String str8;
                int i2;
                String str9;
                String str10 = "";
                HttpURLConnection httpURLConnection2 = null;
                try {
                    String str11 = str2;
                    if (str11 == null || str11.isEmpty()) {
                        str7 = "";
                        i = 0;
                    } else {
                        try {
                            Map<String, Object> jsonToMap = Utils.jsonToMap(new JSONObject(str2));
                            if (!jsonToMap.containsKey("connectTimeout") || (str9 = (String) jsonToMap.get("connectTimeout")) == null || str9.isEmpty()) {
                                i = 0;
                            } else {
                                i = Integer.parseInt(str9);
                                try {
                                    if (Utile.isDebug()) {
                                        Utile.LogDebug(AndroidUtile.TAG, "HttpVerify, url: " + str + ", parametersJson, connectTimeout: " + i);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    i2 = i;
                                    str8 = "";
                                    if (Utile.isDebug()) {
                                    }
                                    str7 = str8;
                                    i = i2;
                                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                                    if (i > 0) {
                                    }
                                    httpURLConnection.setRequestMethod("GET");
                                    httpURLConnection.setRequestProperty("Content-type", Client.JsonMime);
                                    httpURLConnection.setInstanceFollowRedirects(false);
                                    httpURLConnection.connect();
                                    int responseCode = httpURLConnection.getResponseCode();
                                    if (Utile.isDebug()) {
                                    }
                                    str10 = AndroidUtile.getHttpConnectionResult(httpURLConnection, str7);
                                    if (httpURLConnection != null) {
                                    }
                                    if (Utile.isDebug()) {
                                    }
                                    str5 = str3;
                                    if (str5 != null) {
                                    }
                                }
                            }
                            if (jsonToMap.containsKey("charsetName") && (str7 = (String) jsonToMap.get("charsetName")) != null) {
                                if (!str7.isEmpty()) {
                                    try {
                                        if (Utile.isDebug()) {
                                            Utile.LogDebug(AndroidUtile.TAG, "HttpVerify, url: " + str + ", parametersJson, charsetName: " + str7);
                                        }
                                    } catch (Throwable th2) {
                                        int i3 = i;
                                        str8 = str7;
                                        th = th2;
                                        i2 = i3;
                                        if (Utile.isDebug()) {
                                            Utile.LogWarn(AndroidUtile.TAG, "HttpVerify, url: " + str + ", parametersJson Exception: " + th.toString());
                                        }
                                        str7 = str8;
                                        i = i2;
                                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                                        if (i > 0) {
                                        }
                                        httpURLConnection.setRequestMethod("GET");
                                        httpURLConnection.setRequestProperty("Content-type", Client.JsonMime);
                                        httpURLConnection.setInstanceFollowRedirects(false);
                                        httpURLConnection.connect();
                                        int responseCode2 = httpURLConnection.getResponseCode();
                                        if (Utile.isDebug()) {
                                        }
                                        str10 = AndroidUtile.getHttpConnectionResult(httpURLConnection, str7);
                                        if (httpURLConnection != null) {
                                        }
                                        if (Utile.isDebug()) {
                                        }
                                        str5 = str3;
                                        if (str5 != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            }
                            str7 = "";
                        } catch (Throwable th3) {
                            th = th3;
                            str8 = "";
                            i2 = 0;
                        }
                    }
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    if (i > 0) {
                        try {
                            httpURLConnection.setConnectTimeout(i);
                        } catch (Throwable th4) {
                            th = th4;
                            httpURLConnection2 = httpURLConnection;
                            if (Utile.isDebug()) {
                                Utile.LogWarn(AndroidUtile.TAG, "HttpVerify, url: " + str + ", connection Exception: " + th.toString());
                            }
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                            }
                            if (Utile.isDebug()) {
                            }
                            str5 = str3;
                            if (str5 != null) {
                            }
                        }
                    }
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Content-type", Client.JsonMime);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.connect();
                    int responseCode22 = httpURLConnection.getResponseCode();
                    if (Utile.isDebug()) {
                        Utile.LogDebug(AndroidUtile.TAG, "HttpVerify, url: " + str + ", responseCode: " + responseCode22);
                    }
                    str10 = AndroidUtile.getHttpConnectionResult(httpURLConnection, str7);
                } catch (Throwable th5) {
                    th = th5;
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th6) {
                        if (Utile.isDebug()) {
                            Utile.LogWarn(AndroidUtile.TAG, "HttpVerify, url: " + str + ", disconnect Exception: " + th6.toString());
                        }
                    }
                }
                if (Utile.isDebug()) {
                    Utile.LogDebug(AndroidUtile.TAG, "HttpVerify, url: " + str + ", result: " + str10);
                }
                str5 = str3;
                if (str5 != null || str5.isEmpty() || (str6 = str4) == null || str6.isEmpty()) {
                    return;
                }
                UnityBridge.sendMessage(str3, str4, str10);
            }
        };
        thread.setName("MobaGame-AndroidUtile-HttpVerify");
        thread.start();
    }

    public static void HttpsVerify(Context context, final String str, final String str2, final String str3, final String str4, final String str5) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        Thread thread = new Thread() { // from class: com.moba.unityplugin.AndroidUtile.9
            /* JADX WARN: Removed duplicated region for block: B:26:0x00b6 A[Catch: all -> 0x013b, TryCatch #4 {all -> 0x013b, blocks: (B:3:0x000e, B:5:0x0012, B:24:0x00b0, B:26:0x00b6, B:28:0x00e1), top: B:2:0x000e }] */
            /* JADX WARN: Removed duplicated region for block: B:32:0x010f A[Catch: all -> 0x0138, TryCatch #2 {all -> 0x0138, blocks: (B:68:0x00f0, B:30:0x00f3, B:32:0x010f, B:33:0x0133), top: B:67:0x00f0 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x01a6  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x01ce  */
            /* JADX WARN: Removed duplicated region for block: B:52:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                HttpsURLConnection httpsURLConnection;
                String str6;
                String str7;
                String str8;
                String str9;
                String str10;
                Map<String, Object> jsonToMap;
                String str11;
                String str12 = "";
                int i = 0;
                HttpsURLConnection httpsURLConnection2 = null;
                try {
                    str8 = str3;
                } catch (Throwable th) {
                    th = th;
                }
                if (str8 != null && !str8.isEmpty()) {
                    try {
                        jsonToMap = Utils.jsonToMap(new JSONObject(str3));
                        if (jsonToMap.containsKey("connectTimeout") && (str11 = (String) jsonToMap.get("connectTimeout")) != null && !str11.isEmpty()) {
                            int parseInt = Integer.parseInt(str11);
                            try {
                                if (Utile.isDebug()) {
                                    Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", parametersJson, connectTimeout: " + parseInt);
                                }
                                i = parseInt;
                            } catch (Throwable th2) {
                                th = th2;
                                i = parseInt;
                                str10 = "";
                                if (Utile.isDebug()) {
                                    Utile.LogWarn(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", parametersJson Exception: " + th.toString());
                                }
                                str9 = str10;
                                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                                if (i > 0) {
                                }
                                httpsURLConnection.setRequestProperty("Host", str2);
                                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.moba.unityplugin.AndroidUtile.9.1
                                    @Override // javax.net.ssl.HostnameVerifier
                                    public boolean verify(String str13, SSLSession sSLSession) {
                                        boolean verify = HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                                        if (Utile.isDebug()) {
                                            Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", verify: " + str13 + ", replaced: " + str2 + ", ret: " + verify);
                                        }
                                        return verify;
                                    }
                                });
                                httpsURLConnection.connect();
                                int responseCode = httpsURLConnection.getResponseCode();
                                if (Utile.isDebug()) {
                                }
                                str12 = AndroidUtile.getHttpConnectionResult(httpsURLConnection, str9);
                                if (httpsURLConnection != null) {
                                }
                                if (Utile.isDebug()) {
                                }
                                str6 = str4;
                                if (str6 == null) {
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (jsonToMap.containsKey("charsetName") && (str9 = (String) jsonToMap.get("charsetName")) != null) {
                        if (!str9.isEmpty()) {
                            try {
                                if (Utile.isDebug()) {
                                    Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", parametersJson, charsetName: " + str9);
                                }
                            } catch (Throwable th4) {
                                str10 = str9;
                                th = th4;
                                if (Utile.isDebug()) {
                                }
                                str9 = str10;
                                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                                if (i > 0) {
                                }
                                httpsURLConnection.setRequestProperty("Host", str2);
                                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.moba.unityplugin.AndroidUtile.9.1
                                    @Override // javax.net.ssl.HostnameVerifier
                                    public boolean verify(String str13, SSLSession sSLSession) {
                                        boolean verify = HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                                        if (Utile.isDebug()) {
                                            Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", verify: " + str13 + ", replaced: " + str2 + ", ret: " + verify);
                                        }
                                        return verify;
                                    }
                                });
                                httpsURLConnection.connect();
                                int responseCode2 = httpsURLConnection.getResponseCode();
                                if (Utile.isDebug()) {
                                }
                                str12 = AndroidUtile.getHttpConnectionResult(httpsURLConnection, str9);
                                if (httpsURLConnection != null) {
                                }
                                if (Utile.isDebug()) {
                                }
                                str6 = str4;
                                if (str6 == null) {
                                }
                            }
                            httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                            if (i > 0) {
                                try {
                                    httpsURLConnection.setConnectTimeout(i);
                                } catch (Throwable th5) {
                                    th = th5;
                                    httpsURLConnection2 = httpsURLConnection;
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", connection Exception: " + th.toString());
                                    }
                                    httpsURLConnection = httpsURLConnection2;
                                    if (httpsURLConnection != null) {
                                    }
                                    if (Utile.isDebug()) {
                                    }
                                    str6 = str4;
                                    if (str6 == null) {
                                    }
                                }
                            }
                            httpsURLConnection.setRequestProperty("Host", str2);
                            httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.moba.unityplugin.AndroidUtile.9.1
                                @Override // javax.net.ssl.HostnameVerifier
                                public boolean verify(String str13, SSLSession sSLSession) {
                                    boolean verify = HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                                    if (Utile.isDebug()) {
                                        Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", verify: " + str13 + ", replaced: " + str2 + ", ret: " + verify);
                                    }
                                    return verify;
                                }
                            });
                            httpsURLConnection.connect();
                            int responseCode22 = httpsURLConnection.getResponseCode();
                            if (Utile.isDebug()) {
                                Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", responseCode: " + responseCode22);
                            }
                            str12 = AndroidUtile.getHttpConnectionResult(httpsURLConnection, str9);
                            if (httpsURLConnection != null) {
                                try {
                                    httpsURLConnection.disconnect();
                                } catch (Throwable th6) {
                                    if (Utile.isDebug()) {
                                        Utile.LogWarn(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", disconnect Exception: " + th6.toString());
                                    }
                                }
                            }
                            if (Utile.isDebug()) {
                                Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", result: " + str12);
                            }
                            str6 = str4;
                            if (str6 == null || str6.isEmpty() || (str7 = str5) == null || str7.isEmpty()) {
                                return;
                            }
                            UnityBridge.sendMessage(str4, str5, str12);
                            return;
                        }
                    }
                }
                str9 = "";
                httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                if (i > 0) {
                }
                httpsURLConnection.setRequestProperty("Host", str2);
                httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.moba.unityplugin.AndroidUtile.9.1
                    @Override // javax.net.ssl.HostnameVerifier
                    public boolean verify(String str13, SSLSession sSLSession) {
                        boolean verify = HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSession);
                        if (Utile.isDebug()) {
                            Utile.LogDebug(AndroidUtile.TAG, "HttpsVerify, url: " + str + ", hostName: " + str2 + ", verify: " + str13 + ", replaced: " + str2 + ", ret: " + verify);
                        }
                        return verify;
                    }
                });
                httpsURLConnection.connect();
                int responseCode222 = httpsURLConnection.getResponseCode();
                if (Utile.isDebug()) {
                }
                str12 = AndroidUtile.getHttpConnectionResult(httpsURLConnection, str9);
                if (httpsURLConnection != null) {
                }
                if (Utile.isDebug()) {
                }
                str6 = str4;
                if (str6 == null) {
                }
            }
        };
        thread.setName("MobaGame-AndroidUtile-HttpsVerify");
        thread.start();
    }

    public static String getHttpConnectionResult(HttpURLConnection httpURLConnection, String str) {
        InputStreamReader inputStreamReader;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (str != null && !str.isEmpty()) {
                inputStreamReader = new InputStreamReader(inputStream, str);
            } else {
                inputStreamReader = new InputStreamReader(inputStream);
            }
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                stringBuffer.append(readLine);
                stringBuffer.append("\n");
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "getHttpConnectionResult, read buffer error: " + th.toString());
            }
        }
        return stringBuffer.toString();
    }

    public static Uri GetFileUri(Activity activity, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            return FileProvider.getUriForFile(activity, activity.getPackageName() + ".fileprovider", file);
        }
        return Uri.fromFile(file);
    }

    public static float GetDeviceTemperature(Activity activity) {
        return GetBatteryTemp(activity);
    }

    public static float GetCpuTempByReadTempFile() {
        float f;
        float f2;
        float f3 = -1.0f;
        try {
            int length = new File("/sys/class/thermal/").listFiles(new FileFilter() { // from class: com.moba.unityplugin.AndroidUtile.10
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return Pattern.matches("thermal_zone[0-9]+", file.getName());
                }
            }).length;
            String str = null;
            boolean z = false;
            for (int i = 0; i < length; i++) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/class/thermal/thermal_zone" + i + "/type"));
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    str = readLine;
                }
                int i2 = 0;
                while (true) {
                    String[] strArr = CPUTypeTemplate;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    if (str.equals(strArr[i2])) {
                        bufferedReader = new BufferedReader(new FileReader("/sys/class/thermal/thermal_zone" + i + "/temp"));
                        String readLine2 = bufferedReader.readLine();
                        if (readLine2 != null) {
                            long parseLong = Long.parseLong(readLine2);
                            if (parseLong >= 0) {
                                if (parseLong > 150) {
                                    f = (float) parseLong;
                                    f2 = 1000.0f;
                                } else {
                                    f = (float) parseLong;
                                    f2 = 1.0f;
                                }
                                f3 = f / f2;
                            }
                            z = true;
                        }
                    }
                    i2++;
                }
                if (z) {
                    break;
                }
                bufferedReader.close();
            }
            return f3;
        } catch (FileNotFoundException e) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetCpuTempByReadTempFile, FileNotFoundException " + e);
            }
            return f3;
        } catch (Exception e2) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetCpuTempByReadTempFile, Exception " + e2);
            }
            return f3;
        }
    }

    public static float GetBatteryTemp(Activity activity) {
        try {
            if (mBatteryChangedIntentFilter == null) {
                mBatteryChangedIntentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
            }
            return activity.registerReceiver(null, mBatteryChangedIntentFilter).getIntExtra(d.MONITOR_TYPE_TEMPERATURE, 0) / 10.0f;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "GetBatteryTemp, Exception: " + th.toString());
            }
            return -1.0f;
        }
    }

    public static boolean GetNotificationStatus(Context context) {
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                z = ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
            } else if (Build.VERSION.SDK_INT >= 19) {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                String packageName = context.getApplicationContext().getPackageName();
                int i = applicationInfo.uid;
                try {
                    Class<?> cls = Class.forName(AppOpsManager.class.getName());
                    if (((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0) {
                        z = true;
                    }
                } catch (Exception e) {
                    if (Utile.isDebug()) {
                        Utile.LogWarn(TAG, "CheckNotification, Reflection Exception: " + e.toString());
                    }
                }
            }
        } catch (Exception e2) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "CheckNotification, Exception: " + e2.toString());
            }
        }
        return z;
    }

    public static boolean GetNotificationStatus(Activity activity) {
        return GetNotificationStatus((Context) activity);
    }

    public static String DumpDeviceMemoryInfo(Activity activity) {
        StringBuilder sb = new StringBuilder();
        try {
            Utile.DumpDeviceMemoryInfo((ActivityManager) activity.getSystemService("activity"), sb);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static String DumpRuntimeMemoryInfo(Activity activity) {
        StringBuilder sb = new StringBuilder();
        try {
            Utile.DumpRuntimeMemoryInfo((ActivityManager) activity.getSystemService("activity"), sb);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static String DumpProcessMemoryInfo(Activity activity) {
        StringBuilder sb = new StringBuilder();
        try {
            Utile.DumpProcessMemoryInfo(activity, (ActivityManager) activity.getSystemService("activity"), sb);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public static boolean GetDisplayCutoutAndroidP(Activity activity) {
        if (mHasDisplayCutoutAndroidP) {
            return true;
        }
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return false;
            }
            final View decorView = activity.getWindow().getDecorView();
            if (decorView != null) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                decorView.post(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.11
                    @Override // java.lang.Runnable
                    public void run() {
                        DisplayCutout displayCutout;
                        List<Rect> boundingRects;
                        try {
                            WindowInsets rootWindowInsets = decorView.getRootWindowInsets();
                            if (rootWindowInsets != null && (displayCutout = rootWindowInsets.getDisplayCutout()) != null && (boundingRects = displayCutout.getBoundingRects()) != null && boundingRects.size() > 0) {
                                boolean unused = AndroidUtile.mHasDisplayCutoutAndroidP = true;
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                    }
                });
                countDownLatch.await(3L, TimeUnit.SECONDS);
            }
            return mHasDisplayCutoutAndroidP;
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "AndroidUtil,GetDisplayCutoutAndroidP Exception = " + th);
            }
            return false;
        }
    }

    public static void SetConfigurationChangedeReceiver(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            mConfigChangedGameObjectName = str;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        mConfigChangedFuncName = str2;
    }

    public static void onConfigurationChanged(String str) {
        try {
            if (TextUtils.isEmpty(mConfigChangedGameObjectName) || TextUtils.isEmpty(mConfigChangedFuncName)) {
                return;
            }
            UnityBridge.sendMessage(mConfigChangedGameObjectName, mConfigChangedFuncName, str);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "AndroidUtil,onConfigurationChanged, Exception: " + e);
            }
        }
    }

    public static void AddCalendar(Context context, HashMap<String, String> hashMap) {
        try {
            CalendarManager.getInstance().addCalendar(context, hashMap);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "AndroidUtil, AddCalendar, Exception: " + e);
            }
        }
    }

    public static boolean IsCalendarExist(Context context, HashMap<String, String> hashMap) {
        try {
            return CalendarManager.getInstance().checkCalendarEvent(context, hashMap);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogWarn(TAG, "AndroidUtil, IsCalendarExist, Exception: " + e);
            }
            return false;
        }
    }

    public static float GetVideoDuration(String str) {
        return Utile.GetVideoDuration(str);
    }

    public static int GetVideoWidth(String str) {
        return Utile.GetVideoWidth(str);
    }

    public static int GetVideoHeight(String str) {
        return Utile.GetVideoHeight(str);
    }

    public static float[] getCpuRate() {
        float[] fArr = new float[2];
        try {
            float totalCpuTime = (float) getTotalCpuTime();
            float appCpuTime = (float) getAppCpuTime();
            float f = totalCpuTime - ((float) sStatus.idletime);
            try {
                Thread.sleep(360L);
            } catch (Exception e) {
                if (Utile.isDebug()) {
                    Utile.LogWarn(TAG, "getCurProcessCpuRate, Exception: " + e.toString());
                }
            }
            float totalCpuTime2 = (float) getTotalCpuTime();
            float appCpuTime2 = (float) getAppCpuTime();
            float f2 = ((totalCpuTime2 - ((float) sStatus.idletime)) - f) * 100.0f;
            float f3 = totalCpuTime2 - totalCpuTime;
            fArr[0] = f2 / f3;
            fArr[1] = ((appCpuTime2 - appCpuTime) * 100.0f) / f3;
        } catch (Exception unused) {
        }
        return fArr;
    }

    public static float getCurProcessCpuRate() {
        final float[] fArr = new float[1];
        try {
            Thread thread = new Thread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.12
                @Override // java.lang.Runnable
                public void run() {
                    float access$100 = (float) AndroidUtile.access$100();
                    float access$200 = (float) AndroidUtile.access$200();
                    try {
                        Thread thread2 = AndroidUtile.testThread;
                        Thread.sleep(360L);
                    } catch (Exception e) {
                        if (Utile.isDebug()) {
                            Utile.LogWarn(AndroidUtile.TAG, "getCurProcessCpuRate, Exception: " + e.toString());
                        }
                    }
                    fArr[0] = ((((float) AndroidUtile.access$200()) - access$200) * 100.0f) / (((float) AndroidUtile.access$100()) - access$100);
                }
            });
            testThread = thread;
            thread.run();
        } catch (Exception unused) {
        }
        return fArr[0];
    }

    public static float getTotalCpuRate() {
        final float[] fArr = new float[1];
        try {
            Thread thread = new Thread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.13
                @Override // java.lang.Runnable
                public void run() {
                    float access$100 = (float) AndroidUtile.access$100();
                    float f = access$100 - ((float) AndroidUtile.sStatus.idletime);
                    try {
                        Thread thread2 = AndroidUtile.testThread;
                        Thread.sleep(360L);
                    } catch (InterruptedException e) {
                        if (Utile.isDebug()) {
                            Utile.LogWarn(AndroidUtile.TAG, "getTotalCpuRate, Exception: " + e.toString());
                        }
                    }
                    float access$1002 = (float) AndroidUtile.access$100();
                    fArr[0] = (((access$1002 - ((float) AndroidUtile.sStatus.idletime)) - f) * 100.0f) / (access$1002 - access$100);
                }
            });
            testThread = thread;
            thread.run();
        } catch (Exception unused) {
        }
        return fArr[0];
    }

    private static long getTotalCpuTime() {
        String[] strArr;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/stat"), 1000);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            strArr = readLine.split(" ");
        } catch (IOException unused) {
            strArr = null;
        }
        try {
            sStatus.usertime = Long.parseLong(strArr[2]);
            sStatus.nicetime = Long.parseLong(strArr[3]);
            sStatus.systemtime = Long.parseLong(strArr[4]);
            sStatus.idletime = Long.parseLong(strArr[5]);
            sStatus.iowaittime = Long.parseLong(strArr[6]);
            sStatus.irqtime = Long.parseLong(strArr[7]);
            sStatus.softirqtime = Long.parseLong(strArr[8]);
        } catch (Exception unused2) {
        }
        return sStatus.getTotalTime();
    }

    private static long getAppCpuTime() {
        String[] strArr;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/stat"), 1000);
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            strArr = readLine.split(" ");
        } catch (IOException unused) {
            strArr = null;
        }
        try {
            return Long.parseLong(strArr[16]) + Long.parseLong(strArr[13]) + Long.parseLong(strArr[14]) + Long.parseLong(strArr[15]);
        } catch (Exception unused2) {
            return 0L;
        }
    }

    public static void StartCollectCPUFreq(final int i, final Activity activity, final String str, final String str2) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "StartCollectCPUFreq");
        }
        new Thread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.14
            @Override // java.lang.Runnable
            public void run() {
                String str3;
                HashMap hashMap = new HashMap();
                int i2 = i;
                if (i2 < 0) {
                    double[] GetCpusAllCoreCurFreq = AndroidUtile.GetCpusAllCoreCurFreq();
                    double[] GetCpusAllCoreMaxFreq = AndroidUtile.GetCpusAllCoreMaxFreq();
                    for (int i3 = 0; i3 < GetCpusAllCoreCurFreq.length; i3++) {
                        hashMap.put("currFreq_cpu" + i3, String.valueOf(GetCpusAllCoreCurFreq[i3]));
                    }
                    for (int i4 = 0; i4 < GetCpusAllCoreMaxFreq.length; i4++) {
                        hashMap.put("maxFreq_cpu" + i4, String.valueOf(GetCpusAllCoreMaxFreq[i4]));
                    }
                } else {
                    double GetCpuCoreCurFreq = AndroidUtile.GetCpuCoreCurFreq(i2);
                    double GetCpuCoreMaxFreq = AndroidUtile.GetCpuCoreMaxFreq(i);
                    hashMap.put("currFreq_cpu" + i, String.valueOf(GetCpuCoreCurFreq));
                    hashMap.put("maxFreq_cpu" + i, String.valueOf(GetCpuCoreMaxFreq));
                }
                hashMap.put("threadId", String.valueOf(Thread.currentThread().getId()));
                hashMap.put("processId", String.valueOf(Process.myPid()));
                hashMap.put("cpunum", String.valueOf(AndroidUtile.getNumberOfCPUCores()));
                try {
                    JSONObject jSONObject = new JSONObject(hashMap);
                    String str4 = str;
                    if (str4 != null && !str4.isEmpty() && (str3 = str2) != null && !str3.isEmpty()) {
                        final String jSONObject2 = jSONObject.toString();
                        activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.14.1
                            @Override // java.lang.Runnable
                            public void run() {
                                UnityBridge.sendMessage(str, str2, jSONObject2);
                            }
                        });
                    }
                } catch (Throwable th) {
                    if (Utile.isDebug()) {
                        Utile.LogError(AndroidUtile.TAG, "StartCollectCPUFreq, Throwable: " + th.toString());
                    }
                }
                hashMap.clear();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Status {
        public long idletime;
        public long iowaittime;
        public long irqtime;
        public long nicetime;
        public long softirqtime;
        public long systemtime;
        public long usertime;

        Status() {
        }

        public long getTotalTime() {
            return this.usertime + this.nicetime + this.systemtime + this.idletime + this.iowaittime + this.irqtime + this.softirqtime;
        }
    }

    public static void StartCollectCPUUsage(long j) {
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "StartCollectCPUUsage");
        }
        if (CPUUsageChecker.getInstance().isRunning()) {
            return;
        }
        CPUUsageChecker.getInstance().setDebug(Utile.isDebug());
        CPUUsageChecker.getInstance().start(j);
    }

    public static String StopCollectCPUUsage() {
        Map<String, String> stop = CPUUsageChecker.getInstance().stop();
        String str = "";
        if (stop != null) {
            try {
                str = new JSONObject(stop).toString();
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "StopCollectCPUUsage, Throwable: " + th.toString());
                }
            }
            stop.clear();
        }
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "StopCollectCPUUsage, strJson: " + str);
        }
        return str;
    }

    public static int GetAssetsTier(Activity activity) {
        int i = -1;
        try {
            String ReadAssetsContent = ReadAssetsContent(activity, "__internal__/android/__tier__");
            i = Integer.parseInt(ReadAssetsContent);
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "GetAssetsTier, tier:" + ReadAssetsContent);
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogDebug(TAG, "GetAssetsTier, Exception:" + th.toString());
            }
        }
        return i;
    }

    public static String GetAssetsRegionGroup(Activity activity) {
        String ReadAssetsContent = ReadAssetsContent(activity, "__internal__/android/__region_group__");
        if (Utile.isDebug()) {
            Utile.LogDebug(TAG, "GetAssetsRegionGroup, region group:" + ReadAssetsContent);
        }
        return ReadAssetsContent;
    }

    public static String ReadAssetsContent(Activity activity, String str) {
        String str2 = null;
        try {
            InputStream open = activity.getAssets().open(str);
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            String str3 = new String(bArr);
            try {
                if (!Utile.isDebug()) {
                    return str3;
                }
                Utile.LogDebug(TAG, "ReadAssetsContent, Content:" + str3);
                return str3;
            } catch (IOException e) {
                e = e;
                str2 = str3;
                if (Utile.isDebug()) {
                    Utile.LogDebug(TAG, "ReadAssetsContent, Exception:" + e.toString());
                }
                return str2;
            } catch (Throwable th) {
                th = th;
                str2 = str3;
                if (Utile.isDebug()) {
                    Utile.LogDebug(TAG, "ReadAssetsContent, Exception:" + th.toString());
                }
                return str2;
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void StartActivity(final Activity activity, final Intent intent) {
        try {
            activity.runOnUiThread(new Runnable() { // from class: com.moba.unityplugin.AndroidUtile.15
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        activity.startActivity(intent);
                    } catch (Throwable th) {
                        if (Utile.isDebug()) {
                            Utile.LogError(AndroidUtile.TAG, ", StartActivity, error: " + th.toString());
                        }
                    }
                }
            });
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, ", StartActivity, error: " + e.toString());
            }
        }
    }

    public static String getCurrencyCode(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return Currency.getInstance(new Locale("", str)).getCurrencyCode();
            } catch (Exception e) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, ", getCurrencyCode, error: " + e.toString());
                }
            }
        }
        return "";
    }

    public static float[] GetSupportedRefreshRates(Context context) {
        if (Build.VERSION.SDK_INT > 20) {
            try {
                Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                if (Build.VERSION.SDK_INT <= 22) {
                    return defaultDisplay.getSupportedRefreshRates();
                }
                Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
                float[] fArr = new float[supportedModes.length];
                for (int i = 0; i < supportedModes.length; i++) {
                    fArr[i] = supportedModes[i].getRefreshRate();
                }
                return fArr;
            } catch (Throwable th) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, ", GetSupportedRefreshRates, Throwable: " + th.toString());
                }
            }
        }
        return new float[0];
    }

    public static boolean IsArc(Activity activity) {
        PackageManager packageManager = activity.getPackageManager();
        boolean hasSystemFeature = packageManager.hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
        return !hasSystemFeature ? packageManager.hasSystemFeature("org.chromium.arc") : hasSystemFeature;
    }

    public static void registerPCInput(Activity activity) {
        try {
            Class.forName("com.muf.sdk.pc.googleinputmapping.GooglePCInputMapProvider").getDeclaredMethod("register", Activity.class).invoke(null, activity);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "registerPCInput, Exception: " + e.toString());
            }
        }
    }

    public static void unregisterPCInput(Activity activity) {
        try {
            Class.forName("com.muf.sdk.pc.googleinputmapping.GooglePCInputMapProvider").getDeclaredMethod("unregister", Activity.class).invoke(null, activity);
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "unregisterPCInput, Exception: " + e.toString());
            }
        }
    }

    public static void SetUnityMemoryManager(Activity activity, boolean z) {
        SharedPreferences sharedPreferences = activity.getSharedPreferences(SP_ML_UNITY, 0);
        if (sharedPreferences.getBoolean(SP_KEY_ML_UNITY_MEMORY_ALLOCATOR, false) == z) {
            return;
        }
        sharedPreferences.edit().putBoolean(SP_KEY_ML_UNITY_MEMORY_ALLOCATOR, z).apply();
    }

    public static boolean useMemoryAllocator(Activity activity) {
        return activity.getSharedPreferences(SP_ML_UNITY, 0).getBoolean(SP_KEY_ML_UNITY_MEMORY_ALLOCATOR, false);
    }

    private static void setUseMemoryAllocatorLast(Activity activity) {
        activity.getSharedPreferences(SP_ML_UNITY, 0).edit().putBoolean(SP_KEY_ML_UNITY_LAST_BOOT_MEMORY_ALLOCATOR, CURRENT_USE_MEMORYALLOCATOR).apply();
    }

    public static boolean UseMemoryAllocatorLast(Activity activity) {
        if (SET_USEMEMORYALLOCATORLAST_CALLED) {
            return LAST_USE_MEMORYALLOCATOR;
        }
        LAST_USE_MEMORYALLOCATOR = activity.getSharedPreferences(SP_ML_UNITY, 0).getBoolean(SP_KEY_ML_UNITY_LAST_BOOT_MEMORY_ALLOCATOR, false);
        setUseMemoryAllocatorLast(activity);
        SET_USEMEMORYALLOCATORLAST_CALLED = true;
        return LAST_USE_MEMORYALLOCATOR;
    }

    public static long GetUnzipTimestamp(Activity activity) {
        return Utile.GetUnzipTimestamp(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean IsEmulatorX86() {
        BufferedReader bufferedReader;
        Exception e;
        FileReader fileReader;
        String str = null;
        boolean z = false;
        try {
            fileReader = new FileReader("/proc/self/maps");
            try {
                bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            if (readLine.contains("libc.so")) {
                                int lastIndexOf = readLine.lastIndexOf(32);
                                if (lastIndexOf != -1) {
                                    String substring = readLine.substring(lastIndexOf + 1);
                                    if (!TextUtils.isEmpty(substring)) {
                                        substring = substring.trim();
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        if (str != null && !str.equals(substring)) {
                                            break;
                                        }
                                    } else {
                                        str = substring;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (readLine.contains("/libhoudini.so") || readLine.contains("/x86/boot.oat") || readLine.contains("/x86/base.odex")) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        if (Utile.isDebug()) {
                            Utile.LogError(TAG, "IsEmulatorX86, Exception: " + e.toString());
                        }
                        if (bufferedReader != null) {
                        }
                        if (fileReader != null) {
                        }
                        return z;
                    }
                }
                z = true;
            } catch (Exception e3) {
                bufferedReader = null;
                e = e3;
            }
        } catch (Exception e4) {
            bufferedReader = null;
            e = e4;
            fileReader = null;
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (Exception e5) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "IsEmulatorX86, Exception: " + e5.toString());
                }
            }
        }
        if (fileReader != null) {
            try {
                fileReader.close();
            } catch (Exception e6) {
                if (Utile.isDebug()) {
                    Utile.LogError(TAG, "IsEmulatorX86, Exception: " + e6.toString());
                }
            }
        }
        return z;
    }

    public static void initGPM(Application application, String str, boolean z) {
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        try {
            Class.forName("com.muf.sdk.gsdk.crash.GPM").getDeclaredMethod("InitJava", Application.class, String.class, Boolean.TYPE).invoke(null, application, str, Boolean.valueOf(z));
        } catch (Exception e) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "initGPM, Exception: " + e.toString());
            }
        }
    }

    public static boolean checkSupportGLEXT(String str) {
        try {
            EGLDisplay eGLDisplay = EGL10.EGL_NO_DISPLAY;
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (!egl10.eglInitialize(eglGetDisplay, new int[2])) {
                throw new RuntimeException("unable to initialize EGL14");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!egl10.eglChooseConfig(eglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, eGLConfigArr, 1, new int[1])) {
                Utile.LogError("unable to find RGB888+recordable ES2 EGL config");
                return false;
            }
            EGLContext eglCreateContext = egl10.eglCreateContext(eglGetDisplay, eGLConfigArr[0], EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            if (eglCreateContext == null) {
                Utile.LogError("null context");
                return false;
            }
            EGLSurface eglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eglGetDisplay, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344});
            if (eglCreatePbufferSurface == null) {
                Utile.LogError("surface was null");
                return false;
            }
            if (!egl10.eglMakeCurrent(eglGetDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext)) {
                Utile.LogError("eglMakeCurrent failed");
                return false;
            }
            boolean contains = GLES10.glGetString(7939).contains(str);
            if (eglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                egl10.eglDestroySurface(eglGetDisplay, eglCreatePbufferSurface);
                egl10.eglDestroyContext(eglGetDisplay, eglCreateContext);
                egl10.eglMakeCurrent(eglGetDisplay, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                egl10.eglTerminate(eglGetDisplay);
            }
            EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
            EGLContext eGLContext2 = EGL10.EGL_NO_CONTEXT;
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            return contains;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String getMemoryStats() {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            return new JSONObject(memoryInfo.getMemoryStats()).toString();
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "getMemoryStats, Throwable: " + th.toString());
            return "";
        }
    }

    public static String getMemoryStats(Activity activity) {
        try {
            return new JSONObject(((ActivityManager) activity.getApplication().getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getMemoryStats()).toString();
        } catch (Throwable th) {
            if (!Utile.isDebug()) {
                return "";
            }
            Utile.LogError(TAG, "getMemoryStats, Throwable: " + th.toString());
            return "";
        }
    }

    public static String GetAppSetID(final Activity activity) {
        if (!TextUtils.isEmpty(appSetID)) {
            return appSetID;
        }
        String GetSharedPreferences = Utile.GetSharedPreferences(activity, "muf_appsetid", "");
        if (!TextUtils.isEmpty(GetSharedPreferences)) {
            appSetID = GetSharedPreferences;
            return GetSharedPreferences;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        MyAppSetIdInterface.requestId(activity, new MyAppSetIdInterface.TaskListener() { // from class: com.moba.unityplugin.AndroidUtile.16
            @Override // com.moba.unityplugin.MyAppSetIdInterface.TaskListener
            public void onSuccess(String str) {
                if (str != null && !str.isEmpty()) {
                    String unused = AndroidUtile.appSetID = str;
                    Utile.SetSharedPreferences(activity, "muf_appsetid", AndroidUtile.appSetID);
                } else {
                    Log.e(AndroidUtile.TAG, "GetAppSetID, onSuccess, id is null or empty");
                }
                countDownLatch.countDown();
            }

            @Override // com.moba.unityplugin.MyAppSetIdInterface.TaskListener
            public void onFail(String str) {
                if (str == null) {
                    str = "";
                }
                Log.e(AndroidUtile.TAG, "GetAppSetID, onFail: " + str);
                countDownLatch.countDown();
            }
        });
        try {
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            Log.e(TAG, "GetAppSetID, wait, Throwable: " + th.toString());
        }
        return appSetID;
    }

    public static String GetDeviceSupportRefreshRate(Activity activity) {
        String str = "";
        Display.Mode[] modeArr = null;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                modeArr = activity.getDisplay().getSupportedModes();
            } else if (Build.VERSION.SDK_INT >= 23) {
                modeArr = activity.getWindowManager().getDefaultDisplay().getSupportedModes();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                int length = modeArr.length;
                for (int i = 0; i < length; i++) {
                    str = str + String.valueOf(Math.round(modeArr[i].getRefreshRate()));
                    if (i < length - 1) {
                        str = str + ",";
                    }
                }
            }
        } catch (Throwable th) {
            if (Utile.isDebug()) {
                Utile.LogError(TAG, "GetDeviceSupportRefreshRate, Throwable: " + th.toString());
            }
        }
        return str;
    }
}
