package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
final class aq extends at<SplitInstallSessionState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public aq(au auVar, com.google.android.play.core.tasks.i<SplitInstallSessionState> iVar) {
        super(auVar, iVar);
    }

    @Override // com.google.android.play.core.splitinstall.at, com.google.android.play.core.internal.bn
    public final void g(int i, Bundle bundle) throws RemoteException {
        super.g(i, bundle);
        this.f3356a.e(SplitInstallSessionState.d(bundle));
    }
}
