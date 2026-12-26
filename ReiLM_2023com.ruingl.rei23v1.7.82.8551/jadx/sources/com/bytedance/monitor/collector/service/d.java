package com.bytedance.monitor.collector.service;

import android.app.Service;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;
import java.util.Map;

/* compiled from: ServiceTrackMonitor.java */
/* loaded from: classes.dex */
public class d implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    private static d f2564a = new d();

    /* renamed from: b, reason: collision with root package name */
    private static c f2565b = null;

    /* renamed from: c, reason: collision with root package name */
    private static Map<IBinder, Service> f2566c;
    private Handler.Callback d;

    private d() {
    }

    public static d getInstance() {
        return f2564a;
    }

    public synchronized String getServiceComponentName(IBinder iBinder) {
        String str;
        if (f2566c == null) {
            try {
                Object currentActivityThread = com.bytedance.monitor.util.a.currentActivityThread();
                f2566c = (Map) a.getField(currentActivityThread.getClass(), "mServices").get(currentActivityThread);
            } catch (Throwable unused) {
            }
        }
        Map<IBinder, Service> map = f2566c;
        str = null;
        if (map != null && map.get(iBinder) != null) {
            str = f2566c.get(iBinder).getClass().getName();
        }
        return str;
    }

    public void start() {
        try {
            Handler handler = (Handler) com.bytedance.monitor.util.a.getHInActivityThread();
            Field field = a.getField(Handler.class, "mCallback");
            this.d = (Handler.Callback) field.get(handler);
            field.set(handler, this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (b.isServiceMessage(message)) {
                f2565b = c.fetchServiceName(message);
            }
        } catch (Throwable unused) {
        }
        Handler.Callback callback = this.d;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    public static c getCurrentService() {
        return f2565b;
    }

    public static void clearCurrentService() {
        f2565b = null;
    }
}
