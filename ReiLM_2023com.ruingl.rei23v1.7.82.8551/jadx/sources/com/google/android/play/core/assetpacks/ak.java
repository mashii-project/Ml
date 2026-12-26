package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;

/* loaded from: classes2.dex */
final class ak extends ag<Void> {

    /* renamed from: c, reason: collision with root package name */
    final int f2961c;
    final String d;
    final int e;
    final /* synthetic */ an f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(an anVar, com.google.android.play.core.tasks.i<Void> iVar, int i, String str, int i2) {
        super(anVar, iVar);
        this.f = anVar;
        this.f2961c = i;
        this.d = str;
        this.e = i2;
    }

    @Override // com.google.android.play.core.assetpacks.ag, com.google.android.play.core.internal.v
    public final void g(Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f.e;
        aqVar.b();
        int i = bundle.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE);
        agVar = an.f2964a;
        agVar.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(i));
        int i2 = this.e;
        if (i2 > 0) {
            this.f.y(this.f2961c, this.d, i2 - 1);
        }
    }
}
