package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import com.coloros.ocs.base.IAuthenticationListener;
import com.coloros.ocs.base.IServiceBroker;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.ServiceCheck;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class a implements e {

    /* renamed from: c, reason: collision with root package name */
    private IServiceBroker f3498c;
    private Context d;
    private String e;
    private c f;

    /* renamed from: g, reason: collision with root package name */
    private k f3499g;

    /* renamed from: a, reason: collision with root package name */
    private final String f3496a = "a";

    /* renamed from: b, reason: collision with root package name */
    private ServiceConnectionC0129a f3497b = null;
    private IBinder.DeathRecipient h = new IBinder.DeathRecipient() { // from class: com.oplus.ocs.base.common.api.a.4
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            IBinder asBinder;
            com.oplus.ocs.base.utils.a.d(a.this.f3496a, "binderDied()");
            a.g(a.this);
            if (a.this.f3498c == null || (asBinder = a.this.f3498c.asBinder()) == null || !asBinder.isBinderAlive()) {
                return;
            }
            asBinder.unlinkToDeath(a.this.h, 0);
            a.this.f3498c = null;
        }
    };

    /* renamed from: com.oplus.ocs.base.common.api.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class ServiceConnectionC0129a implements ServiceConnection {
        private ServiceConnectionC0129a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.oplus.ocs.base.utils.a.a(a.this.f3496a, "onServiceConnected");
            try {
                a.this.f3498c = IServiceBroker.Stub.asInterface(iBinder);
                a.this.f3498c.asBinder().linkToDeath(a.this.h, 0);
                a.this.f.sendEmptyMessage(3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (a.this.f3499g != null) {
                a.this.f3499g.onStateChange(13);
            }
            a.g(a.this);
            a.this.f3498c = null;
        }

        public /* synthetic */ ServiceConnectionC0129a(a aVar, byte b2) {
            this();
        }
    }

    public a(Context context, String str, c cVar, k kVar) {
        this.d = context;
        this.e = str;
        this.f = cVar;
        this.f3499g = kVar;
    }

    public static /* synthetic */ ServiceConnectionC0129a g(a aVar) {
        aVar.f3497b = null;
        return null;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void c() {
        if (this.f3497b == null || this.d.getApplicationContext() == null) {
            return;
        }
        try {
            this.d.getApplicationContext().unbindService(this.f3497b);
            this.f3498c = null;
        } catch (Exception e) {
            com.oplus.ocs.base.utils.a.d(this.f3496a, String.format("out unbind get an exception %s", e.getMessage()));
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final void d() {
        IBinder asBinder;
        try {
            IServiceBroker iServiceBroker = this.f3498c;
            if (iServiceBroker == null || (asBinder = iServiceBroker.asBinder()) == null || !asBinder.isBinderAlive()) {
                return;
            }
            this.f3498c.handleAuthentication(this.e, "1.0.11", new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.a.3
                @Override // com.coloros.ocs.base.IAuthenticationListener
                public final void onFail(int i) {
                    a.this.a(i);
                }

                @Override // com.coloros.ocs.base.IAuthenticationListener
                public final void onSuccess(CapabilityInfo capabilityInfo) {
                    if (capabilityInfo == null) {
                        a.this.a(7);
                    } else {
                        a.a(a.this, capabilityInfo);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            com.oplus.ocs.base.utils.a.d(this.f3496a, "the exception that service broker authenticates is" + e.getMessage());
            a(7);
        }
    }

    @Override // com.oplus.ocs.base.common.api.e
    public final boolean a() {
        k kVar = this.f3499g;
        if (kVar != null) {
            kVar.onStateChange(2);
        }
        if (ServiceCheck.b(this.d)) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.oplus.ocs.base.common.api.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    a.a(a.this);
                }
            });
        } else {
            byte b2 = 0;
            try {
                if (this.d.getApplicationContext() != null) {
                    this.f3497b = new ServiceConnectionC0129a(this, b2);
                    Context applicationContext = this.d.getApplicationContext();
                    Intent intent = new Intent("com.coloros.opencapabilityservice");
                    intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
                    boolean bindService = applicationContext.bindService(intent, this.f3497b, 1);
                    com.oplus.ocs.base.utils.a.b(this.f3496a, "connect state ".concat(String.valueOf(bindService)));
                    if (!bindService) {
                        a(3);
                    }
                } else {
                    k kVar2 = this.f3499g;
                    if (kVar2 != null) {
                        kVar2.onStateChange(2);
                    }
                    a(1009);
                }
            } catch (Exception e) {
                com.oplus.ocs.base.utils.a.d(this.f3496a, String.format("out bind get an exception %s", e.getMessage()));
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        com.oplus.ocs.base.utils.a.b(this.f3496a, "errorCode ".concat(String.valueOf(i)));
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i;
        this.f.sendMessage(obtain);
    }

    public static /* synthetic */ void a(a aVar) {
        Context context = aVar.d;
        new InternalClient(context, context.getPackageName(), aVar.e, Process.myPid(), true, true, new IAuthenticationListener.Stub() { // from class: com.oplus.ocs.base.common.api.a.2
            @Override // com.oplus.ocs.base.IAuthenticationListener
            public final void onFail(int i) throws RemoteException {
                com.oplus.ocs.base.utils.a.c(a.this.f3496a, "handleAsyncAuthenticate, onFailed errorCode: ".concat(String.valueOf(i)));
                a.this.a(i);
            }

            @Override // com.oplus.ocs.base.IAuthenticationListener
            public final void onSuccess(CapabilityInfo capabilityInfo) throws RemoteException {
                com.oplus.ocs.base.utils.a.b(a.this.f3496a, "handleAsyncAuthenticate, onSuccess");
                a.a(a.this, capabilityInfo);
            }
        }).connect();
    }

    public static /* synthetic */ void a(a aVar, CapabilityInfo capabilityInfo) {
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = capabilityInfo;
        aVar.f.sendMessage(obtain);
    }
}
