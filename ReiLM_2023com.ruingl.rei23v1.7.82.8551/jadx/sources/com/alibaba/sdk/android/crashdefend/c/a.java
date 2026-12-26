package com.alibaba.sdk.android.crashdefend.c;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a() {
        Throwable th;
        BufferedReader bufferedReader;
        String str;
        ?? myPid = Process.myPid();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                File file = new File("/proc/" + myPid + "/cmdline");
                if (file.exists()) {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        bufferedReader2 = bufferedReader;
                        str = bufferedReader.readLine().trim();
                    } catch (Exception e) {
                        e = e;
                        Log.d("CrashUtils", "getProcessNameByPid error: " + e);
                        if (bufferedReader == null) {
                            return null;
                        }
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return null;
                        }
                    }
                } else {
                    str = null;
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                if (myPid != 0) {
                    try {
                        myPid.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            myPid = 0;
            if (myPid != 0) {
            }
            throw th;
        }
    }

    public static synchronized void a(Context context, com.alibaba.sdk.android.crashdefend.a.a aVar, List<com.alibaba.sdk.android.crashdefend.a.b> list) {
        String str;
        String str2;
        synchronized (a.class) {
            if (context == null || list == null) {
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (aVar != null) {
                            jSONObject.put("startSerialNumber", aVar.f173a);
                        }
                        try {
                            JSONArray jSONArray = new JSONArray();
                            for (com.alibaba.sdk.android.crashdefend.a.b bVar : list) {
                                if (bVar != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("sdkId", bVar.f177a);
                                    jSONObject2.put(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, bVar.f178b);
                                    jSONObject2.put("crashLimit", bVar.f179c);
                                    jSONObject2.put("crashCount", bVar.d);
                                    jSONObject2.put("waitTime", bVar.e);
                                    jSONObject2.put("registerSerialNumber", bVar.f);
                                    jSONObject2.put("startSerialNumber", bVar.f180g);
                                    jSONObject2.put("restoreCount", bVar.h);
                                    jSONObject2.put("nextRestoreInterval", bVar.i);
                                    jSONArray.put(jSONObject2);
                                }
                            }
                            jSONObject.put("sdkList", jSONArray);
                        } catch (JSONException e) {
                            Log.e("CrashUtils", "save sdk json fail:", e);
                        }
                        String jSONObject3 = jSONObject.toString();
                        fileOutputStream = context.openFileOutput(a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + b(context), 0);
                        fileOutputStream.write(jSONObject3.getBytes());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                e = e2;
                                str = "CrashUtils";
                                str2 = "save sdk io fail:";
                                Log.e(str, str2, e);
                            }
                        }
                    } catch (Exception e3) {
                        b.a("CrashUtils", "save sdk exception:", e3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                e = e4;
                                str = "CrashUtils";
                                str2 = "save sdk io fail:";
                                Log.e(str, str2, e);
                            }
                        }
                    }
                } catch (IOException e5) {
                    b.a("CrashUtils", "save sdk io fail:", e5);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            e = e6;
                            str = "CrashUtils";
                            str2 = "save sdk io fail:";
                            Log.e(str, str2, e);
                        }
                    }
                }
            } finally {
            }
        }
    }

    private static boolean a(Context context) {
        return context.getPackageName().equalsIgnoreCase(b(context));
    }

    private static String b(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                return Application.getProcessName();
            }
        } catch (Throwable th) {
            Log.e("CrashUtils", "Application gerProcessName error: " + Log.getStackTraceString(th));
        }
        String d = d(context);
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        String a2 = a();
        return !TextUtils.isEmpty(a2) ? a2 : c(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean b(Context context, com.alibaba.sdk.android.crashdefend.a.a aVar, List<com.alibaba.sdk.android.crashdefend.a.b> list) {
        String str;
        String str2;
        String str3;
        String str4;
        File filesDir;
        synchronized (a.class) {
            if (context == null || list == null) {
                return false;
            }
            FileInputStream fileInputStream = null;
            StringBuilder sb = new StringBuilder();
            try {
                try {
                    filesDir = context.getFilesDir();
                } finally {
                }
            } catch (FileNotFoundException e) {
                b.a("CrashUtils", "load sdk file fail:", e);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        e = e2;
                        str = "CrashUtils";
                        str2 = "load sdk io fail:";
                        Log.e(str, str2, e);
                        if (sb.length() == 0) {
                        }
                    }
                }
            } catch (IOException e3) {
                b.a("CrashUtils", "load sdk io fail:", e3);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        e = e4;
                        str = "CrashUtils";
                        str2 = "load sdk io fail:";
                        Log.e(str, str2, e);
                        if (sb.length() == 0) {
                        }
                    }
                }
            } catch (Exception e5) {
                b.a("CrashUtils", "load sdk exception:", e5);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e6) {
                        e = e6;
                        str = "CrashUtils";
                        str2 = "load sdk io fail:";
                        Log.e(str, str2, e);
                        if (sb.length() == 0) {
                        }
                    }
                }
            }
            if (!(a(context) ? new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info") : new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info_" + b(context))).exists()) {
                return false;
            }
            fileInputStream = context.openFileInput(a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + b(context));
            byte[] bArr = new byte[512];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                sb.append(new String(bArr, 0, read));
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e7) {
                    e = e7;
                    str = "CrashUtils";
                    str2 = "load sdk io fail:";
                    Log.e(str, str2, e);
                    if (sb.length() == 0) {
                    }
                }
            }
            if (sb.length() == 0) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(sb.toString());
                aVar.f173a = jSONObject.optLong("startSerialNumber", 1L);
                JSONArray jSONArray = jSONObject.getJSONArray("sdkList");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        com.alibaba.sdk.android.crashdefend.a.b bVar = new com.alibaba.sdk.android.crashdefend.a.b();
                        bVar.f177a = jSONObject2.optString("sdkId", "");
                        bVar.f178b = jSONObject2.optString(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, "");
                        bVar.f179c = jSONObject2.optInt("crashLimit", -1);
                        bVar.d = jSONObject2.optInt("crashCount", 0);
                        bVar.e = jSONObject2.optInt("waitTime", 0);
                        bVar.f = jSONObject2.optLong("registerSerialNumber", 0L);
                        bVar.f180g = jSONObject2.optLong("startSerialNumber", 0L);
                        bVar.h = jSONObject2.optInt("restoreCount", 0);
                        bVar.i = jSONObject2.optInt("nextRestoreInterval", 0);
                        if (!TextUtils.isEmpty(bVar.f177a)) {
                            list.add(bVar);
                        }
                    }
                }
            } catch (JSONException e8) {
                e = e8;
                str3 = "CrashUtils";
                str4 = "load sdk json fail:";
                b.a(str3, str4, e);
                return true;
            } catch (Exception e9) {
                e = e9;
                str3 = "CrashUtils";
                str4 = "load sdk exception:";
                b.a(str3, str4, e);
                return true;
            }
            return true;
        }
    }

    private static String c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return "";
        }
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    private static String d(Context context) {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, context.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, new Object[0]);
        } catch (Exception e) {
            Log.d("CrashUtils", "getProcessNameByActivityThread error: " + e);
            return null;
        }
    }
}
