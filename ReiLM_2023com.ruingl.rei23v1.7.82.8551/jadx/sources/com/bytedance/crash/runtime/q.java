package com.bytedance.crash.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.util.ac;
import com.bytedance.crash.util.y;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RuntimeContext.java */
/* loaded from: classes.dex */
public class q {
    public static final int FIRST_LAUNCH_NEW = 2;
    public static final int FIRST_LAUNCH_NONE = 0;
    public static final int FIRST_LAUNCH_UPDATE = 1;

    /* renamed from: a, reason: collision with root package name */
    private static final int f2089a = 16;

    /* renamed from: b, reason: collision with root package name */
    private static final long f2090b = 604800000;

    /* renamed from: c, reason: collision with root package name */
    private static q f2091c = null;
    private static final String j = ".ctx2";
    private static final String k = ".ctx";
    private static final String l = ".allData";
    private static final int m = 0;
    private static final int n = 1;
    private static final int o = 2;
    private static final int p = 3;
    private final File d;
    private final File e;
    private final File f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f2092g;
    private a i;
    private int h = -1;
    private File[] q = null;

    public static q getInstance() {
        if (f2091c == null) {
            f2091c = new q(NpthBus.getApplicationContext());
        }
        return f2091c;
    }

    private q(Context context) {
        File runtimeContextDirectory = com.bytedance.crash.util.u.getRuntimeContextDirectory(context);
        if (!runtimeContextDirectory.exists() || (!runtimeContextDirectory.isDirectory() && runtimeContextDirectory.delete())) {
            runtimeContextDirectory.mkdirs();
            com.bytedance.crash.runtime.assembly.a.markFirstLaunch();
        }
        this.d = runtimeContextDirectory;
        this.e = new File(runtimeContextDirectory.getParent(), "did");
        this.f = new File(runtimeContextDirectory.getParent(), "device_uuid");
        this.f2092g = context;
    }

    public JSONObject read(String str, long j2, long j3) {
        if (TextUtils.isEmpty(str) || com.bytedance.crash.util.b.isMainProcess(this.f2092g, str)) {
            str = "main";
        }
        File runtimeContextDirectory = com.bytedance.crash.util.u.getRuntimeContextDirectory(this.f2092g, str);
        a a2 = a(runtimeContextDirectory, j2, j3);
        boolean z = false;
        if (a2 == null) {
            a2 = c(runtimeContextDirectory, j3);
            z = true;
        }
        JSONObject jSONObject = null;
        if (a2 != null) {
            try {
                jSONObject = new JSONObject(com.bytedance.crash.util.m.readFile(a2.d.getAbsolutePath()));
            } catch (Throwable unused) {
            }
            if (a2.f2097a != 0) {
                com.bytedance.crash.entity.b.putInJson(jSONObject, "header", Header.VERSION_GET_TIME, a2.f2097a);
            }
            if (z && jSONObject != null) {
                jSONObject.remove("filters");
            }
        }
        return jSONObject;
    }

    public JSONArray readAllData(long j2) {
        a b2 = b(this.d, j2);
        if (b2 == null) {
            b2 = d(this.d, j2);
        }
        if (b2 == null) {
            return null;
        }
        try {
            return new JSONArray(com.bytedance.crash.util.m.readFile(b2.d.getAbsolutePath()));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static int a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.unavailableHeader(jSONObject)) {
            return 2;
        }
        if (Header.unavailableHeader(jSONObject2)) {
            return 0;
        }
        return (String.valueOf(jSONObject2.opt("update_version_code")).equals(String.valueOf(jSONObject.opt("update_version_code"))) && Header.unavailableAid(jSONObject)) ? 1 : 2;
    }

