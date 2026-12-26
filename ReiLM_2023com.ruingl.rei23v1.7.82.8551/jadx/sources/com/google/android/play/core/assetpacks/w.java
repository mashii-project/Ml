package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class w extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3180a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3181b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f3182c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(an anVar, com.google.android.play.core.tasks.i iVar, String str, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3182c = anVar;
        this.f3180a = str;
        this.f3181b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle A;
        Bundle C;
        try {
            aqVar = this.f3182c.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f3182c.f2966c;
            A = an.A(0, this.f3180a);
            C = an.C();
            tVar.l(str, A, C, new ag(this.f3182c, this.f3181b, (short[]) null));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "removePack(%s)", this.f3180a);
        }
    }
}
