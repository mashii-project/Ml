package com.bytedance.apm.battery.hook;

import android.os.IBinder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* compiled from: BinderHookHandler.java */
/* loaded from: classes.dex */
public class a implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    private static final String f597a = "BinderHookHandler";

    /* renamed from: b, reason: collision with root package name */
    private Object f598b;

    /* renamed from: c, reason: collision with root package name */
    private d f599c;
    private IBinder d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(IBinder iBinder, Class<?> cls, d dVar, IBinder iBinder2) {
        this.d = null;
        try {
            this.f598b = cls.getDeclaredMethod("asInterface", IBinder.class).invoke(null, iBinder);
            this.f599c = dVar;
            this.d = iBinder2;
        } catch (Exception unused) {
        }
    }

    public void setHooked(IBinder iBinder) {
        this.d = iBinder;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if (this.d != null && method.getName().equals("asBinder")) {
            return this.d;
        }
        this.f599c.invoke(obj, method, objArr);
        return method.invoke(this.f598b, objArr);
    }
}
