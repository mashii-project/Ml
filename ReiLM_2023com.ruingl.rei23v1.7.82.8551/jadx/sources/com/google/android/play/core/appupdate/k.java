package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.internal.ag;
import com.google.android.play.core.internal.ah;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class k extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2905a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2906b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f2907c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, com.google.android.play.core.tasks.i iVar, com.google.android.play.core.tasks.i iVar2, String str) {
        super(iVar);
        this.f2907c = oVar;
        this.f2905a = iVar2;
        this.f2906b = str;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        ag agVar;
        String str;
        Bundle j;
        try {
            com.google.android.play.core.internal.o c2 = this.f2907c.f2913a.c();
            str = this.f2907c.d;
            j = o.j();
            c2.d(str, j, new m(this.f2907c, this.f2905a));
        } catch (RemoteException e) {
            agVar = o.f2911b;
            agVar.c(e, "completeUpdate(%s)", this.f2906b);
            this.f2905a.d(new RuntimeException(e));
        }
    }
}
