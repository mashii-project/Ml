package a.e.g.g;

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
        public static final /* synthetic */ int f83g = 0;

        /* renamed from: a.e.g.g.a$g$g, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0002g implements a {

            /* renamed from: g, reason: collision with root package name */
            public IBinder f84g;

            public C0002g(IBinder iBinder) {
                this.f84g = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f84g;
            }

            @Override // a.e.g.g.a
            public final boolean g(IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                    obtain.writeStrongBinder(iBinder);
                    if (!this.f84g.transact(2, obtain, obtain2, 0)) {
                        int i = g.f83g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.e.g.g.a
            public final void m() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                    if (!this.f84g.transact(5, obtain, obtain2, 0)) {
                        int i = g.f83g;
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
