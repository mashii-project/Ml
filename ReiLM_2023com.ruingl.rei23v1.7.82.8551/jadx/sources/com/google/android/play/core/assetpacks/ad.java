package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class ad extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2949a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2950b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f2951c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(an anVar, com.google.android.play.core.tasks.i iVar, int i, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f2951c = anVar;
        this.f2949a = i;
        this.f2950b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle B;
        Bundle C;
        try {
            aqVar = this.f2951c.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f2951c.f2966c;
            B = an.B(this.f2949a);
            C = an.C();
            tVar.h(str, B, C, new ag(this.f2951c, this.f2950b, (int[]) null));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "notifySessionFailed", new Object[0]);
        }
    }
}
