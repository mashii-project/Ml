package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class bm implements com.google.android.play.core.internal.ce<bl> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3028a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3029b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3030c;
    private final com.google.android.play.core.internal.ce d;
    private final com.google.android.play.core.internal.ce e;
    private final com.google.android.play.core.internal.ce f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3031g;
    private final com.google.android.play.core.internal.ce h;
    private final /* synthetic */ int i = 0;

    public bm(com.google.android.play.core.internal.ce<ca> ceVar, com.google.android.play.core.internal.ce<t> ceVar2, com.google.android.play.core.internal.ce<bj> ceVar3, com.google.android.play.core.internal.ce<dd> ceVar4, com.google.android.play.core.internal.ce<co> ceVar5, com.google.android.play.core.internal.ce<ct> ceVar6, com.google.android.play.core.internal.ce<cx> ceVar7, com.google.android.play.core.internal.ce<cd> ceVar8) {
        this.f3028a = ceVar;
        this.f3029b = ceVar2;
        this.f3030c = ceVar3;
        this.d = ceVar4;
        this.e = ceVar5;
        this.f = ceVar6;
        this.f3031g = ceVar7;
        this.h = ceVar8;
    }

    public bm(com.google.android.play.core.internal.ce<Context> ceVar, com.google.android.play.core.internal.ce<ca> ceVar2, com.google.android.play.core.internal.ce<bl> ceVar3, com.google.android.play.core.internal.ce<t> ceVar4, com.google.android.play.core.internal.ce<bo> ceVar5, com.google.android.play.core.internal.ce<be> ceVar6, com.google.android.play.core.internal.ce<Executor> ceVar7, com.google.android.play.core.internal.ce<Executor> ceVar8, byte[] bArr) {
        this.f3028a = ceVar;
        this.f3031g = ceVar2;
        this.h = ceVar3;
        this.f3029b = ceVar4;
        this.e = ceVar5;
        this.f = ceVar6;
        this.f3030c = ceVar7;
        this.d = ceVar8;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.play.core.assetpacks.bl, com.google.android.play.core.assetpacks.ar] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ bl a() {
        if (this.i == 0) {
            Object a2 = this.f3028a.a();
            return new bl((ca) a2, com.google.android.play.core.internal.cc.c(this.f3029b), (bj) this.f3030c.a(), (dd) this.d.a(), (co) this.e.a(), (ct) this.f.a(), (cx) this.f3031g.a(), (cd) this.h.a());
        }
        Context a3 = ((p) this.f3028a).a();
        Object a4 = this.f3031g.a();
        Object a5 = this.h.a();
        com.google.android.play.core.internal.ca c2 = com.google.android.play.core.internal.cc.c(this.f3029b);
        Object a6 = this.e.a();
        Object a7 = this.f.a();
        return new ar(a3, (ca) a4, (bl) a5, c2, (bo) a6, (be) a7, com.google.android.play.core.internal.cc.c(this.f3030c), com.google.android.play.core.internal.cc.c(this.d));
    }
}
