package a.r.a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import g.g.g.a;
import g.g.g.m;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public interface g extends IInterface {

    /* renamed from: a.r.a.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0014g extends Binder implements g {
        public AbstractBinderC0014g() {
            attachInterface(this, "com.xiaomi.joyose.IMiGameBoosterCallback");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            ArrayList<g.g.g.e.g> arrayList;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.xiaomi.joyose.IMiGameBoosterCallback");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.xiaomi.joyose.IMiGameBoosterCallback");
                return true;
            }
            if (i == 1) {
                int readInt = parcel.readInt();
                Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                a aVar = (a) this;
                if ((aVar.t & readInt) == readInt && (arrayList = aVar.m.get(readInt)) != null) {
                    Iterator<g.g.g.e.g> it = arrayList.iterator();
                    while (it.hasNext()) {
                        aVar.r.post(new m.g(readInt, it.next(), bundle));
                    }
                }
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel.readInt();
                parcel2.writeNoException();
                parcel2.writeInt(0);
            }
            return true;
        }
    }
}
