package gsdk.impl.webview.isolate;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import gsdk.impl.webview.isolate.i;

/* compiled from: ICloseAidlInterface.java */
/* loaded from: classes3.dex */
public interface f extends IInterface {

    /* compiled from: ICloseAidlInterface.java */
    /* loaded from: classes3.dex */
    public static class a implements f {
        @Override // gsdk.impl.webview.isolate.f
        public void a(i iVar) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void a(i iVar);

    /* compiled from: ICloseAidlInterface.java */
    /* loaded from: classes3.dex */
    public static abstract class b extends Binder implements f {

        /* renamed from: a, reason: collision with root package name */
        static final int f4129a = 1;

        /* renamed from: b, reason: collision with root package name */
        private static final String f4130b = "com.bytedance.ttgame.module.webview.ICloseAidlInterface";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f4130b);
        }

        public static f a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4130b);
            if (queryLocalInterface != null && (queryLocalInterface instanceof f)) {
                return (f) queryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(f4130b);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f4130b);
            a(i.b.a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ICloseAidlInterface.java */
        /* loaded from: classes3.dex */
        public static class a implements f {

            /* renamed from: a, reason: collision with root package name */
            public static f f4131a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f4132b;

            public String a() {
                return b.f4130b;
            }

            a(IBinder iBinder) {
                this.f4132b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4132b;
            }

            @Override // gsdk.impl.webview.isolate.f
            public void a(i iVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4130b);
                    obtain.writeStrongBinder(iVar != null ? iVar.asBinder() : null);
                    if (!this.f4132b.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        b.a().a(iVar);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean a(f fVar) {
            if (a.f4131a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (fVar == null) {
                return false;
            }
            a.f4131a = fVar;
            return true;
        }

        public static f a() {
            return a.f4131a;
        }
    }
}
