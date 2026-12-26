package com.bytedance.apm.util;

import android.app.ActivityManager;
import android.os.Build;
import android.os.Debug;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceInfoUtil.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1211a = "unknown";

    /* renamed from: b, reason: collision with root package name */
    private static final int f1212b = -1;

    /* renamed from: c, reason: collision with root package name */
    private static final long f1213c = 604800000;
    private static final long d = 536870912;
    private static final long e = 1048576;
    private static final long f = 1073741824;

    /* renamed from: g, reason: collision with root package name */
    private static final String f1214g = "jemalloc";
    private static final String h = "dlmalloc";
    private long A;
    private long B;
    private double C;
    private boolean D;
    private boolean E;
    private boolean i;
    private boolean j;
    private boolean k;
    private String l;
    private int m;
    private int n;
    private long o;
    private boolean p;
    private long q;
    private long r;
    private String s;
    private boolean t;
    private long u;
    private long v;
    private double w;
    private long x;
    private long y;
    private double z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DeviceInfoUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        static final g f1217a = new g();

        private a() {
        }
    }

    public static g getInstance() {
        return a.f1217a;
    }

    private g() {
        a();
        this.i = com.bytedance.apm.c.isDeviceInfoOnPerfDataEnabled();
        b();
    }

    private void a() {
        if (ai.isMainThread()) {
            final Throwable th = new Throwable("Don't use DeviceInfoUtil on main thread.");
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.util.g.1
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.apm.l.getInstance().directReportError(th, "apm_error");
                }
            });
        }
    }

    private void b() {
        if (this.i) {
            try {
                c();
                f();
                i();
            } catch (Throwable unused) {
            }
        }
    }

    private void c() {
        String str = com.bytedance.apm.c.getContext().getApplicationInfo().nativeLibraryDir;
        if (!TextUtils.isEmpty(str) && str.endsWith("arm64")) {
            this.j = true;
        }
        StringBuilder sb = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
            for (int i = 0; i < Build.SUPPORTED_ABIS.length; i++) {
                sb.append(Build.SUPPORTED_ABIS[i]);
                if (i != Build.SUPPORTED_ABIS.length - 1) {
                    sb.append(", ");
                }
            }
        } else {
            sb = new StringBuilder(Build.CPU_ABI);
        }
        String sb2 = sb.toString();
        if (sb2 != null && sb2.contains("64")) {
            this.k = true;
        }
        d();
    }

    private void d() {
        com.bytedance.apm.internal.c cVar = com.bytedance.apm.internal.c.getInstance();
        String string = cVar.getString(com.bytedance.apm.constant.c.KEY_SP_CPU_MODEL);
        int i = cVar.getInt(com.bytedance.apm.constant.c.KEY_SP_CPU_CORE_NUM);
        if (!TextUtils.isEmpty(string)) {
            this.l = string;
            this.m = i;
            return;
        }
        e();
        if (TextUtils.isEmpty(this.l)) {
            this.l = "unknown";
        }
        cVar.saveAsync(com.bytedance.apm.constant.c.KEY_SP_CPU_MODEL, this.l);
        cVar.saveAsync(com.bytedance.apm.constant.c.KEY_SP_CPU_CORE_NUM, this.m);
    }

    private void e() {
        BufferedReader bufferedReader;
        Throwable th;
        String str;
        int i;
        BufferedReader bufferedReader2 = null;
        String str2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            i = 0;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        String[] split = readLine.split(":");
                        if (split.length == 2) {
                            if (split[0].startsWith("Hardware")) {
                                str2 = split[1].trim();
                            } else if (split[0].startsWith("processor")) {
                                i++;
                            }
                        }
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                    str = str2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    str2 = str;
                    this.l = str2;
                    this.m = i;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            bufferedReader.close();
        } catch (Exception unused5) {
            str = null;
            i = 0;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
        this.l = str2;
        this.m = i;
        if (TextUtils.isEmpty(str2) || !ad.isHwDevice()) {
            return;
        }
        this.l = Build.HARDWARE;
    }

    private void f() {
        ActivityManager activityManager = (ActivityManager) com.bytedance.apm.c.getContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        if (Build.VERSION.SDK_INT < 16) {
            this.n = -1;
        } else {
            this.n = (int) (memoryInfo.totalMem / d);
        }
        if (Build.VERSION.SDK_INT < 21) {
            this.s = h;
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.s = f1214g;
            return;
        }
        String string = com.bytedance.apm.internal.c.getInstance().getString(com.bytedance.apm.constant.c.KEY_SP_MALLOC_IMPL);
        if (string == null) {
            string = g();
            com.bytedance.apm.internal.c.getInstance().saveAsync(com.bytedance.apm.constant.c.KEY_SP_MALLOC_IMPL, string);
        }
        this.s = string;
    }

    private String g() {
        File file = new File("/system/lib/libc.so");
        if (!file.exists()) {
            return "unknown";
        }
        try {
            return aa.hasFuncSymbolInFile(file, "je_malloc") ? f1214g : h;
        } catch (IOException unused) {
            return "unknown";
        }
    }

    private void h() {
        this.o = Debug.getNativeHeapAllocatedSize() / 1048576;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        long j = runtime.totalMemory();
        this.q = maxMemory / 1048576;
        long j2 = j - freeMemory;
        this.r = j2 / 1048576;
        this.p = ((float) j2) > ((float) maxMemory) * 0.95f;
    }

    private void i() {
        this.t = Build.VERSION.SDK_INT >= 18;
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        if (this.t) {
            this.v = statFs.getAvailableBytes();
            this.u = statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } else {
            this.v = statFs.getBlockSize() * statFs.getAvailableBlocks();
            this.u = statFs.getBlockSize() * statFs.getBlockCount();
        }
        this.w = a(this.v, this.u);
        try {
            StatFs statFs2 = new StatFs(com.bytedance.apm.c.getContext().getFilesDir().getAbsolutePath());
            if (this.t) {
                this.y = statFs2.getAvailableBytes();
                this.x = statFs2.getBlockSizeLong() * statFs2.getBlockCountLong();
            } else {
                this.y = statFs2.getBlockSize() * statFs2.getAvailableBlocks();
                this.x = statFs2.getBlockSize() * statFs2.getBlockCount();
            }
            this.z = a(this.y, this.x);
        } catch (Throwable unused) {
        }
        String str = null;
        try {
            str = Environment.getExternalStorageState();
        } catch (Exception unused2) {
        }
        boolean equals = TextUtils.equals(str, "mounted");
        this.D = equals;
        try {
            if (equals) {
                StatFs statFs3 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
                if (this.t) {
                    this.B = statFs3.getAvailableBytes();
                    this.A = statFs3.getBlockSizeLong() * statFs3.getBlockCountLong();
                } else {
                    this.B = statFs3.getBlockSize() * statFs3.getAvailableBlocks();
                    this.A = statFs3.getBlockSize() * statFs3.getBlockCount();
                }
                this.C = a(this.B, this.A);
            } else {
                this.A = 0L;
            }
        } catch (Throwable unused3) {
        }
        this.E = Environment.isExternalStorageRemovable();
    }

    private double a(long j, long j2) {
        if (j2 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        double d2 = j;
        double d3 = j2;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double round = Math.round((d2 / d3) * 100.0d);
        Double.isNaN(round);
        return round / 100.0d;
    }

    public void addCpuInfo(JSONObject jSONObject) {
        if (jSONObject == null || !this.i) {
            return;
        }
        jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_IS_APP_64_BIT, this.j);
        jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_IS_DEVICE_64_BIT, this.k);
        jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_CPU_MODEL, this.l);
        int i = this.m;
        if (i > 0) {
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_CPU_CORE_NUM, i);
        }
    }

    public void addConstantMemInfo(JSONObject jSONObject) {
        if (jSONObject == null || !this.i) {
            return;
        }
        jSONObject.put("apm_physical_mem", this.n);
        jSONObject.put("apm_malloc_impl", this.s);
    }

    public void addRealTimeMemInfo(JSONObject jSONObject) {
        if (jSONObject == null || !this.i) {
            return;
        }
        h();
        jSONObject.put("apm_native_heap_size", this.o);
        jSONObject.put("apm_java_heap_leak", this.p);
        jSONObject.put("apm_java_heap_used", this.r);
        jSONObject.put("apm_java_heap_max", this.q);
    }

    public void addStorageInfo(JSONObject jSONObject) {
        if (jSONObject == null || !this.i) {
            return;
        }
        if (this.u != 0) {
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_SYSTEM_AVAILABLE_SIZE, this.v / 1048576);
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_SYSTEM_AVAILABLE_RATIO, this.w);
        }
        if (this.x != 0) {
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_DATA_AVAILABLE_SIZE, a(this.y));
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_DATA_AVAILABLE_RATIO, this.z);
        }
        if (this.A != 0) {
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_SDCARD_AVAILABLE_SIZE, a(this.B));
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_SDCARD_AVAILABLE_RATIO, this.C);
        }
        if (this.D) {
            jSONObject.put(com.bytedance.apm.constant.i.PERF_KEY_EXTERNAL_STORAGE_REMOVABLE, this.E);
        }
    }

    public void addRealTimeDeviceInfo(JSONObject jSONObject) {
        addRealTimeDeviceInfo(jSONObject, false);
    }

    public void addConstantDeviceInfo(JSONObject jSONObject) {
        addConstantDeviceInfo(jSONObject, false);
    }

    public void addRealTimeDeviceInfo(JSONObject jSONObject, boolean z) {
        if (this.i || z) {
            try {
                getInstance().addRealTimeMemInfo(jSONObject);
            } catch (JSONException unused) {
            }
        }
    }

    public void addConstantDeviceInfo(JSONObject jSONObject, boolean z) {
        if (this.i || z) {
            try {
                getInstance().addCpuInfo(jSONObject);
                getInstance().addConstantMemInfo(jSONObject);
                getInstance().addStorageInfo(jSONObject);
            } catch (JSONException unused) {
            }
        }
    }

    public boolean isEnabled() {
        return this.i;
    }

    private long a(long j) {
        return j / f;
    }
}
