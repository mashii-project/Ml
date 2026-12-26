package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public class j implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f3261a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3262b;

    /* JADX INFO: Access modifiers changed from: protected */
    public j(IBinder iBinder, String str) {
        this.f3261a = iBinder;
        this.f3262b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f3262b);
        return obtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3261a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(int i, Parcel parcel) throws RemoteException {
        try {
            this.f3261a.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
