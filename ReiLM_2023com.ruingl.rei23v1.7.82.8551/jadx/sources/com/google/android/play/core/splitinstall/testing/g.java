package com.google.android.play.core.splitinstall.testing;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final FakeSplitInstallManager f3413a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3414b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3415c;
    private final List d;
    private final long e;
    private final /* synthetic */ int f = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(FakeSplitInstallManager fakeSplitInstallManager, long j, List list, List list2, List list3) {
        this.f3413a = fakeSplitInstallManager;
        this.e = j;
        this.f3414b = list;
        this.f3415c = list2;
        this.d = list3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(FakeSplitInstallManager fakeSplitInstallManager, List list, List list2, List list3, long j) {
        this.f3413a = fakeSplitInstallManager;
        this.f3414b = list;
        this.f3415c = list2;
        this.d = list3;
        this.e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f != 0) {
            this.f3413a.e(this.e, this.f3414b, this.f3415c, this.d);
        } else {
            this.f3413a.d(this.f3414b, this.f3415c, this.d, this.e);
        }
    }
}
