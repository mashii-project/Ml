package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.g.g;

/* loaded from: classes.dex */
public class p implements g.a {

    /* renamed from: a, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.d.d f263a;

    /* renamed from: a, reason: collision with other field name */
    private s f50a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.h.a f51a;

    /* renamed from: c, reason: collision with root package name */
    private long f264c;

    public p(com.alibaba.sdk.android.httpdns.d.d dVar, com.alibaba.sdk.android.httpdns.h.a aVar, s sVar) {
        this.f263a = dVar;
        this.f51a = aVar;
        this.f50a = sVar;
    }

    private boolean a(Throwable th) {
        if (th instanceof com.alibaba.sdk.android.httpdns.g.b) {
            return ((com.alibaba.sdk.android.httpdns.g.b) th).f();
        }
        return true;
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar) {
        this.f264c = System.currentTimeMillis();
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar, Object obj) {
        s sVar;
        if (dVar.b() == RequestIpType.v6) {
            if (!this.f263a.m18a().e(dVar.h(), dVar.getPort()) || (sVar = this.f50a) == null) {
                return;
            }
        } else if (!this.f263a.m18a().d(dVar.h(), dVar.getPort()) || (sVar = this.f50a) == null) {
            return;
        }
        sVar.d();
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(com.alibaba.sdk.android.httpdns.g.d dVar, Throwable th) {
        boolean a2;
        int port;
        com.alibaba.sdk.android.httpdns.h.a aVar;
        long currentTimeMillis = System.currentTimeMillis() - this.f264c;
        if (a(th) || currentTimeMillis > dVar.getTimeout()) {
            if (dVar.b() == RequestIpType.v6) {
                a2 = this.f263a.m18a().c(dVar.h(), dVar.getPort());
                dVar.j(this.f263a.m18a().c());
                port = this.f263a.m18a().b();
            } else {
                a2 = this.f263a.m18a().a(dVar.h(), dVar.getPort());
                dVar.j(this.f263a.m18a().m10b());
                port = this.f263a.m18a().getPort();
            }
            dVar.setPort(port);
            if (a2 && (aVar = this.f51a) != null) {
                aVar.h();
            }
            s sVar = this.f50a;
            if (sVar != null) {
                sVar.c();
            }
        }
    }
}
