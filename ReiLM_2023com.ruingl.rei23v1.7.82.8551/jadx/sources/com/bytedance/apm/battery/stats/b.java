package com.bytedance.apm.battery.stats;

import com.bytedance.apm.core.ActivityLifeObserver;

/* compiled from: AbsBatteryValueStats.java */
/* loaded from: classes.dex */
public abstract class b implements h {

    /* renamed from: b, reason: collision with root package name */
    private String f621b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f622c = com.bytedance.apm.c.isMainProcess();

    /* renamed from: a, reason: collision with root package name */
    boolean f620a = ActivityLifeObserver.getInstance().isForeground();

    protected abstract void b(boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str) {
        this.f621b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a() {
        return this.f622c;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onFront() {
        this.f620a = true;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onBack() {
        this.f620a = false;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onTimer() {
        a(this.f620a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final boolean z) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.battery.stats.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.b(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z, long j) {
        com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(z, System.currentTimeMillis(), this.f621b, j));
    }
}
