package com.bytedance.crash.upload;

import android.os.FileObserver;
import android.text.TextUtils;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.nativecrash.NativeImpl;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.y;
import io.agora.rtc.Constants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetworkDisasterManager.java */
/* loaded from: classes.dex */
public class t {
    private static t A = null;

    /* renamed from: a, reason: collision with root package name */
    static final String f2199a = "message";

    /* renamed from: b, reason: collision with root package name */
    static final String f2200b = "redirect";

    /* renamed from: c, reason: collision with root package name */
    static final String f2201c = "delay";
    static final String d = "Alog_quota";
    static final String e = "quota_status";
    static final String f = "drop all data";

    /* renamed from: g, reason: collision with root package name */
    static final String f2202g = "drop data";
    static final String h = "long escape";
    static final String i = "ignore data";
    static final String j = "success";
    static final int k = 0;
    static final int l = 1;
    static final int m = 2;
    static final int n = 3;
    static final int o = 4;
    static final int p = 5;
    static final int q = 6;
    static final int r = -1;
    static final int s = -2;
    static final long t = 1800000;
    private final Map<String, s> u;
    private final File v;
    private boolean w;
    private volatile boolean x;
    private FileObserver y;
    private File z;

    private long b(int i2) {
        if (i2 <= 0) {
            i2 = 0;
        }
        if (i2 <= 6) {
            return i2 * 5 * 60 * 1000;
        }
        return 1800000L;
    }

    public static void a() {
        t c2 = c();
        if (c2 != null) {
            c2.h();
            if (c2.e()) {
                c2.i();
                c2.b();
                c2.k();
            }
            c2.d();
        }
    }

    private void b() {
        if (com.bytedance.crash.runtime.b.a()) {
            y.i("Disaster:disable network disaster!!!");
            m();
            i();
        }
    }

    private static t c() {
        synchronized (t.class) {
            if (A == null) {
                A = new t();
            }
        }
        return A;
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        return str + "_" + str2;
    }

