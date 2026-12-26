package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class e implements ce<d> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<o> f2894a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<a> f2895b;

    /* renamed from: c, reason: collision with root package name */
    private final ce<Context> f2896c;

    public e(ce<o> ceVar, ce<a> ceVar2, ce<Context> ceVar3) {
        this.f2894a = ceVar;
        this.f2895b = ceVar2;
        this.f2896c = ceVar3;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ d a() {
        return new d(this.f2894a.a(), this.f2895b.a(), ((h) this.f2896c).a());
    }
}
