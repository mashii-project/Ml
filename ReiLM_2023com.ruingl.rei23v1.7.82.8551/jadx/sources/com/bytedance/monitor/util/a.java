package com.bytedance.monitor.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ActivityThreadUtils.java */
/* loaded from: classes.dex */
public class a {
    public static final int BIND_SERVICE = 121;
    public static final int CREATE_SERVICE = 114;
    public static final int DUMP_SERVICE = 123;
    public static final int EXECUTE_TRANSACTION = 159;
    public static final int LAUNCH_ACTIVITY = 100;
    public static final int PAUSE_ACTIVITY = 101;
    public static final int RECEIVER = 113;
    public static final int SERVICE_ARGS = 115;
    public static final int STOP_SERVICE = 116;
    public static final int UNBIND_SERVICE = 122;

    /* renamed from: a, reason: collision with root package name */
    private static Class f2568a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Class f2569b = null;

    /* renamed from: c, reason: collision with root package name */
    private static Field f2570c = null;
    private static Field d = null;
    private static Field e = null;
    private static Object f = null;

    /* renamed from: g, reason: collision with root package name */
    private static Object f2571g = null;
    private static Object h = null;
    private static Object i = null;
    private static Set<Integer> j = null;
    private static final long k = 5000;
    private static Class l;

    static {
        HashSet hashSet = new HashSet();
        j = hashSet;
        hashSet.add(113);
        j.add(114);
        j.add(115);
        j.add(116);
        j.add(121);
        j.add(122);
        j.add(100);
        j.add(Integer.valueOf(EXECUTE_TRANSACTION));
        j.add(123);
    }

    public static boolean isMessageNeedInterrupt(Message message) {
        return message != null && j.contains(Integer.valueOf(message.what));
    }

    public static synchronized Class getActivityThread$HClass() {
        Class cls;
        synchronized (a.class) {
            if (f2568a == null) {
                try {
                    f2568a = Class.forName("android.app.ActivityThread$H");
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                }
            }
            cls = f2568a;
        }
        return cls;
    }

    public static synchronized Class getActivityThreadClass() {
        Class cls;
        synchronized (a.class) {
            if (f2569b == null) {
                try {
                    f2569b = Class.forName("android.app.ActivityThread");
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                }
            }
            cls = f2569b;
        }
        return cls;
    }

    public static synchronized Field getHField() {
        Field field;
        synchronized (a.class) {
            if (f2570c == null) {
                f2570c = b.getField(getActivityThreadClass(), "mH");
            }
            field = f2570c;
        }
        return field;
    }

    public static synchronized Field getInstrumentationField() {
        Field field;
        synchronized (a.class) {
            if (d == null) {
                d = b.getField(getActivityThreadClass(), "mInstrumentation");
            }
            field = d;
        }
        return field;
    }

    public static synchronized Field getAppThreadField() {
        Field field;
        synchronized (a.class) {
            if (e == null) {
                e = b.getField(getActivityThreadClass(), "mAppThread");
            }
            field = e;
        }
        return field;
    }

    public static synchronized Object getsActivityThread() {
        Object obj;
        synchronized (a.class) {
            try {
                if (h == null) {
                    h = e.invokeStaticMethod(getActivityThreadClass(), "currentActivityThread", new Object[0]);
                }
                obj = h;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
        return obj;
    }

    public static synchronized Object getHInActivityThread() {
        Object obj;
        synchronized (a.class) {
            if (i == null) {
                try {
                    i = getHField().get(getsActivityThread());
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            }
            obj = i;
        }
        return obj;
    }

    public static synchronized Object getInstrumentation() {
        Object obj;
        synchronized (a.class) {
            if (f == null) {
                try {
                    f = getInstrumentationField().get(getsActivityThread());
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            }
            obj = f;
        }
        return obj;
    }

    public static synchronized Object getAppThread() {
        Object obj;
        synchronized (a.class) {
            if (f2571g == null) {
                try {
                    f2571g = getAppThreadField().get(getsActivityThread());
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            }
            obj = f2571g;
        }
        return obj;
    }

    public static Object currentActivityThread() {
        if (h == null) {
            try {
                synchronized (a.class) {
                    if (h == null) {
                        if (l == null) {
                            l = Class.forName("android.app.ActivityThread");
                        }
                        h = e.invokeStaticMethod(l, "currentActivityThread", new Object[0]);
                    }
                    if (h == null && Looper.myLooper() != Looper.getMainLooper()) {
                        final Object obj = new Object();
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.monitor.util.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    Object unused = a.h = e.invokeStaticMethod(a.l, "currentActivityThread", new Object[0]);
                                    synchronized (obj) {
                                        obj.notify();
                                    }
                                } catch (Exception unused2) {
                                    synchronized (obj) {
                                        obj.notify();
                                    }
                                } catch (Throwable th) {
                                    synchronized (obj) {
                                        obj.notify();
                                        throw th;
                                    }
                                }
                            }
                        });
                        if (h == null) {
                            synchronized (obj) {
                                try {
                                    obj.wait(5000L);
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return h;
    }
}
