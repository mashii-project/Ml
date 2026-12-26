package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class aa extends j implements ac {
    /* JADX INFO: Access modifiers changed from: package-private */
    public aa(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // com.google.android.play.core.internal.ac
    public final void c(String str, Bundle bundle, ae aeVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        l.b(a2, bundle);
        l.c(a2, aeVar);
        b(2, a2);
    }
}
