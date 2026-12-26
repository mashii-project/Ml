package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
final class am extends ag<AssetPackStates> {

    /* renamed from: c, reason: collision with root package name */
    private final List<String> f2963c;
    private final bo d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public am(an anVar, com.google.android.play.core.tasks.i<AssetPackStates> iVar, bo boVar, List<String> list) {
        super(anVar, iVar);
        this.d = boVar;
        this.f2963c = list;
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void b(int i, Bundle bundle) {
        super.b(i, bundle);
        this.f2957a.e(AssetPackStates.c(bundle, this.d, this.f2963c));
    }
}
