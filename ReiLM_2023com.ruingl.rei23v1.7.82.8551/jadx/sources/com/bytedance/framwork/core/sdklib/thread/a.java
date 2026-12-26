package com.bytedance.framwork.core.sdklib.thread;

import android.os.Message;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: AsyncEventManager.java */
/* loaded from: classes.dex */
public class a {
    public static final String ASYNC_EVENT_MANAGER_THREAD = "AsyncEventManager-Thread";
    private static long d = 30000;

    /* renamed from: a, reason: collision with root package name */
    CopyOnWriteArraySet<b> f2314a;

    /* renamed from: b, reason: collision with root package name */
    private d f2315b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f2316c;
    private final Runnable e;

    private a() {
        this.f2316c = true;
        this.e = new Runnable() { // from class: com.bytedance.framwork.core.sdklib.thread.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Iterator<b> it = a.this.f2314a.iterator();
                    while (it.hasNext()) {
                        it.next().onTimeEvent(System.currentTimeMillis());
                    }
                    if (a.this.f2316c) {
                        a.this.f2315b.postDelayed(this, a.d);
                    }
                } catch (OutOfMemoryError unused) {
                }
            }
        };
        this.f2314a = new CopyOnWriteArraySet<>();
        d dVar = new d("AsyncEventManager-Thread");
        this.f2315b = dVar;
        dVar.start();
    }

    /* compiled from: AsyncEventManager.java */
    /* renamed from: com.bytedance.framwork.core.sdklib.thread.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0089a {

        /* renamed from: a, reason: collision with root package name */
        static final a f2318a = new a();

        private C0089a() {
        }
    }

    public static a getInstance() {
        return C0089a.f2318a;
    }

    public void sendMessage(Message message) {
        this.f2315b.sendMessage(message);
    }

    public void post(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f2315b.post(runnable);
    }

    public void postDelay(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        this.f2315b.postDelayed(runnable, j);
    }

    public void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f2315b.removeCallbacks(runnable);
    }

    public void addTimeTask(b bVar) {
        if (bVar != null) {
            try {
                this.f2314a.add(bVar);
                if (this.f2316c) {
                    this.f2315b.removeCallbacks(this.e);
                    this.f2315b.postDelayed(this.e, d);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void removeTimeTask(b bVar) {
        if (bVar != null) {
            try {
                this.f2314a.remove(bVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void stopLoop() {
        this.f2316c = false;
        d dVar = this.f2315b;
        if (dVar != null) {
            dVar.removeCallbacks(this.e);
        }
    }

    public void restore() {
        this.f2316c = true;
        if (this.f2315b == null || this.f2314a.isEmpty()) {
            return;
        }
        this.f2315b.removeCallbacks(this.e);
        this.f2315b.postDelayed(this.e, d);
    }
}
