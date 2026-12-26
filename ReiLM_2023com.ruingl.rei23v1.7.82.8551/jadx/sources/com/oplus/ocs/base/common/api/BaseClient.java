package com.oplus.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.AuthResult;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.ConnectionResult;
import com.oplus.ocs.base.common.api.Api;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public abstract class BaseClient<T extends IBinder> implements Api.Client, k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3480a = "BaseClient";

    /* renamed from: c, reason: collision with root package name */
    public CapabilityInfo f3482c;
    public j e;
    public i f;
    public e h;
    private Context i;
    private Looper j;
    private c k;

    /* renamed from: b, reason: collision with root package name */
    public volatile int f3481b = 4;
    public Queue<TaskListenerHolder> d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public d f3483g = null;

    public BaseClient(Context context, Looper looper) {
        if (context != null) {
            this.i = context;
            if (looper != null) {
                this.j = looper;
                this.k = c.a(this);
                b.a();
                this.h = b.a(this.i, getClientName(), this.k, this);
                return;
            }
            throw new NullPointerException("Looper must not be null");
        }
        throw new NullPointerException("null reference");
    }

    private void a() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public static CapabilityInfo b(int i) {
        return new CapabilityInfo(new ArrayList(), 1, new AuthResult("", 0, 0, i, new byte[0]));
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        if (isConnected()) {
            a(taskListenerHolder);
            return;
        }
        if (this.f3481b == 13) {
            a(taskListenerHolder, true);
        } else {
            a(taskListenerHolder, false);
        }
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void connect() {
        e eVar = this.h;
        if (eVar != null) {
            eVar.a();
            return;
        }
        this.f3482c = b(3);
        a(3);
        j jVar = this.e;
        if (jVar != null) {
            jVar.a();
        }
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void disconnect() {
        this.h.c();
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public AuthResult getAuthResult() {
        return this.f3482c.getAuthResult();
    }

    public abstract String getClientName();

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public Looper getLooper() {
        return this.j;
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public int getMinApkVersion() {
        a();
        return this.f3482c.getVersion();
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public T getRemoteService() {
        a();
        return (T) this.f3482c.getBinder();
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public boolean isConnected() {
        return this.f3481b == 1;
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public boolean isConnecting() {
        return this.f3481b == 2;
    }

    @Override // com.oplus.ocs.base.common.api.k
    public void onStateChange(int i) {
        this.f3481b = i;
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void setOnCapabilityAuthListener(i iVar) {
        this.f = iVar;
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void setOnClearListener(j jVar) {
        this.e = jVar;
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void setOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, Handler handler) {
        CapabilityInfo capabilityInfo = this.f3482c;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.f3482c.getAuthResult().getErrrorCode() == 1001) {
            a(handler);
            this.f3483g.f3510b = onConnectionFailedListener;
        } else if (onConnectionFailedListener != null) {
            onConnectionFailedListener.onConnectionFailed(new ConnectionResult(this.f3482c.getAuthResult().getErrrorCode()));
        }
    }

    @Override // com.oplus.ocs.base.common.api.Api.Client
    public void setOnConnectionSucceedListener(final OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        CapabilityInfo capabilityInfo = this.f3482c;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null || this.f3482c.getAuthResult().getErrrorCode() != 1001) {
            a(handler);
            this.f3483g.f3509a = onConnectionSucceedListener;
        } else if (onConnectionSucceedListener != null) {
            if (handler == null) {
                onConnectionSucceedListener.onConnectionSucceed();
            } else {
                handler.post(new Runnable() { // from class: com.oplus.ocs.base.common.api.BaseClient.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        onConnectionSucceedListener.onConnectionSucceed();
                    }
                });
            }
        }
    }

    public final void a(Handler handler) {
        d dVar = this.f3483g;
        if (dVar == null) {
            if (handler == null) {
                this.f3483g = new d(this.j, this.k);
                return;
            } else {
                this.f3483g = new d(handler.getLooper(), this.k);
                return;
            }
        }
        if (handler == null || dVar.getLooper() == handler.getLooper()) {
            return;
        }
        com.oplus.ocs.base.utils.a.a(f3480a, "the new handler looper is not the same as the old one.");
    }

    private void a(TaskListenerHolder taskListenerHolder, boolean z) {
        this.d.add(taskListenerHolder);
        if (z) {
            connect();
        }
    }

    public final void a(TaskListenerHolder taskListenerHolder) {
        CapabilityInfo capabilityInfo = this.f3482c;
        if (capabilityInfo == null || capabilityInfo.getAuthResult() == null) {
            return;
        }
        if (this.f3482c.getAuthResult().getErrrorCode() == 1001) {
            taskListenerHolder.setErrorCode(0);
        } else {
            taskListenerHolder.setErrorCode(this.f3482c.getAuthResult().getErrrorCode());
        }
    }

    public final void a(int i) {
        com.oplus.ocs.base.utils.a.a(f3480a, "handleAuthenticateFailure");
        if (this.f3483g == null) {
            a((Handler) null);
        }
        Message obtain = Message.obtain();
        obtain.what = 101;
        obtain.arg1 = i;
        this.f3483g.sendMessage(obtain);
    }
}
