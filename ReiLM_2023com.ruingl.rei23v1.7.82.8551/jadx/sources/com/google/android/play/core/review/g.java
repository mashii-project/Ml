package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.internal.ad;
import com.google.android.play.core.internal.ag;

/* loaded from: classes2.dex */
class g<T> extends ad {

    /* renamed from: a, reason: collision with root package name */
    final ag f3281a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.play.core.tasks.i<T> f3282b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ i f3283c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(i iVar, ag agVar, com.google.android.play.core.tasks.i<T> iVar2) {
        this.f3283c = iVar;
        this.f3281a = agVar;
        this.f3282b = iVar2;
    }

    @Override // com.google.android.play.core.internal.ae
    public void b(Bundle bundle) throws RemoteException {
        this.f3283c.f3285a.b();
        this.f3281a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
