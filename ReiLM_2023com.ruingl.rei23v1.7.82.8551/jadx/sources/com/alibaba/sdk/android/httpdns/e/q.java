package com.alibaba.sdk.android.httpdns.e;

import com.moba.unityplugin.MobaGameActivityTags;

/* loaded from: classes.dex */
public class q implements e {

    /* renamed from: a, reason: collision with root package name */
    private s f265a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.h.a f52a;
    private int e = MobaGameActivityTags.MAIN_ALIVE_PUSH_START;
    private long d = 0;

    public q(com.alibaba.sdk.android.httpdns.h.a aVar, s sVar) {
        this.f52a = aVar;
        this.f265a = sVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.e.e
    public void a(com.alibaba.sdk.android.httpdns.d.d dVar, com.alibaba.sdk.android.httpdns.g.d dVar2, com.alibaba.sdk.android.httpdns.g.i<h> iVar) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.d < this.e) {
            iVar.b(com.alibaba.sdk.android.httpdns.j.b.f58a);
            return;
        }
        this.d = currentTimeMillis;
        try {
            dVar.m19a().execute(new com.alibaba.sdk.android.httpdns.g.f(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.c(dVar2, new i()), new com.alibaba.sdk.android.httpdns.g.e(com.alibaba.sdk.android.httpdns.f.b.a(dVar.getAccountId()))), new p(dVar, this.f52a, this.f265a)), iVar));
        } catch (Throwable th) {
            iVar.b(th);
        }
    }

    public void reset() {
        this.d = 0L;
    }
}
