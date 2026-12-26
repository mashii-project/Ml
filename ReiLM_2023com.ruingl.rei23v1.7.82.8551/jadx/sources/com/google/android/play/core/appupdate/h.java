package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.bh;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class h implements ce<Context> {

    /* renamed from: a, reason: collision with root package name */
    private final f f2900a;

    public h(f fVar) {
        this.f2900a = fVar;
    }

    @Override // com.google.android.play.core.internal.ce
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        Context a2 = this.f2900a.a();
        bh.k(a2);
        return a2;
    }
}
