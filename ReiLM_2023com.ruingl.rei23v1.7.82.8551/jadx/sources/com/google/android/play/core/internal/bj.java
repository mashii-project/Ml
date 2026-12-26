package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public final class bj extends j implements bl {
    /* JADX INFO: Access modifiers changed from: package-private */
    public bj(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
    }

    @Override // com.google.android.play.core.internal.bl
    public final void c(String str, List<Bundle> list, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeTypedList(list);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(2, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void d(String str, int i, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeInt(i);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(4, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void e(String str, int i, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeInt(i);
        l.c(a2, bnVar);
        b(5, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void f(String str, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        l.c(a2, bnVar);
        b(6, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void g(String str, List<Bundle> list, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeTypedList(list);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(7, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void h(String str, List<Bundle> list, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeTypedList(list);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(8, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void i(String str, List<Bundle> list, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeTypedList(list);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(13, a2);
    }

    @Override // com.google.android.play.core.internal.bl
    public final void j(String str, List<Bundle> list, Bundle bundle, bn bnVar) throws RemoteException {
        Parcel a2 = a();
        a2.writeString(str);
        a2.writeTypedList(list);
        l.b(a2, bundle);
        l.c(a2, bnVar);
        b(14, a2);
    }
}
