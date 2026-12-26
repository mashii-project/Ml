package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.cc;
import com.google.android.play.core.internal.ce;
import com.google.android.play.core.splitinstall.testing.FakeSplitInstallManager;
import java.io.File;

/* loaded from: classes2.dex */
public final class j implements ce<i> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<v> f3374a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<FakeSplitInstallManager> f3375b;

    /* renamed from: c, reason: collision with root package name */
    private final ce<File> f3376c;

    public j(ce<v> ceVar, ce<FakeSplitInstallManager> ceVar2, ce<File> ceVar3) {
        this.f3374a = ceVar;
        this.f3375b = ceVar2;
        this.f3376c = ceVar3;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ i a() {
        return new i(cc.c(this.f3374a), cc.c(this.f3375b), cc.c(this.f3376c));
    }
}
