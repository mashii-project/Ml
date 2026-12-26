package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class w implements ce<v> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<au> f3426a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<s> f3427b;

    /* renamed from: c, reason: collision with root package name */
    private final ce<p> f3428c;
    private final ce<av> d;

    public w(ce<au> ceVar, ce<s> ceVar2, ce<p> ceVar3, ce<av> ceVar4) {
        this.f3426a = ceVar;
        this.f3427b = ceVar2;
        this.f3428c = ceVar3;
        this.d = ceVar4;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ v a() {
        return new v(this.f3426a.a(), this.f3427b.a(), this.f3428c.a(), this.d.a());
    }
}
