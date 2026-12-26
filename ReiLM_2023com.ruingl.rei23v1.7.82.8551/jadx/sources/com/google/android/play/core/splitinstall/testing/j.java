package com.google.android.play.core.splitinstall.testing;

import android.content.Context;
import com.google.android.play.core.internal.ce;
import com.google.android.play.core.splitinstall.p;
import com.google.android.play.core.splitinstall.y;
import java.io.File;

/* loaded from: classes2.dex */
public final class j implements ce<FakeSplitInstallManager> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<Context> f3419a;

    /* renamed from: b, reason: collision with root package name */
    private final ce<File> f3420b;

    /* renamed from: c, reason: collision with root package name */
    private final ce<p> f3421c;

    public j(ce<Context> ceVar, ce<File> ceVar2, ce<p> ceVar3) {
        this.f3419a = ceVar;
        this.f3420b = ceVar2;
        this.f3421c = ceVar3;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ FakeSplitInstallManager a() {
        return new FakeSplitInstallManager(((y) this.f3419a).a(), this.f3420b.a(), this.f3421c.a());
    }
}
