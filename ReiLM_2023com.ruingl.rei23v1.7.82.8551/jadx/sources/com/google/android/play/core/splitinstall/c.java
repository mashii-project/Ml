package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.cc;
import com.google.android.play.core.internal.ce;
import com.google.android.play.core.splitinstall.testing.FakeSplitInstallManager;
import java.io.File;

/* loaded from: classes2.dex */
public final class c implements m {

    /* renamed from: a, reason: collision with root package name */
    private ce<Context> f3365a;

    /* renamed from: b, reason: collision with root package name */
    private ce<au> f3366b;

    /* renamed from: c, reason: collision with root package name */
    private ce<s> f3367c;
    private ce<p> d;
    private ce<av> e;
    private ce<v> f;

    /* renamed from: g, reason: collision with root package name */
    private ce<File> f3368g;
    private ce<FakeSplitInstallManager> h;
    private ce<i> i;
    private ce<SplitInstallManager> j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ c(x xVar) {
        y yVar = new y(xVar);
        this.f3365a = yVar;
        this.f3366b = cc.b(new aw(yVar, null));
        this.f3367c = cc.b(new aa(xVar));
        this.d = cc.b(com.google.android.play.core.appupdate.g.b(this.f3365a));
        ce<av> b2 = cc.b(new aw(this.f3365a));
        this.e = b2;
        this.f = cc.b(new w(this.f3366b, this.f3367c, this.d, b2));
        ce<File> b3 = cc.b(new z(this.f3365a));
        this.f3368g = b3;
        ce<FakeSplitInstallManager> b4 = cc.b(new com.google.android.play.core.splitinstall.testing.j(this.f3365a, b3, this.d));
        this.h = b4;
        ce<i> b5 = cc.b(new j(this.f, b4, this.f3368g));
        this.i = b5;
        this.j = cc.b(new ab(xVar, b5));
    }

    @Override // com.google.android.play.core.splitinstall.m
    public final SplitInstallManager a() {
        return this.j.a();
    }

    @Override // com.google.android.play.core.splitinstall.m
    public final File b() {
        return this.f3368g.a();
    }
}
