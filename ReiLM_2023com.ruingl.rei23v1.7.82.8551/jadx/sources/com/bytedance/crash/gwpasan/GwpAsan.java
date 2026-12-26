package com.bytedance.crash.gwpasan;

import android.content.Context;
import android.os.Build;
import com.bytedance.apm.constant.r;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.entity.e;
import com.bytedance.crash.upload.g;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.bytedance.librarian.b;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.ServerProtocol;
import java.io.File;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GwpAsan {
    public static final boolean DEBUG = true;
    public static final String LOG_TAG = "XASAN";

    /* renamed from: a, reason: collision with root package name */
    private static final int f1906a = 1;

    /* renamed from: b, reason: collision with root package name */
    private static JSONArray f1907b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f1908c = null;
    private static String[] d = null;
    private static boolean e = false;
    private static boolean f = false;
    private static boolean h = false;
    private static boolean i = false;
    private static boolean j = false;
    private static File k = null;
    private static Context l = null;
    private static final String m = "gwp_asan_info";
    private static final String n = "gwp_asan_type";
    private static final String o = "gwp_asan_app";
    private static String p;
    private static File q;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1909g;

    /* JADX INFO: Access modifiers changed from: private */
    public static native int gwpAsanNativeInit(int i2, String[] strArr);

    public GwpAsan(boolean z, Context context, File file, JSONArray jSONArray) {
        context = context == null ? NpthBus.getApplicationContext() : context;
        e = z;
        l = context;
        k = file;
        f1907b = jSONArray;
        i = false;
        j = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e() {
        y.i(LOG_TAG, "loadLibrary...");
        if (!this.f1909g) {
            try {
                b.loadLibraryForModule("npth_xasan", l);
                this.f1909g = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return this.f1909g;
    }

    public static String getNativeLibDir(Context context) {
        String str = p;
        if (str != null) {
            return str;
        }
        if (new File(context.getApplicationInfo().nativeLibraryDir, com.bytedance.crash.constants.b.NPTH_DUMPER_FILE_NAME).exists()) {
            p = context.getApplicationInfo().nativeLibraryDir;
        }
        return p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(boolean z) {
        try {
            String[] strArr = new String[8];
            d = strArr;
            if (f1907b == null) {
                if (e) {
                    if (z) {
                        strArr[0] = "0";
                        strArr[1] = "8192";
                        strArr[2] = "150";
                        strArr[3] = "0";
                        strArr[4] = "0";
                    } else {
                        strArr[0] = "0";
                        strArr[1] = "64";
                        strArr[2] = "5000";
                        strArr[3] = "0";
                        strArr[4] = "1";
                    }
                    y.i(LOG_TAG, "Start Init Param");
                    return true;
                }
                Thread.sleep(r.APP_START_MAX_LIMIT_MS);
                f1907b = com.bytedance.crash.runtime.b.getGwpAsanInitParam();
                y.i(LOG_TAG, "Get Config Init Param again");
            }
            JSONArray jSONArray = f1907b;
            if (jSONArray != null && jSONArray.length() > 0) {
                if (z) {
                    d[0] = f1907b.optString(0);
                    String[] strArr2 = d;
                    strArr2[1] = "8192";
                    strArr2[2] = "150";
                    strArr2[3] = f1907b.optString(3);
                    d[4] = "0";
                } else {
                    for (int i2 = 0; i2 < f1907b.length(); i2++) {
                        d[i2] = f1907b.optString(i2);
                    }
                }
                y.i(LOG_TAG, "Conifig Init Param ok");
                return true;
            }
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.crash.gwpasan.GwpAsan$1] */
    public void gwpAsanExecute() {
        if (f) {
            y.i(LOG_TAG, "execute() Already running!");
            return;
        }
        File npthConfigDirectory = u.getNpthConfigDirectory(NpthBus.getApplicationContext());
        if (npthConfigDirectory.exists() && npthConfigDirectory.isDirectory() && a(npthConfigDirectory, "cfgclose")) {
            return;
        }
        h = false;
        if (NpthBus.isLocalTest() || e.getBytestGwpAsanFlag()) {
            y.i(LOG_TAG, "offline Test Mode");
            h = true;
        } else if (!f()) {
            y.i(LOG_TAG, "xasan check time");
            return;
        }
        new Thread("XAsanTracker") { // from class: com.bytedance.crash.gwpasan.GwpAsan.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (GwpAsan.this.e()) {
                        if (GwpAsan.k != null) {
                            if (GwpAsan.k.exists() || GwpAsan.k.mkdir()) {
                                if (GwpAsan.c(GwpAsan.h)) {
                                    GwpAsan.d[5] = GwpAsan.k.getAbsolutePath() + '/' + NpthBus.getNativeUUID();
                                    GwpAsan.d[6] = GwpAsan.k.getAbsolutePath();
                                    GwpAsan.d[7] = GwpAsan.getNativeLibDir(GwpAsan.l);
                                    boolean unused = GwpAsan.f = true;
                                    int i2 = -1;
                                    if (GwpAsan.d != null && GwpAsan.d[5] != null && GwpAsan.d[6] != null && GwpAsan.d[7] != null) {
                                        i2 = GwpAsan.gwpAsanNativeInit(Build.VERSION.SDK_INT, GwpAsan.d);
                                    }
                                    if (1 != i2) {
                                        Ensure.getInstance().ensureNotReachHere("XAsanTracker Init Failed code " + i2);
                                        return;
                                    }
                                    y.i(GwpAsan.LOG_TAG, "init end");
                                    return;
                                }
                                y.e(GwpAsan.LOG_TAG, "init params failed");
                                return;
                            }
                            y.e(GwpAsan.LOG_TAG, "cannot create " + GwpAsan.k);
                            return;
                        }
                        y.e(GwpAsan.LOG_TAG, "mLogDirectory is null");
                        return;
                    }
                    Ensure.getInstance().ensureNotReachHere("XAsanTracker Init Failed load Lib Fail");
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
        }.start();
    }

    private static boolean a(File file, String str) {
        for (File file2 : file.listFiles()) {
            try {
                if (!file2.getName().isEmpty() && !file2.isDirectory() && file2.getName().equals(str) && file2.length() >= 0) {
                    q = file2.getAbsoluteFile();
                    return true;
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        return false;
    }

    private static boolean f() {
        File gwpAsanLogPath = u.getGwpAsanLogPath(NpthBus.getApplicationContext());
        if (!gwpAsanLogPath.exists() || !gwpAsanLogPath.isDirectory()) {
            gwpAsanLogPath.mkdirs();
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (a(gwpAsanLogPath, "gwpfile")) {
            try {
                long parseLong = Long.parseLong(m.readFile(q));
                int coreAndGwpAsanCheckTime = com.bytedance.crash.runtime.b.getCoreAndGwpAsanCheckTime(7);
                int i2 = coreAndGwpAsanCheckTime <= 7 ? coreAndGwpAsanCheckTime : 7;
                if (currentTimeMillis >= parseLong && currentTimeMillis - parseLong < i2 * 24 * 3600) {
                    Ensure.getInstance().ensureNotReachHere("XAsanCheckTime Less than " + i2 + " days lastTime:" + parseLong + " currentTime:" + currentTimeMillis);
                    return false;
                }
                if (currentTimeMillis >= parseLong && currentTimeMillis - parseLong >= i2 * 24 * 3600) {
                    m.deleteFile(q);
                    return true;
                }
                if (parseLong > currentTimeMillis) {
                    Ensure.getInstance().ensureNotReachHere("XAsanCheckTime lastTime:" + parseLong + " currentTime:" + currentTimeMillis);
                    return false;
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        return true;
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable unused) {
        }
        return sb.toString().toUpperCase();
    }

    private static int a(JSONArray jSONArray, int i2, String str) {
        while (i2 < jSONArray.length()) {
            String optString = jSONArray.optString(i2, null);
            if (optString != null && optString.startsWith(str)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static void uploadReport(String str) {
        File[] listFiles = u.getGwpAsanLogPath(l).listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (!file.isFile()) {
                try {
                    b(file, str);
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.bytedance.crash.entity.b] */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    private static void b(File file, String str) {
        String str2;
        String str3;
        boolean isSuccess;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8 = "\\s";
        String str9 = "pid:";
        String str10 = LOG_TAG;
        File file2 = new File(file, u.NATIVE_CRASH_TOMBSTONE_FILE);
        ?? bVar = new com.bytedance.crash.entity.b();
        try {
            ?? readFileArray = m.readFileArray(file2.getAbsolutePath());
            if (readFileArray == 0) {
                m.deleteFile(file);
                return;
            }
            int i2 = 0;
            int a2 = a(readFileArray, 0, "pid:");
            if (a2 < 0) {
                m.deleteFile(file);
                return;
            }
            String[] split = readFileArray.optString(a2, null).trim().split("\\s");
            while (i2 < split.length) {
                String str11 = split[i2];
                if (str9.equals(str11)) {
                    int i3 = i2 + 1;
                    str6 = str9;
                    String str12 = split[i3];
                    str7 = str10;
                    int length = split[i3].length() - 1;
                    str5 = str8;
                    try {
                        bVar.put("pid", Long.decode(str12.substring(0, length)));
                    } catch (IOException e2) {
                        e = e2;
                        str3 = str7;
                        y.i(str3, "upload IOException :" + e);
                        m.deleteFile(file);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        str2 = str7;
                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                        y.i(str2, "upload Throwable:" + th);
                        m.deleteFile(file);
                        return;
                    }
                } else {
                    str5 = str8;
                    str6 = str9;
                    str7 = str10;
                    if ("tid:".equals(str11)) {
                        bVar.put(com.bytedance.crash.entity.b.TID, Long.decode(split[i2 + 1].substring(0, split[r8].length() - 1)));
                    } else if ("name:".equals(str11)) {
                        bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, split[i2 + 1].substring(0, split[r8].length() - 1));
                    }
                }
                i2++;
                str8 = str5;
                str9 = str6;
                str10 = str7;
            }
            String str13 = str8;
            String str14 = str10;
            bVar.put("process_name", split[split.length - 2]);
            StringBuilder sb = new StringBuilder();
            int a3 = a(readFileArray, a2 + 1, "Signal ");
            if (a3 < 0) {
                m.deleteFile(file);
                return;
            }
            sb.append(readFileArray.optString(a3, null));
            sb.append('\n');
            int a4 = a(readFileArray, a3 + 1, "GWP-ASan message:");
            if (a4 < 0) {
                m.deleteFile(file);
                return;
            }
            String replace = readFileArray.optString(a4, null).replace("GWP-ASan message:", "abort message:");
            sb.append(replace);
            sb.append('\n');
            if (replace.contains("Use After Free")) {
                f1908c = "Use After Free";
            } else if (replace.contains("Double Free")) {
                f1908c = "Double Free";
            } else if (replace.contains("Buffer Overflow")) {
                f1908c = "Buffer Overflow";
            } else if (replace.contains("Buffer Underflow")) {
                f1908c = "Buffer Underflow";
            } else if (replace.contains("Invalid Free")) {
                f1908c = "Invalid Free";
            } else {
                f1908c = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
            }
            bVar.addFilter(n, f1908c);
            int a5 = a(readFileArray, a4 + 1, "backtrace:");
            if (a5 < 0) {
                m.deleteFile(file);
                return;
            }
            ?? r2 = a5 + 1;
            while (r2 < readFileArray.length()) {
                String optString = readFileArray.optString(r2, null);
                if (!optString.startsWith("    #")) {
                    break;
                }
                sb.append(optString.trim());
                sb.append('\n');
                if (str != null) {
                    if (optString.contains(str) || "all".equals(str)) {
                        j = true;
                    }
                } else if (optString.contains("data")) {
                    j = true;
                }
                r2++;
            }
            int a6 = a(readFileArray, r2, "build id:");
            String str15 = r2;
            if (a6 > 0) {
                ?? jSONArray = new JSONArray();
                int i4 = a6 + 1;
                while (i4 < readFileArray.length()) {
                    String optString2 = readFileArray.optString(i4, null);
                    if (optString2.startsWith("    /")) {
                        String trim = optString2.trim();
                        str4 = str13;
                        String[] split2 = trim.split(str4);
                        if (split2.length >= 3) {
                            jSONArray.put(new JSONObject().put(com.bytedance.crash.entity.b.LIB_NAME, split2[0].substring(split2[0].lastIndexOf(47) + 1)).put(com.bytedance.crash.entity.b.LIB_UUID, a(split2[split2.length - 1].substring(0, split2[split2.length - 1].length() - 1))));
                        }
                    } else {
                        str4 = str13;
                    }
                    i4++;
                    str13 = str4;
                }
                bVar.put(com.bytedance.crash.entity.b.CRASH_LIB_UUID, jSONArray);
                str15 = jSONArray;
            }
            bVar.put("data", sb.toString());
            try {
                if (l == null) {
                    l = NpthBus.getApplicationContext();
                }
                Header createHeaderCurrent = Header.createHeaderCurrent(l);
                try {
                    try {
                        str15 = "aid";
                        createHeaderCurrent.getHeaderJson().put("aid", 1314);
                        str15 = str14;
                    } catch (Throwable th2) {
                        th = th2;
                        y.i(str15, "upload body Throwable:" + th);
                        m.deleteFile(file);
                        return;
                    }
                } catch (JSONException e3) {
                    String str16 = str14;
                    y.i(str16, "upload KEY_AID JSONException:" + e3);
                    str15 = str16;
                }
                bVar.setHeader(createHeaderCurrent);
                bVar.put(com.bytedance.crash.entity.b.IS_NATIVE_CRASH, 1);
                bVar.put("crash_time", Long.valueOf(System.currentTimeMillis()));
                bVar.addFilter(o, l.getPackageName());
                i = true;
                if (j && (isSuccess = g.uploadNativeCrashLog(NpthBus.getConfigManager().getNativeCrashUploadUrl(), bVar.getJson().toString(), file, null).isSuccess())) {
                    y.i(str15, "upload success:" + isSuccess);
                    bVar.addFilter(m, i ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
                    com.bytedance.crash.upload.a.updateWhenCrash();
                    m.deleteFile(file);
                }
            } catch (Throwable th3) {
                th = th3;
                str15 = str14;
            }
        } catch (IOException e4) {
            e = e4;
            str3 = LOG_TAG;
        } catch (Throwable th4) {
            th = th4;
            str2 = LOG_TAG;
        }
    }
}
