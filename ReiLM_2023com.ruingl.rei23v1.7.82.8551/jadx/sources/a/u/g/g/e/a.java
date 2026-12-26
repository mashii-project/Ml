package a.u.g.g.e;

import a.u.g.g.e.g;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public interface a extends IInterface {
    void a(String str);

    boolean a();

    boolean g(a.u.g.g.e.g gVar);

    boolean t();

    void u();

    /* loaded from: classes.dex */
    public static abstract class g extends Binder implements a {

        /* renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f160g = 0;

        /* renamed from: a.u.g.g.e.a$g$g, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0021g implements a {

            /* renamed from: g, reason: collision with root package name */
            public IBinder f161g;

            public C0021g(IBinder iBinder) {
                this.f161g = iBinder;
            }

            @Override // a.u.g.g.e.a
            public boolean a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.tms.sdk.aidl.ITMSServer");
                    if (!this.f161g.transact(1, obtain, obtain2, 0)) {
                        int i = g.f160g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f161g;
            }

            @Override // a.u.g.g.e.a
            public boolean g(a.u.g.g.e.g gVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.tms.sdk.aidl.ITMSServer");
                    obtain.writeStrongBinder((g.AbstractBinderC0022g) gVar);
                    if (!this.f161g.transact(8, obtain, obtain2, 0)) {
                        int i = g.f160g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.u.g.g.e.a
            public boolean t() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.tms.sdk.aidl.ITMSServer");
                    if (!this.f161g.transact(19, obtain, obtain2, 0)) {
                        int i = g.f160g;
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.u.g.g.e.a
            public void u() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.tms.sdk.aidl.ITMSServer");
                    if (!this.f161g.transact(5, obtain, obtain2, 0)) {
                        int i = g.f160g;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // a.u.g.g.e.a
            public void a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.transsion.tms.sdk.aidl.ITMSServer");
                    obtain.writeString(str);
                    if (!this.f161g.transact(7, obtain, obtain2, 0)) {
                        int i = g.f160g;
                    }
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
