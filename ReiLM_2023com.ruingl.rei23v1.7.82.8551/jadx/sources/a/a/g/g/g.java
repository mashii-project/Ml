package a.a.g.g;

import a.e.a.g.t;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public interface g extends IInterface {

    /* renamed from: a.a.g.g.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0001g extends Binder implements g {
        public AbstractBinderC0001g() {
            attachInterface(this, "com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.coloros.gamespace.gamesdk.IHyperBoostNotifier");
            String readString = parcel.readString();
            t.a aVar = (t.a) this;
            Log.d("HyperBoostSdk", "callback notify info-> ".concat(String.valueOf(readString)));
            WeakReference<a.e.a.g.g> weakReference = t.this.e;
            if (weakReference != null && weakReference.get() != null) {
                t.this.e.get().g(readString);
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
