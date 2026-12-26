package com.bytedance.apm.block.trace;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.monitor.collector.o;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MainThreadMonitor.java */
/* loaded from: classes.dex */
public class g implements b, IActivityLifeObserver {
    public static final int CALLBACK_INPUT = 0;

    /* renamed from: c, reason: collision with root package name */
    private static final String f692c = "MainThreadMonitor";
    private static final String d = "addCallbackLocked";
    private static final String e = "FRAME_CALLBACK_TOKEN";
    private static final g s = new g();

    /* renamed from: a, reason: collision with root package name */
    final com.bytedance.apm.thread.d f693a;

    /* renamed from: b, reason: collision with root package name */
    Runnable f694b;
    private volatile boolean f;
    private Object l;
    private Object[] m;
    private long[] n;
    private Method o;
    private Choreographer p;
    private long r;
    private boolean t;
    public final f mainThreadInfo = new f();

    /* renamed from: g, reason: collision with root package name */
    private long[] f695g = new long[4];
    private final List<com.bytedance.apm.block.a> h = new CopyOnWriteArrayList();
    private boolean i = false;
    private boolean j = false;
    private boolean k = false;
    private boolean q = false;

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onChange(Activity activity, Fragment fragment) {
    }

    public static g getMonitor() {
        return s;
    }

    private g() {
        com.bytedance.apm.thread.d dVar = new com.bytedance.apm.thread.d(com.bytedance.apm.constant.b.APM_INNER_LOOPER_COST);
        this.f693a = dVar;
        this.r = -1L;
        dVar.start();
    }

    public boolean isInit() {
        return this.t;
    }

    public void init() {
        if (this.t) {
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new AssertionError("must be init in main thread!");
        }
        ActivityLifeObserver.getInstance().register(this);
        com.bytedance.monitor.collector.j.init();
        com.bytedance.monitor.collector.j.setFirstListener(new com.bytedance.monitor.collector.a() { // from class: com.bytedance.apm.block.trace.g.1
            @Override // com.bytedance.monitor.collector.a
            public boolean isValid() {
                return g.this.f;
            }

            @Override // com.bytedance.monitor.collector.a
            public void dispatchStart(String str) {
                super.dispatchStart(str);
                g.this.a(str);
            }

            @Override // com.bytedance.monitor.collector.a
            public void dispatchEnd(String str) {
                super.dispatchEnd(str);
                g.this.a();
            }
        });
        this.t = true;
    }

    public void setFullFpsTracer(boolean z) {
        this.i = z;
    }

    public com.bytedance.apm.thread.d getThreadWithHandler() {
        return this.f693a;
    }

    public void addObserver(com.bytedance.apm.block.a aVar) {
        if (!this.f) {
            onStart();
        }
        if (this.h.contains(aVar)) {
            return;
        }
        this.h.add(aVar);
    }

    public void removeObserver(com.bytedance.apm.block.a aVar) {
        this.h.remove(aVar);
        if (this.h.isEmpty()) {
            onStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        this.k = true;
        this.f695g[0] = com.bytedance.monitor.collector.a.uptime;
        this.f695g[2] = com.bytedance.monitor.collector.a.cpuTime;
        List<com.bytedance.apm.block.a> list = this.h;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.apm.block.a aVar = list.get(i);
            if (!aVar.isDispatchBegin()) {
                aVar.dispatchBegin(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        boolean z;
        boolean z2 = this.j;
        if (this.i && z2) {
            c();
            final long j = com.bytedance.monitor.collector.a.uptime;
            final long j2 = this.r;
            if (this.n != null) {
                if (o.getInstance().getFrameCallback() != null) {
                    o.getInstance().getFrameCallback().doFrame(this.n);
                }
                e.getInstance().doFrame(this.n, j);
            }
            this.f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.g.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it = g.this.h.iterator();
                    while (it.hasNext()) {
                        ((com.bytedance.apm.block.a) it.next()).doFrame(ActivityLifeObserver.getInstance().getTopActivityClassName(), j2, j);
                    }
                }
            });
        }
        this.f695g[1] = com.bytedance.monitor.collector.a.uptime;
        this.f695g[3] = com.bytedance.monitor.collector.a.cpuTime;
        List<com.bytedance.apm.block.a> list = this.h;
        int size = list.size();
        int i = 0;
        while (i < size) {
            com.bytedance.apm.block.a aVar = list.get(i);
            if (aVar.isDispatchBegin()) {
                long[] jArr = this.f695g;
                z = z2;
                aVar.dispatchEnd(jArr[0], jArr[2], jArr[1], jArr[3], z);
            } else {
                z = z2;
            }
            i++;
            z2 = z;
        }
        this.mainThreadInfo.reset();
        this.k = false;
    }

    @Override // com.bytedance.apm.block.trace.b
    public synchronized void onStart() {
        if (com.bytedance.apm.c.isMainProcessSimple()) {
            if (!this.t) {
                throw new RuntimeException("never init!");
            }
            if (!this.f) {
                this.f = true;
            }
            if (this.i && Build.VERSION.SDK_INT >= 16) {
                a(this.f694b);
            }
        }
    }

