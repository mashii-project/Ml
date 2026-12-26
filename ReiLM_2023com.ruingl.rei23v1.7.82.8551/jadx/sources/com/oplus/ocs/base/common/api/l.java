package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.common.api.Api.ApiOptions;
import com.oplus.ocs.base.internal.ClientSettings;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class l<O extends Api.ApiOptions> implements Handler.Callback {

    /* renamed from: c, reason: collision with root package name */
    public static Map<Api.ClientKey, OplusApiClient> f3530c = new ConcurrentHashMap();
    private static final String d = "l";
    private static volatile l f;

    /* renamed from: a, reason: collision with root package name */
    public Context f3531a;

    /* renamed from: b, reason: collision with root package name */
    public com.oplus.ocs.base.common.a f3532b;
    private Looper e;

    private l(Context context, Looper looper) {
        if (context.getApplicationContext() != null) {
            this.f3531a = context.getApplicationContext();
        } else {
            this.f3531a = context;
        }
        this.e = looper;
        this.f3532b = new com.oplus.ocs.base.common.a(this.e, this);
    }

    public static l a(Context context) {
        if (f == null) {
            synchronized (l.class) {
                if (f == null) {
                    HandlerThread handlerThread = new HandlerThread("OplusApiManager", 9);
                    handlerThread.start();
                    if (handlerThread.getLooper() != null) {
                        f = new l(context, handlerThread.getLooper());
                    } else {
                        f = new l(context, Looper.getMainLooper());
                    }
                }
            }
        }
        return f;
    }

    public static IBinder b(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return null;
        }
        return oplusApiClient.getRemoteService();
    }

    public static int c(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return 0;
        }
        return oplusApiClient.getRemoteVersion();
    }

    public static AuthResult d(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return null;
        }
        return oplusApiClient.getAuthResult();
    }

    public static boolean e(OplusApi oplusApi) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return false;
        }
        return oplusApiClient.isConnected();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        OplusApiClient oplusApiClient;
        Api api;
        OplusApiClient oplusApiClient2;
        com.oplus.ocs.base.utils.a.a(d, "handle message " + message.what);
        int i = message.what;
        if (i != 0) {
            if (i != 1 || (api = (Api) message.obj) == null || api.getClientKey() == null || (oplusApiClient2 = f3530c.get(api.getClientKey())) == null) {
                return false;
            }
            oplusApiClient2.disconnect();
            a(api.getClientKey());
            return false;
        }
        Api api2 = (Api) message.obj;
        if (api2 == null || api2.getClientKey() == null || (oplusApiClient = f3530c.get(api2.getClientKey())) == null) {
            return false;
        }
        oplusApiClient.connect();
        return false;
    }

    public final void a(Api api) {
        Message obtainMessage = this.f3532b.obtainMessage();
        obtainMessage.what = 0;
        obtainMessage.obj = api;
        this.f3532b.sendMessage(obtainMessage);
    }

    public final void a(final OplusApi oplusApi, ClientSettings clientSettings) {
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        com.oplus.ocs.base.utils.d.a(clientSettings, "clientsettings not be null");
        if (f3530c.containsKey(oplusApi.getApi().getClientKey())) {
            return;
        }
        m mVar = new m(this.f3531a, oplusApi.getApi(), oplusApi.f3489a, clientSettings);
        mVar.setOnClearListener(new j() { // from class: com.oplus.ocs.base.common.api.l.1
            @Override // com.oplus.ocs.base.common.api.j
            public final void a() {
                l.a(oplusApi.getApi().getClientKey());
            }
        });
        mVar.setOnCapabilityAuthListener(new i() { // from class: com.oplus.ocs.base.common.api.l.2
            @Override // com.oplus.ocs.base.common.api.i
            public final void a(CapabilityInfo capabilityInfo) {
                if (capabilityInfo != null) {
                    oplusApi.checkAuthResult(capabilityInfo);
                }
            }
        });
        f3530c.put(oplusApi.getApi().getClientKey(), mVar);
        a(oplusApi.getApi());
    }

    public static void a(OplusApi oplusApi) {
        CapabilityInfo capabilityInfo = CapabilityApiClient.getCapabilityInfo(oplusApi.getApi());
        if (capabilityInfo != null) {
            oplusApi.checkAuthResult(capabilityInfo);
        }
    }

    public final void a(OplusApi oplusApi, final OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return;
        }
        if (oplusApi.isConnected()) {
            new Handler(handler == null ? Looper.getMainLooper() : handler.getLooper()) { // from class: com.oplus.ocs.base.common.api.l.4
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    super.handleMessage(message);
                    OnConnectionSucceedListener onConnectionSucceedListener2 = onConnectionSucceedListener;
                    if (onConnectionSucceedListener2 != null) {
                        onConnectionSucceedListener2.onConnectionSucceed();
                    }
                }
            }.sendEmptyMessage(0);
        } else {
            oplusApiClient.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
        }
    }

    public static void a(OplusApi oplusApi, OnConnectionFailedListener onConnectionFailedListener, Handler handler) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return;
        }
        oplusApiClient.setOnConnectionFailedListener(onConnectionFailedListener, handler);
    }

    public static <T> void a(OplusApi oplusApi, TaskListenerHolder<T> taskListenerHolder) {
        OplusApiClient oplusApiClient;
        com.oplus.ocs.base.utils.a.a(d, "addQueue " + oplusApi.getClass().getSimpleName());
        com.oplus.ocs.base.utils.d.a(oplusApi, "oplusApi not be null");
        if (!f3530c.containsKey(oplusApi.getApi().getClientKey()) || (oplusApiClient = f3530c.get(oplusApi.getApi().getClientKey())) == null) {
            return;
        }
        oplusApiClient.addQueue(taskListenerHolder);
    }

    public static void a(Api.ClientKey clientKey) {
        f3530c.remove(clientKey);
    }
}
