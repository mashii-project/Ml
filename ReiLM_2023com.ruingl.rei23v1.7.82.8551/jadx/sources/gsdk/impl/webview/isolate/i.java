package gsdk.impl.webview.isolate;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Map;

/* compiled from: IWebAidlCallback.java */
/* loaded from: classes3.dex */
public interface i extends IInterface {

    /* compiled from: IWebAidlCallback.java */
    /* loaded from: classes3.dex */
    public static class a implements i {
        @Override // gsdk.impl.webview.isolate.i
        public void a(boolean z, String str, Map map) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void a(boolean z, String str, Map map);

    /* compiled from: IWebAidlCallback.java */
    /* loaded from: classes3.dex */
    public static abstract class b extends Binder implements i {

        /* renamed from: a, reason: collision with root package name */
        static final int f4137a = 1;

        /* renamed from: b, reason: collision with root package name */
        private static final String f4138b = "com.bytedance.ttgame.module.webview.IWebAidlCallback";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f4138b);
        }

        public static i a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4138b);
            if (queryLocalInterface != null && (queryLocalInterface instanceof i)) {
                return (i) queryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(f4138b);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f4138b);
            a(parcel.readInt() != 0, parcel.readString(), parcel.readHashMap(getClass().getClassLoader()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: IWebAidlCallback.java */
        /* loaded from: classes3.dex */
        public static class a implements i {

            /* renamed from: a, reason: collision with root package name */
            public static i f4139a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f4140b;

            public String a() {
                return b.f4138b;
            }

            a(IBinder iBinder) {
                this.f4140b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4140b;
            }

            @Override // gsdk.impl.webview.isolate.i
            public void a(boolean z, String str, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4138b);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    if (!this.f4140b.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        b.a().a(z, str, map);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean a(i iVar) {
            if (a.f4139a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iVar == null) {
                return false;
            }
            a.f4139a = iVar;
            return true;
        }

        public static i a() {
            return a.f4139a;
        }
    }
}
