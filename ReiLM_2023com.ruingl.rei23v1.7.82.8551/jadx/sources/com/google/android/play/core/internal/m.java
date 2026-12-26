package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class m extends j implements o {
    /* JADX INFO: Access modifiers changed from: package-private */
    public m(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    @Override // com.google.android.play.core.internal.o
    public final void c(String str, Bundle bundle, q qVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        l.b(a2, bundle);
        l.c(a2, qVar);
        b(2, a2);
    }

    @Override // com.google.android.play.core.internal.o
    public final void d(String str, Bundle bundle, q qVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        l.b(a2, bundle);
        l.c(a2, qVar);
        b(3, a2);
    }
}
