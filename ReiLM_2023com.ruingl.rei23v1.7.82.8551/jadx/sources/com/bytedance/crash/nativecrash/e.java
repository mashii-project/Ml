package com.bytedance.crash.nativecrash;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.ICrashFilter;
import com.bytedance.crash.NpthBuildConfig;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.runtime.o;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.aa;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.af;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.u;
import com.facebook.internal.ServerProtocol;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NativeCrashFileManager.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1964a = "localDebug";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1965b = "NATIVE";

    /* renamed from: g, reason: collision with root package name */
    private static final long f1966g = 512000;
    private static final int h = 960;
    private static final int i = 350;
    private static final int j = 2867200;
    private static final int k = 3891200;
    private static Boolean n;

    /* renamed from: c, reason: collision with root package name */
    private final Context f1967c;
    private b d;
    private String e;
    private com.bytedance.crash.nativecrash.a f;
    private String l;
    private String m;

    public e(Context context) {
        this.f1967c = context;
    }

    public long getStartTime() {
        return this.d.a();
    }

    public long a() {
        return this.d.e();
    }

    public String b() {
        return this.d.f();
    }

    public void setCurrentCrashPath(File file) {
        this.d = new b(file);
        this.e = file.getName();
    }

    public void setCurrentAsanCrashPath(String str) {
        this.f = new com.bytedance.crash.nativecrash.a(str);
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NativeCrashFileManager.java */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: b, reason: collision with root package name */
        private final j f1972b;

        /* renamed from: c, reason: collision with root package name */
        private final com.bytedance.crash.nativecrash.b f1973c;
        private final File d;

        public b(File file) {
            this.d = file;
            com.bytedance.crash.nativecrash.b bVar = new com.bytedance.crash.nativecrash.b(file);
            this.f1973c = bVar;
            j jVar = new j(file);
            this.f1972b = jVar;
            if (bVar.isUsable() && jVar.getBacktrace() == null) {
                jVar.rebuild(file);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x001c A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:15:0x0008, B:17:0x000e, B:5:0x001c), top: B:14:0x0008 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        long a() {
            String str;
            Map<String, String> map = this.f1973c.getMap();
            if (map != null) {
                try {
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
                if (!map.isEmpty()) {
                    str = map.get("start_time");
                    if (str != null) {
                        return Long.parseLong(str);
                    }
                    return System.currentTimeMillis();
                }
            }
            str = null;
            if (str != null) {
            }
            return System.currentTimeMillis();
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x001c A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:15:0x0008, B:17:0x000e, B:5:0x001c), top: B:14:0x0008 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        long e() {
            String str;
            Map<String, String> map = this.f1973c.getMap();
            if (map != null) {
                try {
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
                if (!map.isEmpty()) {
                    str = map.get("crash_time");
                    if (str != null) {
                        return Long.parseLong(str);
                    }
                    return System.currentTimeMillis();
                }
            }
            str = null;
            if (str != null) {
            }
            return System.currentTimeMillis();
        }

        String f() {
            return this.f1973c.a();
        }

        File b() {
            return this.d;
        }

        boolean c() {
            return this.f1973c.isUsable();
        }

        boolean d() {
            try {
                if (this.f1972b.getThreadName() == null || this.f1972b.getBacktrace() == null || !this.f1972b.getThreadName().contains("XAsanTracker")) {
                    return false;
                }
                return this.f1972b.getBacktrace().contains("libnpth_xasan");
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                return false;
            }
        }
    }

    public Map<String, String> getCrashHeaderMap() {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.f1973c.getMap();
        }
        return null;
    }

    public String getCrashContent() {
        b bVar = this.d;
        if (bVar == null) {
            return null;
        }
        String crashContent = bVar.f1972b.getCrashContent();
        return (crashContent == null || crashContent.isEmpty()) ? this.d.f1973c.getCrashContent() : crashContent;
    }

    public boolean isUsable() {
        b bVar = this.d;
        if (bVar != null) {
            return bVar.c();
        }
        return false;
    }

    public void checkAndUpload(JSONObject jSONObject) {
        f.check(this.d.f1972b, jSONObject);
    }

    public JSONObject getCrashBodyFromUploadFile() {
        File nativeCrashUploadFile = u.getNativeCrashUploadFile(this.d.b());
        if (!nativeCrashUploadFile.exists()) {
            return null;
        }
        try {
            String readFile = m.readFile(nativeCrashUploadFile.getAbsolutePath());
            if (readFile != null && !readFile.isEmpty()) {
                return new JSONObject(readFile);
            }
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
        return null;
    }

    public boolean checkCrashFilter() {
        ICrashFilter crashFilter = NpthBus.getCallCenter().getCrashFilter();
        if (crashFilter == null) {
            return true;
        }
        try {
            return crashFilter.onNativeCrashFilter(getCrashContent(), "");
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return true;
        }
    }

    private void a(com.bytedance.crash.entity.b bVar) {
        bVar.put(com.bytedance.crash.entity.b.IS_NATIVE_CRASH, 1);
        bVar.put(com.bytedance.crash.entity.b.REPACK_TIME, Long.valueOf(System.currentTimeMillis()));
        bVar.put(com.bytedance.crash.entity.b.CRASH_UUID, this.d.b().getName());
        bVar.put("jiffy", Long.valueOf(o.a.getJiffyMills()));
    }

    private boolean a(File file, String str) {
        for (File file2 : file.listFiles()) {
            try {
                if (!file2.isDirectory() && file2.getName().contains(str)) {
                    return true;
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                m.deleteFile(file2);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r1.append(r0.substring(9));
        r1.append('\n');
        r7.m = r1.toString();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String c() {
        File nativeCrashTombstoneFile = u.getNativeCrashTombstoneFile(this.d.b());
        StringBuilder sb = new StringBuilder();
        if (nativeCrashTombstoneFile.exists() && nativeCrashTombstoneFile.length() > 0) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(nativeCrashTombstoneFile));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (readLine.startsWith("coresize:")) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        try {
                            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                            return this.m;
                        } finally {
                            p.close(bufferedReader);
                        }
                    }
                }
                p.close(bufferedReader2);
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return this.m;
    }

    private void a(Map<String, String> map) {
        boolean a2 = a(this.d.b(), "asan_report");
        if (a2) {
            String str = ServerProtocol.DIALOG_RETURN_SCOPES_TRUE;
            map.put(com.bytedance.crash.entity.b.HAS_ASAN, a2 ? ServerProtocol.DIALOG_RETURN_SCOPES_TRUE : "false");
            com.bytedance.crash.nativecrash.a aVar = this.f;
            if (aVar == null) {
                return;
            }
            if (!aVar.getAsanExceptionFlag()) {
                str = "false";
            }
            map.put(com.bytedance.crash.entity.b.HAS_ASAN_FILE, str);
        }
    }

    private void b(com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.entity.e.expandFilter(bVar.getJson());
        HashMap hashMap = new HashMap();
        if (checkRoot()) {
            hashMap.put(com.bytedance.crash.entity.b.IS_ROOT, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            bVar.put(com.bytedance.crash.entity.b.IS_ROOT, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        } else {
            hashMap.put(com.bytedance.crash.entity.b.IS_ROOT, "false");
            bVar.put(com.bytedance.crash.entity.b.IS_ROOT, "false");
        }
        a(hashMap);
        hashMap.put("sdk_version", NpthBuildConfig.VERSION_NAME);
        hashMap.put(com.bytedance.crash.entity.b.HAS_JAVA_STACK, String.valueOf(bVar.getJson().opt(com.bytedance.crash.entity.b.KEY_JAVA_DATA) != null));
        bVar.filterDevice();
        bVar.setFilters(hashMap);
        NpthBus.getCallCenter().a(bVar.getJson());
    }

    public static long getNativeOOMThreshold() {
        if (NativeTools.get().is64BitRuntime()) {
            return Long.MAX_VALUE;
        }
        return Header.is64BitDevice() ? 3891200L : 2867200L;
    }

    private void c(com.bytedance.crash.entity.b bVar) {
        a(bVar, this.d.f1972b.getLibraryBuildIDs());
    }

    private void a(com.bytedance.crash.entity.b bVar, Map<String, String> map) {
        if (map.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            String compatibleBuildID = NativeTools.compatibleBuildID(map.get(str));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.bytedance.crash.entity.b.LIB_NAME, str);
                jSONObject.put(com.bytedance.crash.entity.b.LIB_UUID, compatibleBuildID);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, e);
            }
        }
        bVar.put(com.bytedance.crash.entity.b.CRASH_LIB_UUID, jSONArray);
    }

    private void d(com.bytedance.crash.entity.b bVar) {
        a(bVar, this.f.getAsanBuildIDs());
    }

    private void e(com.bytedance.crash.entity.b bVar) {
        if (!m.repackStepFile(bVar, this.d.b())) {
            bVar.setStorageInfo(af.getStorageData(NpthBus.getApplicationContext()));
            bVar.addFilter("has_callback", "false");
        } else {
            bVar.addFilter("has_callback", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        }
        if (bVar.getJson().opt(com.bytedance.crash.entity.b.STORAGE) == null) {
            bVar.setStorageInfo(af.getStorageData(NpthBus.getApplicationContext()));
        }
        Header header = new Header(this.f1967c);
        header.expandJson(bVar.getJson().optJSONObject("header"));
        bVar.setHeader(header);
        Header.addOtherHeader(header);
        com.bytedance.crash.entity.b createBodyNextStart = Header.createBodyNextStart(bVar.getJson().optString("process_name"), NpthBus.getApplicationContext(), bVar.getJson().optLong("app_start_time", 0L), bVar.getJson().optLong("crash_time", 0L));
        if (q.isEmpty(header.getHeaderJson())) {
            bVar.setHeader(createBodyNextStart.getHeader().getHeaderJson());
        } else {
            q.assignIfNoExist(header.getHeaderJson(), createBodyNextStart.getHeader().getHeaderJson());
        }
        q.assignIfNoExist(bVar.getDataJson(), createBodyNextStart.getDataJson());
        if (Header.hasParamsErrInfo(header.getHeaderJson())) {
            com.bytedance.crash.entity.b.putInJson(bVar.getJson(), "filters", Header.PARAMS_ERR, header.getHeaderJson().optString(Header.PARAMS_ERR));
        }
        aa.packUniqueKey(bVar, header, CrashType.NATIVE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0055, B:13:0x005b), top: B:10:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(com.bytedance.crash.entity.b bVar) {
        String exceptionStackFromFile;
        File nativeCrashAbortMsgFile;
        File nativeCrashJavastackFile = u.getNativeCrashJavastackFile(this.d.b());
        try {
            if (nativeCrashJavastackFile.exists()) {
                try {
                    exceptionStackFromFile = ae.getExceptionStackFromFile(nativeCrashJavastackFile.getAbsolutePath());
                } catch (Throwable th) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                }
                nativeCrashAbortMsgFile = u.getNativeCrashAbortMsgFile(this.d.b());
                if (nativeCrashAbortMsgFile.exists()) {
                    String b2 = a.b(nativeCrashAbortMsgFile);
                    if (exceptionStackFromFile.isEmpty()) {
                        exceptionStackFromFile = b2;
                    } else {
                        exceptionStackFromFile = exceptionStackFromFile + "\n" + b2;
                    }
                }
                if (exceptionStackFromFile.isEmpty()) {
                    bVar.put(com.bytedance.crash.entity.b.KEY_JAVA_DATA, exceptionStackFromFile);
                    return;
                }
                return;
            }
            if (exceptionStackFromFile.isEmpty()) {
            }
        } catch (Throwable th2) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
            return;
        }
        exceptionStackFromFile = "";
        nativeCrashAbortMsgFile = u.getNativeCrashAbortMsgFile(this.d.b());
        if (nativeCrashAbortMsgFile.exists()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NativeCrashFileManager.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final String f1968a = "[FATAL:";

        /* renamed from: b, reason: collision with root package name */
        private static final String f1969b = "Please include Java exception stack in crash report";

        /* renamed from: c, reason: collision with root package name */
        private static final String f1970c = " ttwebview:";

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String b(File file) {
            BufferedReader bufferedReader;
            String readLine;
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    try {
                        Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                        return "";
                    } finally {
                        p.close(bufferedReader2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (readLine != null) {
                if (!readLine.startsWith(f1968a) || !readLine.contains("Please include Java exception stack in crash report ttwebview:")) {
                    p.close(bufferedReader);
                    return "";
                }
                StringBuilder sb = new StringBuilder();
                int indexOf = readLine.indexOf(f1970c);
                sb.append("Caused by: ");
                sb.append(f1969b);
                sb.append("\n");
                sb.append(readLine.substring(indexOf + 11));
                sb.append("\n");
                while (true) {
                    String readLine2 = bufferedReader.readLine();
                    if (readLine2 != null) {
                        sb.append(readLine2);
                        sb.append("\n");
                    } else {
                        String sb2 = sb.toString();
                        p.close(bufferedReader);
                        return sb2;
                    }
                }
            } else {
                p.close(bufferedReader);
                return "";
            }
        }
    }

    private void g(com.bytedance.crash.entity.b bVar) {
        File nativeCrashFlogFile = u.getNativeCrashFlogFile(this.d.b());
        if (nativeCrashFlogFile.exists()) {
            try {
                bVar.put(com.bytedance.crash.entity.b.NATIVE_LOG, m.toJsonArray(m.readFile(nativeCrashFlogFile.getAbsolutePath(), "\n"), "\n"));
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
    }

    private void h(com.bytedance.crash.entity.b bVar) {
        bVar.put(com.bytedance.crash.entity.b.LOGCAT, com.bytedance.crash.runtime.j.getLogcatFromNative(this.d.b().getName()));
    }

    private void i(com.bytedance.crash.entity.b bVar) {
        com.bytedance.crash.nativecrash.a aVar = this.f;
        if (aVar == null) {
            return;
        }
        try {
            String asanPid = aVar.getAsanPid();
            if (asanPid != null) {
                bVar.put("pid", asanPid);
            }
            String asanProcessName = this.f.getAsanProcessName();
            if (asanProcessName != null) {
                bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, asanProcessName);
            }
            long asanFileTime = this.f.getAsanFileTime();
            if (asanFileTime != 0) {
                bVar.put("crash_time", Long.valueOf(asanFileTime));
            }
            if (this.f.getAsanData() != null) {
                bVar.put("data", this.f.getAsanData());
            } else {
                Log.e(f1965b, "AsanReport is Null\n");
                bVar.put("data", "AsanReport is Null\n");
            }
            bVar.put("crash_type", CrashType.ASAN.toString());
            bVar.put(com.bytedance.crash.entity.b.COMMIT_ID, "1");
            bVar.put(com.bytedance.crash.entity.b.JENKINS_JOB_ID, "1");
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    public JSONObject packAsanNativeCrash() {
        try {
            com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
            a(bVar);
            i(bVar);
            d(bVar);
            b(bVar);
            File nativeCrashUploadFile = u.getNativeCrashUploadFile(this.d.b());
            JSONObject json = bVar.getJson();
            Header header = new Header(this.f1967c);
            header.expandJson(bVar.getJson().optJSONObject("header"));
            bVar.setHeader(header);
            Header.addOtherHeader(header);
            com.bytedance.crash.entity.b createBodyNextStart = Header.createBodyNextStart(bVar.getJson().optString("process_name"), NpthBus.getApplicationContext(), bVar.getJson().optLong("app_start_time", 0L), bVar.getJson().optLong("crash_time", 0L));
            if (q.isEmpty(header.getHeaderJson())) {
                bVar.setHeader(createBodyNextStart.getHeader().getHeaderJson());
            } else {
                q.assignIfNoExist(header.getHeaderJson(), createBodyNextStart.getHeader().getHeaderJson());
            }
            q.assignIfNoExist(bVar.getDataJson(), createBodyNextStart.getDataJson());
            if (Header.hasParamsErrInfo(header.getHeaderJson())) {
                com.bytedance.crash.entity.b.putInJson(bVar.getJson(), "filters", Header.PARAMS_ERR, header.getHeaderJson().optString(Header.PARAMS_ERR));
            }
            m.writeFile(nativeCrashUploadFile, json, false);
            return json;
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return null;
        }
    }

    private void j(com.bytedance.crash.entity.b bVar) {
        try {
            b bVar2 = this.d;
            if (bVar2 == null || !bVar2.d()) {
                return;
            }
            File file = new File(u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.CONFIG_FILE);
            File file2 = new File(u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.CONFIG_INVALID);
            bVar.put(com.bytedance.crash.entity.b.CFG_CRASH_TYPE, "gwp_asan");
            file.renameTo(new File(u.getRootDirectory(NpthBus.getApplicationContext()), com.bytedance.crash.constants.a.OLD_CONFIG_FILE));
            m.tryCreateNewFile(file);
            m.deleteFile(file2);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    public JSONObject repackIncompleteNativeCrash() {
        try {
            com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
            k(bVar);
            a(bVar);
            j(bVar);
            c(bVar);
            e(bVar);
            f(bVar);
            h(bVar);
            g(bVar);
            b(bVar);
            String str = getCrashHeaderMap().get("update_version_code");
            if (!TextUtils.isEmpty(str)) {
                try {
                    long longValue = Long.decode(str).longValue();
                    if (longValue > 0) {
                        bVar.getJson().optJSONObject("header").put("update_version_code", longValue);
                        bVar.getJson().optJSONObject("header").put(Header.VERSION_GET_TIME, 0);
                    }
                } catch (Throwable unused) {
                }
            }
            return bVar.getJson();
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            return null;
        }
    }

    private void k(com.bytedance.crash.entity.b bVar) {
        Map<String, String> crashHeaderMap = getCrashHeaderMap();
        if (crashHeaderMap == null || bVar == null) {
            return;
        }
        String str = crashHeaderMap.get("process_name");
        if (str != null) {
            bVar.put("process_name", str);
        }
        String str2 = crashHeaderMap.get("start_time");
        if (str2 != null) {
            try {
                bVar.setAppStartTime(Long.decode(str2).longValue(), 0L);
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        String str3 = crashHeaderMap.get("pid");
        if (str3 != null) {
            try {
                bVar.put("pid", Long.decode(str3));
            } catch (Throwable th2) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
            }
        }
        String str4 = crashHeaderMap.get(com.bytedance.crash.entity.b.START_PID);
        if (str4 != null) {
            try {
                bVar.put(com.bytedance.crash.entity.b.START_PID, Long.decode(str4));
            } catch (Throwable th3) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th3);
            }
        }
        String str5 = crashHeaderMap.get(com.bytedance.crash.entity.b.CRASH_THREAD_NAME);
        if (str5 != null) {
            bVar.put(com.bytedance.crash.entity.b.CRASH_THREAD_NAME, str5);
        }
        String str6 = crashHeaderMap.get("crash_time");
        if (str6 != null) {
            try {
                bVar.put("crash_time", Long.decode(str6));
            } catch (Throwable th4) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th4);
            }
        }
        bVar.put("data", getCrashContent());
    }

    public boolean remove() {
        return m.deleteFile(this.d.b());
    }

    public static boolean checkRoot() {
        Boolean bool = n;
        if (bool != null) {
            return bool.booleanValue();
        }
        int i2 = 11;
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i3 = 0; i3 < i2; i3++) {
            try {
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
            if (new File(strArr[i3]).exists()) {
                Boolean bool2 = true;
                n = bool2;
                return bool2.booleanValue();
            }
            continue;
        }
        Boolean bool3 = false;
        n = bool3;
        return bool3.booleanValue();
    }

    public static boolean checkIsForkCrash(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("pid", -1);
        int optInt2 = jSONObject.optInt(com.bytedance.crash.entity.b.START_PID, -1);
        if (optInt == -1 || optInt2 == -1) {
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_FORK_PROCESS, "false");
            return false;
        }
        com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.IS_FORK_PROCESS, String.valueOf(optInt != optInt2));
        return optInt != optInt2;
    }
}
