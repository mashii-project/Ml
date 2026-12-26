package a.u.g.g.e;

import a.g.g.g.g.g;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import net.aihelp.ui.helper.LogoutMqttHelper;

/* loaded from: classes.dex */
public interface g extends IInterface {

    /* renamed from: a.u.g.g.e.g$g, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0022g extends Binder implements g {
        public AbstractBinderC0022g() {
            attachInterface(this, "com.transsion.tms.sdk.aidl.ITMSCallback");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.transsion.tms.sdk.aidl.ITMSCallback");
                return true;
            }
            parcel.enforceInterface("com.transsion.tms.sdk.aidl.ITMSCallback");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            if (readString.equals("thermal")) {
                readString2.hashCode();
                if (readString2.equals("1")) {
                    g.C0006g.f94g.notifyFrequency(0);
                } else if (readString2.equals(LogoutMqttHelper.LOGOUT_TYPE_FAQ_UNHELPFUL)) {
                    g.C0006g.f94g.notifyFrequency(2);
                }
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