    @Override // com.bytedance.apm.block.trace.b
    public synchronized void onStop() {
        if (com.bytedance.apm.c.isMainProcess()) {
            if (!this.t) {
                throw new RuntimeException("MainThreadMonitor is never init!");
            }
            if (this.f) {
                this.f = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(Runnable runnable) {
        if (this.f) {
            if (this.q) {
                return;
            }
            try {
                synchronized (this.l) {
                    Method method = this.o;
                    if (method != null) {
                        method.invoke(this.m[0], -1L, runnable, null);
                        this.q = true;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private void b() {
        this.j = true;
    }

    private void c() {
        if (Build.VERSION.SDK_INT >= 16) {
            a(this.f694b);
        }
        this.j = false;
    }

    public void doInputCallbackHook() {
        try {
            if (Build.VERSION.SDK_INT > 22) {
                long[] jArr = this.n;
                if (jArr == null) {
                    this.r = com.bytedance.monitor.collector.a.uptime;
                } else {
                    this.r = jArr[1] / 1000000;
                }
            } else {
                this.r = com.bytedance.monitor.collector.a.uptime;
            }
            b();
        } finally {
            this.q = false;
        }
    }

    @Override // com.bytedance.apm.block.trace.b
    public boolean isAlive() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T a(Object obj, String str) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return (T) declaredField.get(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T b(Object obj, String str) {
        try {
            Field field = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(obj.getClass(), str);
            field.setAccessible(true);
            return (T) field.get(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Method a(Object obj, String str, Class<?>... clsArr) {
        try {
            Method declaredMethod = obj.getClass().getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Method reflectHideMethod(Class cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(cls, str, clsArr);
            method.setAccessible(true);
            return method;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16 && this.p == null && this.i) {
            try {
                this.p = Choreographer.getInstance();
            } catch (Exception unused) {
            }
            com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.block.trace.g.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        g.this.f694b = new Runnable() { // from class: com.bytedance.apm.block.trace.g.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    g.this.doInputCallbackHook();
                                } catch (Throwable unused2) {
                                }
                            }
                        };
                        g gVar = g.this;
                        gVar.l = gVar.a(gVar.p, "mLock");
                        if (g.this.l == null) {
                            g gVar2 = g.this;
                            gVar2.l = gVar2.b(gVar2.p, "mLock");
                        }
                        g gVar3 = g.this;
                        gVar3.m = (Object[]) gVar3.a(gVar3.p, "mCallbackQueues");
                        if (g.this.m == null) {
                            g gVar4 = g.this;
                            gVar4.m = (Object[]) gVar4.b(gVar4.p, "mCallbackQueues");
                        }
                        if (Build.VERSION.SDK_INT == 28) {
                            g gVar5 = g.this;
                            gVar5.n = (long[]) gVar5.b(gVar5.b(gVar5.p, "mFrameInfo"), "mFrameInfo");
                        } else if (Build.VERSION.SDK_INT > 28) {
                            g gVar6 = g.this;
                            gVar6.n = (long[]) gVar6.b(gVar6.b(gVar6.p, "mFrameInfo"), "frameInfo");
                        } else if (Build.VERSION.SDK_INT > 22) {
                            g gVar7 = g.this;
                            gVar7.n = (long[]) gVar7.a(gVar7.a(gVar7.p, "mFrameInfo"), "mFrameInfo");
                        }
                        if (g.this.n == null && Build.VERSION.SDK_INT > 22) {
                            com.bytedance.services.apm.api.b.ensureNotReachHere("FrameInfoIsNull");
                        }
                        if (g.this.l == null) {
                            com.bytedance.services.apm.api.b.ensureNotReachHere("CallbackQueueLockIsNull");
                        }
                        if (g.this.m == null) {
                            com.bytedance.services.apm.api.b.ensureNotReachHere("callbackQueuesIsNull");
                        }
                        g gVar8 = g.this;
                        gVar8.o = gVar8.a(gVar8.m[0], g.d, (Class<?>[]) new Class[]{Long.TYPE, Object.class, Object.class});
                        if (Build.VERSION.SDK_INT >= 16) {
                            g gVar9 = g.this;
                            gVar9.a(gVar9.f694b);
                        }
                    } catch (Exception e2) {
                        com.bytedance.services.apm.api.b.ensureNotReachHere(e2, "MainThreadMonitor_fullFps");
                    }
                }
            });
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Window window = activity.getWindow();
                window.setCallback(new j(window.getCallback()) { // from class: com.bytedance.apm.block.trace.g.4
                    @Override // android.view.Window.Callback
                    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
                        if (!g.this.k) {
                            g.this.mainThreadInfo.addInputEventInfo(keyEvent.getEventTime());
                        }
                        return this.f710b.dispatchKeyEvent(keyEvent);
                    }

                    @Override // android.view.Window.Callback
                    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                        if (!g.this.k) {
                            g.this.mainThreadInfo.addInputEventInfo(motionEvent.getEventTime());
                        }
                        return this.f710b.dispatchTouchEvent(motionEvent);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }
}
