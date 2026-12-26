package com.bytedance.crash.anr;

import android.os.SystemClock;
import com.bytedance.apm.constant.r;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.runtime.n;
import com.bytedance.crash.util.y;

/* compiled from: ANRThread.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private static long f1839b = 0;
    private static boolean e = true;

    /* renamed from: a, reason: collision with root package name */
    private final c f1840a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1841c;
    private final Runnable d;

    public void rePostWhenCrash() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(c cVar) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.crash.anr.e.1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.crash.anr.e$1$1] */
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.f1841c) {
                    return;
                }
                y.i("oldAnr start");
                new Thread("anr_monitor_new") { // from class: com.bytedance.crash.anr.e.1.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        super.run();
                        while (true) {
                            SystemClock.sleep(NpthBus.getConfigManager().getDefaultAnrCheckInterval());
                            if (e.this.f1841c) {
                                return;
                            }
                            e.this.f1840a.startCheck(null, -1L);
                            long unused = e.f1839b = SystemClock.uptimeMillis();
                        }
                    }
                }.start();
            }
        };
        this.d = runnable;
        this.f1840a = cVar;
        if (com.bytedance.crash.runtime.b.disableKillHistory()) {
            e = false;
            n.getDefaultHandler().postDelayed(runnable, 5000L);
        }
    }

    public static boolean shouldEnableNewAnr() {
        return e;
    }

    public void stop() {
        this.f1841c = true;
    }

    public static boolean isRunning() {
        return SystemClock.uptimeMillis() - f1839b <= r.APP_START_MAX_LIMIT_MS;
    }
}
