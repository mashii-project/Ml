package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class p implements ce<o> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<Context> f2914a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<q> f2915b;

    public p(ce<Context> ceVar, ce<q> ceVar2) {
        this.f2914a = ceVar;
        this.f2915b = ceVar2;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ o a() {
        return new o(((h) this.f2914a).a(), this.f2915b.a());
    }
}
