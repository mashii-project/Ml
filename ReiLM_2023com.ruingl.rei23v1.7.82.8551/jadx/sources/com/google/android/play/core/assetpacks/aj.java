package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
final class aj extends ag<Void> {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f2960c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(an anVar, com.google.android.play.core.tasks.i<Void> iVar) {
        super(anVar, iVar);
        this.f2960c = anVar;
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void d(Bundle bundle, Bundle bundle2) {
        AtomicBoolean atomicBoolean;
        com.google.android.play.core.internal.ag agVar;
        super.d(bundle, bundle2);
        atomicBoolean = this.f2960c.f2967g;
        if (!atomicBoolean.compareAndSet(true, false)) {
            agVar = an.f2964a;
            agVar.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.f2960c.j();
        }
    }
}
