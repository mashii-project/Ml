package a.a.g.g;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface a extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class g extends Binder implements a {

        /* renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f69g = 0;

        /* renamed from: a.a.g.g.a$g$g, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0000g implements a {

            /* renamed from: g, reason: collision with root package name */
            public IBinder f70g;

            public C0000g(IBinder iBinder) {
                this.f70g = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f70g;
            }

            @Override // a.a.g.g.a
            public final boolean g(IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
                    obtain.writeStrongBinder(iBinder);
                    if (!this.f70g.transact(2, obtain, obtain2, 0)) {
                        int i = g.f69g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.a.g.g.a
            public final void m() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
                    if (!this.f70g.transact(5, obtain, obtain2, 0)) {
                        int i = g.f69g;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }

    boolean g(IBinder iBinder) throws RemoteException;

    void m() throws RemoteException;
}
