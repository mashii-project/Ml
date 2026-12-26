package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ae extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3336a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3337b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3338c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae(au auVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3338c = auVar;
        this.f3336a = list;
        this.f3337b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3338c.f3360a.c();
            str = this.f3338c.d;
            c2.g(str, au.i(this.f3336a), au.l(), new ap(this.f3338c, this.f3337b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "deferredUninstall(%s)", this.f3336a);
            this.f3337b.d(new RuntimeException(e));
        }
    }
}
