package com.google.android.play.core.splitinstall.testing;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class h implements com.google.android.play.core.splitinstall.d {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3416a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f3417b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f3418c;
    final /* synthetic */ boolean d;
    final /* synthetic */ List e;
    final /* synthetic */ FakeSplitInstallManager f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(FakeSplitInstallManager fakeSplitInstallManager, List list, List list2, long j, boolean z, List list3) {
        this.f = fakeSplitInstallManager;
        this.f3416a = list;
        this.f3417b = list2;
        this.f3418c = j;
        this.d = z;
        this.e = list3;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void a() {
        this.f.v(this.f3416a, this.f3417b, this.f3418c);
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void b() {
        if (this.d) {
            return;
        }
        this.f.u(this.e, this.f3416a, this.f3417b, this.f3418c, true);
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void c(int i) {
        this.f.w(i);
    }
}
