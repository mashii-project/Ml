package com.bytedance.crash.nativecrash;

import android.content.Context;
import android.util.Log;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.nativecrash.hook.Hook;
import com.bytedance.crash.runtime.r;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.u;
import com.facebook.internal.ServerProtocol;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FDLeakDetector {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1939a = "timestamp";

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f1940b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    private static final String f1941c = "tombstone.txt";

    private static native void doSetAddrs(long j, long j2);

    private static native void doStartDetect(String str);

    public static void startDetect(Context context) {
        DataOutputStream dataOutputStream;
        long addr_GOTHook_register;
        Log.e("fld", "entry FDLeakDetector.startDetect");
        AtomicBoolean atomicBoolean = f1940b;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!com.bytedance.crash.jni.b.loadLibrary(context, "fdleakdetect")) {
                Log.e("fld", "load fdleakdetect.so failed");
                atomicBoolean.set(false);
                return;
            }
            Log.e("fld", "load fdleakdetect.so ok");
            Hook.init(context);
            Log.e("fld", "Hook.init ok");
            File fDLeakDetectorPath = u.getFDLeakDetectorPath(NpthBus.getApplicationContext());
            if (!fDLeakDetectorPath.isDirectory() && !fDLeakDetectorPath.mkdir()) {
                Log.e("fld", "FDLeakDetector mkdir failed");
                atomicBoolean.set(false);
                return;
            }
            Log.e("fld", "mkdir ok");
            File file = new File(fDLeakDetectorPath, NpthBus.getNativeUUID());
            if (!file.isDirectory() && !file.mkdir()) {
                Log.e("fld", "FDLeakDetector mkdir failed:" + file.getAbsolutePath());
                atomicBoolean.set(false);
                return;
            }
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(file, "timestamp"));
                try {
                    dataOutputStream = new DataOutputStream(fileOutputStream2);
                    try {
                        dataOutputStream.writeLong(System.currentTimeMillis());
                        p.close(fileOutputStream2);
                    } catch (Throwable unused) {
                        fileOutputStream = fileOutputStream2;
                        p.close(fileOutputStream);
                        p.close(dataOutputStream);
                        File file2 = new File(file, "tombstone.txt");
                        Log.e("fld", "fdLeakFile=" + file2.getAbsolutePath());
                        addr_GOTHook_register = Hook.getAddr_GOTHook_register();
                        Log.e("fld", "register=" + addr_GOTHook_register);
                        long addr_GOTHook_refresh = Hook.getAddr_GOTHook_refresh();
                        Log.e("fld", "refresh=" + addr_GOTHook_refresh);
                        if (addr_GOTHook_register == 0) {
                        }
                        f1940b.set(false);
                        Log.e("fld", "obtain addrs error!");
                        Log.e("fld", "exit FDLeakDetector.startDetect");
                    }
                } catch (Throwable unused2) {
                    dataOutputStream = null;
                }
            } catch (Throwable unused3) {
                dataOutputStream = null;
            }
            p.close(dataOutputStream);
            File file22 = new File(file, "tombstone.txt");
            Log.e("fld", "fdLeakFile=" + file22.getAbsolutePath());
            addr_GOTHook_register = Hook.getAddr_GOTHook_register();
            Log.e("fld", "register=" + addr_GOTHook_register);
            long addr_GOTHook_refresh2 = Hook.getAddr_GOTHook_refresh();
            Log.e("fld", "refresh=" + addr_GOTHook_refresh2);
            if (addr_GOTHook_register == 0 && addr_GOTHook_refresh2 != 0) {
                Log.e("fld", "before setAddrs");
                a(addr_GOTHook_register, addr_GOTHook_refresh2);
                Log.e("fld", "after setAddrs");
                doStartDetect(file22.getAbsolutePath());
                Log.e("fld", "after doStartDetect");
            } else {
                f1940b.set(false);
                Log.e("fld", "obtain addrs error!");
            }
        }
        Log.e("fld", "exit FDLeakDetector.startDetect");
    }

    public static void uploadAll() {
        File[] listFiles = u.getFDLeakDetectorPath(NpthBus.getApplicationContext()).listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            if (!file.isFile()) {
                try {
                    a(file);
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
            }
        }
    }

    private static int a(JSONArray jSONArray, int i, String str) {
        while (i < jSONArray.length()) {
            String optString = jSONArray.optString(i, null);
            if (optString != null && optString.startsWith(str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(File file) {
        DataInputStream dataInputStream;
        File file2 = new File(file, "tombstone.txt");
        FileInputStream fileInputStream = null;
        boolean z = true;
        if (!file2.isFile()) {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(file, "timestamp"));
                try {
                    dataInputStream = new DataInputStream(fileInputStream2);
                    try {
                        boolean z2 = System.currentTimeMillis() - dataInputStream.readLong() >= 172800000;
                        p.close(fileInputStream2);
                        p.close(dataInputStream);
                        z = z2;
                    } catch (Throwable unused) {
                        fileInputStream = fileInputStream2;
                        p.close(fileInputStream);
                        p.close(dataInputStream);
                        if (z) {
                        }
                    }
                } catch (Throwable unused2) {
                    dataInputStream = null;
                }
            } catch (Throwable unused3) {
                dataInputStream = null;
            }
            if (z) {
                return;
            }
            m.deleteFile(file);
            return;
        }
        com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
        try {
            JSONArray readFileArray = m.readFileArray(file2.getAbsolutePath());
            if (readFileArray == null) {
                m.deleteFile(file);
                return;
            }
            int a2 = a(readFileArray, 0, "pid:");
            if (a2 < 0) {
                m.deleteFile(file);
                return;
            }
            String[] split = readFileArray.optString(a2, null).trim().split("\\s");
            for (int i = 0; i < split.length; i++) {
                String str = split[i];
                if ("pid:".equals(str)) {
                    int i2 = i + 1;
                    bVar.put("pid", Long.decode(split[i2].substring(0, split[i2].length() - 1)));
                } else if ("tid:".equals(str)) {
                    int i3 = i + 1;
                    bVar.put(com.bytedance.crash.entity.b.TID, Long.decode(split[i3].substring(0, split[i3].length() - 1)));
                } else if ("name:".equals(str)) {
                    int i4 = i + 1;
                    bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, split[i4].substring(0, split[i4].length() - 1));
                }
            }
            bVar.put("process_name", split[split.length - 2]);
            StringBuilder sb = new StringBuilder();
            int a3 = a(readFileArray, a2 + 1, "Signal ");
            if (a3 < 0) {
                m.deleteFile(file);
                return;
            }
            sb.append(readFileArray.optString(a3, null));
            sb.append('\n');
            int a4 = a(readFileArray, a3 + 1, "backtrace:");
            if (a4 < 0) {
                m.deleteFile(file);
                return;
            }
            int i5 = a4 + 1;
            while (i5 < readFileArray.length()) {
                String optString = readFileArray.optString(i5, null);
                if (!optString.startsWith("    #")) {
                    break;
                }
                sb.append(optString.trim());
                sb.append('\n');
                i5++;
            }
            int a5 = a(readFileArray, i5, "build id:");
            if (a5 > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i6 = a5 + 1; i6 < readFileArray.length(); i6++) {
                    String optString2 = readFileArray.optString(i6, null);
                    if (optString2.startsWith("    /")) {
                        String[] split2 = optString2.trim().split("\\s");
                        if (split2.length >= 3) {
                            jSONArray.put(new JSONObject().put(com.bytedance.crash.entity.b.LIB_NAME, split2[0].substring(split2[0].lastIndexOf(47) + 1)).put(com.bytedance.crash.entity.b.LIB_UUID, NativeTools.compatibleBuildID(split2[split2.length - 1].substring(0, split2[split2.length - 1].length() - 1))));
                        }
                    }
                }
                bVar.put(com.bytedance.crash.entity.b.CRASH_LIB_UUID, jSONArray);
            }
            bVar.put("data", sb.toString());
            Header createHeaderCurrent = Header.createHeaderCurrent(NpthBus.getApplicationContext());
            try {
                createHeaderCurrent.getHeaderJson().put("aid", r.AID_DEFAULT);
            } catch (JSONException unused4) {
            }
            bVar.setHeader(createHeaderCurrent);
            bVar.put(com.bytedance.crash.entity.b.IS_NATIVE_CRASH, 1);
            bVar.put("crash_time", Long.valueOf(System.currentTimeMillis()));
            HashMap hashMap = new HashMap();
            hashMap.put(com.bytedance.crash.entity.b.DETECTED_FD_LEAK, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            bVar.setFilters(hashMap);
            if (com.bytedance.crash.upload.g.uploadNativeCrashLog("FDLeak", NpthBus.getConfigManager().getNativeCrashUploadUrl(), bVar.getJson().toString(), new m.b(file, true)).isSuccess()) {
                m.deleteFile(file);
            }
        } catch (IOException unused5) {
            m.deleteFile(file);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            m.deleteFile(file);
        }
    }

    private static void a(long j, long j2) {
        doSetAddrs(j, j2);
    }
}
