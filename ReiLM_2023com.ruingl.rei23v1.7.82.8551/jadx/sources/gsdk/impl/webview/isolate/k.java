package gsdk.impl.webview.isolate;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: IWebViewBinderPool.java */
/* loaded from: classes3.dex */
public interface k extends IInterface {

    /* compiled from: IWebViewBinderPool.java */
    /* loaded from: classes3.dex */
    public static class a implements k {
        @Override // gsdk.impl.webview.isolate.k
        public IBinder a(int i) {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    IBinder a(int i);

    /* compiled from: IWebViewBinderPool.java */
    /* loaded from: classes3.dex */
    public static abstract class b extends Binder implements k {

        /* renamed from: a, reason: collision with root package name */
        static final int f4146a = 1;

        /* renamed from: b, reason: collision with root package name */
        private static final String f4147b = "com.bytedance.ttgame.module.webview.IWebViewBinderPool";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f4147b);
        }

        public static k a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4147b);
            if (queryLocalInterface != null && (queryLocalInterface instanceof k)) {
                return (k) queryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(f4147b);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f4147b);
            IBinder a2 = a(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(a2);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: IWebViewBinderPool.java */
        /* loaded from: classes3.dex */
        public static class a implements k {

            /* renamed from: a, reason: collision with root package name */
            public static k f4148a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f4149b;

            public String a() {
                return b.f4147b;
            }

            a(IBinder iBinder) {
                this.f4149b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4149b;
            }

            @Override // gsdk.impl.webview.isolate.k
            public IBinder a(int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4147b);
                    obtain.writeInt(i);
                    if (!this.f4149b.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        return b.a().a(i);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean a(k kVar) {
            if (a.f4148a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (kVar == null) {
                return false;
            }
            a.f4148a = kVar;
            return true;
        }

        public static k a() {
            return a.f4148a;
        }
    }
}
