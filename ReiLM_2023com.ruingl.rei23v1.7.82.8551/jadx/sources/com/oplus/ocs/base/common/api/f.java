package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.coloros.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;

/* loaded from: classes2.dex */
public class f implements e {

    /* renamed from: b, reason: collision with root package name */
    private Context f3513b;

    /* renamed from: c, reason: collision with root package name */
    private ServiceConnection f3514c;
    private IAuthenticationListener d;
    private InternalClient e;

    /* renamed from: a, reason: collision with root package name */
    private final String f3512a = "f";
    private com.coloros.ocs.base.IAuthenticationListener f = new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.f.1
        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onFail(int i) throws RemoteException {
            if (f.this.d != null) {
                f.this.d.onFail(i);
            }
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onSuccess(CapabilityInfo capabilityInfo) throws RemoteException {
            if (f.this.d != null) {
                if (capabilityInfo == null) {
                    f.this.d.onFail(7);
                } else {
                    f.this.d.onSuccess(capabilityInfo);
                }
            }
        }
    };

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        private a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (f.this.e != null) {
                    f.this.e.serviceUnbind();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            com.oplus.ocs.base.utils.a.b(f.this.f3512a, "onServiceDisconnected()");
            f.d(f.this);
        }

        public /* synthetic */ a(f fVar, byte b2) {
            this();
        }
    }

    public f(Context context, InternalClient internalClient, com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener) {
        this.f3513b = context;
        this.e = internalClient;
        this.d = iAuthenticationListener;
    }

    public static /* synthetic */ ServiceConnection d(f fVar) {
        fVar.f3514c = null;
        return null;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void d() {
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean a() {
        boolean z;
        com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener;
        byte b2 = 0;
        try {
            if (this.f3513b.getApplicationContext() != null) {
                this.f3514c = new a(this, b2);
                Context applicationContext = this.f3513b.getApplicationContext();
                com.coloros.ocs.base.IAuthenticationListener iAuthenticationListener2 = this.f;
                Intent serviceIntent = this.e.getServiceIntent("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService");
                if (iAuthenticationListener2 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("internal_binder", iAuthenticationListener2.asBinder());
                    serviceIntent.putExtra("internal_bundle", bundle);
                }
                boolean bindService = applicationContext.bindService(serviceIntent, this.f3514c, 1);
                try {
                    com.oplus.ocs.base.utils.a.d(this.f3512a, "connect state - ".concat(String.valueOf(bindService)));
                    if (!bindService && (iAuthenticationListener = this.d) != null) {
                        iAuthenticationListener.onFail(3);
                    }
                    return bindService;
                } catch (Exception e) {
                    z = bindService;
                    e = e;
                    com.oplus.ocs.base.utils.a.d(this.f3512a, String.format("in bind get an exception %s", e.getMessage()));
                    return z;
                }
            }
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener3 = this.d;
            if (iAuthenticationListener3 == null) {
                return false;
            }
            iAuthenticationListener3.onFail(1009);
            return false;
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean b() {
        boolean z;
        com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener;
        byte b2 = 0;
        try {
        } catch (Exception e) {
            e = e;
            z = false;
        }
        if (this.f3513b.getApplicationContext() != null) {
            this.f3514c = new a(this, b2);
            z = this.f3513b.getApplicationContext().bindService(this.e.getServiceIntent4Stat("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"), this.f3514c, 1);
            try {
                com.oplus.ocs.base.utils.a.d(this.f3512a, "connect stat state - ".concat(String.valueOf(z)));
                if (!z && (iAuthenticationListener = this.d) != null) {
                    iAuthenticationListener.onFail(3);
                }
            } catch (Exception e2) {
                e = e2;
                com.oplus.ocs.base.utils.a.d(this.f3512a, String.format("in bind get an exception %s", e.getMessage()));
                return z;
            }
            return z;
        }
        com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener2 = this.d;
        if (iAuthenticationListener2 == null) {
            return false;
        }
        iAuthenticationListener2.onFail(1009);
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void c() {
        if (this.f3514c == null) {
            com.oplus.ocs.base.utils.a.d(this.f3512a, "mServiceConnectionImpl is null");
        } else if (this.f3513b.getApplicationContext() != null) {
            try {
                this.f3513b.getApplicationContext().unbindService(this.f3514c);
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.f3512a, String.format("in unbind get an exception %s", e.getMessage()));
            }
        }
    }
}
