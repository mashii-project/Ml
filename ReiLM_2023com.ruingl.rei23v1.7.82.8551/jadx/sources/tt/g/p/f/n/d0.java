package tt.g.p.f.n;

import android.content.ServiceConnection;
import com.bytedance.JProtect;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

@JProtect
/* loaded from: classes.dex */
public class d0 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    private Object f4258a;

    public d0(Object obj) {
        this.f4258a = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(Object obj) {
        Object obj2;
        Method a2;
        try {
            Object obj3 = k0.a(obj.getClass(), "mDispatcher").get(obj);
            Object invoke = l0.a(obj3.getClass(), "get", new Class[0]).invoke(obj3, new Object[0]);
            try {
                a2 = l0.a(invoke.getClass(), "getServiceConnection", new Class[0]);
            } catch (Throwable unused) {
                obj2 = null;
            }
            if (a2 != null) {
                obj2 = a2.invoke(invoke, new Object[0]);
            } else {
                Field a3 = k0.a(invoke.getClass(), "mConnection");
                if (a3 != null) {
                    obj2 = a3.get(invoke);
                }
                obj2 = null;
            }
            b(obj2);
            return obj2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Object a(Object obj, Object obj2) {
        try {
            Object obj3 = k0.a(obj.getClass(), "mDispatcher").get(obj);
            Object invoke = l0.a(obj3.getClass(), "get", new Class[0]).invoke(obj3, new Object[0]);
            k0.a(invoke.getClass(), "mConnection").set(invoke, obj2);
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void b(Object obj) {
        for (int i = 0; i < obj.getClass().getInterfaces().length; i++) {
            try {
            } catch (Throwable unused) {
                return;
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        name.hashCode();
        if (name.equals("asBinder")) {
            try {
                Object a2 = a(this.f4258a);
                if (a2 != null) {
                    a(this.f4258a, Proxy.newProxyInstance(ServiceConnection.class.getClassLoader(), new Class[]{ServiceConnection.class}, new c0(a2)));
                }
            } catch (Throwable unused) {
            }
        }
        return method.invoke(this.f4258a, objArr);
    }
}
