package gsdk.impl.webview.isolate;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import gsdk.impl.webview.isolate.i;
import java.util.Map;

/* compiled from: IWebAidlInterface.java */
/* loaded from: classes3.dex */
public interface j extends IInterface {

    /* compiled from: IWebAidlInterface.java */
    /* loaded from: classes3.dex */
    public static class a implements j {
        @Override // gsdk.impl.webview.isolate.j
        public Map a(int i, String str, Map map) {
            return null;
        }

        @Override // gsdk.impl.webview.isolate.j
        public void a(int i, String str, Map map, i iVar) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    Map a(int i, String str, Map map);

    void a(int i, String str, Map map, i iVar);

    /* compiled from: IWebAidlInterface.java */
    /* loaded from: classes3.dex */
    public static abstract class b extends Binder implements j {

        /* renamed from: a, reason: collision with root package name */
        static final int f4141a = 1;

        /* renamed from: b, reason: collision with root package name */
        static final int f4142b = 2;

        /* renamed from: c, reason: collision with root package name */
        private static final String f4143c = "com.bytedance.ttgame.module.webview.IWebAidlInterface";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public b() {
            attachInterface(this, f4143c);
        }

        public static j a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4143c);
            if (queryLocalInterface != null && (queryLocalInterface instanceof j)) {
                return (j) queryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(f4143c);
                a(parcel.readInt(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), i.b.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i == 1598968902) {
                    parcel2.writeString(f4143c);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f4143c);
            Map a2 = a(parcel.readInt(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()));
            parcel2.writeNoException();
            parcel2.writeMap(a2);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: IWebAidlInterface.java */
        /* loaded from: classes3.dex */
        public static class a implements j {

            /* renamed from: a, reason: collision with root package name */
            public static j f4144a;

            /* renamed from: b, reason: collision with root package name */
            private IBinder f4145b;

            public String a() {
                return b.f4143c;
            }

            a(IBinder iBinder) {
                this.f4145b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4145b;
            }

            @Override // gsdk.impl.webview.isolate.j
            public void a(int i, String str, Map map, i iVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4143c);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    obtain.writeStrongBinder(iVar != null ? iVar.asBinder() : null);
                    if (!this.f4145b.transact(1, obtain, obtain2, 0) && b.a() != null) {
                        b.a().a(i, str, map, iVar);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // gsdk.impl.webview.isolate.j
            public Map a(int i, String str, Map map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.f4143c);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    if (!this.f4145b.transact(2, obtain, obtain2, 0) && b.a() != null) {
                        return b.a().a(i, str, map);
                    }
                    obtain2.readException();
                    return obtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean a(j jVar) {
            if (a.f4144a != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (jVar == null) {
                return false;
            }
            a.f4144a = jVar;
            return true;
        }

        public static j a() {
            return a.f4144a;
        }
    }
}
