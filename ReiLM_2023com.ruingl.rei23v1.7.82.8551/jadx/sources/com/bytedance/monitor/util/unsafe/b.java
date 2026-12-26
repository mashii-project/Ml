package com.bytedance.monitor.util.unsafe;

import java.lang.reflect.Field;

/* compiled from: UnsafeProxy.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static a f2618a;

    /* renamed from: b, reason: collision with root package name */
    private static Class f2619b;

    /* renamed from: c, reason: collision with root package name */
    private static Object f2620c;

    static {
        try {
            f2618a = a.getInstance();
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f2619b = cls;
            f2620c = f2618a.getUnsafe(cls);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static long objectFieldOffset(Field field) {
        Object invokeMethod = f2618a.invokeMethod(f2618a.getMethod(f2619b, "objectFieldOffset", Field.class), f2620c, field);
        if (invokeMethod == null) {
            return 0L;
        }
        return ((Long) invokeMethod).longValue();
    }

    public static long putObject(Object obj, long j, Object obj2) {
        Object invokeMethod = f2618a.invokeMethod(f2618a.getMethod(f2619b, "putObject", Object.class, Long.TYPE, Object.class), f2620c, obj, Long.valueOf(j), obj2);
        if (invokeMethod == null) {
            return 0L;
        }
        return ((Long) invokeMethod).longValue();
    }
}
