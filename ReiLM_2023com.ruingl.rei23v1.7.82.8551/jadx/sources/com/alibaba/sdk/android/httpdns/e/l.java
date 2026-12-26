package com.alibaba.sdk.android.httpdns.e;

/* loaded from: classes.dex */
public class l implements e {

    /* renamed from: a, reason: collision with root package name */
    private s f255a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.h.a f43a;

    public l(com.alibaba.sdk.android.httpdns.h.a aVar, s sVar) {
        this.f43a = aVar;
        this.f255a = sVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.e.e
    public void a(com.alibaba.sdk.android.httpdns.d.d dVar, com.alibaba.sdk.android.httpdns.g.d dVar2, com.alibaba.sdk.android.httpdns.g.i<h> iVar) {
        try {
            dVar.m19a().execute(new com.alibaba.sdk.android.httpdns.g.f(new com.alibaba.sdk.android.httpdns.g.k(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.c(dVar2, new i()), new com.alibaba.sdk.android.httpdns.g.e(com.alibaba.sdk.android.httpdns.f.b.a(dVar.getAccountId()))), new p(dVar, this.f43a, this.f255a)), 1), iVar));
        } catch (Throwable th) {
            iVar.b(th);
        }
    }
}
