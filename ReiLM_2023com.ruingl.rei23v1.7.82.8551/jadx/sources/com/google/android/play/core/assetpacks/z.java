package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes2.dex */
final class z extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map f3189a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3190b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ an f3191c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(an anVar, com.google.android.play.core.tasks.i iVar, Map map, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3191c = anVar;
        this.f3189a = map;
        this.f3190b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        com.google.android.play.core.internal.aq aqVar;
        String str;
        try {
            aqVar = this.f3191c.e;
            com.google.android.play.core.internal.t tVar = (com.google.android.play.core.internal.t) aqVar.c();
            str = this.f3191c.f2966c;
            tVar.e(str, an.m(this.f3189a), new ai(this.f3191c, this.f3190b));
        } catch (RemoteException e) {
            agVar = an.f2964a;
            agVar.c(e, "syncPacks", new Object[0]);
            this.f3190b.d(new RuntimeException(e));
        }
    }
}
