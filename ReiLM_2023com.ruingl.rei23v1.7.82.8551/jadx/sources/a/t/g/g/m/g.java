package a.t.g.g.m;

import a.t.g.g.m.a;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface g extends IInterface {
    boolean e() throws RemoteException;

    int g(a totgpaCallback, float frequency) throws RemoteException;

    int g(String json) throws RemoteException;

    String g() throws RemoteException;

    float getVersion() throws RemoteException;

    /* renamed from: a.t.g.g.m.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0018g extends Binder implements g {

        /* renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f153g = 0;

        /* renamed from: a.t.g.g.m.g$g$g, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0019g implements g {

            /* renamed from: g, reason: collision with root package name */
            public IBinder f154g;

            public C0019g(IBinder remote) {
                this.f154g = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f154g;
            }

            @Override // a.t.g.g.m.g
            public boolean e() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tsdk.ISceneSdkService");
                    if (!this.f154g.transact(1, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0018g.f153g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.m.g
            public int g(String json) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tsdk.ISceneSdkService");
                    obtain.writeString(json);
                    if (!this.f154g.transact(3, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0018g.f153g;
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.m.g
            public float getVersion() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tsdk.ISceneSdkService");
                    if (!this.f154g.transact(6, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0018g.f153g;
                    }
                    obtain2.readException();
                    return obtain2.readFloat();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.m.g
            public String g() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tsdk.ISceneSdkService");
                    if (!this.f154g.transact(8, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0018g.f153g;
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.m.g
            public int g(a totgpaCallback, float frequency) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tsdk.ISceneSdkService");
                    obtain.writeStrongBinder(totgpaCallback != null ? (a.g) totgpaCallback : null);
                    obtain.writeFloat(frequency);
                    if (!this.f154g.transact(9, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0018g.f153g;
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
