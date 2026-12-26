package a.m.g.g.g;

import a.m.g.g.g.a.a;
import a.m.g.g.g.a.b;
import a.m.g.g.g.a.r;
import a.m.g.g.g.g;
import a.m.g.g.g.t;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.rms.iaware.IAwareSdkCore;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;

/* loaded from: classes.dex */
public final class u extends e {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f132a = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static u f133g;
    public String o;
    public g.InterfaceC0013g t = null;
    public g u = null;
    public String r = "";

    /* renamed from: b, reason: collision with root package name */
    public int f134b = 0;
    public r m = new b();
    public r e = new a();

    /* loaded from: classes.dex */
    public class g extends Binder implements IInterface {
        public g() {
            attachInterface(this, "com.hihonor.iaware.sdk.ISDKCallbak");
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            u uVar;
            String str;
            if (i <= 0 || i > 16777215) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            if (i == 1) {
                try {
                    parcel.enforceInterface("com.hihonor.iaware.sdk.ISDKCallbak");
                    String readString = parcel.readString();
                    u uVar2 = u.f133g;
                    synchronized (u.f132a) {
                        uVar = u.this;
                        str = uVar.o;
                    }
                    String g2 = uVar.m.g(readString, str).g(u.this.r, readString);
                    if (u.this.t != null) {
                        Log.i("GameKit", "SdkCallback onPhoneInfoUpdated");
                        ((t.g) u.this.t).g(g2);
                    }
                    Log.i("GameKit", "SdkCallback");
                    return true;
                } catch (SecurityException unused) {
                    return false;
                }
            }
            if (i != 2) {
                return false;
            }
            try {
                parcel.enforceInterface("com.hihonor.iaware.sdk.ISDKCallbak");
                u uVar3 = u.f133g;
                synchronized (u.f132a) {
                    u.this.o = parcel.readString();
                    Log.i("GameKit", "SdkCallback IAware Version is " + u.this.o);
                }
                if (parcel2 != null) {
                    parcel2.writeString("1.0.0.302");
                    return true;
                }
                Log.w("GameKit", "SdkCallback cannot input kit version");
                return false;
            } catch (SecurityException unused2) {
                return false;
            }
        }
    }

    @Override // a.m.g.g.g.e
    public final void g(String str) {
        String str2;
        Log.i("GameKit", "reportData package:" + this.r);
        synchronized (f132a) {
            str2 = this.o;
        }
        String g2 = this.e.g(str, str2).g(this.r, str);
        if (TextUtils.isEmpty(g2)) {
            return;
        }
        Parcel obtain = Parcel.obtain();
        String str3 = "1&&" + this.r + "&&" + this.f134b + "&&" + g2;
        obtain.writeInt(AuthApiStatusCodes.AUTH_URL_RESOLUTION);
        obtain.writeLong(0L);
        obtain.writeString(str3);
        Log.i("GameKit", "reportData result: " + IAwareSdkCore.handleEvent(1, obtain, null, AuthApiStatusCodes.AUTH_URL_RESOLUTION) + " " + str);
        obtain.recycle();
    }

    @Override // a.m.g.g.g.e
    public final boolean g(String str, g.InterfaceC0013g interfaceC0013g) {
        if (TextUtils.isEmpty(str)) {
            Log.w("GameKit", "package " + str + " register failed: invalid params");
            return false;
        }
        this.t = interfaceC0013g;
        this.r = str;
        this.f134b = Process.myPid();
        if (this.u == null) {
            this.u = new g();
        }
        g gVar = this.u;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        obtain.writeString(str);
        obtain.writeStrongBinder(gVar);
        boolean handleEvent = IAwareSdkCore.handleEvent(4, obtain, obtain2);
        int readInt = obtain2.readInt();
        obtain2.recycle();
        obtain.recycle();
        synchronized (f132a) {
            Log.i("GameKit", "registerSdkCallback return: " + handleEvent + " reply: " + readInt + " mIawareVersion: " + this.o);
        }
        return readInt > 0 && handleEvent;
    }
}
