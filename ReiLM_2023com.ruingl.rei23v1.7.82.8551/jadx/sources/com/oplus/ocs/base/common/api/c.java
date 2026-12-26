package com.oplus.ocs.base.common.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.oplus.ocs.base.common.CapabilityInfo;

/* loaded from: classes2.dex */
public class c extends com.oplus.ocs.base.common.a {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f3506a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3507b;

    /* renamed from: c, reason: collision with root package name */
    private BaseClient f3508c;

    private c(Looper looper, BaseClient baseClient) {
        super(looper);
        this.f3507b = com.oplus.ocs.base.utils.c.f3595a;
        this.f3508c = baseClient;
    }

    public static synchronized c a(BaseClient baseClient) {
        synchronized (c.class) {
            StringBuilder sb = new StringBuilder("base_client_");
            int i = f3506a;
            f3506a = i + 1;
            sb.append(i);
            HandlerThread handlerThread = new HandlerThread(sb.toString());
            handlerThread.start();
            if (handlerThread.getLooper() != null) {
                return new c(handlerThread.getLooper(), baseClient);
            }
            return new c(Looper.getMainLooper(), baseClient);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        com.oplus.ocs.base.utils.a.a(this.f3507b, "base client handler what ".concat(String.valueOf(i)));
        if (i == 1) {
            BaseClient baseClient = this.f3508c;
            CapabilityInfo capabilityInfo = (CapabilityInfo) message.obj;
            String str = BaseClient.f3480a;
            com.oplus.ocs.base.utils.a.b(str, "onAuthenticateSucceed");
            baseClient.f3481b = 1;
            baseClient.f3482c = capabilityInfo;
            i iVar = baseClient.f;
            if (iVar != null) {
                iVar.a(capabilityInfo);
            }
            com.oplus.ocs.base.utils.a.a(str, "handleAuthenticateSuccess");
            if (baseClient.f3483g == null) {
                baseClient.a((Handler) null);
            }
            Message obtain = Message.obtain();
            obtain.what = 100;
            baseClient.f3483g.sendMessage(obtain);
            baseClient.disconnect();
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.f3508c.h.d();
                return;
            }
            if (i != 5) {
                return;
            }
            BaseClient baseClient2 = this.f3508c;
            while (baseClient2.d.size() > 0) {
                com.oplus.ocs.base.utils.a.a(BaseClient.f3480a, "handleQue");
                baseClient2.a(baseClient2.d.poll());
            }
            com.oplus.ocs.base.utils.a.a(BaseClient.f3480a, "task queue is end");
            return;
        }
        BaseClient baseClient3 = this.f3508c;
        int i2 = message.arg1;
        baseClient3.f3481b = 4;
        baseClient3.disconnect();
        CapabilityInfo b2 = BaseClient.b(i2);
        baseClient3.f3482c = b2;
        i iVar2 = baseClient3.f;
        if (iVar2 != null) {
            iVar2.a(b2);
        }
        com.oplus.ocs.base.utils.a.a(BaseClient.f3480a, "connect failed , error code is ".concat(String.valueOf(i2)));
        baseClient3.a(i2);
        j jVar = baseClient3.e;
        if (jVar != null) {
            jVar.a();
        }
    }
}
