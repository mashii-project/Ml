package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class aj extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3351a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ au f3352b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(au auVar, com.google.android.play.core.tasks.i iVar, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3352b = auVar;
        this.f3351a = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3352b.f3360a.c();
            str = this.f3352b.d;
            c2.f(str, new ar(this.f3352b, this.f3351a));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "getSessionStates", new Object[0]);
            this.f3351a.d(new RuntimeException(e));
        }
    }
}
