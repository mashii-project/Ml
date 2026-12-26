package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* loaded from: classes2.dex */
final /* synthetic */ class bq implements bz {

    /* renamed from: a, reason: collision with root package name */
    private final ca f3038a;

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f3039b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f3040c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bq(ca caVar, Bundle bundle) {
        this.f3038a = caVar;
        this.f3039b = bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bq(ca caVar, Bundle bundle, byte[] bArr) {
        this.f3038a = caVar;
        this.f3039b = bundle;
    }

    @Override // com.google.android.play.core.assetpacks.bz
    public final Object a() {
        return this.f3040c != 0 ? this.f3038a.l(this.f3039b) : this.f3038a.k(this.f3039b);
    }
}
