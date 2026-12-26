package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.internal.bl;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ad extends com.google.android.play.core.internal.ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Collection f3333a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Collection f3334b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3335c;
    final /* synthetic */ au d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(au auVar, com.google.android.play.core.tasks.i iVar, Collection collection, Collection collection2, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.d = auVar;
        this.f3333a = collection;
        this.f3334b = collection2;
        this.f3335c = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        com.google.android.play.core.internal.ag agVar;
        String str;
        ArrayList i = au.i(this.f3333a);
        i.addAll(au.j(this.f3334b));
        try {
            bl c2 = this.d.f3360a.c();
            str = this.d.d;
            c2.c(str, i, au.l(), new as(this.d, this.f3335c));
        } catch (RemoteException e) {
            agVar = au.f3358b;
            agVar.c(e, "startInstall(%s,%s)", this.f3333a, this.f3334b);
            this.f3335c.d(new RuntimeException(e));
        }
    }
}
