package tt.g.p.f.n;

import android.os.Build;
import com.bytedance.JProtect;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

@JProtect
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f4262a;

    protected static boolean a() {
        try {
            Field declaredField = Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null) {
                Class<?> cls = Class.forName("android.util.Singleton");
                Field declaredField2 = cls.getDeclaredField("mInstance");
                declaredField2.setAccessible(true);
                Method declaredMethod = cls.getDeclaredMethod("get", new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(obj, new Object[0]);
                if (invoke != null) {
                    Class<?> cls2 = Class.forName("android.app.IActivityManager");
                    declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls2}, new g0(invoke)));
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    protected static boolean b() {
        try {
            Field declaredField = Class.forName("android.app.ActivityTaskManager").getDeclaredField("IActivityTaskManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null) {
                Class<?> cls = Class.forName("android.util.Singleton");
                Field declaredField2 = cls.getDeclaredField("mInstance");
                declaredField2.setAccessible(true);
                Method declaredMethod = cls.getDeclaredMethod("get", new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(obj, new Object[0]);
                if (invoke != null) {
                    Class<?> cls2 = Class.forName("android.app.IActivityTaskManager");
                    declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls2}, new g0(invoke)));
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static synchronized boolean c() {
        Class<?> cls;
        String str;
        synchronized (f0.class) {
            boolean z = f4262a;
            if (z) {
                return z;
            }
            try {
                boolean z2 = false;
                if (Build.VERSION.SDK_INT > 28) {
                    if (b() && a()) {
                        z2 = true;
                    }
                    f4262a = z2;
                } else {
                    if (Build.VERSION.SDK_INT >= 26 || (Build.VERSION.SDK_INT == 25 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                        cls = Class.forName("android.app.ActivityManager");
                        str = "IActivityManagerSingleton";
                    } else {
                        cls = Class.forName("android.app.ActivityManagerNative");
                        str = "gDefault";
                    }
                    Object a2 = k0.a(cls, null, str);
                    Field a3 = k0.a(Class.forName("android.util.Singleton"), "mInstance");
                    Object obj = a3.get(a2);
                    Class<?> cls2 = Class.forName("android.app.IActivityManager");
                    if (cls2 != null) {
                        a3.set(a2, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls2}, new g0(obj)));
                        f4262a = true;
                    }
                }
            } catch (Throwable unused) {
            }
            return f4262a;
        }
    }
}
