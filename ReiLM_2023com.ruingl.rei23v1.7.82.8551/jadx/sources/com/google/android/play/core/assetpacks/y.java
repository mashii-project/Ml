package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
final class y extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3186a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3187b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f3188c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(an anVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3188c = anVar;
        this.f3186a = list;
        this.f3187b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        Bundle C;
        ArrayList k = an.k(this.f3186a);
        try {
            aqVar = this.f3188c.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f3188c.f2966c;
            C = an.C();
            tVar.d(str, k, C, new ag(this.f3188c, this.f3187b, (byte[]) null));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "cancelDownloads(%s)", this.f3186a);
        }
    }
}
