package com.bytedance.apm.battery.hook;

import android.os.IBinder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: BinderProxyHookHandler.java */
/* loaded from: classes.dex */
public class c implements InvocationHandler {
    private static final String f = "BinderProxyHookHandler";

    /* renamed from: a, reason: collision with root package name */
    IBinder f601a;

    /* renamed from: b, reason: collision with root package name */
    IBinder f602b;

    /* renamed from: c, reason: collision with root package name */
    d f603c;
    Class<?> d;
    Class<?> e;

    public c(IBinder iBinder, d dVar) {
        this.f601a = iBinder;
        this.f603c = dVar;
        try {
            String interfaceName = dVar.getInterfaceName();
            this.d = Class.forName(interfaceName + "$Stub");
            this.e = Class.forName(interfaceName);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public c setHook(IBinder iBinder) {
        this.f602b = iBinder;
        return this;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        return "queryLocalInterface".equals(method.getName()) ? Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{this.e}, new a(this.f601a, this.d, this.f603c, this.f602b)) : method.invoke(this.f601a, objArr);
    }
}
