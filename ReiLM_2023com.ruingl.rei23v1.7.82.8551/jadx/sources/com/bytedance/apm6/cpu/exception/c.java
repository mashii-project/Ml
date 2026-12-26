package com.bytedance.apm6.cpu.exception;

import com.bytedance.apm6.cpu.a;

/* compiled from: CpuExceptionManager.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1395a;

    /* renamed from: b, reason: collision with root package name */
    private f f1396b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.apm6.cpu.config.c f1397c;
    private boolean d;
    private long e;
    private a.c f;

    /* renamed from: g, reason: collision with root package name */
    private a.b f1398g;

    @Deprecated
    private boolean h;

    private c() {
        this.f1396b = new com.bytedance.apm6.cpu.exception.normal.d();
    }

    /* compiled from: CpuExceptionManager.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final c f1399a = new c();

        private a() {
        }
    }

    public static c getInstance() {
        return a.f1399a;
    }

    public synchronized void updateConfig(com.bytedance.apm6.cpu.config.c cVar) {
        if (cVar == null) {
            return;
        }
        if (com.bytedance.apm6.foundation.context.a.isMainProcess() || cVar.isCollectAllProcess()) {
            this.f1397c = cVar;
            if (this.h) {
                if (!this.f1395a) {
                    this.f1395a = true;
                    this.d = true;
                    this.f1396b.startDetect(cVar);
                }
                return;
            }
            if (cVar.isOpen()) {
                this.f1395a = true;
                this.d = true;
                this.f1396b.startDetect(cVar);
            } else {
                this.f1395a = false;
                this.f1396b.stopDetect();
            }
        }
    }

    @Deprecated
    public synchronized void forceOpen() {
        this.h = true;
    }

    public synchronized void forceOpenNoStack() {
        com.bytedance.apm6.cpu.config.c cVar;
        if (!this.f1395a && (cVar = this.f1397c) != null) {
            this.f1395a = true;
            this.d = false;
            this.f1396b.startDetect(cVar);
        }
    }

    public synchronized void stopForceOpenNoStack() {
        if (this.f1395a && !this.d) {
            this.f1395a = false;
            this.f1396b.stopDetect();
        }
    }

    public synchronized boolean needFetchStack() {
        return this.d;
    }

    public long getLastExceptionTimestamp() {
        return this.e;
    }

    public void setLastExceptionTimestamp(long j) {
        this.e = j;
    }

    public a.c getExceptionListener() {
        return this.f;
    }

    public a.b getExceptionFilter() {
        return this.f1398g;
    }

    public void setExceptionListener(a.c cVar) {
        this.f = cVar;
    }

    public void setCpuFilterListener(a.b bVar) {
        this.f1398g = bVar;
    }
}
