package com.bytedance.apm6.cpu.exception.normal;

/* compiled from: NormalCoolDownState.java */
/* loaded from: classes.dex */
class c extends com.bytedance.apm6.cpu.exception.a {

    /* renamed from: c, reason: collision with root package name */
    private static final long f1415c = 120000;
    private static final long d = 1200000;
    private com.bytedance.apm6.util.timetask.a e;
    private volatile boolean f;

    public c(final com.bytedance.apm6.cpu.exception.d dVar) {
        super(dVar);
        this.f = false;
        this.e = new com.bytedance.apm6.util.timetask.a(a(), 0L) { // from class: com.bytedance.apm6.cpu.exception.normal.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.a("cool down task run, is back?: " + c.this.f);
                dVar.onIdle();
            }
        };
    }

    private long a() {
        return this.f ? 1200000L : 120000L;
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onEnterThisState(com.bytedance.apm6.cpu.config.c cVar, boolean z) {
        super.onEnterThisState(cVar, z);
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).sendTask(this.e);
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onStopDetect() {
        super.onStopDetect();
        com.bytedance.apm6.util.timetask.b.getInstance(com.bytedance.apm6.util.timetask.c.LIGHT_WEIGHT).removeTask(this.e);
    }

    @Override // com.bytedance.apm6.cpu.exception.a, com.bytedance.apm6.cpu.exception.g
    public void onLifeCycleChange(boolean z) {
        super.onLifeCycleChange(z);
        this.f = z;
    }

    @Override // com.bytedance.apm6.cpu.exception.g
    public com.bytedance.apm6.cpu.exception.h provideType() {
        return com.bytedance.apm6.cpu.exception.h.COOL_DOWN;
    }
}
