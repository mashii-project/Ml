package com.bytedance.gameprotect;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.ss.cgpa.NativeDataHelp;
import java.io.File;
import tt.g.p.f.n.r;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static Context f2436a;

    /* renamed from: b, reason: collision with root package name */
    private static Handler f2437b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ss.cgpa.c.h().b(j.f2436a.getPackageName());
        }
    }

    private static void a(int i, String str) {
        IlIlllIiI.a(i, str);
    }

    public static void a(Context context) {
        f2436a = context.getApplicationContext();
        f2437b = new Handler(Looper.getMainLooper());
        c();
        d();
    }

    @Deprecated
    public static void a(Runnable runnable) {
        if (e()) {
            runnable.run();
        } else {
            f2437b.post(runnable);
        }
    }

    @Deprecated
    public static void a(Runnable runnable, long j) {
        f2437b.postDelayed(runnable, j);
    }

    public static Context b() {
        return f2436a;
    }

    public static void c() {
        File externalFilesDir;
        ApplicationInfo applicationInfo = f2436a.getApplicationInfo();
        a(2, r.d(f2436a));
        a(3, applicationInfo.nativeLibraryDir);
        a(4, applicationInfo.sourceDir);
        a(5, applicationInfo.packageName);
        a(9, applicationInfo.dataDir);
        a(10, String.valueOf(Build.VERSION.SDK_INT));
        a(11, tt.g.p.f.n.s.a());
        a(6, r.a(f2436a));
        a(7, r.c(f2436a));
        a(8, String.valueOf(r.b(f2436a)));
        a(13, r.f(f2436a));
        a(14, r.h(f2436a));
        a(15, r.e(f2436a));
        if ((Build.VERSION.SDK_INT >= 19 || q.a()) && (externalFilesDir = f2436a.getExternalFilesDir(null)) != null) {
            a(12, externalFilesDir.getPath());
        }
    }

    private static void d() {
        try {
            f2436a.getPackageManager().getPackageInfo("com.bytedance.gameprotect.profiler", 0);
            new Thread(new a()).start();
        } catch (Exception unused) {
            new NativeDataHelp().stopReport();
        }
    }

    private static boolean e() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
