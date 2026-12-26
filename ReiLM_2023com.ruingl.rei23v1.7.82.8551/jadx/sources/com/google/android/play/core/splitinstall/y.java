package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.bh;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class y implements ce<Context> {

    /* renamed from: a, reason: collision with root package name */
    private final x f3430a;

    public y(x xVar) {
        this.f3430a = xVar;
    }

    @Override // com.google.android.play.core.internal.ce
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        Context b2 = this.f3430a.b();
        bh.k(b2);
        return b2;
    }
}
