package com.bytedance.apm6.cpu.exception.normal;

import android.app.Activity;

/* compiled from: NormalCpuExceptionPolicy.java */
/* loaded from: classes.dex */
public class d extends com.bytedance.apm6.service.lifecycle.b implements com.bytedance.apm6.cpu.exception.f {

    /* renamed from: a, reason: collision with root package name */
    private volatile com.bytedance.apm6.cpu.exception.d f1418a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.apm6.service.lifecycle.a f1419b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.apm6.cpu.exception.g f1420c;
    private com.bytedance.apm6.cpu.exception.g d;
    private com.bytedance.apm6.cpu.exception.g e;
    private com.bytedance.apm6.cpu.exception.g f;

    /* renamed from: g, reason: collision with root package name */
    private com.bytedance.apm6.cpu.exception.g f1421g;

    public d() {
        com.bytedance.apm6.service.lifecycle.a aVar = (com.bytedance.apm6.service.lifecycle.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.service.lifecycle.a.class);
        this.f1419b = aVar;
        this.f1418a = new com.bytedance.apm6.cpu.exception.d(aVar);
        this.f1420c = new f(this.f1418a);
        this.d = new g(this.f1418a);
        this.e = new h(this.f1418a);
        this.f = new c(this.f1418a);
        this.f1421g = new e(this.f1418a);
        this.f1418a.init(this.f1420c, this.d, this.e, this.f, this.f1421g);
        this.f1419b.register(this);
    }

    @Override // com.bytedance.apm6.cpu.exception.f
    public void startDetect(com.bytedance.apm6.cpu.config.c cVar) {
        this.f1418a.start(cVar);
    }

    @Override // com.bytedance.apm6.cpu.exception.f
    public void stopDetect() {
        this.f1418a.stop();
    }

    @Override // com.bytedance.apm6.service.lifecycle.b, com.bytedance.apm6.service.lifecycle.c
    public void onFront(Activity activity) {
        this.f1418a.onLifeCycleChange(false);
    }

    @Override // com.bytedance.apm6.service.lifecycle.b, com.bytedance.apm6.service.lifecycle.c
    public void onBackground(Activity activity) {
        this.f1418a.onLifeCycleChange(true);
    }
}
