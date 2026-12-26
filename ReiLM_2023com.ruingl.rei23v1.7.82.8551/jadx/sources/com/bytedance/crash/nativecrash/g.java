package com.bytedance.crash.nativecrash;

import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.k;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.t;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.w;
import com.facebook.internal.ServerProtocol;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NativeFileParser.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1974a = 960;

    /* renamed from: b, reason: collision with root package name */
    private static final int f1975b = 350;

    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class c {
        public int mFdCount;
        public int mLeakThreadCount;
        public String mNativeUUID;
        public String mOOMReason;
        public int mRSS;
        public int mThreadsCount;
        public int mVmsize;
        public JSONArray mmapsSize = new JSONArray();

        /* renamed from: a, reason: collision with root package name */
        private final Map<String, String> f1976a = new HashMap();

        public void filterCrashBody(JSONObject jSONObject) {
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.HAS_DUMP, ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.MEMORY_LEAK, String.valueOf(((long) this.mVmsize) > com.bytedance.crash.nativecrash.e.getNativeOOMThreshold()));
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.FD_LEAK, String.valueOf(this.mFdCount > g.f1974a));
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.THEADS_LEAK, String.valueOf(this.mThreadsCount > 350));
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", "leak_threads_count", String.valueOf(this.mLeakThreadCount));
            try {
                jSONObject.putOpt(com.bytedance.crash.entity.b.MEMORY_SIZE, Integer.valueOf(this.mVmsize));
                jSONObject.putOpt(com.bytedance.crash.entity.b.RESIDENT_SET_SIZE, Integer.valueOf(this.mRSS));
            } catch (Throwable unused) {
            }
            com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.NATIVE_OOM_REASON, this.mOOMReason);
            com.bytedance.crash.entity.b.putInJson(jSONObject, com.bytedance.crash.entity.b.CUSTOM_LONG, com.bytedance.crash.entity.b.MAPS_SIZE, this.mmapsSize);
            int i = this.mVmsize;
            if (i > 1073741824 && i <= Integer.MIN_VALUE) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.VMMEM_RANGE, "1G < VmSize <= 2G");
            } else if (i > Integer.MIN_VALUE && i <= -1073741824) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.VMMEM_RANGE, "2G < VmSize <= 3G");
            } else if (i > -1073741824 && i <= 0) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.VMMEM_RANGE, "3G < VmSize <= 4G");
            } else if (i > 0 && i <= 0) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.VMMEM_RANGE, "4G < VmSize <= 8G");
            } else {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", com.bytedance.crash.entity.b.VMMEM_RANGE, "VmSize > 8G");
            }
            for (Map.Entry<String, String> entry : this.f1976a.entrySet()) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "filters", entry.getKey(), entry.getValue());
            }
        }
    }

    public static void checkThreadFile(String str, String str2) {
        File nativeCrashThreadsFile = u.getNativeCrashThreadsFile(str);
        String absolutePath = u.getExternalFilePath(NpthBus.getApplicationContext(), str).getAbsolutePath();
        if (!nativeCrashThreadsFile.exists()) {
            NativeTools.get().getThreadInfoFromTombStone(str2, absolutePath);
        } else {
            NativeTools.get().updateEspInfoFromTombStone(str2, absolutePath);
        }
    }

    public static c parseAll(String str, String str2) {
        c cVar = new c();
        checkThreadFile(str, str2);
        cVar.mNativeUUID = str;
        cVar.mVmsize = getTotalMemSize(str);
        cVar.mFdCount = getTotalFdCount(str);
        cVar.mThreadsCount = getTotalThreadsCount(str);
        cVar.mRSS = getRSSInfo(str);
        k.changeContentOfFDsFile(u.getExternalFilePath(NpthBus.getApplicationContext(), str), u.getNativeCrashFdsFile(str));
        com.bytedance.crash.nativecrash.d.a(u.getNativeCrashFdsFile(str), cVar.f1976a);
        JSONArray leakThreads = getLeakThreads(u.getNativeCrashThreadsLeakFile(str), u.getNativeCrashThreadsRoutineFile(str));
        cVar.mLeakThreadCount = leakThreads.length();
        if (cVar.mLeakThreadCount > 0) {
            try {
                m.writeFile(u.getNativeCrashThreadsLeakResultFile(str), leakThreads, false);
            } catch (Throwable unused) {
            }
        }
        String absolutePath = u.getExternalFilePath(NpthBus.getApplicationContext(), str).getAbsolutePath();
        if (cVar.mVmsize < com.bytedance.crash.nativecrash.e.getNativeOOMThreshold()) {
            String oOMReason = NativeTools.get().getOOMReason(str2, absolutePath);
            cVar.mmapsSize = q.propertiesToJsonArray(w.getMapsSize(absolutePath));
            if ("GPU".equals(oOMReason) || "THREAD_STACK".equals(oOMReason)) {
                cVar.mOOMReason = oOMReason;
            } else {
                cVar.mOOMReason = "EMPTY";
            }
            return cVar;
        }
        cVar.mOOMReason = NativeTools.get().getOOMReason(str2, absolutePath);
        Properties mapsSize = w.getMapsSize(absolutePath);
        cVar.mmapsSize = q.propertiesToJsonArray(mapsSize);
        com.bytedance.apm.maps.a.addMapInfo(mapsSize);
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        static final int f1977a = -2;

        /* renamed from: b, reason: collision with root package name */
        static final int f1978b = -1;

        /* renamed from: c, reason: collision with root package name */
        File f1979c;
        String d;
        String e;
        int f;

        e(File file) {
            this.f1979c = file;
        }

        int a() {
            Throwable th;
            int i;
            if (!this.f1979c.exists() || !this.f1979c.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.f1979c));
                int i2 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i2 = a(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        bufferedReader = bufferedReader2;
                        try {
                            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                            return i;
                        } finally {
                            if (bufferedReader != null) {
                                p.close(bufferedReader);
                            }
                        }
                    }
                } while (i2 == -1);
                p.close(bufferedReader2);
                return i2;
            } catch (Throwable th3) {
                th = th3;
                i = -1;
            }
        }

        int a(String str) {
            int i = this.f;
            if (!str.startsWith(this.d)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.e)[1].trim());
            } catch (NumberFormatException e) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, e);
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class b extends e {
        b(File file) {
            super(file);
            this.d = "VmSize:";
            this.e = "\\s+";
            this.f = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class d extends e {
        d(File file) {
            super(file);
            this.d = "VmRSS:";
            this.e = "\\s+";
            this.f = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class h extends e {
        h(File file) {
            super(file);
            this.d = "Total Threads Count:";
            this.e = ":";
            this.f = -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class a extends e {
        a(File file) {
            super(file);
            this.d = "Total FD Count:";
            this.e = ":";
            this.f = -2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* loaded from: classes.dex */
    public static class f extends e {
        f(File file) {
            super(file);
        }

        HashMap<String, List<String>> b() {
            JSONArray readFileArray;
            t tVar = new t();
            try {
                readFileArray = m.readFileArray(this.f1979c.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
            if (readFileArray == null) {
                return tVar;
            }
            for (int i = 0; i < readFileArray.length(); i++) {
                String optString = readFileArray.optString(i);
                if (!TextUtils.isEmpty(optString) && optString.startsWith("[tid:0") && optString.endsWith("sigstack:0x0]")) {
                    int indexOf = optString.indexOf("[routine:0x");
                    int i2 = indexOf + 11;
                    tVar.getList(indexOf > 0 ? optString.substring(i2, optString.indexOf(93, i2)) : "unknown addr").add(optString);
                }
            }
            return tVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeFileParser.java */
    /* renamed from: com.bytedance.crash.nativecrash.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0083g extends e {
        C0083g(File file) {
            super(file);
        }

        JSONArray a(HashMap<String, List<String>> hashMap) {
            JSONArray readFileArray;
            List<String> list;
            JSONArray jSONArray = new JSONArray();
            if (hashMap.isEmpty()) {
                return jSONArray;
            }
            try {
                readFileArray = m.readFileArray(this.f1979c.getAbsolutePath());
            } catch (IOException unused) {
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
            if (readFileArray == null) {
                return jSONArray;
            }
            for (int i = 0; i < readFileArray.length(); i++) {
                String optString = readFileArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    String substring = optString.substring(2, optString.indexOf(":"));
                    if (hashMap.containsKey(substring) && (list = hashMap.get(substring)) != null) {
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next() + " " + optString);
                        }
                        hashMap.remove(substring);
                    }
                }
            }
            Iterator<List<String>> it2 = hashMap.values().iterator();
            while (it2.hasNext()) {
                Iterator<String> it3 = it2.next().iterator();
                while (it3.hasNext()) {
                    jSONArray.put(it3.next() + "  0x000000:unknown");
                }
            }
            return jSONArray;
        }
    }

    public static JSONArray getLeakThreads(File file, File file2) {
        return new C0083g(file2).a(new f(file).b());
    }

    public static int getTotalFdCount(String str) {
        return new a(u.getNativeCrashFdsFile(str)).a();
    }

    public static int getTotalThreadsCount(String str) {
        return new h(u.getNativeCrashThreadsFile(str)).a();
    }

    public static int getTotalMemSize(String str) {
        return new b(u.getNativeCrashMemInfoFile(str)).a();
    }

    public static int getRSSInfo(String str) {
        return new d(u.getNativeCrashMemInfoFile(str)).a();
    }
}
