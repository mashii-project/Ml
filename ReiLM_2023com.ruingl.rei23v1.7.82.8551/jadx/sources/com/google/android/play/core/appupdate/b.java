package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* loaded from: classes2.dex */
final class b extends ResultReceiver {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.tasks.i f2889a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Handler handler, com.google.android.play.core.tasks.i iVar) {
        super(handler);
        this.f2889a = iVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        com.google.android.play.core.tasks.i iVar;
        int i2 = 1;
        if (i == 1) {
            iVar = this.f2889a;
            i2 = -1;
        } else if (i != 2) {
            iVar = this.f2889a;
        } else {
            iVar = this.f2889a;
            i2 = 0;
        }
        iVar.e(Integer.valueOf(i2));
    }
}
