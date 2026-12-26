package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class x extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3183a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Map f3184b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3185c;
    final /* synthetic */ List d;
    final /* synthetic */ an e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(an anVar, com.google.android.play.core.tasks.i iVar, List list, Map map, com.google.android.play.core.tasks.i iVar2, List list2) {
        super(iVar);
        this.e = anVar;
        this.f3183a = list;
        this.f3184b = map;
        this.f3185c = iVar2;
        this.d = list2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        bo boVar;
        ArrayList k = an.k(this.f3183a);
        try {
            aqVar = this.e.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.e.f2966c;
            Bundle m = an.m(this.f3184b);
            an anVar = this.e;
            com.google.android.play.core.tasks.i iVar = this.f3185c;
            boVar = anVar.d;
            tVar.c(str, k, m, new am(anVar, iVar, boVar, this.d));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "startDownload(%s)", this.f3183a);
            this.f3185c.d(new RuntimeException(e));
        }
    }
}
