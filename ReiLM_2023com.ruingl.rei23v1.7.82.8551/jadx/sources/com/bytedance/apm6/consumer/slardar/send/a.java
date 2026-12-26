package com.bytedance.apm6.consumer.slardar.send;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DiskFileHelper.java */
/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1303a = "log";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1304b = "_";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1305c = ".";
    private static final String e = "log_report_message";
    private static final long i = 5000;
    private SharedPreferences d;
    private volatile boolean f;

    /* renamed from: g, reason: collision with root package name */
    private File f1306g;
    private ConcurrentHashMap<String, b> h;
    private long j;
    private volatile boolean k;
    private ArrayList<String> l;

    private a() {
        this.h = new ConcurrentHashMap<>();
        this.j = 0L;
        this.k = false;
        this.l = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a() {
        return C0059a.f1308a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(byte[] bArr, String str, int i2, long j) {
        d();
        if (this.f1306g == null) {
            return false;
        }
        String format = String.format("%d%s%s%s%s", Long.valueOf(System.currentTimeMillis()), "_", UUID.randomUUID().toString(), ".", str);
        File file = new File(this.f1306g, format);
        FileChannel fileChannel = null;
        try {
            a(file, i2, j);
            fileChannel = new FileOutputStream(file).getChannel();
            fileChannel.write(ByteBuffer.wrap(bArr));
            if (!this.l.contains(format)) {
                b(format);
            }
            if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "saveFile:" + file.getName());
            }
            return true;
        } catch (Throwable th) {
            try {
                com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "saveFile", th);
                return false;
            } finally {
                com.bytedance.apm6.util.e.closeQuietly(fileChannel);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(File file) {
        if (file == null) {
            return;
        }
        this.l.remove(file.getName());
        d();
        com.bytedance.apm6.util.d.deleteFile(file);
        this.h.remove(file.getName());
        SharedPreferences.Editor edit = this.d.edit();
        edit.remove(file.getName());
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized File a(String str) {
        String str2 = "." + str;
        e();
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "failedFiles:" + this.l + " " + str2);
        }
        File file = null;
        if (this.l.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.l.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.endsWith(str2)) {
                arrayList.add(next);
            }
        }
        if (com.bytedance.apm6.util.g.isEmpty(arrayList)) {
            return null;
        }
        Collections.sort(arrayList, new Comparator<String>() { // from class: com.bytedance.apm6.consumer.slardar.send.a.1
            @Override // java.util.Comparator
            public int compare(String str3, String str4) {
                return String.CASE_INSENSITIVE_ORDER.compare(str3, str4);
            }
        });
        Iterator it2 = arrayList.iterator();
        b bVar = null;
        while (it2.hasNext()) {
            File file2 = new File(a().b(), (String) it2.next());
            b b2 = b(file2);
            if (b2 != null) {
                if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
                    com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.consumer.slardar.b.TAG, "list send file:" + file2.getName() + " " + b2.f1310a + " " + b2.f1311b + " " + System.currentTimeMillis());
                }
                if (b2.f1310a != 0 && b2.f1311b >= System.currentTimeMillis()) {
                    if (bVar == null || bVar.f1311b > b2.f1311b) {
                        bVar = b2;
                        file = file2;
                    }
                }
            }
            file = file2;
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File b() {
        d();
        return this.f1306g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File[] c() {
        d();
        File file = this.f1306g;
        if (file == null) {
            return null;
        }
        return file.listFiles();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b(File file) {
        if (file == null) {
            return null;
        }
        d();
        String name = file.getName();
        if (this.h.containsKey(name)) {
            return this.h.get(name);
        }
        if (this.d.contains(name)) {
            String string = this.d.getString(name, "");
            r0 = TextUtils.isEmpty(string) ? null : b.parse(string);
            if (r0 != null) {
                this.h.put(name, r0);
            }
        }
        return r0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(File file, int i2, long j) {
        b bVar;
        if (file == null) {
            return;
        }
        try {
            d();
            SharedPreferences.Editor edit = this.d.edit();
            String name = file.getName();
            if (this.h.containsKey(name)) {
                bVar = this.h.get(name);
            } else {
                bVar = new b(i2, j);
                this.h.put(name, bVar);
            }
            bVar.a(i2, j);
            edit.putString(name, bVar.getString());
            edit.commit();
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(com.bytedance.apm6.consumer.slardar.b.TAG, "updateRetryMessage", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long c(File file) {
        try {
            String[] split = file.getName().split("_");
            if (split.length != 2) {
                return -1L;
            }
            return Long.parseLong(split[0]);
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private synchronized void d() {
        if (this.f) {
            return;
        }
        File file = new File(com.bytedance.apm6.consumer.slardar.c.getWorkingDirectory(), f1303a);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f1306g = file;
        this.d = com.bytedance.apm6.foundation.context.a.getContext().getSharedPreferences(e, 0);
        this.f = true;
    }

    private synchronized void e() {
        int i2 = 0;
        if (!this.k) {
            String[] list = a().b().list();
            int length = list.length;
            while (i2 < length) {
                String str = list[i2];
                if (!this.l.contains(str)) {
                    b(str);
                }
                i2++;
            }
            this.k = true;
        } else if (this.j > 0 && this.l.size() == 0) {
            String[] list2 = a().b().list();
            int length2 = list2.length;
            while (i2 < length2) {
                String str2 = list2[i2];
                if (!this.l.contains(str2)) {
                    b(str2);
                }
                i2++;
            }
            this.j -= this.l.size();
        }
    }

    private void b(String str) {
        if (this.l.size() > 5000) {
            this.j++;
        } else {
            this.l.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskFileHelper.java */
    /* renamed from: com.bytedance.apm6.consumer.slardar.send.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0059a {

        /* renamed from: a, reason: collision with root package name */
        private static a f1308a = new a();

        private C0059a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskFileHelper.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: c, reason: collision with root package name */
        private static final String f1309c = "_";

        /* renamed from: a, reason: collision with root package name */
        private int f1310a;

        /* renamed from: b, reason: collision with root package name */
        private long f1311b;

        public b(int i, long j) {
            this.f1310a = i;
            this.f1311b = j;
        }

        void a(int i, long j) {
            this.f1310a = i;
            this.f1311b = j;
        }

        public static b parse(String str) {
            try {
                String[] split = str.split("_");
                return new b(Integer.parseInt(split[0]), Long.parseLong(split[1]));
            } catch (Exception unused) {
                return null;
            }
        }

        public int getRetryCount() {
            return this.f1310a;
        }

        public String getString() {
            return this.f1310a + "_" + this.f1311b;
        }
    }
}
