package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.internal.ag;

/* loaded from: classes2.dex */
class l<T> extends com.google.android.play.core.internal.p {

    /* renamed from: a, reason: collision with root package name */
    final ag f2908a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.play.core.tasks.i<T> f2909b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f2910c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(o oVar, ag agVar, com.google.android.play.core.tasks.i<T> iVar) {
        this.f2910c = oVar;
        this.f2908a = agVar;
        this.f2909b = iVar;
    }

    @Override // com.google.android.play.core.internal.q
    public void b(Bundle bundle) throws RemoteException {
        this.f2910c.f2913a.b();
        this.f2908a.d("onRequestInfo", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.q
    public void c(Bundle bundle) throws RemoteException {
        this.f2910c.f2913a.b();
        this.f2908a.d("onCompleteUpdate", new Object[0]);
    }
}
