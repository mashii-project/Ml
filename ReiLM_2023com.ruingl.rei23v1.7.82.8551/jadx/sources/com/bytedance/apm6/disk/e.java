package com.bytedance.apm6.disk;

import android.app.Application;
import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.apm.constant.i;
import com.bytedance.apm.util.ak;
import com.bytedance.apm6.util.g;
import java.io.File;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DiskStatistics.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final long f1440a = 1024;

    /* renamed from: b, reason: collision with root package name */
    private static final String f1441b = "name";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1442c = "size";
    private static final String d = "num";
    private static final long e = 17179869184L;
    private static final long f = 102400;

    /* renamed from: g, reason: collision with root package name */
    private static final long f1443g = 1000;
    private static e h = new e();
    private static final String n = "internal";
    private static final String o = "external";
    private static final String p = "/Android/data/";
    private String i;
    private String j;
    private String k;
    private String l;
    private List<String> q;
    private List<String> r;
    private boolean s;
    private com.bytedance.apm6.disk.config.a t;
    private com.bytedance.apm.listener.e y;
    private volatile boolean m = false;
    private long u = 0;
    private long v = 0;
    private long w = 0;
    private long x = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(long j) {
        return j < 0 || j > e;
    }

    boolean a(long j) {
        return j >= 104857600 && j <= e;
    }

    private e() {
    }

    public static e getInstance() {
        return h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.apm6.disk.d a(com.bytedance.apm6.disk.config.a aVar) {
        if (aVar == null || this.m) {
            return null;
        }
        this.t = aVar;
        e();
        this.q = b(aVar.getIgnoredRelativePaths());
        this.r = b(aVar.getCustomRelativePaths());
        return a();
    }

    public void setListener(com.bytedance.apm.listener.e eVar) {
        this.y = eVar;
    }

    private com.bytedance.apm6.disk.d a() {
        ArrayList arrayList = new ArrayList();
        a(new File(this.i), arrayList);
        a(new File(this.k), arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (a aVar : arrayList) {
            boolean z = true;
            Iterator<a> it = aVar.nextDisk.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().isFolder) {
                    z = false;
                    break;
                }
            }
            if (z) {
                arrayList2.remove(aVar);
            }
        }
        arrayList.removeAll(arrayList2);
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            Iterator<a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "diskInfoNodes:" + it2.next().toJson());
            }
        }
        ak<b> akVar = new ak<>(this.t.getReportMaxTopCount());
        ak<b> akVar2 = new ak<>(this.t.getReportExceptionDirMaxCount());
        ak<b> akVar3 = new ak<>(this.t.getReportMaxOutdatedCount());
        List<String> arrayList3 = new ArrayList<>();
        arrayList3.add(this.i);
        arrayList3.add(this.j);
        a(a(this.i, akVar, akVar2, akVar3, arrayList3));
        arrayList3.clear();
        arrayList3.add(this.l);
        arrayList3.add(this.k);
        a(a(this.k, akVar, akVar2, akVar3, arrayList3));
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            Iterator<b> it3 = akVar.sortedList().iterator();
            while (it3.hasNext()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "fileListTopK:" + it3.next().toJSON());
            }
            Iterator<b> it4 = akVar2.sortedList().iterator();
            while (it4.hasNext()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "dirListTopK:" + it4.next().toJSON());
            }
            Iterator<b> it5 = akVar3.sortedList().iterator();
            while (it5.hasNext()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "outdatedListTopK:" + it5.next().toJSON());
            }
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "insideDataSize:" + this.u + " outsideDataSize:" + this.v + " insideCacheSize:" + this.w + " outsideCacheSize:" + this.x);
        }
        c(arrayList);
        return a(akVar, akVar2, akVar3, arrayList);
    }

    private void a(List<c> list) {
        if (g.isEmpty(list)) {
            return;
        }
        for (c cVar : list) {
            if (TextUtils.equals(cVar.f1449b, this.i)) {
                this.u = cVar.size;
            } else if (TextUtils.equals(cVar.f1449b, this.k)) {
                this.v = cVar.size;
            } else if (TextUtils.equals(cVar.f1449b, this.j)) {
                this.w = cVar.size;
            } else if (TextUtils.equals(cVar.f1449b, this.l)) {
                this.x = cVar.size;
            }
        }
    }

    private com.bytedance.apm6.disk.d a(ak<b> akVar, ak<b> akVar2, ak<b> akVar3, List<a> list) {
        try {
            long j = this.u + this.v;
            long j2 = this.w + this.x;
            long totalSpace = Environment.getDataDirectory().getTotalSpace() + Environment.getRootDirectory().getTotalSpace();
            long freeSpace = Environment.getDataDirectory().getFreeSpace();
            long j3 = j > e ? 17179869184L : j;
            if (j2 > e) {
                j2 = 17179869184L;
            }
            if (j3 < 0) {
                return null;
            }
            if (this.y != null) {
                this.y.onDetectException(this.t.getDiskThresholdBytes(), j3, b(akVar), b(akVar2), b(akVar3));
            }
            Pair<Long, Long> b2 = b();
            long c2 = c();
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.disk.b.TAG, "appUsage:" + c2);
            }
            return new com.bytedance.apm6.disk.d(j, j2, totalSpace, freeSpace, c2, ((Long) b2.first).longValue(), ((Long) b2.second).longValue(), a(c2, new BigDecimal(totalSpace)), a(akVar), a(akVar2), a(akVar3), a(list, j3));
        } catch (Throwable th) {
            Log.e(com.bytedance.apm6.disk.b.TAG, "error", th);
            return null;
        }
    }

    private Pair<Long, Long> b() {
        try {
            long j = 0;
            if (Build.VERSION.SDK_INT >= 26) {
                StorageStatsManager storageStatsManager = (StorageStatsManager) com.bytedance.apm6.foundation.context.a.getContext().getSystemService("storagestats");
                StorageManager storageManager = (StorageManager) com.bytedance.apm6.foundation.context.a.getContext().getSystemService(com.bytedance.crash.entity.b.STORAGE);
                Iterator<StorageVolume> it = storageManager.getStorageVolumes().iterator();
                long j2 = 0;
                while (it.hasNext()) {
                    String uuid = it.next().getUuid();
                    UUID fromString = uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
                    j += storageStatsManager.getTotalBytes(fromString);
                    j2 += storageManager.getAllocatableBytes(fromString);
                }
                return new Pair<>(Long.valueOf(((j / 1000) / 1000) * 1024 * 1024), Long.valueOf(((j2 / 1000) / 1000) * 1024 * 1024));
            }
            if (Build.VERSION.SDK_INT >= 24) {
                List<StorageVolume> storageVolumes = ((StorageManager) com.bytedance.apm6.foundation.context.a.getContext().getSystemService(com.bytedance.crash.entity.b.STORAGE)).getStorageVolumes();
                if (g.isEmpty(storageVolumes)) {
                    return null;
                }
                long j3 = 0;
                for (StorageVolume storageVolume : storageVolumes) {
                    File file = (File) a(storageVolume.getClass(), "getPathFile", new Class[0]).invoke(storageVolume, new Object[0]);
                    j += file.getTotalSpace();
                    j3 += file.getFreeSpace();
                }
                return new Pair<>(Long.valueOf(((j / 1000) / 1000) * 1024 * 1024), Long.valueOf(((j3 / 1000) / 1000) * 1024 * 1024));
            }
            StorageManager storageManager2 = (StorageManager) com.bytedance.apm6.foundation.context.a.getContext().getSystemService(com.bytedance.crash.entity.b.STORAGE);
            long j4 = 0;
            for (Object obj : (List) a(storageManager2.getClass(), "getVolumes", new Class[0]).invoke(storageManager2, new Object[0])) {
                File file2 = (File) a(obj.getClass(), "getPathFile", new Class[0]).invoke(obj, new Object[0]);
                j4 += file2.getFreeSpace();
                j += file2.getFreeSpace();
            }
            return new Pair<>(Long.valueOf(j), Long.valueOf(j4));
        } catch (Throwable unused) {
            return new Pair<>(Long.valueOf(com.bytedance.apm6.util.d.getTotalStorageSize(Environment.getDataDirectory().getPath()) + com.bytedance.apm6.util.d.getTotalStorageSize(Environment.getRootDirectory().getPath())), Long.valueOf(com.bytedance.apm6.util.d.getAvailableStorage(Environment.getDataDirectory().getPath())));
        }
    }

    private static Method a(Class cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, str, clsArr);
            method.setAccessible(true);
            return method;
        } catch (Exception unused) {
            return null;
        }
    }

    private long c() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Application context = com.bytedance.apm6.foundation.context.a.getContext();
                String packageName = context.getPackageName();
                StorageStats queryStatsForUid = ((StorageStatsManager) context.getSystemService("storagestats")).queryStatsForUid(((StorageManager) context.getSystemService(com.bytedance.crash.entity.b.STORAGE)).getUuidForPath(new File(context.getDataDir().getParent(), packageName)), context.getPackageManager().getApplicationInfo(packageName, 128).uid);
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    Log.e(com.bytedance.apm6.disk.b.TAG, "storageStats.getAppBytes():" + queryStatsForUid.getAppBytes());
                }
                return queryStatsForUid.getAppBytes();
            } catch (Throwable unused) {
            }
        }
        try {
            long b2 = b(new File(com.bytedance.apm6.foundation.context.a.getContext().getPackageManager().getApplicationInfo(com.bytedance.apm6.foundation.context.a.getContext().getPackageName(), 0).sourceDir).getParentFile());
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                Log.e(com.bytedance.apm6.disk.b.TAG, "storageStats.getAppBytes():" + (d() + b2 + this.u + this.v));
            }
            return b2 + d() + this.u + this.v;
        } catch (Exception unused2) {
            return 0L;
        }
    }

    private long d() {
        long j = 0;
        if (Build.VERSION.SDK_INT >= 21) {
            for (File file : com.bytedance.apm6.foundation.context.a.getContext().getApplicationContext().getExternalMediaDirs()) {
                j += b(file);
            }
        }
        return j;
    }

    private JSONArray a(List<a> list, long j) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        BigDecimal bigDecimal = new BigDecimal(j);
        JSONArray jSONArray = new JSONArray();
        for (a aVar : list) {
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
            jSONArray.put(aVar.toJson());
        }
        return jSONArray;
    }

    private float a(long j, BigDecimal bigDecimal) {
        return (float) new BigDecimal(j).divide(bigDecimal, 4, 4).doubleValue();
    }

    private boolean a(a aVar) {
        Iterator<String> it = this.q.iterator();
        while (it.hasNext()) {
            if (aVar.path.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (g.isEmpty(list)) {
            return arrayList;
        }
        for (String str : list) {
            if (str.contains(n)) {
                arrayList.add(str.replace(n, this.i));
            } else if (str.contains(o)) {
                arrayList.add(str.replace(o, this.k));
            }
        }
        return arrayList;
    }

    private static List<String> b(ak<? extends b> akVar) {
        if (akVar == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<? extends b> it = akVar.sortedList().iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().f1446b);
        }
        return linkedList;
    }

    JSONArray a(ak<b> akVar) {
        JSONArray jSONArray = new JSONArray();
        Iterator<b> it = akVar.sortedList().iterator();
        while (it.hasNext()) {
            JSONObject json = it.next().toJSON();
            if (json != null) {
                jSONArray.put(json);
            }
        }
        return jSONArray;
    }

    private List<c> a(String str, ak<b> akVar, ak<b> akVar2, ak<b> akVar3, List<String> list) {
        List<String> list2;
        ArrayList arrayList;
        LinkedList linkedList;
        int i;
        int i2;
        int i3;
        File file;
        ArrayList arrayList2;
        String str2;
        List<String> list3 = list;
        ArrayList arrayList3 = new ArrayList();
        File file2 = new File(str);
        c cVar = new c();
        cVar.f1449b = str;
        cVar.parent = new c();
        File[] listFiles = file2.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return null;
        }
        if (list3.contains(file2.getAbsolutePath())) {
            arrayList3.add(cVar);
            list3.remove(file2.getAbsolutePath());
        }
        cVar.f1450c = listFiles.length;
        LinkedList linkedList2 = new LinkedList();
        linkedList2.offer(cVar);
        while (!linkedList2.isEmpty()) {
            int size = linkedList2.size();
            int i4 = 0;
            while (i4 < size) {
                c cVar2 = (c) linkedList2.poll();
                if (cVar2 == null) {
                    list2 = list3;
                    arrayList = arrayList3;
                    linkedList = linkedList2;
                    i = size;
                    i2 = i4;
                } else {
                    String str3 = cVar2.f1449b;
                    File file3 = new File(str3);
                    if (!file3.exists() || a(file3)) {
                        list2 = list3;
                        arrayList = arrayList3;
                        linkedList = linkedList2;
                        i = size;
                        i2 = i4;
                        c.b(cVar2.parent);
                    } else if (file3.isFile()) {
                        LinkedList linkedList3 = linkedList2;
                        long length = file3.length();
                        if (b(length)) {
                            file = file3;
                            arrayList2 = arrayList3;
                            str2 = str3;
                        } else {
                            arrayList2 = arrayList3;
                            file = file3;
                            str2 = str3;
                            akVar.add(new b(str3, length, 1));
                        }
                        if (cVar2.parent == null) {
                            linkedList = linkedList3;
                            list2 = list;
                            i2 = i4;
                        } else {
                            cVar2.parent.appendChildInfo(length, akVar3, akVar2);
                            if (!cVar2.parent.e) {
                                long c2 = c(file.lastModified());
                                if (c2 > 0 && a(length)) {
                                    String str4 = str2;
                                    i2 = i4;
                                    akVar3.add(new d(str4, size, 0, c2));
                                    linkedList = linkedList3;
                                    list2 = list;
                                }
                            }
                            i2 = i4;
                            linkedList = linkedList3;
                            list2 = list;
                        }
                        i = size;
                        arrayList = arrayList2;
                    } else {
                        ArrayList arrayList4 = arrayList3;
                        LinkedList linkedList4 = linkedList2;
                        i2 = i4;
                        list2 = list;
                        if (list2.contains(file3.getAbsolutePath())) {
                            arrayList = arrayList4;
                            arrayList.add(cVar2);
                            list2.remove(file3.getAbsolutePath());
                        } else {
                            arrayList = arrayList4;
                        }
                        File[] listFiles2 = file3.listFiles();
                        if (listFiles2 == null || listFiles2.length == 0) {
                            linkedList = linkedList4;
                            i = size;
                            cVar2.parent.appendChildInfo(0L, akVar3, akVar2);
                        } else {
                            cVar2.f1450c = listFiles2.length;
                            int length2 = listFiles2.length;
                            int i5 = 0;
                            while (i5 < length2) {
                                File file4 = listFiles2[i5];
                                c cVar3 = new c();
                                cVar3.parent = cVar2;
                                cVar3.f1449b = file4.getAbsolutePath();
                                if (!file4.isDirectory() || cVar2.e) {
                                    i3 = size;
                                } else {
                                    i3 = size;
                                    long c3 = c(file4.lastModified());
                                    if (c3 > 0) {
                                        cVar3.e = true;
                                        cVar3.f = c3;
                                    }
                                }
                                LinkedList linkedList5 = linkedList4;
                                linkedList5.offer(cVar3);
                                i5++;
                                linkedList4 = linkedList5;
                                size = i3;
                            }
                            linkedList = linkedList4;
                            i = size;
                        }
                    }
                }
                i4 = i2 + 1;
                arrayList3 = arrayList;
                linkedList2 = linkedList;
                size = i;
                list3 = list2;
            }
        }
        return arrayList3;
    }

    private void c(List<a> list) {
        if (g.isEmpty(this.r)) {
            return;
        }
        Iterator<String> it = this.r.iterator();
        while (it.hasNext()) {
            c(new File(it.next()), list);
        }
    }

    private void e() {
        if (this.s) {
            return;
        }
        this.s = true;
        Application context = com.bytedance.apm6.foundation.context.a.getContext();
        try {
            context.getPackageName();
            this.i = context.getFilesDir().getParent();
            this.j = context.getCacheDir().getAbsolutePath();
            this.k = a(context);
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                this.l = externalCacheDir.getAbsolutePath();
            }
        } catch (Exception unused) {
            this.m = true;
        }
    }

    private String a(Context context) {
        try {
            return context.getExternalFilesDir(null).getParentFile().getAbsolutePath();
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(File file, List<a> list) {
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (File file2 : listFiles) {
            b(file2, list);
        }
    }

    private long b(File file, List<a> list) {
        long j = 0;
        if (file != null && file.exists() && !a(file)) {
            if (file.isFile()) {
                long length = file.length();
                if (length < this.t.getFileThresholdBytes()) {
                    return length;
                }
                a aVar = new a();
                aVar.isFolder = false;
                aVar.path = file.getAbsolutePath();
                aVar.size = length;
                list.add(aVar);
                return length;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length != 0) {
                a aVar2 = new a();
                aVar2.isFolder = file.isDirectory();
                aVar2.path = file.getAbsolutePath();
                ArrayList arrayList = new ArrayList();
                aVar2.nextDisk = arrayList;
                list.add(aVar2);
                for (File file2 : listFiles) {
                    if (file2 != null && file2.exists() && !a(file2)) {
                        j += b(file2, arrayList);
                    }
                }
                aVar2.size = j;
            }
        }
        return j;
    }

    private void c(File file, List<a> list) {
        if (file == null || !file.exists() || a(file)) {
            return;
        }
        if (file.isFile()) {
            long length = file.length();
            a aVar = new a();
            aVar.isFolder = false;
            aVar.path = file.getAbsolutePath();
            aVar.size = length;
            aVar.reportType = "custom";
            list.add(aVar);
            return;
        }
        a aVar2 = new a();
        aVar2.isFolder = true;
        aVar2.reportType = "custom";
        aVar2.path = file.getAbsolutePath();
        aVar2.size = b(file);
        list.add(aVar2);
    }

    private boolean a(File file) {
        if (g.isEmpty(this.q)) {
            return false;
        }
        return this.q.contains(file.getAbsolutePath());
    }

    private long c(long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis < this.t.getOutdatedIntervalMs() || currentTimeMillis >= 62899200000L) {
            return 0L;
        }
        return currentTimeMillis;
    }

    private long b(File file) {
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
                    length = b(file2);
                } else {
                    length = file2.length();
                }
                j += length;
            }
            return j;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskStatistics.java */
    /* loaded from: classes.dex */
    public class a {
        public static final String TYPE_CUSTOM = "custom";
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
                jSONObject.put("size", this.size);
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
            if (str.contains(e.this.i)) {
                return str.replace(e.this.i, e.n);
            }
            return str.contains(e.this.k) ? str.replace(e.this.k, e.o) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskStatistics.java */
    /* loaded from: classes.dex */
    public class b implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        private String f1446b;

        /* renamed from: c, reason: collision with root package name */
        private int f1447c;
        public long size;

        public b() {
        }

        public b(String str, long j, int i) {
            this.f1446b = str;
            this.size = j;
            this.f1447c = i;
        }

        public JSONObject toJSON() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", a());
                jSONObject.put("size", this.size);
                int i = this.f1447c;
                if (i > 0) {
                    jSONObject.put("num", i);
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
            String str = this.f1446b;
            if (str.contains(e.this.i)) {
                return str.replace(e.this.i, e.n);
            }
            return str.contains(e.this.k) ? str.replace(e.this.k, e.o) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskStatistics.java */
    /* loaded from: classes.dex */
    public class d extends b {

        /* renamed from: c, reason: collision with root package name */
        private final String f1453c;
        private int d;
        private long e;
        public long size;

        public d(String str, long j, int i, long j2) {
            super();
            this.f1453c = str;
            this.size = j;
            this.d = i;
            this.e = j2;
        }

        @Override // com.bytedance.apm6.disk.e.b
        public JSONObject toJSON() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", a());
                jSONObject.put("size", this.size);
                int i = this.d;
                if (i > 0) {
                    jSONObject.put("num", i);
                }
                jSONObject.put(i.PERF_DISK_FILE_OUTDATE_INTERVAL, this.e);
                return jSONObject;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // com.bytedance.apm6.disk.e.b, java.lang.Comparable
        public int compareTo(Object obj) {
            long j = this.e;
            long j2 = ((d) obj).e;
            if (j == j2) {
                return 0;
            }
            return j > j2 ? 1 : -1;
        }

        private String a() {
            String str = this.f1453c;
            if (str.contains(e.this.i)) {
                return str.replace(e.this.i, e.n);
            }
            return str.contains(e.this.k) ? str.replace(e.this.k, e.o) : str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskStatistics.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: b, reason: collision with root package name */
        private String f1449b;

        /* renamed from: c, reason: collision with root package name */
        private int f1450c;
        private int d;
        private boolean e;
        private long f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1451g;
        public c parent;
        public long size;

        private c() {
        }

        static /* synthetic */ int b(c cVar) {
            int i = cVar.f1450c;
            cVar.f1450c = i - 1;
            return i;
        }

        public boolean isFull() {
            return this.d == this.f1450c;
        }

        public void appendChildInfo(long j, ak<b> akVar, ak<b> akVar2) {
            this.size += j;
            this.d++;
            if (this.parent == null || !isFull()) {
                return;
            }
            if (this.f1451g) {
                this.parent.f1451g = true;
            }
            if (this.size >= e.this.t.getFolderThresholdBytes() && !this.f1451g) {
                if (!e.this.b(this.size)) {
                    akVar2.add(new b(this.f1449b, this.size, this.f1450c));
                }
                this.parent.f1451g = true;
            }
            this.parent.appendChildInfo(this.size, akVar, akVar2);
            if (this.e && e.this.a(this.size)) {
                e eVar = e.this;
                String str = this.f1449b;
                long j2 = this.size;
                int i = this.f1450c;
                akVar.add(new d(str, j2, i, i));
            }
        }
    }
}
