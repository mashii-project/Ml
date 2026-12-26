package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.bh;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class ab implements ce<SplitInstallManager> {

    /* renamed from: a, reason: collision with root package name */
    private final x f3330a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<i> f3331b;

    public ab(x xVar, ce<i> ceVar) {
        this.f3330a = xVar;
        this.f3331b = ceVar;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ SplitInstallManager a() {
        i a2 = this.f3331b.a();
        bh.k(a2);
        return a2;
    }
}
