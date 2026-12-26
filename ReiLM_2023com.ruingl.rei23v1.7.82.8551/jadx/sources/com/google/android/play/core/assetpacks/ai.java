package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
final class ai extends ag<List<String>> {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f2959c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(an anVar, com.google.android.play.core.tasks.i<List<String>> iVar) {
        super(anVar, iVar);
        this.f2959c = anVar;
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void c(List<Bundle> list) {
        super.c(list);
        this.f2957a.e(an.v(this.f2959c, list));
    }
}
