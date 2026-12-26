package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ac extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2946a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2947b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2948c;
    final /* synthetic */ int d;
    final /* synthetic */ an e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(an anVar, com.google.android.play.core.tasks.i iVar, int i, String str, com.google.android.play.core.tasks.i iVar2, int i2) {
        super(iVar);
        this.e = anVar;
        this.f2946a = i;
        this.f2947b = str;
        this.f2948c = iVar2;
        this.d = i2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle A;
        Bundle C;
        try {
            aqVar = this.e.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.e.f2966c;
            A = an.A(this.f2946a, this.f2947b);
            C = an.C();
            tVar.g(str, A, C, new ak(this.e, this.f2948c, this.f2946a, this.f2947b, this.d));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "notifyModuleCompleted", new Object[0]);
        }
    }
}
