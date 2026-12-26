package com.google.android.play.core.review;

import android.os.RemoteException;
import com.google.android.play.core.common.PlayCoreVersion;
import com.google.android.play.core.internal.ac;
import com.google.android.play.core.internal.ag;
import com.google.android.play.core.internal.ah;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class f extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3279a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f3280b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, com.google.android.play.core.tasks.i iVar2, com.google.android.play.core.tasks.i iVar3) {
        super(iVar2);
        this.f3280b = iVar;
        this.f3279a = iVar3;
    }

    @Override // com.google.android.play.core.internal.ah
    protected final void a() {
        ag agVar;
        String str;
        String str2;
        try {
            ac c2 = this.f3280b.f3285a.c();
            str2 = this.f3280b.f3286c;
            c2.c(str2, PlayCoreVersion.b("review"), new h(this.f3280b, this.f3279a));
        } catch (RemoteException e) {
            agVar = i.f3284b;
            str = this.f3280b.f3286c;
            agVar.c(e, "error requesting in-app review for %s", str);
            this.f3279a.d(new RuntimeException(e));
        }
    }
}
