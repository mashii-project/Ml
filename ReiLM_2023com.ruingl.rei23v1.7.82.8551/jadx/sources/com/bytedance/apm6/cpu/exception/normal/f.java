package com.bytedance.apm6.cpu.exception.normal;

import com.bytedance.apm6.cpu.a;

/* compiled from: NormalProcessDetectState.java */
/* loaded from: classes.dex */
class f extends a {
    private static final long d = 30000;
    private static final long e = 600000;

    @Override // com.bytedance.apm6.cpu.exception.normal.a
    protected boolean b() {
        return false;
    }

    public f(com.bytedance.apm6.cpu.exception.d dVar) {
        super(dVar);
    }

    @Override // com.bytedance.apm6.cpu.exception.g
    public com.bytedance.apm6.cpu.exception.h provideType() {
        return com.bytedance.apm6.cpu.exception.h.PROCESS_DETECT;
    }

    @Override // com.bytedance.apm6.cpu.exception.normal.a
    protected long a() {
        return this.f1409c ? 600000L : 30000L;
    }

    @Override // com.bytedance.apm6.cpu.exception.normal.a
    protected boolean a(boolean z) {
        if (z) {
            a.b exceptionFilter = com.bytedance.apm6.cpu.exception.c.getInstance().getExceptionFilter();
            if (exceptionFilter != null && exceptionFilter.needFilter()) {
                return false;
            }
            this.f1393a.onProcessDoubleDetect();
        }
        return z;
    }
}
