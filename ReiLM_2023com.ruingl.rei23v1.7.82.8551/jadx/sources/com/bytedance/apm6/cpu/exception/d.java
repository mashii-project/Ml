package com.bytedance.apm6.cpu.exception;

/* compiled from: CpuExceptionStateMachine.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f1400a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1401b = false;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1402c;
    private com.bytedance.apm6.service.lifecycle.a d;
    private com.bytedance.watson.assist.api.c e;
    private g f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.apm6.cpu.config.c f1403g;
    private g h;
    private g i;
    private g j;
    private g k;
    private g l;

    public d(com.bytedance.apm6.service.lifecycle.a aVar) {
        this.d = aVar;
    }

    public void init(g gVar, g gVar2, g gVar3, g gVar4, g gVar5) {
        if (this.f1401b) {
            return;
        }
        this.h = gVar;
        this.i = gVar2;
        this.j = gVar3;
        this.k = gVar4;
        this.l = gVar5;
        try {
            this.e = com.bytedance.watson.assist.api.b.create(com.bytedance.apm.c.getContext());
        } catch (Throwable unused) {
        }
        this.f1401b = true;
    }

    public synchronized void start(com.bytedance.apm6.cpu.config.c cVar) {
        if (!this.f1400a && this.f1401b) {
            this.f1403g = cVar;
            boolean z = true;
            this.f1400a = true;
            b.initScene(com.bytedance.apm6.cpu.a.getInstance().getCpuSceneString());
            if (this.d.isForeground()) {
                z = false;
            }
            this.f1402c = z;
            onProcessDetect();
        }
    }

    public synchronized void stop() {
        g gVar = this.f;
        if (gVar != null && this.f1400a) {
            gVar.onStopDetect();
            this.f1400a = false;
        }
    }

    public synchronized void onIdle() {
        a(this.l);
    }

    public synchronized void onProcessDetect() {
        a(this.h);
    }

    public synchronized void onProcessDoubleDetect() {
        a(this.i);
    }

    public synchronized void onThreadDetect() {
        a(this.j);
    }

    public synchronized void onCoolDown() {
        a(this.k);
    }

    public synchronized void onLifeCycleChange(boolean z) {
        g gVar = this.f;
        if (gVar != null && this.f1400a) {
            if (this.f1402c == z) {
                return;
            }
            this.f1402c = z;
            gVar.onLifeCycleChange(z);
        }
    }

    public com.bytedance.watson.assist.api.c getAssistStat() {
        return this.e;
    }

    private void a(g gVar) {
        if (this.f1400a && this.f1401b) {
            this.f = gVar;
            com.bytedance.apm6.cpu.config.c cVar = this.f1403g;
            com.bytedance.apm6.service.lifecycle.a aVar = this.d;
            gVar.onEnterThisState(cVar, aVar == null || !aVar.isForeground());
            a();
        }
    }

    private void a() {
        if (com.bytedance.apm6.foundation.context.a.isDebugMode()) {
            com.bytedance.apm6.util.log.b.i(com.bytedance.apm6.cpu.d.TAG, "change cpu exception detect state: " + this.f);
        }
    }
}
