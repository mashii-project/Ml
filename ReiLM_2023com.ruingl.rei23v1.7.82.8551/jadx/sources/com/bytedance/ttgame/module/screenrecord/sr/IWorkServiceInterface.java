package com.bytedance.ttgame.module.screenrecord.sr;

import android.app.ActivityManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public interface IWorkServiceInterface extends IInterface {

    /* loaded from: classes2.dex */
    public static class Default implements IWorkServiceInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.bytedance.ttgame.module.screenrecord.sr.IWorkServiceInterface
        public ActivityManager.MemoryInfo getMemoryInfo() {
            return null;
        }
    }

    ActivityManager.MemoryInfo getMemoryInfo();

    /* loaded from: classes2.dex */
    public static abstract class Stub extends Binder implements IWorkServiceInterface {
        private static final String DESCRIPTOR = "com.bytedance.ttgame.module.screenrecord.sr.IWorkServiceInterface";
        static final int TRANSACTION_getMemoryInfo = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IWorkServiceInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IWorkServiceInterface)) {
                return (IWorkServiceInterface) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i == 1598968902) {
                    parcel2.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(DESCRIPTOR);
            ActivityManager.MemoryInfo memoryInfo = getMemoryInfo();
            parcel2.writeNoException();
            if (memoryInfo != null) {
                parcel2.writeInt(1);
                memoryInfo.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static class Proxy implements IWorkServiceInterface {
            public static IWorkServiceInterface sDefaultImpl;
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.bytedance.ttgame.module.screenrecord.sr.IWorkServiceInterface
            public ActivityManager.MemoryInfo getMemoryInfo() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMemoryInfo();
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (ActivityManager.MemoryInfo) ActivityManager.MemoryInfo.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IWorkServiceInterface iWorkServiceInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iWorkServiceInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iWorkServiceInterface;
            return true;
        }

        public static IWorkServiceInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
