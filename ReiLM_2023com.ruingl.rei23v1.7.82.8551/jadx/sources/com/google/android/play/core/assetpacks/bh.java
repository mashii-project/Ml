package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class bh implements a {
    private com.google.android.play.core.internal.ce<b> A;

    /* renamed from: a, reason: collision with root package name */
    private final l f3012a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.play.core.internal.ce<Context> f3013b;

    /* renamed from: c, reason: collision with root package name */
    private com.google.android.play.core.internal.ce<cv> f3014c;
    private com.google.android.play.core.internal.ce<au> d;
    private com.google.android.play.core.internal.ce<bo> e;
    private com.google.android.play.core.internal.ce<an> f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.play.core.internal.ce<String> f3015g;
    private com.google.android.play.core.internal.ce<t> h;
    private com.google.android.play.core.internal.ce<Executor> i;
    private com.google.android.play.core.internal.ce<ca> j;
    private com.google.android.play.core.internal.ce<ar> k;
    private com.google.android.play.core.internal.ce<bj> l;
    private com.google.android.play.core.internal.ce<dd> m;
    private com.google.android.play.core.internal.ce<co> n;
    private com.google.android.play.core.internal.ce<com.google.android.play.core.common.a> o;
    private com.google.android.play.core.internal.ce<ct> p;
    private com.google.android.play.core.internal.ce<cx> q;
    private com.google.android.play.core.internal.ce<bc> r;
    private com.google.android.play.core.internal.ce<cd> s;
    private com.google.android.play.core.internal.ce<bl> t;
    private com.google.android.play.core.internal.ce<be> u;
    private com.google.android.play.core.internal.ce<Executor> v;
    private com.google.android.play.core.internal.ce<cj> w;
    private com.google.android.play.core.internal.ce<com.google.android.play.core.splitinstall.p> x;
    private com.google.android.play.core.internal.ce<i> y;
    private com.google.android.play.core.internal.ce<AssetPackManager> z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ bh(l lVar) {
        s sVar;
        s sVar2;
        s sVar3;
        s sVar4;
        this.f3012a = lVar;
        p pVar = new p(lVar);
        this.f3013b = pVar;
        com.google.android.play.core.internal.ce<cv> b2 = com.google.android.play.core.internal.cc.b(new cp(pVar, (char[]) null));
        this.f3014c = b2;
        this.d = com.google.android.play.core.internal.cc.b(new n(this.f3013b, b2, (short[]) null));
        sVar = bp.f3037a;
        com.google.android.play.core.internal.ce<bo> b3 = com.google.android.play.core.internal.cc.b(sVar);
        this.e = b3;
        this.f = com.google.android.play.core.internal.cc.b(new n(this.f3013b, b3, (char[]) null));
        this.f3015g = com.google.android.play.core.internal.cc.b(new q(this.f3013b));
        this.h = new com.google.android.play.core.internal.cb();
        sVar2 = m.f3163a;
        com.google.android.play.core.internal.ce<Executor> b4 = com.google.android.play.core.internal.cc.b(sVar2);
        this.i = b4;
        this.j = com.google.android.play.core.internal.cc.b(new cb(this.d, this.h, this.e, b4));
        com.google.android.play.core.internal.cb cbVar = new com.google.android.play.core.internal.cb();
        this.k = cbVar;
        this.l = com.google.android.play.core.internal.cc.b(new cb(this.d, this.h, cbVar, this.e, (byte[]) null));
        this.m = com.google.android.play.core.internal.cc.b(new cp(this.d, (short[]) null));
        this.n = com.google.android.play.core.internal.cc.b(new cp(this.d));
        com.google.android.play.core.internal.ce<com.google.android.play.core.common.a> b5 = com.google.android.play.core.internal.cc.b(com.google.android.play.core.common.c.b());
        this.o = b5;
        this.p = com.google.android.play.core.internal.cc.b(new cu(this.d, this.h, this.j, this.i, this.e, b5));
        this.q = com.google.android.play.core.internal.cc.b(new n(this.d, this.h, (int[]) null));
        com.google.android.play.core.internal.ce<bc> b6 = com.google.android.play.core.internal.cc.b(new cp(this.h, (byte[]) null));
        this.r = b6;
        com.google.android.play.core.internal.ce<cd> b7 = com.google.android.play.core.internal.cc.b(new cb(this.j, this.d, b6, this.o, (char[]) null));
        this.s = b7;
        this.t = com.google.android.play.core.internal.cc.b(new bm(this.j, this.h, this.l, this.m, this.n, this.p, this.q, b7));
        sVar3 = bf.f3010a;
        this.u = com.google.android.play.core.internal.cc.b(sVar3);
        sVar4 = r.f3174a;
        com.google.android.play.core.internal.ce<Executor> b8 = com.google.android.play.core.internal.cc.b(sVar4);
        this.v = b8;
        com.google.android.play.core.internal.cb.b(this.k, com.google.android.play.core.internal.cc.b(new bm(this.f3013b, this.j, this.t, this.h, this.e, this.u, this.i, b8, null)));
        com.google.android.play.core.internal.ce<cj> b9 = com.google.android.play.core.internal.cc.b(new cu(this.f3015g, this.k, this.e, this.f3013b, this.f3014c, this.i, null));
        this.w = b9;
        com.google.android.play.core.internal.cb.b(this.h, com.google.android.play.core.internal.cc.b(new o(this.f3013b, this.f, b9)));
        com.google.android.play.core.internal.ce<com.google.android.play.core.splitinstall.p> b10 = com.google.android.play.core.internal.cc.b(com.google.android.play.core.appupdate.g.b(this.f3013b));
        this.x = b10;
        com.google.android.play.core.internal.ce<i> b11 = com.google.android.play.core.internal.cc.b(new j(this.d, this.h, this.k, b10, this.j, this.e, this.u, this.i, this.o));
        this.y = b11;
        this.z = com.google.android.play.core.internal.cc.b(new n(b11, this.f3013b));
        this.A = com.google.android.play.core.internal.cc.b(new n(this.f3013b, this.d, (byte[]) null));
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final AssetPackManager a() {
        return this.z.a();
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final void b(AssetPackExtractionService assetPackExtractionService) {
        assetPackExtractionService.f2935a = this.A.a();
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final void c(ExtractionForegroundService extractionForegroundService) {
        extractionForegroundService.f2937a = p.c(this.f3012a);
        extractionForegroundService.f2938b = this.y.a();
    }
}
