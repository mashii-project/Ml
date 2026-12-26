package a.t.g.g.a;

import a.g.g.g.g.e.g;
import a.g.g.g.g.g;
import a.t.g.g.g.m;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.frameworks.gpm.gameturbo.GameTurboInstance;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface a extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class g extends Binder implements a {
        public g() {
            attachInterface(this, "com.samsung.android.game.tencentsdk.IToTGPACallback");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code != 1) {
                if (code != 1598968902) {
                    return super.onTransact(code, data, reply, flags);
                }
                reply.writeString("com.samsung.android.game.tencentsdk.IToTGPACallback");
                return true;
            }
            data.enforceInterface("com.samsung.android.game.tencentsdk.IToTGPACallback");
            String readString = data.readString();
            g.a aVar = (g.a) ((m) this).f152g.e;
            aVar.getClass();
            if (!TextUtils.isEmpty(readString)) {
                try {
                    int optInt = new JSONObject(readString).optInt("game_overheat");
                    if (optInt == 1 && a.g.g.g.g.e.g.this.r != optInt) {
                        g.C0006g.f94g.notifyFrequency(2);
                        Log.d(GameTurboInstance.TAG, "heat: " + optInt);
                        a.g.g.g.g.e.g.this.r = optInt;
                    } else if (a.g.g.g.g.e.g.this.r != optInt) {
                        g.C0006g.f94g.notifyFrequency(0);
                        Log.d(GameTurboInstance.TAG, "heat: " + optInt);
                        a.g.g.g.g.e.g.this.r = optInt;
                    }
                } catch (Throwable th) {
                    Log.e(GameTurboInstance.TAG, "res tgpa failed" + th);
                }
            }
            reply.writeNoException();
            return true;
        }
    }
}
