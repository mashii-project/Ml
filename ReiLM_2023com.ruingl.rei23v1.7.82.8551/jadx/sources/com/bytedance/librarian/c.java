package com.bytedance.librarian;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.bytedance.librarian.elf.f;
import com.facebook.appevents.codeless.internal.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LibrarianImpl.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    static final c f2463a;
    private static final String[] n = {"log", "m", "stdc++", "dl", com.oplus.ocs.base.utils.c.f3595a, "z", Constants.PLATFORM, "jnigraphics", "EGL", "GLESv1_CM", "GLESv2", "GLESv3", "OpenSLES", "OpenMAXAL"};

    /* renamed from: b, reason: collision with root package name */
    private final File f2464b;

    /* renamed from: c, reason: collision with root package name */
    private final d f2465c;
    private final Map<String, b> d = new HashMap();
    private final File e;
    private volatile boolean f;

    /* renamed from: g, reason: collision with root package name */
    private File f2466g;
    private ZipFile[] h;
    private String i;
    private ApplicationInfo j;
    private Map<String, String> k;
    private String[] l;
    private String m;

    /* compiled from: LibrarianImpl.java */
    /* loaded from: classes.dex */
    interface a {
        public static final int BUFFER_SIZE = 8192;
        public static final String DEFAULT_VERSION = "default.version";
        public static final String DOT = ".";
        public static final String LIB_PREFIX = "lib";
        public static final String LOCK_FILE_NAME = "process.lock";
        public static final int MAX_EXTRACT_ATTEMPTS = 3;
        public static final String SEPARATOR = "/";
        public static final String SO_SUFFIX = ".so";
        public static final String TAG = "librarian";
    }

    static {
        Context context = com.bytedance.librarian.b.f2460a;
        com.bytedance.librarian.b.f2460a = null;
        if (context == null) {
            throw new e("you should call init first or use loadLibraryForModule.");
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        File dir = context.getDir(a.TAG, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        File file = new File(dir, (com.bytedance.librarian.b.f2461b != null ? com.bytedance.librarian.b.f2461b : a.DEFAULT_VERSION) + a.DOT + (new File(applicationInfo.sourceDir).lastModified() >> 8));
        File[] listFiles = dir.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (!file.getName().equals(file2.getName())) {
                    File[] listFiles2 = file2.listFiles();
                    if (listFiles2 != null) {
                        for (File file3 : listFiles2) {
                            file3.delete();
                        }
                    }
                    file2.delete();
                }
            }
        }
        file.mkdirs();
        if (file.exists()) {
            f2463a = new c(applicationInfo, file, com.bytedance.librarian.b.f2462c != null ? com.bytedance.librarian.b.f2462c : new d());
        } else {
            f2463a = null;
        }
    }

    private c(ApplicationInfo applicationInfo, File file, d dVar) {
        this.f2464b = file;
        this.f2465c = dVar;
        this.j = applicationInfo;
        this.e = new File(file, a.LOCK_FILE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a() {
        String obj;
        synchronized (this.d) {
            obj = this.d.toString();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, boolean z) {
        synchronized (this.d) {
            b bVar = this.d.get(str);
            if (bVar != null) {
                if (bVar.f2467a) {
                    return;
                }
            } else {
                bVar = new b();
                this.d.put(str, bVar);
            }
            synchronized (bVar) {
                if (bVar.f2467a) {
                    this.f2465c.a("lib was already loaded before: " + str);
                    return;
                }
                File file = new File(this.f2464b, d(str));
                boolean exists = file.exists();
                if (!z) {
                    try {
                        if (exists) {
                            this.f2465c.e(file.getPath());
                        } else {
                            this.f2465c.d(str);
                        }
                        this.f2465c.a("lib is loaded: " + str);
                        bVar.f2467a = true;
                        return;
                    } catch (UnsatisfiedLinkError e) {
                        this.f2465c.a("fail to load " + file.getName() + ", out lib exists: " + exists, e);
                    }
                }
                b();
                if (!exists) {
                    File file2 = new File(this.f2466g, d(str));
                    if (a(file2)) {
                        file = file2;
                    } else {
                        C0092c c0092c = new C0092c(this.e);
                        try {
                            try {
                                c0092c.a();
                                if (!d(file)) {
                                    if (!z) {
                                        throw new e("fail to find " + str);
                                    }
                                    this.f2465c.a("may be system lib, no found " + str);
                                    return;
                                }
                            } finally {
                                c0092c.b();
                            }
                        } catch (IOException e2) {
                            throw new e("fail to extract " + str, e2);
                        }
                    }
                }
                try {
                    for (String str2 : b(file)) {
                        String substring = str2.substring(3, str2.length() - 3);
                        if (!a(substring)) {
                            this.f2465c.a("to load depended lib " + substring);
                            a(substring, z);
                        }
                    }
                    try {
                        this.f2465c.e(file.getPath());
                        this.f2465c.a("loaded the lib " + str);
                        bVar.f2467a = true;
                    } catch (UnsatisfiedLinkError e3) {
                        throw new e("finally fail to load " + file.getPath(), e3);
                    }
                } catch (IOException e4) {
                    throw new e("fail to load depended lib", e4);
                }
            }
        }
    }

    private void b() {
        String[] strArr;
        if (this.f) {
            return;
        }
        synchronized (this) {
            if (!this.f) {
                File file = new File(this.j.sourceDir);
                ArrayList arrayList = new ArrayList();
                arrayList.add(file);
                if (Build.VERSION.SDK_INT >= 21 && (strArr = this.j.splitSourceDirs) != null && strArr.length != 0) {
                    for (String str : strArr) {
                        arrayList.add(new File(str));
                    }
                }
                ZipFile[] zipFileArr = new ZipFile[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    int i2 = i + 1;
                    try {
                        zipFileArr[i] = new ZipFile(file2);
                    } catch (IOException e) {
                        new e("fail to get zip file " + file2.getName(), e).printStackTrace();
                    }
                    i = i2;
                }
                this.h = zipFileArr;
                this.f2466g = new File(this.j.nativeLibraryDir);
                HashMap hashMap = new HashMap();
                this.k = hashMap;
                hashMap.put("arm64-v8a", "arm64");
                this.k.put("armeabi-v7a", "arm");
                this.k.put("armeabi", "arm");
                String str2 = null;
                if (Build.VERSION.SDK_INT >= 21) {
                    try {
                        Class<?> cls = Class.forName("dalvik.system.VMRuntime");
                        str2 = (String) cls.getDeclaredMethod("vmInstructionSet", new Class[0]).invoke(cls.getDeclaredMethod("getRuntime", new Class[0]).invoke(null, new Object[0]), new Object[0]);
                    } catch (Exception e2) {
                        this.f2465c.a("fail to get vm instruction set", e2);
                    }
                }
                this.i = str2;
                this.f2465c.a("vm instruction set: " + this.i);
                this.l = Build.VERSION.SDK_INT < 21 ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : Build.SUPPORTED_ABIS;
                this.f = true;
            }
        }
    }

    private boolean a(File file) {
        if (!file.exists()) {
            this.f2465c.b("file is not exist: " + file.getPath());
            return false;
        }
        b(file.getName());
        long j = 0;
        String str = "lib/" + this.m + a.SEPARATOR + file.getName();
        ZipFile[] zipFileArr = this.h;
        int length = zipFileArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ZipEntry entry = zipFileArr[i].getEntry(str);
            if (entry != null) {
                j = entry.getCrc();
                break;
            }
            i++;
        }
        long c2 = c(file);
        if (j == c2) {
            this.f2465c.a(str + " compare crc ok: entry is " + j + ", file is " + c2);
            return true;
        }
        this.f2465c.b(str + " crc is wrong: entry is " + j + ", file is " + c2);
        return false;
    }

    private boolean a(String str) {
        for (String str2 : n) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private List<String> b(File file) {
        Closeable closeable = null;
        try {
            f fVar = new f(file);
            try {
                List<String> parseNeededDependencies = fVar.parseNeededDependencies();
                Collections.sort(parseNeededDependencies);
                a(fVar);
                return parseNeededDependencies;
            } catch (Throwable th) {
                th = th;
                closeable = fVar;
                a(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private long c(File file) {
        byte[] bArr = new byte[8192];
        Closeable closeable = null;
        try {
            try {
                CheckedInputStream checkedInputStream = new CheckedInputStream(new FileInputStream(file), new CRC32());
                do {
                    try {
                    } catch (IOException e) {
                        e = e;
                        closeable = checkedInputStream;
                        this.f2465c.a("fail to check sum for " + file.getPath(), e);
                        a(closeable);
                        return 0L;
                    } catch (Throwable th) {
                        th = th;
                        closeable = checkedInputStream;
                        a(closeable);
                        throw th;
                    }
                } while (checkedInputStream.read(bArr) >= 0);
                long value = checkedInputStream.getChecksum().getValue();
                a(checkedInputStream);
                return value;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    private boolean d(File file) {
        b(file.getName());
        String str = "lib/" + this.m + a.SEPARATOR + file.getName();
        for (ZipFile zipFile : this.h) {
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                InputStream inputStream = zipFile.getInputStream(entry);
                try {
                    a(inputStream, file);
                    this.f2465c.a("get lib file " + file.getPath() + " from " + str + " of " + zipFile.getName());
                    a(inputStream);
                    return true;
                } catch (Throwable th) {
                    a(inputStream);
                    throw th;
                }
            }
        }
        return false;
    }

    private void b(String str) {
        if (this.m != null) {
            return;
        }
        for (String str2 : this.l) {
            if (c(str2)) {
                String str3 = "lib/" + str2 + a.SEPARATOR + str;
                for (ZipFile zipFile : this.h) {
                    if (zipFile.getEntry(str3) != null) {
                        this.m = str2;
                        this.f2465c.a("ensure that abi is " + str2);
                        return;
                    }
                }
            }
        }
        throw new e("can not ensure abi for " + str + ", check " + this.i + ", apks " + c());
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (ZipFile zipFile : this.h) {
            String name = zipFile.getName();
            File file = new File(name);
            sb.append(name);
            sb.append("#");
            sb.append(zipFile.size());
            sb.append(":");
            sb.append(file.length());
            sb.append(" ");
        }
        sb.append("]");
        return sb.toString();
    }

    private boolean c(String str) {
        if (this.i == null) {
            return true;
        }
        String str2 = this.k.get(str);
        String str3 = this.i;
        if (str2 != null) {
            str = str2;
        }
        return str3.equals(str);
    }

    private static String d(String str) {
        return a.LIB_PREFIX + str + a.SO_SUFFIX;
    }

    private File a(InputStream inputStream, File file) {
        File createTempFile = File.createTempFile("tmp-", file.getName(), file.getParentFile());
        this.f2465c.a("extracting " + createTempFile.getPath());
        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
        try {
            byte[] bArr = new byte[8192];
            int read = inputStream.read(bArr);
            while (read != -1) {
                fileOutputStream.write(bArr, 0, read);
                read = inputStream.read(bArr);
            }
            if (!createTempFile.setReadOnly()) {
                throw new IOException("failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
            }
            this.f2465c.a("renaming to " + file.getPath());
            if (createTempFile.renameTo(file)) {
                return file;
            }
            throw new IOException("failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
        } finally {
            a(fileOutputStream);
            createTempFile.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            this.f2465c.a("failed to close resource", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LibrarianImpl.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        boolean f2467a = false;

        b() {
        }

        public String toString() {
            return Boolean.toString(this.f2467a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LibrarianImpl.java */
    /* renamed from: com.bytedance.librarian.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0092c {

        /* renamed from: b, reason: collision with root package name */
        private RandomAccessFile f2469b;

        /* renamed from: c, reason: collision with root package name */
        private FileLock f2470c;
        private FileChannel d;
        private File e;

        C0092c(File file) {
            this.e = file;
        }

        void a() {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.e, "rw");
            this.f2469b = randomAccessFile;
            try {
                this.d = randomAccessFile.getChannel();
                try {
                    c.this.f2465c.a("blocking on lock " + this.e.getPath());
                    this.f2470c = this.d.lock();
                    c.this.f2465c.a("acquired on lock " + this.e.getPath());
                } catch (IOException e) {
                    c.this.a(this.d);
                    throw e;
                }
            } catch (IOException e2) {
                c.this.a(this.f2469b);
                throw e2;
            }
        }

        void b() {
            FileLock fileLock = this.f2470c;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            c.this.f2465c.a("released lock " + this.e.getPath());
            c.this.a(this.d);
            c.this.a(this.f2469b);
        }
    }
}
