package com.bytedance.framwork.core.sdklib.thread;

import android.os.Message;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: LogEventManager.java */
/* loaded from: classes.dex */
public class c {
    public static final String ASYNC_EVENT_MANAGER_THREAD = "LogSendManager-Thread";
    private static long d = 5000;

    /* renamed from: a, reason: collision with root package name */
    CopyOnWriteArraySet<b> f2319a;

    /* renamed from: b, reason: collision with root package name */
    private d f2320b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f2321c;
    private final Runnable e;

    private c() {
        this.f2321c = true;
        this.e = new Runnable() { // from class: com.bytedance.framwork.core.sdklib.thread.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator<b> it = c.this.f2319a.iterator();
                    while (it.hasNext()) {
                        it.next().onTimeEvent(System.currentTimeMillis());
                    }
                    if (c.this.f2321c) {
                        c.this.f2320b.postDelayed(this, c.d);
                    }
                } catch (OutOfMemoryError unused) {
                }
            }
        };
        this.f2319a = new CopyOnWriteArraySet<>();
        d dVar = new d(ASYNC_EVENT_MANAGER_THREAD);
        this.f2320b = dVar;
        dVar.start();
    }

    /* compiled from: LogEventManager.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final c f2323a = new c();

        private a() {
        }
    }

    public static c getInstance() {
        return a.f2323a;
    }

    public void sendMessage(Message message) {
        this.f2320b.sendMessage(message);
    }

    public void post(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f2320b.post(runnable);
    }

    public void postDelay(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        this.f2320b.postDelayed(runnable, j);
    }

    public void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f2320b.removeCallbacks(runnable);
    }

    public void addTimeTask(b bVar) {
        if (bVar != null) {
            try {
                this.f2319a.add(bVar);
                if (this.f2321c) {
                    this.f2320b.removeCallbacks(this.e);
                    this.f2320b.postDelayed(this.e, d);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void removeTimeTask(b bVar) {
        if (bVar != null) {
            try {
                this.f2319a.remove(bVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void stopLoop() {
        this.f2321c = false;
        d dVar = this.f2320b;
        if (dVar != null) {
            dVar.removeCallbacks(this.e);
        }
    }

    public void restore() {
        this.f2321c = true;
        if (this.f2320b == null || this.f2319a.isEmpty()) {
            return;
        }
        this.f2320b.removeCallbacks(this.e);
        this.f2320b.postDelayed(this.e, d);
    }
}
