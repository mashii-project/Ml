package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ah extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3345a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3346b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ au f3347c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(au auVar, com.google.android.play.core.tasks.i iVar, List list, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f3347c = auVar;
        this.f3345a = list;
        this.f3346b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        try {
            bl c2 = this.f3347c.f3360a.c();
            str = this.f3347c.d;
            c2.j(str, au.j(this.f3345a), au.l(), new ao(this.f3347c, this.f3346b));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "deferredLanguageUninstall(%s)", this.f3345a);
            this.f3346b.d(new RuntimeException(e));
        }
    }
}
