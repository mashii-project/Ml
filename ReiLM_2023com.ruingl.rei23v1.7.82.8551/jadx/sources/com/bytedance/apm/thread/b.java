package com.bytedance.apm.thread;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.apm.constant.k;
import com.bytedance.monitor.util.thread.e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: AsyncEventManager.java */
/* loaded from: classes.dex */
public class b {
    public static long WAIT_INTERVAL_MS = 30000;
    private static long e = 30000;

    /* renamed from: a, reason: collision with root package name */
    CopyOnWriteArraySet<InterfaceC0053b> f1062a;

    /* renamed from: b, reason: collision with root package name */
    CopyOnWriteArraySet<InterfaceC0053b> f1063b;

    /* renamed from: c, reason: collision with root package name */
    private volatile ExecutorService f1064c;
    private volatile boolean d;
    private com.bytedance.monitor.util.thread.d f;

    /* renamed from: g, reason: collision with root package name */
    private final e f1065g;
    private final e h;

    /* compiled from: AsyncEventManager.java */
    /* renamed from: com.bytedance.apm.thread.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0053b {
        void onTimeEvent(long j);
    }

    private Handler b() {
        return null;
    }

    private b() {
        this.d = true;
        this.f1065g = new e() { // from class: com.bytedance.apm.thread.b.1
            @Override // com.bytedance.monitor.util.thread.e
            public String getTaskName() {
                return "AsyncEventManager-mTimerRunnable";
            }

            @Override // com.bytedance.monitor.util.thread.e
            public com.bytedance.monitor.util.thread.b getTaskType() {
                return com.bytedance.monitor.util.thread.b.LIGHT_WEIGHT;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<InterfaceC0053b> it = b.this.f1062a.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (b.this.d) {
                    b.this.postDelay((e) this, b.WAIT_INTERVAL_MS);
                }
            }
        };
        this.h = new e() { // from class: com.bytedance.apm.thread.b.2
            @Override // com.bytedance.monitor.util.thread.e
            public String getTaskName() {
                return "AsyncEventManager-mControlledTimerRunnable";
            }

            @Override // com.bytedance.monitor.util.thread.e
            public com.bytedance.monitor.util.thread.b getTaskType() {
                return com.bytedance.monitor.util.thread.b.LIGHT_WEIGHT;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<InterfaceC0053b> it = b.this.f1063b.iterator();
                while (it.hasNext()) {
                    it.next().onTimeEvent(System.currentTimeMillis());
                }
                if (b.this.d) {
                    b.this.postDelay((e) this, b.e);
                }
            }
        };
        this.f1062a = new CopyOnWriteArraySet<>();
        this.f1063b = new CopyOnWriteArraySet<>();
        this.f = com.bytedance.monitor.util.thread.c.getAsyncTaskManagerInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncEventManager.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final b f1069a = new b();

        private a() {
        }
    }

    public static b getInstance() {
        return a.f1069a;
    }

    public static void setPollingIntervalMs(long j) {
        e = Math.max(j, k.MIN_POLLING_INTERVAL_LIMIT_MS);
    }

    public boolean inWorkThread() {
        return this.f != null && Thread.currentThread().getId() == this.f.getWorkThreadId(com.bytedance.monitor.util.thread.b.LIGHT_WEIGHT);
    }

    public Looper getLooper() {
        if (b() != null) {
            return b().getLooper();
        }
        return null;
    }

    public void sendMessage(Message message) {
        if (b() != null) {
            b().sendMessage(message);
        }
    }

    public void post(Runnable runnable) {
        if (this.f == null || runnable == null || !this.d) {
            return;
        }
        this.f.post(a(runnable, "post"));
    }

    public void postDelay(Runnable runnable, long j) {
        if (this.f == null || runnable == null || !this.d) {
            return;
        }
        this.f.postDelayed(a(runnable, "postDelayed"), j);
    }

    public void postDelay(e eVar, long j) {
        if (this.f == null || eVar == null || !this.d) {
            return;
        }
        this.f.postDelayed(eVar, j);
    }

    public void removeCallbacks(e eVar) {
        com.bytedance.monitor.util.thread.d dVar = this.f;
        if (dVar == null || eVar == null) {
            return;
        }
        dVar.removeTask(eVar);
    }

    public void addTimeTask(InterfaceC0053b interfaceC0053b) {
        if (interfaceC0053b != null) {
            try {
                if (!this.d || this.f1062a.contains(interfaceC0053b)) {
                    return;
                }
                this.f1062a.add(interfaceC0053b);
                removeCallbacks(this.f1065g);
                postDelay(this.f1065g, WAIT_INTERVAL_MS);
            } catch (Throwable unused) {
            }
        }
    }

    public void removeTimeTask(InterfaceC0053b interfaceC0053b) {
        if (interfaceC0053b != null) {
            try {
                this.f1062a.remove(interfaceC0053b);
            } catch (Throwable unused) {
            }
        }
    }

    public void addControlledTimeTask(InterfaceC0053b interfaceC0053b) {
        if (interfaceC0053b != null) {
            try {
                if (this.d) {
                    this.f1063b.add(interfaceC0053b);
                    removeCallbacks(this.h);
                    postDelay(this.h, e);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void removeControlledTimeTask(InterfaceC0053b interfaceC0053b) {
        if (interfaceC0053b != null) {
            try {
                this.f1063b.remove(interfaceC0053b);
                if (this.f1063b.isEmpty()) {
                    removeCallbacks(this.h);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void stopTimer() {
        this.d = false;
        removeCallbacks(this.f1065g);
        removeCallbacks(this.h);
    }

    public void resumeTimer() {
        this.d = true;
        if (!this.f1062a.isEmpty()) {
            removeCallbacks(this.f1065g);
            postDelay(this.f1065g, WAIT_INTERVAL_MS);
        }
        if (this.f1063b.isEmpty()) {
            return;
        }
        removeCallbacks(this.h);
        postDelay(this.h, e);
    }

    public void injectExecutor(ExecutorService executorService) {
        this.f1064c = executorService;
        com.bytedance.monitor.util.thread.d dVar = this.f;
        if (dVar != null) {
            dVar.setIOExecutor(executorService);
        }
    }

    public void submitTask(Runnable runnable) {
        if (this.f1064c == null) {
            synchronized (this) {
                if (this.f1064c == null) {
                    com.bytedance.monitor.util.thread.d dVar = this.f;
                    if (dVar != null) {
                        this.f1064c = dVar.getIOExecutor();
                    } else {
                        this.f1064c = Executors.newFixedThreadPool(1, new ThreadFactory() { // from class: com.bytedance.apm.thread.b.3
                            @Override // java.util.concurrent.ThreadFactory
                            public Thread newThread(Runnable runnable2) {
                                return new Thread(runnable2, "Apm_Normal");
                            }
                        });
                    }
                }
            }
        }
        this.f1064c.submit(runnable);
    }

    private e a(Runnable runnable, String str) {
        return com.bytedance.monitor.util.thread.c.wrapLightWeightTask("AsyncEventManager-" + str, runnable);
    }
}