    private File[] a(File file) {
        if (this.q == null) {
            File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.crash.runtime.q.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return str.contains(q.k) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str).matches();
                }
            });
            this.q = listFiles;
            if (listFiles == null) {
                this.q = new File[0];
            }
        }
        return this.q;
    }

    public void checkIsUpdateStartUp() {
        if (this.h != -1) {
            return;
        }
        File[] a2 = a(this.d);
        if (a2 == null || a2.length == 0) {
            this.h = 2;
        }
    }

    public int checkIsUpdate(String str) {
        int i = this.h;
        if (i != -1) {
            return i;
        }
        File[] a2 = a(this.d);
        if (a2 == null || a2.length == 0) {
            this.h = 2;
            return 2;
        }
        long j2 = -1;
        File file = null;
        for (File file2 : a2) {
            try {
                long parseLong = Long.parseLong(file2.getName().split("-|\\.")[1]);
                if (parseLong > j2) {
                    file = file2;
                    j2 = parseLong;
                }
            } catch (Throwable unused) {
                if (file == null) {
                    file = file2;
                }
            }
        }
        if (file == null) {
            this.h = 2;
            return 2;
        }
        try {
            String b2 = new a(file).b();
            if (!TextUtils.isEmpty(b2) && !TextUtils.equals(str, b2)) {
                this.h = 1;
                return 1;
            }
        } catch (Throwable th) {
            y.e(th);
        }
        this.h = 0;
        return 0;
    }

    public void update(Map<String, Object> map, JSONArray jSONArray) {
        if (map == null) {
            return;
        }
        map.putAll(ac.getAllValues());
        JSONObject expandHeader = Header.createHeader(this.f2092g).expandHeader(map);
        if (Header.unavailableHeader(expandHeader)) {
            return;
        }
        com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
        bVar.setHeader(expandHeader);
        bVar.setPluginInfo(NpthBus.getCommonParams().getCommonParams());
        bVar.setFilters(NpthBus.getCallCenter().getTagMap());
        bVar.setMiniAppInfo(NpthBus.getMiniAppId(), NpthBus.getMiniAppVersion());
        long appStartTime = NpthBus.getAppStartTime();
        long currentTimeMillis = System.currentTimeMillis();
        a b2 = b();
        if (b2 == null) {
            a(appStartTime, currentTimeMillis, bVar.getJson(), jSONArray);
            return;
        }
        int a2 = a(b2.d(), bVar.getJson());
        if (a2 == 1) {
            a(b2.f2098b, currentTimeMillis, bVar.getJson(), jSONArray);
            com.bytedance.crash.util.m.deleteFile(b2.d);
        } else if (a2 == 2) {
            a(appStartTime, currentTimeMillis, bVar.getJson(), jSONArray);
        } else if (a2 == 3) {
            b2.a(currentTimeMillis);
        }
        a(this.d, currentTimeMillis);
    }

    private void a(long j2, long j3, JSONObject jSONObject, JSONArray jSONArray) {
        File file = new File(this.d, j2 + "-" + j3 + j);
        File file2 = new File(this.d, j2 + "-" + j3 + l);
        try {
            com.bytedance.crash.util.m.writeFile(file, jSONObject, false);
            com.bytedance.crash.util.m.writeFile(file2, jSONArray, false);
            this.i = new a(file);
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    private a b() {
        if (this.i == null) {
            a(this.d, j);
        }
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        try {
            return com.bytedance.crash.util.m.readFile(this.e.getAbsolutePath());
        } catch (Throwable unused) {
            return "0";
        }
    }

    public String getDeviceUuid(String str) {
        try {
            return com.bytedance.crash.util.m.readFile(this.f.getAbsolutePath());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        try {
            com.bytedance.crash.util.m.writeFile(this.e, str, false);
        } catch (Throwable unused) {
        }
    }

    public void setDeviceUuid(String str) {
        try {
            com.bytedance.crash.util.m.writeFile(this.f, str, false);
        } catch (Throwable unused) {
        }
    }

    private void a(File file, long j2) {
        try {
            ArrayList<a> a2 = a(file, "");
            if (a2.size() <= 16) {
                return;
            }
            for (int i = 0; i < a2.size() - 8; i++) {
                a2.get(i).e();
            }
        } catch (Throwable th) {
            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
        }
    }

    private ArrayList<a> a(File file, final String str) {
        File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.crash.runtime.q.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2.endsWith(str) && Pattern.compile("^\\d{1,13}-\\d{1,13}.*").matcher(str2).matches();
            }
        });
        ArrayList<a> arrayList = new ArrayList<>();
        if (listFiles == null) {
            return arrayList;
        }
        y.i("foundRuntimeContextFiles " + listFiles.length);
        a aVar = null;
        for (File file2 : listFiles) {
            try {
                a aVar2 = new a(file2);
                arrayList.add(aVar2);
                if (this.i == null) {
                    if (j.equals(str)) {
                        if (aVar != null && aVar2.f2099c < aVar.f2099c) {
                        }
                        aVar = aVar2;
                    }
                }
            } catch (Throwable th) {
                Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
            }
        }
        if (this.i == null && aVar != null) {
            this.i = aVar;
        }
        Collections.sort(arrayList, new Comparator<a>() { // from class: com.bytedance.crash.runtime.q.3
            @Override // java.util.Comparator
            public int compare(a aVar3, a aVar4) {
                return (int) (aVar3.f2099c - aVar4.f2099c);
            }
        });
        return arrayList;
    }

    private a a(File file, long j2, long j3) {
        Iterator<a> it = a(file, j).iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (j2 == next.f2098b) {
                if (aVar == null) {
                    aVar = next;
                }
                if (j3 >= next.f2099c) {
                    aVar = next;
                }
            } else if (aVar != null) {
                break;
            }
        }
        return aVar;
    }

    private a b(File file, long j2) {
        Iterator<a> it = a(file, l).iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (j2 >= next.f2098b && j2 <= next.f2099c) {
                return next;
            }
        }
        return null;
    }

    private a a(File file, long j2, String str) {
        Iterator<a> it = a(file, str).iterator();
        a aVar = null;
        while (it.hasNext()) {
            a next = it.next();
            if (j2 <= next.f2099c) {
                if (aVar != null) {
                    return aVar;
                }
                next.f2097a = next.f2099c;
                return next;
            }
            next.f2097a = next.f2099c;
            aVar = next;
        }
        return aVar;
    }

    private a c(File file, long j2) {
        return a(file, j2, j);
    }

    private a d(File file, long j2) {
        return a(file, j2, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RuntimeContext.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f2097a;

        /* renamed from: b, reason: collision with root package name */
        private final long f2098b;

        /* renamed from: c, reason: collision with root package name */
        private long f2099c;
        private final File d;
        private JSONObject e;

        private a(File file) {
            this.f2097a = 0L;
            this.d = file;
            String[] split = file.getName().split("-|\\.");
            this.f2098b = Long.parseLong(split[0]);
            this.f2099c = Long.parseLong(split[1]);
        }

        private String a() {
            return this.f2098b + "-" + this.f2099c + q.j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String b() {
            Object opt = c() != null ? c().opt("update_version_code") : null;
            if (opt == null) {
                return null;
            }
            return String.valueOf(opt);
        }

        private JSONObject c() {
            return d().optJSONObject("header");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject d() {
            if (this.e == null) {
                try {
                    this.e = new JSONObject(com.bytedance.crash.util.m.readFile(this.d.getAbsolutePath()));
                } catch (Throwable unused) {
                }
                if (this.e == null) {
                    this.e = new JSONObject();
                }
            }
            return this.e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.f2099c = j;
            this.d.renameTo(new File(this.d.getParent(), a()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            this.d.delete();
        }

        private boolean b(long j) {
            long j2 = this.f2098b;
            if (j2 <= j || j2 - j <= 604800000) {
                long j3 = this.f2099c;
                if ((j3 >= j || j - j3 <= 604800000) && (this.d.lastModified() >= j || j - this.d.lastModified() <= 604800000)) {
                    return false;
                }
            }
            return true;
        }
    }
}
