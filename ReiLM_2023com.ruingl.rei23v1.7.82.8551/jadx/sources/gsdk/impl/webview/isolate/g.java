package gsdk.impl.webview.isolate;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: IExitAidlInterface.java */
/* loaded from: classes3.dex */
public interface g extends IInterface {

    /* compiled from: IExitAidlInterface.java */
    /* loaded from: classes3.dex */
    public static class a implements g {
        @Override // gsdk.impl.webview.isolate.g
        public void a(String str) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void a(String str);

    /* compiled from: IExitAidlInterface.java */
    /* loaded from: classes3.dex */
    public static abstract class b extends Binder implements g {

        /* renamed from: a, reason: collision with root package name */
        static final int f4133a = 1;

        /* renamed from: b, reason: collision with root package name */
        private static final String f4134b = "com.bytedance.ttgame.module.webview.IExitAidlInterface";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f4134b);
        }

        public static g a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4134b);
            if (queryLocalInterface != null && (queryLocalInterface instanceof g)) {
                return (g) queryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(f4134b);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f4134b);
            a(parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: IExitAidlInterface.java */
        /* loaded from: classes3.dex */
        public static class a implements g {

            /* renamed from: a, reason: collision with root package name */
            public static g f4135a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f4136b;

            public String a() {
                return b.f4134b;
            }

            a(IBinder iBinder) {
                this.f4136b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4136b;
            }

            @Override // gsdk.impl.webview.isolate.g
            public void a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4134b);
                    obtain.writeString(str);
                    if (!this.f4136b.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        b.a().a(str);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean a(g gVar) {
            if (a.f4135a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (gVar == null) {
                return false;
            }
            a.f4135a = gVar;
            return true;
        }

        public static g a() {
            return a.f4135a;
        }
    }
}
