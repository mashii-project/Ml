package com.bytedance.apm.impl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: IRemoteLogProcessor.java */
/* loaded from: classes.dex */
public interface b extends IInterface {
    String getSlardarConfig();

    /* compiled from: IRemoteLogProcessor.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: a, reason: collision with root package name */
        static final int f828a = 1;

        /* renamed from: b, reason: collision with root package name */
        private static final String f829b = "com.bytedance.apm.impl.ICrossLogProcessor";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public a() {
            attachInterface(this, f829b);
        }

        public static b asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f829b);
            if (queryLocalInterface != null && (queryLocalInterface instanceof b)) {
                return (b) queryLocalInterface;
            }
            return new C0048a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(f829b);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(f829b);
            String slardarConfig = getSlardarConfig();
            parcel2.writeNoException();
            parcel2.writeString(slardarConfig);
            return true;
        }

        /* compiled from: IRemoteLogProcessor.java */
        /* renamed from: com.bytedance.apm.impl.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0048a implements b {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f830a;

            public String getInterfaceDescriptor() {
                return a.f829b;
            }

            C0048a(IBinder iBinder) {
                this.f830a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f830a;
            }

            @Override // com.bytedance.apm.impl.b
            public String getSlardarConfig() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f829b);
                    this.f830a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
