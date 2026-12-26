package com.bytedance.crash.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.IFileContentGetter;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.z;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ANRUtils.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static String f1844a = null;

    /* renamed from: b, reason: collision with root package name */
    private static long f1845b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1846c;
    private static FileObserver d;
    private static ActivityManager.ProcessErrorStateInfo e;

    public static void onSignal() {
    }

    public static void registerObserverAnrInfo(final String str, final IFileContentGetter iFileContentGetter) {
        FileObserver fileObserver = d;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        FileObserver fileObserver2 = new FileObserver(str, 136) { // from class: com.bytedance.crash.anr.f.1
            @Override // android.os.FileObserver
            public void onEvent(int i, String str2) {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    String unused = f.f1844a = iFileContentGetter.get(str, str2);
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
        };
        d = fileObserver2;
        fileObserver2.startWatching();
    }

    public static void testAnrInfo(String str) {
        f1844a = str;
    }

    public static JSONObject getMainThreadAnrTrace() {
        try {
            return getMainThreadAnrTrace(ae.getStackInfo(Looper.getMainLooper().getThread().getStackTrace()));
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return null;
        }
    }

    public static JSONObject getMainThreadAnrTrace(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("thread_number", 1);
            jSONObject.put("mainStackFromTrace", str);
            return jSONObject;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, int i) {
        return a(context, i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, int i, int[] iArr) {
        if (z.shouldReturn(256)) {
            f1846c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f1845b < 5000) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo = com.bytedance.crash.util.b.getProcessErrorStateInfo(context, i);
            if (processErrorStateInfo != null && (Process.myPid() == processErrorStateInfo.pid || (iArr != null && processErrorStateInfo.processName.contains(context.getPackageName())))) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo2 = e;
                if (processErrorStateInfo2 != null && b.a(processErrorStateInfo2, processErrorStateInfo)) {
                    f1845b = SystemClock.uptimeMillis();
                    return null;
                }
                e = processErrorStateInfo;
                f1844a = null;
                f1845b = SystemClock.uptimeMillis();
                f1846c = false;
                if (iArr != null) {
                    iArr[0] = processErrorStateInfo.pid;
                }
                return b.a(processErrorStateInfo);
            }
        } catch (Throwable unused) {
        }
        String str = f1844a;
        if (str == null) {
            return null;
        }
        if (iArr != null) {
            iArr[0] = Process.myPid();
        }
        f1846c = true;
        f1844a = null;
        f1845b = SystemClock.uptimeMillis();
        return str;
    }

    public static boolean isLastAnrFromFile() {
        return f1846c;
    }

    public static String b(Context context, int i) {
        return b(context, i, null);
    }

    public static String b(Context context, int i, int[] iArr) {
        if (z.shouldReturn(256)) {
            f1846c = false;
            return "TEST_ANR_INFO";
        }
        if (SystemClock.uptimeMillis() - f1845b < 5000) {
            return null;
        }
        try {
            ActivityManager.ProcessErrorStateInfo c2 = c(context, i);
            if (c2 != null && (Process.myPid() == c2.pid || (iArr != null && c2.processName.contains(context.getPackageName())))) {
                ActivityManager.ProcessErrorStateInfo processErrorStateInfo = e;
                if (processErrorStateInfo != null && b.a(processErrorStateInfo, c2)) {
                    f1845b = SystemClock.uptimeMillis();
                    return null;
                }
                e = c2;
                f1844a = null;
                f1845b = SystemClock.uptimeMillis();
                f1846c = false;
                if (iArr != null) {
                    iArr[0] = c2.pid;
                }
                return b.a(c2);
            }
        } catch (Throwable unused) {
        }
        String str = f1844a;
        if (str == null) {
            return null;
        }
        if (iArr != null) {
            iArr[0] = Process.myPid();
        }
        f1846c = true;
        f1844a = null;
        f1845b = SystemClock.uptimeMillis();
        return str;
    }

    private static ActivityManager.ProcessErrorStateInfo c(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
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
            if (i == i2 || d.noRun()) {
                break;
            }
            SystemClock.sleep(600L);
        }
        return null;
    }

    public static boolean a() {
        boolean z;
        boolean z2;
        ActivityManager activityManager = (ActivityManager) NpthBus.getApplicationContext().getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == myPid) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            return false;
        }
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
        if (processesInErrorState != null) {
            Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.ProcessErrorStateInfo next = it.next();
                if (next != null && next.pid == myPid) {
                    if (next.condition == 1) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        return !z2;
    }

    public static boolean b() {
        return !c() && com.bytedance.crash.util.b.isApplicationBackground(NpthBus.getApplicationContext());
    }

    public static boolean c() {
        return Settings.Secure.getInt(NpthBus.getApplicationContext().getContentResolver(), "anr_show_background", 0) != 0;
    }
}
