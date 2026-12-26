package a.e.g.g;

import a.e.a.g.r;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public interface g extends IInterface {

    /* renamed from: a.e.g.g.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0003g extends Binder implements g {
        public AbstractBinderC0003g() {
            attachInterface(this, "com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostNotifier");
            String readString = parcel.readString();
            r.a aVar = (r.a) this;
            Log.d("OplusHyperBoostSdk", "callback notify info-> ".concat(String.valueOf(readString)));
            WeakReference<a.e.a.g.g> weakReference = r.this.e;
            if (weakReference != null && weakReference.get() != null) {
                r.this.e.get().g(readString);
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
