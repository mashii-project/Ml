package com.bytedance.crash.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.EnsureImpl;
import com.bytedance.crash.NpthBus;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: ThreadWithHandler.java */
/* loaded from: classes.dex */
public class s {
    private static final b<d, Runnable> f = new b<d, Runnable>() { // from class: com.bytedance.crash.runtime.s.1
        @Override // com.bytedance.crash.runtime.s.b
        public boolean equals(d dVar, Runnable runnable) {
            return runnable == null ? dVar == null || dVar.f2110a == null || dVar.f2110a.getCallback() == null : (dVar == null || dVar.f2110a == null || !runnable.equals(dVar.f2110a.getCallback())) ? false : true;
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final b<Message, Runnable> f2102g = new b<Message, Runnable>() { // from class: com.bytedance.crash.runtime.s.2
        @Override // com.bytedance.crash.runtime.s.b
        public boolean equals(Message message, Runnable runnable) {
            return runnable == null ? message == null || message.getCallback() == null : message != null && runnable.equals(message.getCallback());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final HandlerThread f2103a;
    private volatile Handler d;

    /* renamed from: b, reason: collision with root package name */
    private final Queue<d> f2104b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    private final Queue<Message> f2105c = new ConcurrentLinkedQueue();
    private final Object e = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    public interface b<A, B> {
        boolean equals(A a2, B b2);
    }

    public s(String str, int i) {
        this.f2103a = new c(str, i);
    }

    public s(String str) {
        this.f2103a = new c(str);
    }

    public Handler getHandler() {
        return this.d;
    }

    public void start() {
        this.f2103a.start();
    }

    public HandlerThread getThread() {
        return this.f2103a;
    }

    private Message a(Runnable runnable) {
        return Message.obtain(this.d, runnable);
    }

    private Message a(Runnable runnable, Object obj) {
        Message obtain = Message.obtain(this.d, runnable);
        obtain.obj = obj;
        return obtain;
    }

    public final boolean post(Runnable runnable) {
        return a(a(runnable), 0L);
    }

    public final boolean postAtTime(Runnable runnable, long j) {
        return b(a(runnable), j);
    }

    public final boolean postAtTime(Runnable runnable, Object obj, long j) {
        return b(a(runnable, obj), j);
    }

    public final boolean postDelayed(Runnable runnable, long j) {
        return a(a(runnable), j);
    }

    public final boolean postDelayed(Runnable runnable, Object obj, long j) {
        return a(a(runnable, obj), j);
    }

    public final boolean postAtFrontOfQueue(Runnable runnable) {
        return a(a(runnable));
    }

    public final void removeCallbacks(Runnable runnable) {
        if (!this.f2104b.isEmpty() || !this.f2105c.isEmpty()) {
            a(this.f2104b, runnable, f);
            a(this.f2105c, runnable, f2102g);
        }
        if (this.d != null) {
            this.d.removeCallbacks(runnable);
        }
    }

    public final boolean sendMessage(Message message) {
        return a(message, 0L);
    }

    public final boolean sendEmptyMessage(int i) {
        return a(i, 0L);
    }

    private boolean a(int i, long j) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return a(obtain, j);
    }

    public final boolean sendEmptyMessageAtTime(int i, long j) {
        Message obtain = Message.obtain();
        obtain.what = i;
        return b(obtain, j);
    }

    private boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }

    private boolean b(Message message, long j) {
        if (this.d == null) {
            synchronized (this.e) {
                if (this.d == null) {
                    this.f2104b.add(new d(message, j));
                    return true;
                }
            }
        }
        try {
            return this.d.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    private boolean a(Message message) {
        if (this.d == null) {
            synchronized (this.e) {
                if (this.d == null) {
                    this.f2105c.add(message);
                    return true;
                }
            }
        }
        try {
            return this.d.sendMessageAtFrontOfQueue(message);
        } catch (Throwable unused) {
            return true;
        }
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    class c extends HandlerThread {

        /* renamed from: c, reason: collision with root package name */
        static final int f2107c = 5;

        /* renamed from: a, reason: collision with root package name */
        volatile int f2108a;

        /* renamed from: b, reason: collision with root package name */
        volatile boolean f2109b;

        c(String str) {
            super(str);
        }

        c(String str, int i) {
            super(str, i);
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (s.this.e) {
                s.this.d = new Handler();
            }
            s.this.d.post(new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        com.bytedance.crash.anr.l.getInstance(NpthBus.getApplicationContext()).getAnrManager().restartAnrWhenCrash();
                        if (this.f2108a < 5) {
                            Ensure.getInstance().ensureNotReachHereForce(EnsureImpl.NPTH_CATCH, th);
                        } else if (!this.f2109b) {
                            this.f2109b = true;
                            Ensure.getInstance().ensureNotReachHereForce("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.f2108a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }

        void a() {
            while (!s.this.f2104b.isEmpty()) {
                d dVar = (d) s.this.f2104b.poll();
                if (s.this.d != null) {
                    try {
                        s.this.d.sendMessageAtTime(dVar.f2110a, dVar.f2111b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        void b() {
            while (!s.this.f2105c.isEmpty()) {
                if (s.this.d != null) {
                    try {
                        s.this.d.sendMessageAtFrontOfQueue((Message) s.this.f2105c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadWithHandler.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        Message f2110a;

        /* renamed from: b, reason: collision with root package name */
        long f2111b;

        d(Message message, long j) {
            this.f2110a = message;
            this.f2111b = j;
        }
    }

    private static <L, O> boolean a(Collection<L> collection, O o, b<? super L, O> bVar) {
        boolean z = false;
        if (collection != null && !collection.isEmpty() && bVar != null) {
            try {
                Iterator<L> it = collection.iterator();
                while (it.hasNext()) {
                    if (bVar.equals(it.next(), o)) {
                        it.remove();
                        z = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }
}
