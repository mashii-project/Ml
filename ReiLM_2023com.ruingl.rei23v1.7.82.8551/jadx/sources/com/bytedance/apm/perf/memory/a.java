package com.bytedance.apm.perf.memory;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.bytedance.apm.c;
import com.bytedance.apm.logging.e;
import com.bytedance.monitor.util.thread.d;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: DetectActivityLeakTask.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f985a = "DetectActivityLeakTask";

    /* renamed from: b, reason: collision with root package name */
    private static final String f986b = "LeakCheck-Thread";

    /* renamed from: c, reason: collision with root package name */
    private static final String f987c = "activity_leak_switch";
    private static final long d = 60000;
    private static a h = new a();
    private static boolean i = false;
    private Handler e;
    private ReferenceQueue<Object> f;

    /* renamed from: g, reason: collision with root package name */
    private Set<String> f988g;
    private com.bytedance.apm.config.b j;
    private long k;
    private volatile d l;

    public static void init(Application application, com.bytedance.apm.config.b bVar) {
        if (application == null || bVar == null || i) {
            return;
        }
        i = true;
        h.run(application, bVar);
    }

    public void run(Application application, com.bytedance.apm.config.b bVar) {
        this.j = bVar;
        this.k = bVar.getWaitDetectActivityTimeMs();
        long currentTimeMillis = System.currentTimeMillis();
        a(application);
        if (c.isDebugMode()) {
            e.i(f985a, "initActivityLeakCheck done, cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
        }
    }

    private void a(Application application) {
        this.e = new Handler(Looper.getMainLooper());
        this.f = new ReferenceQueue<>();
        this.f988g = new CopyOnWriteArraySet();
        this.l = com.bytedance.monitor.util.thread.c.getAsyncTaskManagerInstance();
        application.registerActivityLifecycleCallbacks(new com.bytedance.apm.perf.memory.utils.d() { // from class: com.bytedance.apm.perf.memory.a.1
            @Override // com.bytedance.apm.perf.memory.utils.d, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                boolean serviceSwitch = com.bytedance.apm.samplers.c.getServiceSwitch(a.f987c);
                if (c.isDebugMode()) {
                    e.i(a.f985a, "activity_leak_switch : " + serviceSwitch);
                }
                if (serviceSwitch) {
                    String uuid = UUID.randomUUID().toString();
                    a.this.f988g.add(uuid);
                    com.bytedance.apm.perf.memory.utils.b bVar = new com.bytedance.apm.perf.memory.utils.b(activity, uuid, "", a.this.f);
                    String d2 = a.this.d(activity);
                    if (c.isDebugMode()) {
                        e.i(a.f985a, "Wait Check Leak:" + d2);
                    }
                    a.this.a(bVar, d2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.bytedance.apm.perf.memory.utils.b bVar, final String str) {
        if (this.l == null) {
            return;
        }
        this.l.postDelayed(com.bytedance.monitor.util.thread.c.wrapLightWeightTask(f986b, new Runnable() { // from class: com.bytedance.apm.perf.memory.a.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.d();
                    if (!a.this.a(bVar)) {
                        if (a.this.j.isGcDetect()) {
                            a.this.c();
                            a.this.d();
                            if (!a.this.a(bVar)) {
                                a.this.b(bVar, str);
                                return;
                            } else {
                                if (c.isDebugMode()) {
                                    e.d(a.f985a, "No Leak:" + str);
                                    return;
                                }
                                return;
                            }
                        }
                        a.this.b(bVar, str);
                        return;
                    }
                    if (c.isDebugMode()) {
                        e.d(a.f985a, "No Leak First Check:" + str);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }), a());
    }

    private long a() {
        if (this.k <= 0) {
            this.k = 60000L;
        }
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bytedance.apm.perf.memory.utils.b bVar, String str) {
        if (c.isDebugMode()) {
            e.e(f985a, "Leak:" + str);
        }
        Activity activity = (Activity) bVar.get();
        if (activity == null) {
            return;
        }
        if (this.j.isUnbindActivityLeak()) {
            a(activity);
        }
        if (this.j.isReportActivityLeakEvent()) {
            b(activity);
        }
        this.f988g.remove(bVar.key);
        b activityLeakListener = this.j.getActivityLeakListener();
        if (activityLeakListener != null) {
            activityLeakListener.onActivityLeaked(activity);
        }
    }

    private void a(final Activity activity) {
        this.e.post(new Runnable() { // from class: com.bytedance.apm.perf.memory.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.c(activity);
            }
        });
    }

    private void b() {
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        long currentTimeMillis = System.currentTimeMillis();
        Runtime.getRuntime().gc();
        b();
        System.runFinalization();
        if (c.isDebugMode()) {
            e.i(f985a, "GC time done, cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
        }
    }

    private void b(Activity activity) {
        if (activity == null) {
            return;
        }
        com.bytedance.apm.perf.memory.utils.a.uploadLeakEvent(activity.getClass().getName());
        if (c.isDebugMode()) {
            e.i(f985a, "upload leak activity:" + activity.getLocalClassName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final Activity activity) {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.apm.perf.memory.a.4
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                com.bytedance.apm.perf.memory.utils.a.unbindDrawables(activity);
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(Activity activity) {
        return activity.getLocalClassName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        while (true) {
            com.bytedance.apm.perf.memory.utils.b bVar = (com.bytedance.apm.perf.memory.utils.b) this.f.poll();
            if (bVar == null) {
                return;
            } else {
                this.f988g.remove(bVar.key);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.bytedance.apm.perf.memory.utils.b bVar) {
        return !this.f988g.contains(bVar.key);
    }
}
