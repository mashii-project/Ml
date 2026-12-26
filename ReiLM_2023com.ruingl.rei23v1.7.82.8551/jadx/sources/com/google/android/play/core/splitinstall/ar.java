package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
final class ar extends at<List<SplitInstallSessionState>> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ar(au auVar, com.google.android.play.core.tasks.i<List<SplitInstallSessionState>> iVar) {
        super(auVar, iVar);
    }

    @Override // com.google.android.play.core.splitinstall.at, com.google.android.play.core.internal.bn
    public final void h(List<Bundle> list) throws RemoteException {
        super.h(list);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bundle> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SplitInstallSessionState.d(it.next()));
        }
        this.f3356a.e(arrayList);
    }
}
