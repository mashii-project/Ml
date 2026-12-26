package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* loaded from: classes2.dex */
final class al extends ag<AssetPackStates> {

    /* renamed from: c, reason: collision with root package name */
    private final bo f2962c;
    private final as d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public al(an anVar, com.google.android.play.core.tasks.i<AssetPackStates> iVar, bo boVar, as asVar) {
        super(anVar, iVar);
        this.f2962c = boVar;
        this.d = asVar;
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void f(Bundle bundle, Bundle bundle2) {
        super.f(bundle, bundle2);
        this.f2957a.e(AssetPackStates.d(bundle, this.f2962c, this.d));
    }
}
