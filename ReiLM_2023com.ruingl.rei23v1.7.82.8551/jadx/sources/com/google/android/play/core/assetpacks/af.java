package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class af extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2955a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ an f2956b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(an anVar, com.google.android.play.core.tasks.i iVar, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f2956b = anVar;
        this.f2955a = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle C;
        try {
            aqVar = this.f2956b.f;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f2956b.f2966c;
            C = an.C();
            tVar.i(str, C, new aj(this.f2956b, this.f2955a));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "keepAlive", new Object[0]);
        }
    }
}
