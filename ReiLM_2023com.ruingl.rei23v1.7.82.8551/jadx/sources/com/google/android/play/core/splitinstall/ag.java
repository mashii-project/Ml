package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ag extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3342a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3343b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3344c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(au auVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3344c = auVar;
        this.f3342a = list;
        this.f3343b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3344c.f3360a.c();
            str = this.f3344c.d;
            c2.i(str, au.j(this.f3342a), au.l(), new an(this.f3344c, this.f3343b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "deferredLanguageInstall(%s)", this.f3342a);
            this.f3343b.d(new RuntimeException(e));
        }
    }
}
