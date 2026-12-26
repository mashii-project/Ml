package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* loaded from: classes2.dex */
final class h extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f3149a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f3150b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, Handler handler, com.google.android.play.core.tasks.i iVar2) {
        super(handler);
        this.f3150b = iVar;
        this.f3149a = iVar2;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        be beVar;
        if (i == 1) {
            this.f3149a.e(-1);
            beVar = this.f3150b.h;
            beVar.a(null);
        } else if (i != 2) {
            this.f3149a.d(new AssetPackException(-100));
        } else {
            this.f3149a.e(0);
        }
    }
}
