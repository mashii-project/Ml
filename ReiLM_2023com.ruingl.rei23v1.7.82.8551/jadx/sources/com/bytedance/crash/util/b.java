package com.bytedance.crash.util;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* compiled from: App.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2228a = 200;

    /* renamed from: b, reason: collision with root package name */
    private static String f2229b = null;

    /* renamed from: c, reason: collision with root package name */
    private static final String f2230c = "summary.graphics";
    private static Class<?> d;
    private static Field e;
    private static Field f;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f2231g;

    private static long a(int i) {
        if (i < 0) {
            return 0L;
        }
        return i * 1024;
    }

    private static long a(long j) {
        return j;
    }

    private b() {
    }

    public static String getCurProcessName() {
        String str = f2229b;
        return str != null ? str : "";
    }

    public static boolean isApplicationBackground(Context context) {
        if (context == null) {
            return !com.bytedance.crash.runtime.assembly.a.getInstance().isForeground();
        }
        return (com.bytedance.crash.runtime.assembly.a.getInstance().isForeground() || a(context)) ? false : true;
    }

    private static boolean a(Context context) {
        ActivityManager activityManager;
        ComponentName componentName;
        String packageName = context.getPackageName();
        try {
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Throwable unused) {
        }
        if (activityManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 21) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null && packageName.equals(componentName.getPackageName())) {
                return true;
            }
        } else {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100) {
                        return packageName.equals(runningAppProcessInfo.pkgList[0]);
                    }
                }
            }
        }
        return false;
    }

    public static ActivityManager.ProcessErrorStateInfo getProcessErrorStateInfo(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        Process.myPid();
        int i2 = 0;
        while (i2 < i) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
            i2++;
            if (i == i2 || com.bytedance.crash.anr.d.noRun()) {
                break;
            }
            SystemClock.sleep(200L);
        }
        return null;
    }

    public static boolean isMainProcess(Context context) {
        String curProcessName = getCurProcessName(context);
        if (curProcessName != null && curProcessName.contains(":")) {
            return false;
        }
        if (curProcessName == null || !curProcessName.equals(context.getPackageName())) {
            return curProcessName != null && curProcessName.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    public static boolean isMainProcess(Context context, String str) {
        if (str == null || !str.equals(context.getPackageName())) {
            return str != null && str.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    public static void setCurProcessName(String str) {
        f2229b = str;
    }

    public static String getCurProcessName(Context context) {
        if (!TextUtils.isEmpty(f2229b)) {
            return f2229b;
        }
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        String str = runningAppProcessInfo.processName;
                        f2229b = str;
                        return str;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        String a2 = a();
        f2229b = a2;
        return a2 == null ? "" : a2;
    }

    private static String a() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int read = bufferedReader.read();
                if (read > 0) {
                    sb.append((char) read);
                } else {
                    String sb2 = sb.toString();
                    p.close(bufferedReader);
                    return sb2;
                }
            }
        } catch (Throwable unused2) {
            p.close(bufferedReader);
            return null;
        }
    }

    public static void getMemoryInfo(Context context, JSONObject jSONObject) {
        try {
            a(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                b(jSONObject, activityManager);
            }
            a(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    private static void a(JSONObject jSONObject, ActivityManager activityManager) {
        JSONObject jSONObject2 = new JSONObject();
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() / 1048576;
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.NATIVE_HEAP_LEAK, String.valueOf(nativeHeapAllocatedSize > 200));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.NATIVE_HEAP_LEAK_300M, String.valueOf(nativeHeapAllocatedSize > 300));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.NATIVE_HEAP_LEAK_500M, String.valueOf(nativeHeapAllocatedSize > 500));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.NATIVE_HEAP_LEAK_800M, String.valueOf(nativeHeapAllocatedSize > 800));
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        long j = runtime.totalMemory();
        jSONObject2.put("max_memory", maxMemory);
        jSONObject2.put("free_memory", freeMemory);
        jSONObject2.put("total_memory", j);
        float f2 = (float) (j - freeMemory);
        float f3 = (float) maxMemory;
        float f4 = 0.95f * f3;
        String str = f2 > f4 ? ">95%" : f2 > 0.85f * f3 ? "(85%-95%]" : f2 > 0.75f * f3 ? "(75%-85%]" : f2 > 0.65f * f3 ? "(65%-75%]" : f2 > f3 * 0.5f ? "(50%-65%]" : "<=50%";
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.JAVA_HEAP_LEAK, String.valueOf(f2 > f4));
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.JAVA_HEAP_USAGE, str);
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    private static void b(JSONObject jSONObject, ActivityManager activityManager) {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", a(memoryInfo.availMem));
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", a(s.getTotalMem(memoryInfo)));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    private static void a(JSONObject jSONObject) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", a(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", a(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", a(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", a(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", a(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", a(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", a(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", a(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
                if (!TextUtils.isEmpty(memoryStat)) {
                    jSONObject2.put("summary.graphics", a(Integer.parseInt(memoryStat)));
                }
            } catch (Throwable unused) {
            }
        }
        jSONObject2.put("totalPrivateClean", f.getTotalPrivateClean(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", a(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", f.getTotalSharedClean(memoryInfo));
        jSONObject2.put("totalSharedDirty", a(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", a(f.getTotalSwappablePss(memoryInfo)));
        jSONObject.put(com.bytedance.crash.entity.b.MEMINFO, jSONObject2);
    }

    public static String getVersionNameFromBuildConfig(Context context) {
        Class<?> b2 = b(context);
        if (e == null && b2 != null) {
            try {
                e = b2.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = e;
        if (field == null) {
            return "";
        }
        try {
            return String.valueOf(field.get(null));
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static int getVersionCodeFromBuildConfig(Context context) {
        Class<?> b2 = b(context);
        if (f == null && b2 != null) {
            try {
                f = b2.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    private static Class<?> b(Context context) {
        if (d == null && !f2231g) {
            try {
                d = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            f2231g = true;
        }
        return d;
    }
}
