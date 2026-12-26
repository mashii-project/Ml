package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.play.core.internal.ag;
import com.google.android.play.core.internal.ah;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class j extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f2902a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2903b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f2904c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, com.google.android.play.core.tasks.i iVar, String str, com.google.android.play.core.tasks.i iVar2) {
        super(iVar);
        this.f2904c = oVar;
        this.f2902a = str;
        this.f2903b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        ag agVar;
        String str;
        try {
            com.google.android.play.core.internal.o c2 = this.f2904c.f2913a.c();
            str = this.f2904c.d;
            c2.c(str, o.d(this.f2904c, this.f2902a), new n(this.f2904c, this.f2903b, this.f2902a));
        } catch (RemoteException e) {
            agVar = o.f2911b;
            agVar.c(e, "requestUpdateInfo(%s)", this.f2902a);
            this.f2903b.d(new RuntimeException(e));
        }
    }
}
