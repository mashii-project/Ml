package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.ocs.base.IAuthenticationListener;

/* loaded from: classes2.dex */
public class h implements e {

    /* renamed from: a, reason: collision with root package name */
    private final String f3526a = "h";

    /* renamed from: b, reason: collision with root package name */
    private Context f3527b;

    /* renamed from: c, reason: collision with root package name */
    private ServiceConnection f3528c;
    private IAuthenticationListener d;
    private InternalClient e;

    /* loaded from: classes2.dex */
    public class a implements ServiceConnection {
        private a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (h.this.e != null) {
                    h.this.e.serviceUnbind();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            com.oplus.ocs.base.utils.a.b(h.this.f3526a, "onServiceDisconnected()");
            h.c(h.this);
        }

        public /* synthetic */ a(h hVar, byte b2) {
            this();
        }
    }

    public h(Context context, InternalClient internalClient, IAuthenticationListener iAuthenticationListener) {
        this.f3527b = context;
        this.e = internalClient;
        this.d = iAuthenticationListener;
    }

    public static /* synthetic */ ServiceConnection c(h hVar) {
        hVar.f3528c = null;
        return null;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void d() {
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean a() {
        boolean z;
        byte b2 = 0;
        try {
            if (this.f3527b.getApplicationContext() != null) {
                this.f3528c = new a(this, b2);
                Context applicationContext = this.f3527b.getApplicationContext();
                IAuthenticationListener iAuthenticationListener = this.d;
                Intent serviceIntent = this.e.getServiceIntent("com.oplus.ocs.openauthenticate", "com.oplus.ocs", "com.oplus.ocs.service.OpenAuthenticateService");
                if (iAuthenticationListener != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("internal_binder", iAuthenticationListener.asBinder());
                    serviceIntent.putExtra("internal_bundle", bundle);
                }
                boolean bindService = applicationContext.bindService(serviceIntent, this.f3528c, 1);
                try {
                    com.oplus.ocs.base.utils.a.d(this.f3526a, "connect state - ".concat(String.valueOf(bindService)));
                    if (!bindService) {
                        IAuthenticationListener iAuthenticationListener2 = this.d;
                        if (iAuthenticationListener2 != null) {
                            try {
                                iAuthenticationListener2.onFail(3);
                            } catch (Exception unused) {
                            }
                        }
                    }
                    return bindService;
                } catch (Exception e) {
                    z = bindService;
                    e = e;
                    com.oplus.ocs.base.utils.a.d(this.f3526a, String.format("in bind get an exception %s", e.getMessage()));
                    return z;
                }
            }
            IAuthenticationListener iAuthenticationListener3 = this.d;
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
        IAuthenticationListener iAuthenticationListener;
        byte b2 = 0;
        try {
        } catch (Exception e) {
            e = e;
            z = false;
        }
        if (this.f3527b.getApplicationContext() != null) {
            this.f3528c = new a(this, b2);
            z = this.f3527b.getApplicationContext().bindService(this.e.getServiceIntent4Stat("com.oplus.ocs.openauthenticate", "com.oplus.ocs", "com.oplus.ocs.service.OpenAuthenticateService"), this.f3528c, 1);
            try {
                com.oplus.ocs.base.utils.a.d(this.f3526a, "connect stat state - ".concat(String.valueOf(z)));
                if (!z && (iAuthenticationListener = this.d) != null) {
                    iAuthenticationListener.onFail(3);
                }
            } catch (Exception e2) {
                e = e2;
                com.oplus.ocs.base.utils.a.d(this.f3526a, String.format("in bind get an exception %s", e.getMessage()));
                return z;
            }
            return z;
        }
        IAuthenticationListener iAuthenticationListener2 = this.d;
        if (iAuthenticationListener2 == null) {
            return false;
        }
        iAuthenticationListener2.onFail(1009);
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void c() {
        if (this.f3528c == null) {
            com.oplus.ocs.base.utils.a.d(this.f3526a, "mServiceConnectionImpl is null");
        } else if (this.f3527b.getApplicationContext() != null) {
            try {
                this.f3527b.getApplicationContext().unbindService(this.f3528c);
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.f3526a, String.format("in unbind get an exception %s", e.getMessage()));
            }
        }
    }
}
