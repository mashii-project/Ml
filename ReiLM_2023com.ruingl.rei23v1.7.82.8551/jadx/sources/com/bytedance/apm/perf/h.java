package com.bytedance.apm.perf;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.util.ak;
import com.bytedance.apm.util.w;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StorageCollector.java */
/* loaded from: classes.dex */
public class h extends com.bytedance.apm.perf.a {

    /* renamed from: c, reason: collision with root package name */
    private static final String f962c = "MonitorStorage";
    private static final String d = "internal";
    private static final String e = "external";
    private static final long f = 1073741824;
    private static long m = 17179869184L;
    private static String o;
    private static String q;
    private ak<b> C;
    private ak<b> D;
    private ak<d> E;

    /* renamed from: g, reason: collision with root package name */
    private boolean f963g;
    private boolean h;
    private com.bytedance.apm.listener.e n;
    private String p;
    private String r;
    private long s;
    private long t;
    private long u;
    private long v;
    private boolean w;
    private List<a> x;
    private long i = 524288000;
    private long j = 524288000;
    private int k = 20;
    private long l = com.bytedance.common.utility.date.a.MONTH;
    private List<String> y = new ArrayList();
    private List<String> z = new ArrayList();
    private List<String> A = new ArrayList();
    private List<String> B = new ArrayList();

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return true;
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return 120000L;
    }

    public h() {
        this.f943a = "disk";
    }

    public void setStorageCheckListener(com.bytedance.apm.listener.e eVar) {
        this.n = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void a(JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("dump_switch", true);
        this.h = optBoolean;
        if (optBoolean) {
            long currentTimeMillis = System.currentTimeMillis() - com.bytedance.apm.internal.c.getInstance().getLong(com.bytedance.apm.constant.i.DISK_SP_KEY_CHECK_TIME);
            if (currentTimeMillis < 86400000 && currentTimeMillis > 0) {
                this.f963g = true;
            }
            if (jSONObject.optInt("dump_threshold") > 0) {
                this.i = jSONObject.optInt("dump_threshold") * 1024 * 1024;
            }
            if (jSONObject.optInt("abnormal_folder_size") > 0) {
                this.j = jSONObject.optInt("abnormal_folder_size") * 1024 * 1024;
            }
            if (jSONObject.optInt("dump_top_count") > 0) {
                this.k = jSONObject.optInt("dump_top_count");
            }
            if (jSONObject.optInt("outdated_days") > 0) {
                this.l = jSONObject.optInt("outdated_days") * 86400000;
            }
            this.y = w.parseMapList(jSONObject, "disk_customed_paths");
            this.z = w.parseList(jSONObject, "ignored_relative_paths");
        }
        if (jSONObject.optBoolean("enable_collect_apm6", false)) {
            this.f963g = true;
        }
    }

    private void i() {
        if (o != null) {
            return;
        }
        Context context = com.bytedance.apm.c.getContext();
        try {
            context.getPackageName();
            o = context.getFilesDir().getParent();
            this.p = context.getCacheDir().getAbsolutePath();
            q = context.getExternalFilesDir(null).getParentFile().getAbsolutePath();
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                this.r = externalCacheDir.getAbsolutePath();
            }
            List<String> list = this.z;
            if (list != null) {
                for (String str : list) {
                    if (str.contains(d)) {
                        this.A.add(str.replace(d, o));
                    } else if (str.contains(e)) {
                        this.A.add(str.replace(e, q));
                    }
                }
            }
            List<String> list2 = this.y;
            if (list2 != null) {
                for (String str2 : list2) {
                    if (str2.contains(d)) {
                        this.B.add(str2.replace(d, o));
                    } else if (str2.contains(e)) {
                        this.B.add(str2.replace(e, q));
                    }
                }
            }
        } catch (Exception unused) {
            this.w = true;
        }
    }

    @Override // com.bytedance.apm.perf.a
    public void onStart() {
        boolean f2 = f();
        if (this.f963g || !f2) {
            return;
        }
        i();
        if (this.w) {
            this.f963g = true;
            return;
        }
        if (this.h) {
            k();
        } else {
            j();
        }
        this.f963g = true;
        stop();
        destroy();
    }

    private void j() {
        try {
            a(com.bytedance.apm.util.d.getUsedStorageSize(com.bytedance.apm.c.getContext()), com.bytedance.apm.util.d.getUsedCacheSize(com.bytedance.apm.c.getContext()), com.bytedance.apm.util.d.getDiskTotalSize(), Environment.getDataDirectory().getFreeSpace());
        } catch (Exception unused) {
        }
    }

    private void k() {
        try {
            checkExceptionDisk();
            a(this.s + this.t, this.u + this.v, Environment.getDataDirectory().getTotalSpace() + Environment.getRootDirectory().getTotalSpace(), Environment.getDataDirectory().getFreeSpace());
            com.bytedance.apm.internal.c.getInstance().saveAsync(com.bytedance.apm.constant.i.DISK_SP_KEY_CHECK_TIME, System.currentTimeMillis());
        } catch (Throwable unused) {
        }
    }

    private void a(long j, long j2, long j3, long j4) {
        try {
            if (com.bytedance.apm.c.isDebugMode()) {
                com.bytedance.apm.logging.e.i(com.bytedance.apm.logging.b.TAG_PERF, "disk: data: " + j + " , cache: " + j2 + " , total: " + j3 + " , free: " + j4);
            }
            long j5 = m;
            long j6 = j > j5 ? j5 : j;
            if (j2 <= j5) {
                j5 = j2;
            }
            JSONObject jSONObject = new JSONObject();
            if (j > 0) {
                jSONObject.put("data", j6);
            }
            if (j2 > 0) {
                jSONObject.put("cache", j5);
            }
            if (j3 > 0) {
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_TOTAL, a(j3));
            }
            if (j4 > 0) {
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_ROM_FREE, a(j4));
            }
            JSONObject jSONObject2 = new JSONObject();
            if (this.h && j6 > this.i) {
                if (this.C != null) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<b> it = this.C.sortedList().iterator();
                    while (it.hasNext()) {
                        JSONObject json = it.next().toJSON();
                        if (json != null) {
                            jSONArray.put(json);
                        }
                    }
                    jSONObject2.put(com.bytedance.apm.constant.i.PERF_DISK_TOP_USAGE, jSONArray);
                }
                if (this.D != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<b> it2 = this.D.sortedList().iterator();
                    while (it2.hasNext()) {
                        JSONObject json2 = it2.next().toJSON();
                        if (json2 != null) {
                            jSONArray2.put(json2);
                        }
                    }
                    jSONObject2.put(com.bytedance.apm.constant.i.PERF_DISK_EXCEPTION_FOLDERS, jSONArray2);
                }
                if (this.E != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator<d> it3 = this.E.sortedList().iterator();
                    while (it3.hasNext()) {
                        JSONObject json3 = it3.next().toJSON();
                        if (json3 != null) {
                            jSONArray3.put(json3);
                        }
                    }
                    jSONObject2.put(com.bytedance.apm.constant.i.PERF_DISK_OUTDATED_FILES, jSONArray3);
                }
                List<a> list = this.x;
                if (list != null && !list.isEmpty()) {
                    BigDecimal bigDecimal = new BigDecimal(j6);
                    JSONArray jSONArray4 = new JSONArray();
                    for (a aVar : this.x) {
                        if (a(aVar)) {
                            aVar.sizeRate = 0.0f;
                        } else {
                            aVar.sizeRate = a(aVar.size, bigDecimal);
                        }
                        List<a> list2 = aVar.nextDisk;
                        if (list2 != null && list2.size() > 0) {
                            for (a aVar2 : list2) {
                                if (a(aVar2)) {
                                    aVar2.sizeRate = 0.0f;
                                } else {
                                    aVar2.sizeRate = a(aVar2.size, bigDecimal);
                                }
                            }
                        }
                        jSONArray4.put(aVar.toJson());
                    }
                    jSONObject2.put(com.bytedance.apm.constant.i.PERF_DISK_DISK_INFO, jSONArray4);
                }
                if (this.n != null) {
                    final List<String> a2 = a(this.C);
                    final List<String> a3 = a(this.D);
                    final List<String> a4 = a(this.E);
                    final long j7 = j6;
                    com.bytedance.apm.thread.b.getInstance().submitTask(new Runnable() { // from class: com.bytedance.apm.perf.h.1
                        @Override // java.lang.Runnable
                        public void run() {
                            h.this.n.onDetectException(h.this.i, j7, a2, a3, a4);
                        }
                    });
                }
                this.C = null;
                this.D = null;
                this.E = null;
                this.x = null;
            }
            a(new com.bytedance.apm.data.type.f("disk", p.PERF_DISK_SAMPLE_METRIC, false, jSONObject, null, jSONObject2));
        } catch (Exception unused) {
        }
    }

    private float a(long j, BigDecimal bigDecimal) {
        return (float) new BigDecimal(j).divide(bigDecimal, 4, 4).doubleValue();
    }

    private static List<String> a(ak<? extends b> akVar) {
        if (akVar == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<? extends b> it = akVar.sortedList().iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().f967a);
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v2 */
    public void checkExceptionDisk() {
        List<a> list;
        int i;
        String[] strArr;
        int i2 = 2;
        ?? r11 = 1;
        String[] strArr2 = {o, q};
        this.x = new ArrayList();
        int i3 = 0;
        while (i3 < i2) {
            String str = strArr2[i3];
            a(new File(str), (int) r11, (boolean) r11, this.x);
            File file = new File(str);
            c cVar = new c();
            cVar.f970b = str;
            cVar.parent = new c();
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                cVar.f971c = listFiles.length;
                LinkedList linkedList = new LinkedList();
                linkedList.offer(cVar);
                while (!linkedList.isEmpty()) {
                    int size = linkedList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        c cVar2 = (c) linkedList.poll();
                        if (cVar2 == null) {
                            i = i4;
                            strArr = strArr2;
                        } else {
                            String str2 = cVar2.f970b;
                            File file2 = new File(str2);
                            if (!file2.exists() || this.A.contains(str2)) {
                                i = i4;
                                strArr = strArr2;
                                c.b(cVar2.parent);
                            } else {
                                strArr = strArr2;
                                if (file2.isFile()) {
                                    long length = file2.length();
                                    if (length > 0) {
                                        a(str2, length);
                                    }
                                    if (cVar2.parent != null) {
                                        cVar2.parent.appendChildInfo(length);
                                        if (!cVar2.parent.e) {
                                            long b2 = b(file2.lastModified());
                                            if (b2 > 0) {
                                                i = i4;
                                                a(str2, length, 0, b2);
                                            }
                                        }
                                    }
                                    i = i4;
                                } else {
                                    i = i4;
                                    File[] listFiles2 = file2.listFiles();
                                    if (listFiles2 == null || listFiles2.length == 0) {
                                        cVar2.parent.appendChildInfo(0L);
                                    } else {
                                        cVar2.f971c = listFiles2.length;
                                        for (File file3 : listFiles2) {
                                            c cVar3 = new c();
                                            cVar3.parent = cVar2;
                                            cVar3.f970b = file3.getAbsolutePath();
                                            if (file3.isDirectory() && !cVar2.e) {
                                                long b3 = b(file3.lastModified());
                                                if (b3 > 0) {
                                                    cVar3.e = true;
                                                    cVar3.f = b3;
                                                }
                                            }
                                            linkedList.offer(cVar3);
                                        }
                                    }
                                }
                            }
                        }
                        i4 = i + 1;
                        strArr2 = strArr;
                    }
                }
            }
            i3++;
            strArr2 = strArr2;
            i2 = 2;
            r11 = 1;
        }
        List<String> list2 = this.B;
        if (list2 != null && list2.size() > 0) {
            Iterator<String> it = this.B.iterator();
            while (it.hasNext()) {
                a(new File(it.next()), 1, false, this.x);
            }
        }
        for (a aVar : this.x) {
            if ("normal".equals(aVar.reportType) && (list = aVar.nextDisk) != null && !list.isEmpty()) {
                Iterator<a> it2 = list.iterator();
                while (it2.hasNext()) {
                    aVar.size += it2.next().size;
                }
            }
        }
    }

    private void a(File file, int i, boolean z, List<a> list) {
        if (i > 2 || file == null || !file.exists() || this.A.contains(file.getAbsolutePath())) {
            return;
        }
        if (!file.isDirectory()) {
            a aVar = new a();
            aVar.isFolder = false;
            aVar.path = file.getAbsolutePath();
            aVar.size = file.length();
            if (!z) {
                aVar.reportType = "custom";
            }
            list.add(aVar);
            return;
        }
        if (z) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                return;
            }
            for (File file2 : listFiles) {
                if (file2 != null && file2.exists() && !this.A.contains(file2.getAbsolutePath())) {
                    a aVar2 = new a();
                    aVar2.isFolder = file2.isDirectory();
                    aVar2.path = file2.getAbsolutePath();
                    if (file2.isDirectory()) {
                        ArrayList arrayList = new ArrayList();
                        aVar2.nextDisk = arrayList;
                        if (i == 2) {
                            aVar2.size = a(file2);
                        }
                        a(file2, i + 1, z, arrayList);
                        list.add(aVar2);
                    } else {
                        aVar2.size = file2.length();
                        list.add(aVar2);
                    }
                }
            }
            return;
        }
        a aVar3 = new a();
        aVar3.isFolder = true;
        aVar3.reportType = "custom";
        aVar3.path = file.getAbsolutePath();
        aVar3.size = a(file);
        list.add(aVar3);
    }

    private long a(long j) {
        return j / f;
    }

    private long a(File file) {
        File[] listFiles;
        long length;
        long j = 0;
        try {
            listFiles = file.listFiles();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (listFiles != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    length = a(file2);
                } else {
                    length = file2.length();
                }
                j += length;
            }
            return j;
        }
        return 0L;
    }

    private long b(long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis < this.l || currentTimeMillis >= 62899200000L) {
            return 0L;
        }
        return currentTimeMillis;
    }

    private void a(String str, long j) {
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(f962c, "appendExceptionFileQueue: path: " + str + ", size: " + j);
        }
        if (j > m) {
            return;
        }
        if (this.C == null) {
            this.C = new ak<>(this.k);
        }
        this.C.add(new b(str, j, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j, int i, int i2) {
        if (com.bytedance.apm.c.isDebugMode()) {
            Log.d(f962c, "appendExceptionFolderQueue: path: " + str + ":  size: " + j + " , accumulateNum: " + i + " , num: " + i2);
        }
        if (j > m) {
            return;
        }
        if (this.D == null) {
            this.D = new ak<>(this.k);
        }
        this.D.add(new b(str, j, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j, int i, long j2) {
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.d(f962c, "appendutdatedFileQueue: path: " + str + ", size: " + j);
        }
        if (j < 102400 || j > m) {
            return;
        }
        if (this.E == null) {
            this.E = new ak<>(this.k);
        }
        this.E.add(new d(str, j, i, j2));
    }

    private boolean a(a aVar) {
        Iterator<String> it = this.A.iterator();
        while (it.hasNext()) {
            if (aVar.path.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StorageCollector.java */
    /* loaded from: classes.dex */
    public static class b implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        private String f967a;

        /* renamed from: b, reason: collision with root package name */
        private int f968b;
        public long size;

        public b() {
        }

        public b(String str, long j, int i) {
            this.f967a = str;
            this.size = j;
            this.f968b = i;
        }

        public JSONObject toJSON() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", a());
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_SIZE, this.size);
                int i = this.f968b;
                if (i > 0) {
                    jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_NUM, i);
                }
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            long j = this.size;
            long j2 = ((b) obj).size;
            if (j == j2) {
                return 0;
            }
            return j > j2 ? 1 : -1;
        }

        private String a() {
            String str = this.f967a;
            if (str.contains(h.o)) {
                return str.replace(h.o, h.d);
            }
            return str.contains(h.q) ? str.replace(h.q, h.e) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StorageCollector.java */
    /* loaded from: classes.dex */
    public static class d extends b {

        /* renamed from: a, reason: collision with root package name */
        private String f973a;

        /* renamed from: b, reason: collision with root package name */
        private int f974b;

        /* renamed from: c, reason: collision with root package name */
        private long f975c;
        public long size;

        public d(String str, long j, int i, long j2) {
            this.f973a = str;
            this.size = j;
            this.f974b = i;
            this.f975c = j2;
        }

        @Override // com.bytedance.apm.perf.h.b
        public JSONObject toJSON() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", a());
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_SIZE, this.size);
                int i = this.f974b;
                if (i > 0) {
                    jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_NUM, i);
                }
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_OUTDATE_INTERVAL, this.f975c);
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.bytedance.apm.perf.h.b, java.lang.Comparable
        public int compareTo(Object obj) {
            long j = this.f975c;
            long j2 = ((d) obj).f975c;
            if (j == j2) {
                return 0;
            }
            return j > j2 ? 1 : -1;
        }

        private String a() {
            String str = this.f973a;
            if (str.contains(h.o)) {
                return str.replace(h.o, h.d);
            }
            return str.contains(h.q) ? str.replace(h.q, h.e) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StorageCollector.java */
    /* loaded from: classes.dex */
    public static class a {
        public static final String TYPE_CUSTOMED = "custom";
        public static final String TYPE_NORMAL = "normal";
        public boolean isFolder;
        public List<a> nextDisk;
        public String path;
        public String reportType;
        public long size;
        public float sizeRate;

        private a() {
            this.reportType = "normal";
            this.nextDisk = new ArrayList();
        }

        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("path", a());
                jSONObject.put(com.bytedance.apm.constant.i.PERF_DISK_FILE_SIZE, this.size);
                jSONObject.put("size_rate", this.sizeRate);
                jSONObject.put("is_folder", this.isFolder);
                jSONObject.put("report_type", this.reportType);
                if (!this.nextDisk.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<a> it = this.nextDisk.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().toJson());
                    }
                    jSONObject.put("next_disk", jSONArray);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        private String a() {
            String str = this.path;
            if (str.contains(h.o)) {
                return str.replace(h.o, h.d);
            }
            return str.contains(h.q) ? str.replace(h.q, h.e) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StorageCollector.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: b, reason: collision with root package name */
        private String f970b;

        /* renamed from: c, reason: collision with root package name */
        private int f971c;
        private int d;
        private boolean e;
        private long f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f972g;
        public c parent;
        public long size;

        private c() {
        }

        static /* synthetic */ int b(c cVar) {
            int i = cVar.f971c;
            cVar.f971c = i - 1;
            return i;
        }

        private boolean a() {
            return this.d == this.f971c;
        }

        public void appendChildInfo(long j) {
            this.size += j;
            this.d++;
            if (this.parent == null || !a()) {
                return;
            }
            if (this.f972g) {
                this.parent.f972g = true;
            }
            if (this.size >= h.this.j && !this.f972g) {
                h.this.a(this.f970b, this.size, this.d, this.f971c);
                this.parent.f972g = true;
            }
            this.parent.appendChildInfo(this.size);
            if (this.e) {
                h.this.a(this.f970b, this.size, this.f971c, this.f);
            }
            b();
        }

        private void b() {
            if (!TextUtils.equals(this.f970b, h.o)) {
                if (!TextUtils.equals(this.f970b, h.q)) {
                    if (!TextUtils.equals(this.f970b, h.this.p)) {
                        if (TextUtils.equals(this.f970b, h.this.r)) {
                            h.this.v = this.size;
                            return;
                        }
                        return;
                    }
                    h.this.u = this.size;
                    return;
                }
                h.this.t = this.size;
                return;
            }
            h.this.s = this.size;
        }
    }
}
