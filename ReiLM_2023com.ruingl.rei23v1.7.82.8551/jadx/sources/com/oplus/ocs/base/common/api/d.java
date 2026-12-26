package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.ConnectionResult;

/* loaded from: classes2.dex */
public class d extends com.oplus.ocs.base.common.a {

    /* renamed from: a, reason: collision with root package name */
    public OnConnectionSucceedListener f3509a;

    /* renamed from: b, reason: collision with root package name */
    public OnConnectionFailedListener f3510b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3511c;
    private c d;

    public d(Looper looper, c cVar) {
        super(looper);
        this.f3511c = "d";
        this.d = cVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        com.oplus.ocs.base.utils.a.a(this.f3511c, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            OnConnectionSucceedListener onConnectionSucceedListener = this.f3509a;
            if (onConnectionSucceedListener != null) {
                onConnectionSucceedListener.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.d.sendMessage(obtain);
            return;
        }
        if (i != 101) {
            return;
        }
        int i2 = message.arg1;
        OnConnectionFailedListener onConnectionFailedListener = this.f3510b;
        if (onConnectionFailedListener != null) {
            onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i2));
            return;
        }
        Message obtain2 = Message.obtain();
        obtain2.what = 5;
        this.d.sendMessage(obtain2);
    }
}
