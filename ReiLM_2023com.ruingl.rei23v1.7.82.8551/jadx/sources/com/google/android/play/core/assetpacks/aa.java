package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class aa extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f2940a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f2941b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2942c;
    final /* synthetic */ as d;
    final /* synthetic */ an e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(an anVar, com.google.android.play.core.tasks.i iVar, List list, Map map, com.google.android.play.core.tasks.i iVar2, as asVar) {
        super(iVar);
        this.e = anVar;
        this.f2940a = list;
        this.f2941b = map;
        this.f2942c = iVar2;
        this.d = asVar;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        bo boVar;
        ArrayList k = an.k(this.f2940a);
        try {
            aqVar = this.e.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.e.f2966c;
            Bundle m = an.m(this.f2941b);
            an anVar = this.e;
            com.google.android.play.core.tasks.i iVar = this.f2942c;
            boVar = anVar.d;
            tVar.k(str, k, m, new al(anVar, iVar, boVar, this.d));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "getPackStates(%s)", this.f2940a);
            this.f2942c.d(new RuntimeException(e));
        }
    }
}
