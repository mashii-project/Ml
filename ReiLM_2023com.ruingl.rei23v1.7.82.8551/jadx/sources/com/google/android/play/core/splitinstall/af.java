package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class af extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3339a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3340b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3341c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(au auVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3341c = auVar;
        this.f3339a = list;
        this.f3340b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3341c.f3360a.c();
            str = this.f3341c.d;
            c2.h(str, au.i(this.f3339a), au.l(), new am(this.f3341c, this.f3340b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "deferredInstall(%s)", this.f3339a);
            this.f3340b.d(new RuntimeException(e));
        }
    }
}
