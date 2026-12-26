package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ai extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f3348a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3349b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3350c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(au auVar, com.google.android.play.core.tasks.i iVar, int i, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3350c = auVar;
        this.f3348a = i;
        this.f3349b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3350c.f3360a.c();
            str = this.f3350c.d;
            c2.e(str, this.f3348a, new aq(this.f3350c, this.f3349b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "getSessionState(%d)", Integer.valueOf(this.f3348a));
            this.f3349b.d(new RuntimeException(e));
        }
    }
}
