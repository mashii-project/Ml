package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class ab extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f2943a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2944b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f2945c;
    final /* synthetic */ int d;
    final /* synthetic */ com.google.android.play.core.tasks.i e;
    final /* synthetic */ an f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(an anVar, com.google.android.play.core.tasks.i iVar, int i, String str, String str2, int i2, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f = anVar;
        this.f2943a = i;
        this.f2944b = str;
        this.f2945c = str2;
        this.d = i2;
        this.e = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle C;
        try {
            aqVar = this.f.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f.f2966c;
            Bundle r = an.r(this.f2943a, this.f2944b, this.f2945c, this.d);
            C = an.C();
            tVar.f(str, r, C, new ag(this.f, this.e, (char[]) null));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "notifyChunkTransferred", new Object[0]);
        }
    }
}
