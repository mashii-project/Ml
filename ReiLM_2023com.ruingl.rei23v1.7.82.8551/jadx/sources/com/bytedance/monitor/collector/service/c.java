package com.bytedance.monitor.collector.service;

import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;

/* compiled from: ServiceFollowBean.java */
/* loaded from: classes.dex */
public class c {
    public static final int BIND_SERVICE = 121;
    public static final int CREATE_SERVICE = 114;
    public static final int DUMP_SERVICE = 123;
    public static final int SERVICE_ARGS = 115;
    public static final int STOP_SERVICE = 116;
    public static final int UNBIND_SERVICE = 122;

    /* renamed from: a, reason: collision with root package name */
    private static Field f2561a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f2562b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f2563c;
    private static Field d;
    private static Field e;
    private static Field f;
    public String mServiceName;
    public String mThreadName;
    public long mTimeStamp;
    public String mToken;
    public int mWhat;

    public c() {
    }

    public c(String str, int i, long j, String str2) {
        this.mServiceName = str;
        this.mWhat = i;
        this.mTimeStamp = j;
        this.mToken = str2;
        this.mThreadName = Thread.currentThread().getName();
    }

    public static c fetchServiceName(Message message) {
        try {
            switch (message.what) {
                case 114:
                    if (f2561a == null) {
                        f2561a = a.getField(message.obj.getClass(), com.bytedance.apm.alog.b.ALOG_RESULT_INFO);
                    }
                    if (f2562b == null) {
                        f2562b = a.getField(message.obj.getClass(), "token");
                    }
                    ServiceInfo serviceInfo = (ServiceInfo) f2561a.get(message.obj);
                    return new c(serviceInfo != null ? serviceInfo.name : null, message.what, System.currentTimeMillis(), f2562b.get(message.obj).toString());
                case 115:
                    if (f2563c == null) {
                        f2563c = a.getField(message.obj.getClass(), "token");
                    }
                    IBinder iBinder = (IBinder) f2563c.get(message.obj);
                    if (iBinder != null) {
                        return new c(d.getInstance().getServiceComponentName(iBinder), message.what, System.currentTimeMillis(), iBinder.toString());
                    }
                    break;
                case 116:
                    return new c(d.getInstance().getServiceComponentName((IBinder) message.obj), message.what, System.currentTimeMillis(), message.obj.toString());
                case 117:
                case 118:
                case 119:
                case 120:
                default:
                    throw new IllegalArgumentException("message.what = " + message.what + " is not excepted!");
                case 121:
                    if (d == null) {
                        d = a.getField(message.obj.getClass(), "token");
                    }
                    IBinder iBinder2 = (IBinder) d.get(message.obj);
                    if (iBinder2 != null) {
                        return new c(d.getInstance().getServiceComponentName(iBinder2), message.what, System.currentTimeMillis(), iBinder2.toString());
                    }
                    break;
                case 122:
                    if (e == null) {
                        e = a.getField(message.obj.getClass(), "token");
                    }
                    IBinder iBinder3 = (IBinder) e.get(message.obj);
                    if (iBinder3 != null) {
                        return new c(d.getInstance().getServiceComponentName(iBinder3), message.what, System.currentTimeMillis(), iBinder3.toString());
                    }
                    break;
                case 123:
                    if (f == null) {
                        f = a.getField(message.obj.getClass(), "token");
                    }
                    IBinder iBinder4 = (IBinder) f.get(message.obj);
                    if (iBinder4 != null) {
                        return new c(d.getInstance().getServiceComponentName(iBinder4), message.what, System.currentTimeMillis(), iBinder4.toString());
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
        return new c("unknow", message.what, System.currentTimeMillis(), "unknow");
    }

    public String toString() {
        return "ServiceFollowBean{mServiceName='" + this.mServiceName + "', mWhat=" + this.mWhat + ", mTimeStamp=" + this.mTimeStamp + ", mToken='" + this.mToken + "', mThreadName='" + this.mThreadName + "'}";
    }
}
