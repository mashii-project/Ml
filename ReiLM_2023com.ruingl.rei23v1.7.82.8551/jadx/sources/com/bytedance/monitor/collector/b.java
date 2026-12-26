package com.bytedance.monitor.collector;

import android.util.Pair;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: AbsMonitor.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    protected String f2486a;

    /* renamed from: c, reason: collision with root package name */
    protected int f2488c;
    protected com.bytedance.monitor.util.thread.d e;

    /* renamed from: b, reason: collision with root package name */
    protected int f2487b = 0;
    protected volatile boolean d = false;

    /* compiled from: AbsMonitor.java */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface a {
        public static final int ASCRIBE = 3;
        public static final int NORMAL = 1;
        public static final int OFFLINE = 2;
        public static final int TURNOFF = 0;
    }

    protected abstract void a(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, long j2, long j3) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<String, ?> dumpInfo() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<String, ?> dumpInfosRange(long j, long j2) {
        return null;
    }

    public b(int i, String str) {
        this.f2488c = 1;
        this.f2486a = str;
        this.f2488c = i;
        o.getInstance().addCollector(this);
        this.e = com.bytedance.monitor.util.thread.c.getAsyncTaskManagerInstance();
    }

    public String getMonitorType() {
        return this.f2486a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        if (this.f2487b < 0) {
            throw new IllegalStateException("collector has destroyed, can not start.");
        }
        this.f2487b = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        this.f2487b = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.d = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.d = false;
    }

    public final void refreshConfig(final int i) {
        com.bytedance.monitor.util.thread.e wrapLightWeightTask = com.bytedance.monitor.util.thread.c.wrapLightWeightTask("refreshConfig", new Runnable() { // from class: com.bytedance.monitor.collector.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f2487b > -1 && b.this.f2487b == 2) {
                    int i2 = b.this.f2488c;
                    int i3 = i;
                    if (i2 != i3) {
                        b.this.f2488c = i3;
                        b.this.a(i);
                    }
                }
            }
        });
        com.bytedance.monitor.util.thread.d dVar = this.e;
        if (dVar != null) {
            dVar.post(wrapLightWeightTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void destroy() {
        this.f2487b = -1;
    }
}
