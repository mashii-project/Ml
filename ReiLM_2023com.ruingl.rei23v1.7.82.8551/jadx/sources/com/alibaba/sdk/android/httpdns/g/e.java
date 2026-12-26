package com.alibaba.sdk.android.httpdns.g;

import com.alibaba.sdk.android.httpdns.g.g;

/* loaded from: classes.dex */
public class e implements g.a {

    /* renamed from: a, reason: collision with root package name */
    com.alibaba.sdk.android.httpdns.f.b f275a;

    public e(com.alibaba.sdk.android.httpdns.f.b bVar) {
        this.f275a = bVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(d dVar) {
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(d dVar, Object obj) {
    }

    @Override // com.alibaba.sdk.android.httpdns.g.g.a
    public void a(d dVar, Throwable th) {
        if (this.f275a != null) {
            if (dVar.i().contains("/ss")) {
                this.f275a.a(dVar.h(), com.alibaba.sdk.android.httpdns.f.c.a(th) + "", com.alibaba.sdk.android.httpdns.f.c.m35a(th), 0);
                return;
            }
            this.f275a.a(dVar.h(), com.alibaba.sdk.android.httpdns.f.c.a(th) + "", com.alibaba.sdk.android.httpdns.f.c.m35a(th), 0, 0);
        }
    }
}
