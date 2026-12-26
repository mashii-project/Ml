package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ak extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f3353a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3354b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3355c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(au auVar, com.google.android.play.core.tasks.i iVar, int i, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3355c = auVar;
        this.f3353a = i;
        this.f3354b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3355c.f3360a.c();
            str = this.f3355c.d;
            c2.d(str, this.f3353a, au.l(), new al(this.f3355c, this.f3354b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "cancelInstall(%d)", Integer.valueOf(this.f3353a));
            this.f3354b.d(new RuntimeException(e));
        }
    }
}
