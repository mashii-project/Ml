package com.google.android.play.core.assetpacks;

import android.content.Context;

/* loaded from: classes2.dex */
public final class p implements com.google.android.play.core.internal.ce<Context> {

    /* renamed from: a, reason: collision with root package name */
    private final l f3172a;

    public p(l lVar) {
        this.f3172a = lVar;
    }

    public static Context c(l lVar) {
        Context a2 = lVar.a();
        com.google.android.play.core.internal.bh.k(a2);
        return a2;
    }

    @Override // com.google.android.play.core.internal.ce
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Context a() {
        return c(this.f3172a);
    }
}
