package com.bytedance.crash.java;

import android.os.Looper;
import android.os.SystemClock;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.ICrashFilter;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.NpthCore;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.upload.l;
import com.bytedance.crash.upload.t;
import com.bytedance.crash.util.NativeTools;
import com.bytedance.crash.util.ae;
import com.bytedance.crash.util.h;
import com.bytedance.crash.util.i;
import com.bytedance.crash.util.m;
import com.bytedance.crash.util.p;
import com.bytedance.crash.util.u;
import com.bytedance.crash.util.y;
import com.bytedance.crash.util.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CrashCatchDispatcher.java */
/* loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1911a = 3;

    /* renamed from: b, reason: collision with root package name */
    private static a f1912b = null;
    private static volatile boolean j = false;
    private static final String l = "oom_callback";
    private static final String m = "exception_modules";

    /* renamed from: c, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f1913c;
    private c d;
    private c e;
    private volatile int f;

    /* renamed from: g, reason: collision with root package name */
    private volatile int f1914g;
    private final ConcurrentHashMap<String, Object> h = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Object> i = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> k = new ThreadLocal<>();
    private static final ArrayList<b> n = new ArrayList<>();

    private a() {
        a();
    }

    public static a getInstance() {
        if (f1912b == null) {
            f1912b = new a();
        }
        return f1912b;
    }

    public void setLaunchCrashDisposer(c cVar) {
        this.d = cVar;
    }

    public void setJavaCrashDisposer(c cVar) {
        this.e = cVar;
    }

    private void a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f1913c = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public void d(Thread thread, Throwable th) {
        boolean z;
        if (this.f > 0) {
            y.i("uncaughtExceptionCustom: inner crash is pending, return");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            z = ae.isOutOfMemoryError(th);
        } catch (Throwable unused) {
            z = false;
        }
        try {
            String uuid = NpthBus.getUUID(currentTimeMillis, CrashType.CJAVA, z, false);
            addCrashUUID(uuid);
            File file = new File(new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid), u.CRASH_LOG_EVENT_STACK);
            c cVar = this.e;
            if (cVar == null || !cVar.needDisposeException(th)) {
                return;
            }
            this.e.a(currentTimeMillis, thread, th, uuid, file, null, false, true);
            y.i("[uncaughtExceptionCustom] mLaunchCrashDisposer " + th);
        } catch (Throwable unused2) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:7|(1:9)|10|(2:11|12)|(3:203|204|(28:206|15|16|(1:18)(1:199)|19|20|21|22|(1:24)(1:194)|25|(1:27)|28|(2:(1:31)(1:192)|32)(1:193)|33|(14:(1:36)|39|40|41|(1:43)(1:188)|(7:47|48|(3:51|52|53)|103|104|105|(1:(3:(3:110|111|112)|115|114)(3:16e|121|122))(7:127|(1:129)(1:180)|130|131|(4:162|(3:165|166|(3:170|171|172))|164|(4:(1:148)(2:145|146)|147|69|70)(4:149|249|154|155))(3:138|139|140)|141|(0)(0)))|187|186|48|(3:51|52|53)|103|104|105|(0)(0))|191|40|41|(0)(0)|(7:47|48|(0)|103|104|105|(0)(0))|187|186|48|(0)|103|104|105|(0)(0)))|14|15|16|(0)(0)|19|20|21|22|(0)(0)|25|(0)|28|(0)(0)|33|(0)|191|40|41|(0)(0)|(0)|187|186|48|(0)|103|104|105|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:7|(1:9)|10|11|12|(3:203|204|(28:206|15|16|(1:18)(1:199)|19|20|21|22|(1:24)(1:194)|25|(1:27)|28|(2:(1:31)(1:192)|32)(1:193)|33|(14:(1:36)|39|40|41|(1:43)(1:188)|(7:47|48|(3:51|52|53)|103|104|105|(1:(3:(3:110|111|112)|115|114)(3:16e|121|122))(7:127|(1:129)(1:180)|130|131|(4:162|(3:165|166|(3:170|171|172))|164|(4:(1:148)(2:145|146)|147|69|70)(4:149|249|154|155))(3:138|139|140)|141|(0)(0)))|187|186|48|(3:51|52|53)|103|104|105|(0)(0))|191|40|41|(0)(0)|(7:47|48|(0)|103|104|105|(0)(0))|187|186|48|(0)|103|104|105|(0)(0)))|14|15|16|(0)(0)|19|20|21|22|(0)(0)|25|(0)|28|(0)(0)|33|(0)|191|40|41|(0)(0)|(0)|187|186|48|(0)|103|104|105|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x025d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x025e, code lost:
    
        r4 = r9;
        r5 = r10;
        r20 = null;
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x00fc, code lost:
    
        r1 = com.bytedance.crash.CrashType.LAUNCH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0267, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0268, code lost:
    
        r4 = r9;
        r5 = r10;
        r20 = null;
        r9 = r25;
        r7 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0270, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0271, code lost:
    
        r4 = r9;
        r5 = r10;
        r20 = null;
        r9 = r25;
        r7 = r24;
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0282, code lost:
    
        r21 = false;
        r4 = r4;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0279, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x027a, code lost:
    
        r4 = r9;
        r5 = r10;
        r20 = null;
        r9 = r25;
        r7 = r24;
        r1 = 1;
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        if (com.bytedance.crash.NpthBus.getConfigManager().isCrashIgnored(r7) != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f A[Catch: all -> 0x0279, TRY_ENTER, TryCatch #14 {all -> 0x0279, blocks: (B:18:0x004f, B:19:0x0054, B:199:0x0052), top: B:16:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x008a A[Catch: all -> 0x0270, TryCatch #11 {all -> 0x0270, blocks: (B:22:0x0081, B:24:0x0087, B:25:0x008c, B:27:0x0092, B:28:0x0099, B:31:0x00a1, B:32:0x00a6, B:33:0x00ca, B:36:0x00d4, B:192:0x00a4, B:194:0x008a), top: B:21:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0052 A[Catch: all -> 0x0279, TryCatch #14 {all -> 0x0279, blocks: (B:18:0x004f, B:19:0x0054, B:199:0x0052), top: B:16:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087 A[Catch: all -> 0x0270, TryCatch #11 {all -> 0x0270, blocks: (B:22:0x0081, B:24:0x0087, B:25:0x008c, B:27:0x0092, B:28:0x0099, B:31:0x00a1, B:32:0x00a6, B:33:0x00ca, B:36:0x00d4, B:192:0x00a4, B:194:0x008a), top: B:21:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092 A[Catch: all -> 0x0270, TryCatch #11 {all -> 0x0270, blocks: (B:22:0x0081, B:24:0x0087, B:25:0x008c, B:27:0x0092, B:28:0x0099, B:31:0x00a1, B:32:0x00a6, B:33:0x00ca, B:36:0x00d4, B:192:0x00a4, B:194:0x008a), top: B:21:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x028a A[Catch: all -> 0x02b5, TRY_LEAVE, TryCatch #13 {all -> 0x02b5, blocks: (B:59:0x0284, B:61:0x028a), top: B:58:0x0284 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02a1  */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.bytedance.crash.java.c] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Throwable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Throwable a(Thread thread, Throwable th) {
        boolean z;
        boolean z2;
        Throwable th2;
        Throwable th3;
        Thread thread2;
        int i;
        boolean z3;
        long j2;
        boolean z4;
        File file;
        String str;
        File file2;
        String uuid;
        File file3;
        long j3;
        boolean z5;
        long j4;
        boolean z6;
        c cVar;
        boolean z7;
        if (this.f >= 3 && !z.shouldReturn(65536)) {
            return null;
        }
        this.f++;
        this.f1914g++;
        if (j) {
            k.set(true);
        }
        j = true;
        long currentTimeMillis = System.currentTimeMillis();
        boolean isLaunchCrash = isLaunchCrash(currentTimeMillis);
        try {
            z = ae.isOutOfMemoryError(th);
        } catch (Throwable unused) {
            z = false;
        }
        if (z) {
            try {
            } catch (Throwable unused2) {
                z2 = false;
                String uuid2 = NpthBus.getUUID(currentTimeMillis, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA, z, false);
                addCrashUUID(uuid2);
                File file4 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid2);
                File file5 = new File(file4, u.CRASH_LOG_EVENT_STACK);
                String str2 = uuid2;
                boolean z8 = false;
                String a2 = a(file5, z, th, str2, thread, z2);
                if (t.a((String) null, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA)) {
                }
                if (p.mayNoSpace()) {
                }
                if ((a(th, thread) & 1) == 0) {
                }
                file2 = file4;
                z3 = true;
                if (!(com.bytedance.crash.entity.c.onJavaCrash(th, thread, file2) != null)) {
                }
                CrashType crashType = CrashType.JAVA;
                uuid = NpthBus.getUUID(currentTimeMillis, crashType, z, true);
                File file6 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid);
                file.getParentFile().renameTo(file6);
                file3 = new File(file6, u.CRASH_LOG_EVENT_STACK);
                i.doAllNativeDumps();
                com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
                boolean d = d();
                z5 = file;
                z5 = file;
                j3 = str2;
                j3 = str2;
                if (z2) {
                }
                i = 1;
                if (!z.shouldReturn(1)) {
                }
            }
            if (ae.isJavaOutOfMemoryError(th)) {
                z7 = true;
                z2 = z7;
                String uuid22 = NpthBus.getUUID(currentTimeMillis, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA, z, false);
                addCrashUUID(uuid22);
                File file42 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid22);
                File file52 = new File(file42, u.CRASH_LOG_EVENT_STACK);
                String str22 = uuid22;
                boolean z82 = false;
                String a22 = a(file52, z, th, str22, thread, z2);
                if (t.a((String) null, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA)) {
                    m.a(file42.getAbsolutePath());
                }
                if (p.mayNoSpace()) {
                    str = NpthBus.getUUID(currentTimeMillis, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA, z, false);
                    File file7 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), str);
                    file52.getParentFile().renameTo(file7);
                    file = new File(file7, u.CRASH_LOG_EVENT_STACK);
                } else {
                    file = file52;
                    str = uuid22;
                }
                if ((a(th, thread) & 1) == 0) {
                    if (a22 != null) {
                    }
                    file2 = file42;
                    z3 = false;
                    if (!(com.bytedance.crash.entity.c.onJavaCrash(th, thread, file2) != null) && !z3) {
                        file3 = file;
                        uuid = str;
                        i.doAllNativeDumps();
                        com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
                        boolean d2 = d();
                        z5 = file;
                        z5 = file;
                        j3 = str22;
                        j3 = str22;
                        if (z2 && d2) {
                            boolean z9 = isLaunchCrash;
                            long j5 = currentTimeMillis;
                            try {
                                a(thread, th, z9, j5);
                                z5 = z9;
                                j3 = j5;
                            } catch (Throwable th4) {
                                th = th4;
                                boolean z10 = isLaunchCrash;
                                long j6 = currentTimeMillis;
                                th2 = null;
                                th3 = th;
                                thread2 = thread;
                                z82 = d2;
                                i = 1;
                                z4 = z10;
                                j2 = j6;
                                try {
                                    if (!ae.isOutOfMemoryError(th)) {
                                    }
                                    if (!z3) {
                                    }
                                } catch (Throwable th5) {
                                    if (z3) {
                                        synchronized (this) {
                                            this.f1914g -= i;
                                            this.f -= i;
                                            return b(th3, thread2);
                                        }
                                    }
                                    if (z2 && !z82) {
                                        try {
                                            a(thread, th, z4, j2);
                                        } catch (Throwable unused3) {
                                            throw th5;
                                        }
                                    }
                                    c();
                                    b();
                                    c(thread, th);
                                    throw th5;
                                }
                            }
                        }
                        i = 1;
                        if (!z.shouldReturn(1)) {
                            if (z3) {
                                synchronized (this) {
                                    this.f1914g--;
                                    this.f--;
                                }
                                return b(th, thread);
                            }
                            if (z2 && !d2) {
                                try {
                                    a(thread, th, isLaunchCrash, currentTimeMillis);
                                } catch (Throwable unused4) {
                                }
                            }
                            c();
                            b();
                            c(thread, th);
                            return null;
                        }
                        i = 1;
                        if (isLaunchCrash) {
                            CrashType crashType2 = CrashType.LAUNCH;
                        } else {
                            CrashType crashType3 = CrashType.JAVA;
                        }
                        StringBuilder sb = new StringBuilder();
                        ?? r3 = "[uncaughtException] isLaunchCrash=";
                        sb.append("[uncaughtException] isLaunchCrash=");
                        sb.append(isLaunchCrash);
                        y.i(sb.toString());
                        com.bytedance.crash.alog.a.getInstance().flushData();
                        ?? b2 = b(thread, th);
                        try {
                        } catch (Throwable th6) {
                            th = th6;
                            thread2 = b2;
                            th3 = r3;
                            z6 = z5;
                            j4 = j3;
                            z82 = d2;
                            z4 = z6;
                            j2 = j4;
                            if (!ae.isOutOfMemoryError(th)) {
                                y.e(th);
                            }
                            if (!z3) {
                                synchronized (this) {
                                    this.f1914g -= i;
                                    this.f -= i;
                                }
                                return b(th3, thread2);
                            }
                            if (z2 && !z82) {
                                a(thread, th, z4, j2);
                            }
                            c();
                            b();
                            c(thread, th);
                            return th2;
                        }
                        if (b2 == 0 || (cVar = this.d) == null || !isLaunchCrash || !cVar.needDisposeException(th)) {
                            z5 = isLaunchCrash;
                            j3 = currentTimeMillis;
                            th2 = null;
                            r3 = th;
                            if (b2 != 0) {
                                try {
                                    ?? r2 = this.e;
                                    if (r2 != 0 && r2.needDisposeException(r3)) {
                                        b2 = thread;
                                        this.e.a(j3, thread, th, uuid, file3, a22, z3, false);
                                        y.i("[uncaughtException] mLaunchCrashDisposer " + r3);
                                        r3 = r3;
                                        z5 = z5;
                                        j3 = j3;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    th3 = r3;
                                    boolean z11 = z5;
                                    long j7 = j3;
                                    thread2 = thread;
                                    z6 = z11;
                                    j4 = j7;
                                    z82 = d2;
                                    z4 = z6;
                                    j2 = j4;
                                    if (!ae.isOutOfMemoryError(th)) {
                                    }
                                    if (!z3) {
                                    }
                                }
                            }
                            b2 = thread;
                            if (!z3) {
                                Thread thread3 = b2;
                                Throwable th8 = r3;
                                synchronized (this) {
                                    this.f1914g--;
                                    this.f--;
                                }
                                return b(th8, thread3);
                            }
                            if (z2 && !d2) {
                                a(thread, th, z5, j3);
                            }
                            c();
                            b();
                            c(thread, th);
                            return th2;
                        }
                        z5 = isLaunchCrash;
                        j3 = currentTimeMillis;
                        th2 = null;
                        Throwable th9 = th;
                        b2 = thread;
                        this.d.a(currentTimeMillis, thread, th, uuid, file3, a22, z3, false);
                        y.i("[uncaughtException] mLaunchCrashDisposer " + th9);
                        r3 = th9;
                        if (!z3) {
                        }
                    }
                    CrashType crashType4 = CrashType.JAVA;
                    uuid = NpthBus.getUUID(currentTimeMillis, crashType4, z, true);
                    File file62 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid);
                    file.getParentFile().renameTo(file62);
                    file3 = new File(file62, u.CRASH_LOG_EVENT_STACK);
                    i.doAllNativeDumps();
                    com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
                    boolean d22 = d();
                    z5 = file;
                    z5 = file;
                    j3 = str22;
                    j3 = str22;
                    if (z2) {
                        boolean z92 = isLaunchCrash;
                        long j52 = currentTimeMillis;
                        a(thread, th, z92, j52);
                        z5 = z92;
                        j3 = j52;
                    }
                    i = 1;
                    if (!z.shouldReturn(1)) {
                    }
                }
                file2 = file42;
                z3 = true;
                if (!(com.bytedance.crash.entity.c.onJavaCrash(th, thread, file2) != null)) {
                    file3 = file;
                    uuid = str;
                    i.doAllNativeDumps();
                    com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
                    boolean d222 = d();
                    z5 = file;
                    z5 = file;
                    j3 = str22;
                    j3 = str22;
                    if (z2) {
                    }
                    i = 1;
                    if (!z.shouldReturn(1)) {
                    }
                }
                CrashType crashType42 = CrashType.JAVA;
                uuid = NpthBus.getUUID(currentTimeMillis, crashType42, z, true);
                File file622 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid);
                file.getParentFile().renameTo(file622);
                file3 = new File(file622, u.CRASH_LOG_EVENT_STACK);
                i.doAllNativeDumps();
                com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
                boolean d2222 = d();
                z5 = file;
                z5 = file;
                j3 = str22;
                j3 = str22;
                if (z2) {
                }
                i = 1;
                if (!z.shouldReturn(1)) {
                }
            }
        }
        z7 = false;
        z2 = z7;
        String uuid222 = NpthBus.getUUID(currentTimeMillis, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA, z, false);
        addCrashUUID(uuid222);
        File file422 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid222);
        File file522 = new File(file422, u.CRASH_LOG_EVENT_STACK);
        String str222 = uuid222;
        boolean z822 = false;
        String a222 = a(file522, z, th, str222, thread, z2);
        if (t.a((String) null, isLaunchCrash ? CrashType.LAUNCH : CrashType.JAVA)) {
        }
        if (p.mayNoSpace()) {
        }
        if ((a(th, thread) & 1) == 0) {
        }
        file2 = file422;
        z3 = true;
        if (!(com.bytedance.crash.entity.c.onJavaCrash(th, thread, file2) != null)) {
        }
        CrashType crashType422 = CrashType.JAVA;
        uuid = NpthBus.getUUID(currentTimeMillis, crashType422, z, true);
        File file6222 = new File(u.getJavaCrashLogPath(NpthBus.getApplicationContext()), uuid);
        file.getParentFile().renameTo(file6222);
        file3 = new File(file6222, u.CRASH_LOG_EVENT_STACK);
        i.doAllNativeDumps();
        com.bytedance.crash.upload.d.getInst().forceUploadWhenCrash();
        boolean d22222 = d();
        z5 = file;
        z5 = file;
        j3 = str222;
        j3 = str222;
        if (z2) {
        }
        i = 1;
        if (!z.shouldReturn(1)) {
        }
    }

    private void b() {
        synchronized (this) {
            this.f1914g--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f1914g != 0 && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            SystemClock.sleep(50L);
        }
    }

    private void c() {
        File javaCrashLogPath = u.getJavaCrashLogPath(NpthBus.getApplicationContext());
        File nativeCrashDirectory = u.getNativeCrashDirectory();
        if (m.isEmpty(javaCrashLogPath) && m.isEmpty(nativeCrashDirectory)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!l.endLaunchScan() && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    private String a(File file, boolean z, Throwable th, String str, Thread thread, boolean z2) {
        String absolutePath = file.getAbsolutePath();
        int i = -1;
        boolean z3 = true;
        do {
            if (!z3) {
                try {
                    y.i("retry save files");
                } catch (IOException e) {
                    p.catchIOException(e);
                } catch (Throwable unused) {
                }
            }
            file.getParentFile().mkdirs();
            file.createNewFile();
            i = NativeTools.get().lockFile(absolutePath);
            z3 = false;
            if (!z3) {
                break;
            }
            z3 = !z3;
        } while (!z3);
        p.checkInnerSpace();
        String str2 = null;
        if (z2) {
            NativeTools nativeTools = NativeTools.get();
            int openFile = nativeTools.openFile(absolutePath);
            if (openFile < 0) {
                NativeTools.get().increaseFdLimit();
                openFile = nativeTools.openFile(absolutePath);
            }
            if (openFile > 0) {
                try {
                    nativeTools.writeFile(openFile, com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()));
                    nativeTools.writeFile(openFile, "\n");
                    nativeTools.writeFile(openFile, th.getMessage());
                    nativeTools.writeFile(openFile, "\n");
                    nativeTools.writeFile(openFile, th.getClass().getName());
                    if (th.getMessage() != null) {
                        nativeTools.writeFile(openFile, ": ");
                        nativeTools.writeFile(openFile, th.getMessage());
                    }
                    nativeTools.writeFile(openFile, "\n");
                    nativeTools.writeFile(openFile, thread.getName());
                    nativeTools.writeFile(openFile, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    nativeTools.writeFile(openFile, "stack:");
                    nativeTools.writeFile(openFile, "\n");
                } catch (Throwable unused3) {
                }
                ae.printStackTraceWhenOOM(th, openFile);
                nativeTools.closeFile(openFile);
            }
        } else {
            FileOutputStream fileOutputStream = null;
            boolean z4 = true;
            do {
                if (!z4) {
                    y.i("retry save files");
                }
                try {
                    fileOutputStream = new FileOutputStream(file, true);
                    z4 = false;
                } catch (IOException e2) {
                    p.catchIOException(e2);
                } catch (Throwable unused4) {
                    return null;
                }
                if (!z4) {
                    break;
                }
                z4 = !z4;
            } while (!z4);
            try {
            } catch (IOException e3) {
                p.catchIOException(e3);
                p.mayNoSpace();
            } catch (Throwable unused5) {
            }
            if (z.shouldReturn(32768)) {
                throw new RuntimeException("test exception before write stack");
            }
            fileOutputStream.write((com.bytedance.crash.util.b.getCurProcessName(NpthBus.getApplicationContext()) + "\n").getBytes());
            fileOutputStream.write((th.getMessage() + "\n").getBytes());
            fileOutputStream.write((th + "\n").getBytes());
            fileOutputStream.write((thread.getName() + "\n").getBytes());
            try {
                fileOutputStream.write("stack:\n".getBytes());
            } catch (Throwable unused6) {
            }
            try {
            } catch (Throwable th2) {
                try {
                    if (z.shouldReturn(16384)) {
                        throw new RuntimeException("test exception system write stack");
                    }
                    th.printStackTrace(new PrintStream(fileOutputStream));
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.write("err:\n".getBytes());
                        fileOutputStream.write((th2 + "\n").getBytes());
                        fileOutputStream.write((th3 + "\n").getBytes());
                    } catch (Throwable unused7) {
                    }
                }
            }
            if (z.shouldReturn(8192)) {
                throw new RuntimeException("test exception npth write stack");
            }
            str2 = ae.printStackTrace(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new h.a() { // from class: com.bytedance.crash.java.a.1

                /* renamed from: a, reason: collision with root package name */
                boolean f1915a;

                @Override // com.bytedance.crash.util.h.a
                public boolean shouldDigest(String str3) {
                    if (!this.f1915a && str3.contains("android.os.Looper.loop")) {
                        this.f1915a = true;
                    }
                    return !this.f1915a;
                }
            } : new h.a());
            p.close(fileOutputStream);
            p.close(fileOutputStream);
        }
        if (i > 0) {
            NativeTools.get().unlockFile(i);
        }
        return str2;
    }

    private boolean d() {
        return com.bytedance.crash.runtime.b.getSampleResult("exception_modules", l) == 1;
    }

    private boolean b(Thread thread, Throwable th) {
        ICrashFilter crashFilter = NpthBus.getCallCenter().getCrashFilter();
        if (crashFilter == null) {
            return true;
        }
        try {
            return crashFilter.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    public void exceptionCallback(Thread thread, Throwable th, boolean z, com.bytedance.crash.entity.b bVar) {
        List<ICrashCallback> javaCrashCallbackMap;
        CrashType crashType;
        if (z) {
            javaCrashCallbackMap = NpthCore.getCallCenter().getLaunchCrashCallbackMap();
            crashType = CrashType.LAUNCH;
        } else {
            javaCrashCallbackMap = NpthCore.getCallCenter().getJavaCrashCallbackMap();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : javaCrashCallbackMap) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                iCrashCallback.onCrash(crashType, ae.getExceptionStack(th), thread);
                bVar.addCustom("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                y.w(th2);
                bVar.addCustom("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    private static void a(Thread thread, Throwable th, boolean z, long j2, List<IOOMCallback> list) {
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        Iterator<IOOMCallback> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(crashType, th, thread, j2);
            } catch (Throwable th2) {
                y.w(th2);
            }
        }
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        a(thread, th, z, j2, NpthCore.getCallCenter().getOOMCallbackMap());
    }

    public static void hprofCallback(Thread thread, Throwable th, boolean z, long j2) {
        a(thread, th, z, j2, NpthCore.getCallCenter().getHprofCallbackMap());
    }

    public static boolean isLaunchCrash(long j2) {
        return f.isLaunchCrash(j2);
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f1913c;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || z.shouldReturn(512)) {
            return;
        }
        this.f1913c.uncaughtException(thread, th);
    }

    public void addCrashUUID(String str) {
        this.h.put(str, new Object());
    }

    public boolean isCurrentCrash(String str) {
        return this.h.containsKey(str);
    }

    public static void reportError(final Throwable th) {
        if (th == null) {
            return;
        }
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.java.a.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.crash.entity.b wrapJava = com.bytedance.crash.entity.b.wrapJava(System.currentTimeMillis(), NpthBus.getApplicationContext(), null, th);
                wrapJava.put(Header.KEY_USER_DEFINE, 1);
                com.bytedance.crash.entity.b assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(CrashType.CUSTOM_JAVA, wrapJava);
                if (assemblyCrash != null) {
                    com.bytedance.crash.upload.f.getInstance().uploadCustomCrash(assemblyCrash.getJson());
                }
            }
        });
    }

    public static void reportError(final String str) {
        if (str == null) {
            return;
        }
        n.getDefaultHandler().post(new Runnable() { // from class: com.bytedance.crash.java.a.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.crash.entity.b bVar = new com.bytedance.crash.entity.b();
                bVar.put("data", str);
                bVar.put(Header.KEY_USER_DEFINE, 1);
                com.bytedance.crash.entity.b assemblyCrash = com.bytedance.crash.runtime.assembly.d.getInstance().assemblyCrash(CrashType.CUSTOM_JAVA, bVar);
                if (assemblyCrash != null) {
                    com.bytedance.crash.upload.f.getInstance().uploadCustomCrash(assemblyCrash.getJson());
                }
            }
        });
    }

    public static boolean hasCrash() {
        return j;
    }

    public static boolean hasCrashBefore() {
        Boolean bool = k.get();
        return bool != null && bool.booleanValue();
    }

    public static void setIgnoreHandler(b bVar) {
        n.add(bVar);
    }

    private static int a(Throwable th, Thread thread) {
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList<b> arrayList = n;
            if (i >= arrayList.size()) {
                break;
            }
            try {
                try {
                    i2 |= arrayList.get(i).shouldIgnore(th, thread);
                } catch (Throwable th2) {
                    Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th2);
                }
                i++;
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    private static Throwable b(Throwable th, Thread thread) {
        int i = 0;
        while (true) {
            ArrayList<b> arrayList = n;
            if (i >= arrayList.size()) {
                break;
            }
            try {
                try {
                    arrayList.get(i).afterIgnore(th, thread);
                    i++;
                } catch (Throwable th2) {
                    return th2;
                }
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th3) {
            return th3;
        }
    }
}