    private t() {
        y.i("Disaster:init");
        File file = new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.f1875c);
        this.v = file;
        this.u = new HashMap();
        this.w = false;
        this.x = false;
        try {
            this.y = new FileObserver(file.getAbsolutePath(), Constants.WARN_ADM_PLAYOUT_AUDIO_LOWLEVEL) { // from class: com.bytedance.crash.upload.t.1
                @Override // android.os.FileObserver
                public void onEvent(int i2, String str) {
                    y.i("disaster: FileObserver event=" + i2);
                    if ((i2 & 8) == 0 && (i2 & 1024) == 0) {
                        return;
                    }
                    if (t.this.x) {
                        y.i("disaster: current process updating file");
                        t.this.x = false;
                    } else {
                        com.bytedance.crash.runtime.n.getDefaultHandler().postDelayed(new Runnable() { // from class: com.bytedance.crash.upload.t.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                t.this.f();
                            }
                        }, 100L);
                    }
                }
            };
        } catch (Throwable th) {
            y.e(th);
        }
        this.z = new File(new File(com.bytedance.crash.util.u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.CONFIG_DIR), "disasterLock");
    }

    private void d() {
        if (!this.v.exists()) {
            try {
                this.v.createNewFile();
            } catch (IOException unused) {
            }
        }
        FileObserver fileObserver = this.y;
        if (fileObserver != null) {
            fileObserver.startWatching();
        }
    }

    private boolean e() {
        return this.u.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        h();
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[EDGE_INSN: B:27:0x005c->B:23:0x005c BREAK  A[LOOP:0: B:2:0x0007->B:26:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(JSONArray jSONArray) {
        int n2;
        y.i("disaster: writeToFile");
        int i2 = 0;
        do {
            boolean z = true;
            i2++;
            try {
                n2 = n();
            } catch (Throwable unused) {
            }
            if (n2 > 0) {
                y.i("disaster:write got flock");
                this.x = true;
                if (jSONArray == null) {
                    com.bytedance.crash.util.m.b(this.v);
                } else {
                    com.bytedance.crash.util.m.writeFile(this.v, jSONArray, false);
                }
                a(n2);
                y.i("disaster:write unlock flock");
                int i3 = 0;
                do {
                    if (this.x) {
                        y.i("disaster:waiting 20ms");
                        Thread.sleep(20L);
                        i3++;
                    } else {
                        y.i("disaster: breakout");
                        z = false;
                    }
                    if (!z) {
                        break;
                    }
                } while (i3 < 50);
                z = false;
                if (z) {
                    break;
                }
            } else {
                y.i("disaster:write did not got flock, sleep 50ms and retry");
                Thread.sleep(50L);
                if (z) {
                }
            }
        } while (i2 < 20);
        this.x = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[EDGE_INSN: B:15:0x0037->B:12:0x0037 BREAK  A[LOOP:0: B:2:0x0009->B:14:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String g() {
        int n2;
        y.i("disaster: readFromFile");
        String str = "";
        int i2 = 0;
        do {
            boolean z = true;
            i2++;
            try {
                n2 = n();
            } catch (Throwable unused) {
            }
            if (n2 > 0) {
                y.i("disaster: read got flock");
                str = com.bytedance.crash.util.m.readFile(this.v);
                a(n2);
                y.i("disaster: read unlock flock");
                z = false;
                if (z) {
                    break;
                }
            } else {
                y.i("disaster:read did not got flock, sleep 500ms and retry");
                Thread.sleep(50L);
                if (z) {
                }
            }
        } while (i2 < 10);
        return str;
    }

    private void h() {
        try {
            if (this.v.exists() && this.v.length() != 0) {
                JSONArray jSONArray = new JSONArray(g());
                y.i("Disaster:syncNetworkStateFromFile mJsonArray=" + jSONArray.toString());
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String next = jSONObject.keys().next();
                    s sVar = new s(jSONObject.getJSONObject(next));
                    synchronized (this.u) {
                        this.u.put(next, sVar);
                    }
                }
                return;
            }
            synchronized (this.u) {
                this.u.clear();
            }
        } catch (Throwable th) {
            synchronized (this.u) {
                this.u.clear();
                a((JSONArray) null);
                y.e(th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #0 {all -> 0x004b, blocks: (B:2:0x0000, B:10:0x002c, B:12:0x0031), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i() {
        boolean z;
        try {
            String a2 = a(NpthBus.getCommonParams().getAid(), new URL(g.getNativeUploadUrl()).getPath());
            int c2 = c(a2);
            if (c2 != 4 && c2 != 5) {
                z = false;
                NativeImpl.b(z ? 1 : 0);
                if (z) {
                    return;
                }
                com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.f2113b, a2 + " " + z);
                return;
            }
            z = true;
            NativeImpl.b(z ? 1 : 0);
            if (z) {
            }
        } catch (Throwable th) {
            y.e(th);
        }
    }

    private void j() {
        synchronized (this.u) {
            JSONArray jSONArray = new JSONArray();
            try {
                for (Map.Entry<String, s> entry : this.u.entrySet()) {
                    if (entry != null) {
                        jSONArray.put(entry.getValue().a());
                    }
                }
                if (jSONArray.length() <= 0) {
                    this.u.clear();
                    a((JSONArray) null);
                    y.i("Disaster:syncNetworkStateToFile delete strategy file");
                } else {
                    a(jSONArray);
                    y.i("Disaster:syncNetworkStateToFile mJsonArray=" + jSONArray.toString());
                }
            } catch (Throwable th) {
                this.u.clear();
                a((JSONArray) null);
                y.e(th);
            }
        }
    }

    public static boolean a(String str, CrashType crashType) {
        t c2 = c();
        if (c2 == null) {
            return false;
        }
        return c2.b(str, crashType);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b(String str, CrashType crashType) {
        String path;
        int c2;
        boolean z = false;
        if (e() && !com.bytedance.crash.runtime.b.a()) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = NpthBus.getCommonParams().getAid();
                }
            } catch (Throwable th) {
                y.e(th);
            }
            if (crashType != CrashType.JAVA && crashType != CrashType.ANR && crashType != CrashType.DART && crashType != CrashType.GAME) {
                if (crashType != CrashType.LAUNCH && crashType != CrashType.CUSTOM_NATIVE) {
                    if (crashType == CrashType.NATIVE) {
                        path = new URL(g.getNativeUploadUrl()).getPath();
                    } else if (crashType == CrashType.CUSTOM_JAVA) {
                        path = new URL(g.getExceptionUploadUrl()).getPath();
                    } else {
                        path = crashType == CrashType.EVENT ? new URL(g.a()).getPath() : "";
                    }
                    c2 = c(a(str, path));
                    if (c2 != 4 || c2 == 5) {
                        z = true;
                    }
                    if (z) {
                        com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.e, crashType.getName() + " " + z);
                    }
                }
                path = new URL(g.getLaunchUploadUrl()).getPath();
                c2 = c(a(str, path));
                if (c2 != 4) {
                }
                z = true;
                if (z) {
                }
            }
            path = new URL(g.getJavaUploadUrl()).getPath();
            c2 = c(a(str, path));
            if (c2 != 4) {
            }
            z = true;
            if (z) {
            }
        }
        return z;
    }

    public static long a(String str, URL url) {
        t c2 = c();
        if (c2 == null) {
            return 0L;
        }
        return c2.b(str, url);
    }

    private long b(String str, URL url) {
        long j2;
        String str2 = "";
        if (!e() || com.bytedance.crash.runtime.b.a()) {
            return 0L;
        }
        y.i("Disaster:checkPermission url=" + url);
        try {
            if (TextUtils.isEmpty(str)) {
                str = a(url, "aid");
            }
        } catch (Throwable th) {
            y.e(th);
            j2 = 0;
        }
        if (TextUtils.isEmpty(str)) {
            y.i("Disaster:checkPermission aid==null");
            return -1L;
        }
        str2 = a(str, url.getPath());
        synchronized (this.u) {
            s sVar = this.u.get(str2);
            if (sVar == null) {
                y.i("Disaster:checkPermission normal");
                return 0L;
            }
            j2 = b(sVar);
            y.i("Disaster:checkPermission return timeout=" + j2);
            if (j2 != 0) {
                com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.f, str2 + " " + j2);
            }
            return j2;
        }
    }

    public static int a(URL url, p pVar) {
        t c2 = c();
        if (c2 == null || com.bytedance.crash.runtime.b.a()) {
            return 0;
        }
        if (url == null || pVar == null) {
            y.w("Disaster:updateNetworkState param is invalid");
            return -1;
        }
        y.w("Disaster:updateNetworkState url=" + url);
        try {
            String a2 = a(url, "aid");
            String path = url.getPath();
            if (TextUtils.isEmpty(a2)) {
                return -1;
            }
            return c2.a(a2, path, pVar);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0130 A[Catch: all -> 0x018d, TryCatch #0 {all -> 0x018d, blocks: (B:7:0x0015, B:9:0x001f, B:12:0x0027, B:16:0x0040, B:22:0x0098, B:24:0x00b0, B:26:0x00d0, B:29:0x00d7, B:32:0x00df, B:35:0x00e8, B:38:0x0127, B:40:0x0130, B:46:0x0156, B:48:0x015e, B:50:0x016e, B:54:0x00f0, B:57:0x00fa, B:60:0x0104, B:63:0x010e), top: B:6:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(String str, String str2, p pVar) {
        long j2;
        int i2;
        int i3;
        int i4;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || pVar == null) {
            y.w("Disaster:updateNetworkStateInner param is invalid");
            return -1;
        }
        try {
            String a2 = a(str, str2);
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                int i5 = 0;
                if (str2.equals(new URL(NpthBus.getConfigManager().getApmConfigUrl()).getPath())) {
                    return 0;
                }
                y.w("Disaster:updateNetworkStateInner keyId:" + a2 + " rsp:" + pVar.toString());
                int c2 = c(a2);
                int b2 = pVar.b();
                JSONObject serverJson = pVar.getServerJson();
                boolean equals = str2.equals(new URL(NpthBus.getConfigManager().getQuotaStateUrl()).getPath());
                int i6 = 3;
                if (b2 != 200) {
                    if (500 > b2 || b2 > 600) {
                        j2 = 0;
                        i6 = -2;
                    } else {
                        j2 = 0;
                    }
                    i2 = 0;
                } else {
                    if (serverJson == null) {
                        a(str, str2, 0, 0L, 0);
                        com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.h, a2 + " json is null");
                        return 0;
                    }
                    String optString = serverJson.optString("message");
                    String optString2 = serverJson.optString("redirect");
                    j2 = serverJson.optLong("delay");
                    String optString3 = serverJson.optString(d);
                    String optString4 = serverJson.optString(e);
                    if (!equals && !TextUtils.isEmpty(optString4)) {
                        optString = optString4;
                    }
                    if (!TextUtils.isEmpty(optString) && !"success".equals(optString)) {
                        if (h.equals(optString)) {
                            i3 = 3;
                        } else {
                            if (!i.equals(optString)) {
                                if ("drop data".equals(optString)) {
                                    i3 = 4;
                                } else if ("drop all data".equals(optString)) {
                                    i3 = 5;
                                } else {
                                    com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.h, a2 + " " + optString);
                                }
                            }
                            i3 = -2;
                        }
                        TextUtils.isEmpty(optString2);
                        if (!TextUtils.isEmpty(optString3)) {
                            i4 = 0;
                            i5 = 0;
                        } else if (h.equals(optString3)) {
                            i4 = 1;
                            i5 = 3;
                        } else {
                            i4 = 1;
                        }
                        i6 = i3;
                        i2 = i5;
                        i5 = i4;
                    }
                    i3 = 0;
                    TextUtils.isEmpty(optString2);
                    if (!TextUtils.isEmpty(optString3)) {
                    }
                    i6 = i3;
                    i2 = i5;
                    i5 = i4;
                }
                if (i6 == -2) {
                    if (equals) {
                        y.w("Disaster:quota path error!!!");
                        this.w = true;
                    }
                    return c2;
                }
                a(str, str2, i6, j2, i2);
                if (i5 != 0) {
                    a(str, new URL(NpthBus.getConfigManager().getAlogUploadUrl()).getPath(), i2, j2, i2);
                }
                return i6;
            }
        } catch (Throwable unused) {
        }
        return -1;
    }

    private void a(String str, String str2, int i2, long j2, int i3) {
        String a2 = a(str, str2);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        synchronized (this) {
            if (i2 == 0) {
                if (this.u.containsKey(a2)) {
                    b(a2);
                    a(str, str2, true, -1);
                }
            } else {
                s sVar = this.u.get(a2);
                if (sVar == null) {
                    a(str, str2, false, i2);
                    sVar = new s(str, str2);
                }
                sVar.a(i2);
                sVar.b(i3);
                if (i2 == 1) {
                    sVar.a(j2);
                }
                if (i2 == 5) {
                    a(str2);
                }
                sVar.b(System.currentTimeMillis());
                this.u.put(a2, sVar);
                j();
                com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.f2112a, sVar.toString());
                try {
                    if (new URL(g.getNativeUploadUrl()).getPath().equals(str2)) {
                        i();
                    }
                } catch (MalformedURLException unused) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(String str) {
        int n2;
        y.i("disaster: clearCacheLog");
        int i2 = 0;
        do {
            boolean z = true;
            i2++;
            try {
                n2 = n();
            } catch (Throwable unused) {
            }
            if (n2 > 0) {
                y.i("disaster: got flock");
                com.bytedance.crash.util.u.a(str);
                a(n2);
                z = false;
                if (z) {
                    return;
                }
            } else {
                y.i("disaster: did not got flock, sleep 500ms and retry");
                Thread.sleep(50L);
                if (z) {
                }
            }
        } while (i2 < 10);
    }

    private void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            y.w("Disaster:syncNetworkStateByNet aid or path is null");
            return;
        }
        y.i("Disaster:syncNetworkStateByNet path=" + str2);
        p c2 = c(str, str2);
        y.i("Disaster:syncNetworkStateByNet rsp=" + c2.toString());
        a(str, str2, c2);
        if (this.w || c2.errorCode() != 0) {
            this.w = false;
            m();
            com.bytedance.crash.runtime.u.a("DST_QUOTA_PATH_ERROR", "");
            y.i("disaster:syncNetworkStateByNet, quota path error");
        }
    }

    private p c(String str, String str2) {
        String commonParamsUrl = g.getCommonParamsUrl(NpthBus.getConfigManager().getQuotaStateUrl(), Header.createHeaderCurrent(NpthBus.getApplicationContext()).getHeaderJson());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", Integer.valueOf(str));
            jSONObject.put("os", com.bytedance.crash.Constants.ANDROID);
            jSONObject.put("path", str2);
            return g.b(commonParamsUrl, jSONObject.toString());
        } catch (JSONException e2) {
            y.e(e2);
            return new p(207);
        }
    }

    private void k() {
        if (!com.bytedance.crash.util.b.isMainProcess(NpthBus.getApplicationContext())) {
            y.i("disaster:not main process");
        } else {
            com.bytedance.crash.runtime.n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.upload.t.2
                @Override // java.lang.Runnable
                public void run() {
                    t.this.l();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        s value;
        y.i("disaster:checkNetworkRestore");
        try {
            synchronized (this.u) {
                if (this.u.size() <= 0) {
                    return;
                }
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, s> entry : this.u.entrySet()) {
                    if (entry != null && (value = entry.getValue()) != null && b(value) <= 0) {
                        hashMap.put(value.g(), value.h());
                    }
                }
                for (Map.Entry entry2 : hashMap.entrySet()) {
                    b((String) entry2.getKey(), (String) entry2.getValue());
                }
                com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.d, "");
            }
        } catch (Throwable unused) {
        }
    }

    private void b(String str) {
        synchronized (this) {
            try {
                if (this.u.containsKey(str)) {
                    this.u.remove(str);
                    j();
                    com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.f2114c, str);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void m() {
        try {
            synchronized (this) {
                if (this.u.size() > 0) {
                    this.u.clear();
                    j();
                    com.bytedance.crash.runtime.u.a(com.bytedance.crash.runtime.t.f2114c, "All");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private int n() {
        if (!this.z.exists()) {
            try {
                this.z.createNewFile();
            } catch (IOException unused) {
                return -1;
            }
        }
        try {
            return NativeTools.get().lockFile(this.z.getAbsolutePath());
        } catch (Throwable unused2) {
            return -1;
        }
    }

    private void a(int i2) {
        if (i2 > 0) {
            NativeTools.get().unlockFile(i2);
        }
    }

    private int c(String str) {
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            s sVar = this.u.get(str);
            if (sVar == null) {
                return 0;
            }
            return sVar.c();
        }
    }

    private long a(s sVar) {
        if (sVar == null) {
            return 0L;
        }
        int c2 = sVar.c();
        if (c2 == 1) {
            return sVar.e();
        }
        if (c2 == 3 || c2 == 4 || c2 == 5) {
            return b(sVar.b());
        }
        return 0L;
    }

    private void a(long j2) {
        synchronized (this) {
            for (Map.Entry<String, s> entry : this.u.entrySet()) {
                if (entry != null) {
                    entry.getValue().b(j2);
                }
            }
        }
    }

    private long b(s sVar) {
        long currentTimeMillis = System.currentTimeMillis();
        long f2 = sVar.f();
        long a2 = a(sVar);
        if (a2 == 0) {
            return 0L;
        }
        if (currentTimeMillis < f2) {
            a(currentTimeMillis);
            j();
            f2 = currentTimeMillis;
        }
        long j2 = currentTimeMillis - f2;
        if (j2 < a2) {
            return a2 - j2;
        }
        return 0L;
    }

    private static String a(URL url, String str) {
        String str2 = "";
        try {
            String query = url.getQuery();
            if (query != null && query.contains("&") && query.contains("=")) {
                for (String str3 : query.split("&")) {
                    String[] split = str3.split("=");
                    if (split != null && split.length >= 2) {
                        try {
                            if (URLDecoder.decode(split[0], "UTF-8").equals(str)) {
                                str2 = URLDecoder.decode(split[1], "UTF-8");
                                y.i("getQueryParams value = " + str2);
                                break;
                            }
                            continue;
                        } catch (UnsupportedEncodingException e2) {
                            y.e(e2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            y.e(th);
        }
        return str2;
    }

    private static void a(String str, String str2, boolean z, int i2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !str.equals("2010")) {
                String a2 = a(str, str2);
                String curProcessName = com.bytedance.crash.util.b.getCurProcessName();
                JSONObject jSONObject = new JSONObject();
                com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "path", a2);
                if (z) {
                    com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "state", "exit");
                } else {
                    com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "state", "enter");
                }
                com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "strategy", String.valueOf(i2));
                com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "pname", curProcessName);
                y.i("disaster:reportEvent aid=" + str + " path=" + str2 + " isRestore" + z + " strategy=" + i2);
                com.bytedance.crash.runtime.m.reportEvent("net_disaster", jSONObject, null);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(CrashType crashType, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "crashType", crashType.getName());
            com.bytedance.crash.util.q.jsonPutWithCatch(jSONObject, "dropType", String.valueOf(i2));
            com.bytedance.crash.runtime.m.reportEvent("drop_crash", jSONObject, null);
        } catch (Throwable unused) {
        }
    }
}
