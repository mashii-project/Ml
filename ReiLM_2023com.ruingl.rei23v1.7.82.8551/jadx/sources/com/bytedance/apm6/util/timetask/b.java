package com.bytedance.apm6.util.timetask;

import com.bytedance.apm6.util.l;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: AsyncTaskManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static Map<c, b> f1592a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private ScheduledThreadPoolExecutor f1593b;

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<com.bytedance.apm6.util.timetask.a, ScheduledFuture> f1594c = new ConcurrentHashMap<>();
    private ConcurrentHashMap<com.bytedance.apm6.util.timetask.a, Runnable> d = new ConcurrentHashMap<>();

    private b(String str) {
        this.f1593b = new ScheduledThreadPoolExecutor(1, new e(str));
    }

    public static synchronized b getInstance(c cVar) {
        b bVar;
        synchronized (b.class) {
            if (cVar == null) {
                throw new IllegalArgumentException("AsyncTaskManagerType must be not null!");
            }
            bVar = f1592a.get(cVar);
            if (bVar == null) {
                bVar = new b(cVar.name());
                f1592a.put(cVar, bVar);
            }
        }
        return bVar;
    }

    public void sendTask(com.bytedance.apm6.util.timetask.a aVar) {
        ScheduledFuture<?> schedule;
        if (aVar == null) {
            return;
        }
        try {
            a aVar2 = new a(aVar);
            if (aVar.isLoop()) {
                schedule = this.f1593b.scheduleWithFixedDelay(aVar2, aVar.getInitialDelay(), aVar.getLoopInterval(), TimeUnit.MILLISECONDS);
            } else {
                schedule = this.f1593b.schedule(aVar2, aVar.getInitialDelay(), TimeUnit.MILLISECONDS);
            }
            this.d.put(aVar, aVar2);
            this.f1594c.put(aVar, schedule);
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(d.TAG, "sendTask failed.", th);
        }
    }

    public void removeTask(com.bytedance.apm6.util.timetask.a aVar) {
        try {
            this.f1593b.remove(this.d.remove(aVar));
            ScheduledFuture remove = this.f1594c.remove(aVar);
            if (remove != null) {
                remove.cancel(true);
            }
        } catch (Throwable th) {
            com.bytedance.apm6.util.log.b.e(d.TAG, "removeTask failed", th);
        }
    }

    /* compiled from: AsyncTaskManager.java */
    /* loaded from: classes.dex */
    private class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private com.bytedance.apm6.util.timetask.a f1596b;

        private a(com.bytedance.apm6.util.timetask.a aVar) {
            this.f1596b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.beginSection("APM-Task");
            try {
                this.f1596b.run();
            } catch (Throwable th) {
                com.bytedance.apm6.util.log.b.e(d.TAG, "thread " + Thread.currentThread().getName() + " exception", th);
            }
            l.endSection();
        }
    }
}
