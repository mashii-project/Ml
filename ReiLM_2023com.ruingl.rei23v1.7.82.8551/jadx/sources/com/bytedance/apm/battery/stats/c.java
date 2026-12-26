package com.bytedance.apm.battery.stats;

import com.bytedance.apm.battery.stats.info.b;
import com.bytedance.apm.core.ActivityLifeObserver;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: AbsHookStatsTask.java */
/* loaded from: classes.dex */
public abstract class c<T extends com.bytedance.apm.battery.stats.info.b> implements h {

    /* renamed from: a, reason: collision with root package name */
    long f625a;
    private String d;

    /* renamed from: c, reason: collision with root package name */
    ConcurrentHashMap<Integer, T> f627c = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    boolean f626b = ActivityLifeObserver.getInstance().isForeground();

    protected abstract void a(T t, long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(String str) {
        this.d = str;
    }

    public String getType() {
        return this.d;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onFront() {
        this.f626b = true;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onBack() {
        this.f626b = false;
    }

    @Override // com.bytedance.apm.battery.stats.h
    public void onTimer() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.f627c.size() != 0) {
            long j = this.f625a;
            if (currentTimeMillis - j >= 600000) {
                a(j, currentTimeMillis);
            }
        }
        this.f625a = currentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(long j, long j2) {
        Iterator<Map.Entry<Integer, T>> it = this.f627c.entrySet().iterator();
        while (it.hasNext()) {
            T value = it.next().getValue();
            if (0 < value.endTime && value.endTime < value.startTime) {
                it.remove();
            } else if (0 < value.endTime && value.endTime < j) {
                it.remove();
            } else if (j2 >= value.startTime) {
                a(value, j, j2);
            }
        }
    }
}
