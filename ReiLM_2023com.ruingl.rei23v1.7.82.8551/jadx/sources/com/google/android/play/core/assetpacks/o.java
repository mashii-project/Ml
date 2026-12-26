package com.google.android.play.core.assetpacks;

import android.content.Context;

/* loaded from: classes2.dex */
public final class o implements com.google.android.play.core.internal.ce<t> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce<Context> f3169a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce<an> f3170b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce<cj> f3171c;

    public o(com.google.android.play.core.internal.ce<Context> ceVar, com.google.android.play.core.internal.ce<an> ceVar2, com.google.android.play.core.internal.ce<cj> ceVar3) {
        this.f3169a = ceVar;
        this.f3170b = ceVar2;
        this.f3171c = ceVar3;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ t a() {
        t tVar = (t) (l.b(((p) this.f3169a).a()) == null ? com.google.android.play.core.internal.cc.c(this.f3170b).a() : com.google.android.play.core.internal.cc.c(this.f3171c).a());
        com.google.android.play.core.internal.bh.k(tVar);
        return tVar;
    }
}
