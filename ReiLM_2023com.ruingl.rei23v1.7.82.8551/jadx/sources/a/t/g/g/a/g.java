package a.t.g.g.a;

import a.t.g.g.a.a;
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

    /* renamed from: a.t.g.g.a.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0015g extends Binder implements g {

        /* renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f143g = 0;

        /* renamed from: a.t.g.g.a.g$g$g, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0016g implements g {

            /* renamed from: g, reason: collision with root package name */
            public IBinder f144g;

            public C0016g(IBinder remote) {
                this.f144g = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f144g;
            }

            @Override // a.t.g.g.a.g
            public boolean e() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tencentsdk.ISceneSdkService");
                    if (!this.f144g.transact(1, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0015g.f143g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.a.g
            public int g(String json) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tencentsdk.ISceneSdkService");
                    obtain.writeString(json);
                    if (!this.f144g.transact(3, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0015g.f143g;
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.a.g
            public float getVersion() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tencentsdk.ISceneSdkService");
                    if (!this.f144g.transact(6, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0015g.f143g;
                    }
                    obtain2.readException();
                    return obtain2.readFloat();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.a.g
            public String g() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tencentsdk.ISceneSdkService");
                    if (!this.f144g.transact(8, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0015g.f143g;
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.t.g.g.a.g
            public int g(a totgpaCallback, float frequency) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.samsung.android.game.tencentsdk.ISceneSdkService");
                    obtain.writeStrongBinder(totgpaCallback != null ? (a.g) totgpaCallback : null);
                    obtain.writeFloat(frequency);
                    if (!this.f144g.transact(9, obtain, obtain2, 0)) {
                        int i = AbstractBinderC0015g.f143g;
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
