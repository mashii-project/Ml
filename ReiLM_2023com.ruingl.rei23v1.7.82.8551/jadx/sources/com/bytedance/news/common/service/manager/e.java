package com.bytedance.news.common.service.manager;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ServiceManager.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<Class, Object> f2621a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<Class, b<?>> f2622b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static final ConcurrentHashMap<Class, d> f2623c = new ConcurrentHashMap<>();

    public static <T> T getService(Class<T> cls) {
        T t = (T) f2621a.get(cls);
        if (t == null) {
            synchronized (e.class) {
                ConcurrentHashMap<Class, b<?>> concurrentHashMap = f2622b;
                b<?> bVar = concurrentHashMap.get(cls);
                if (bVar != null) {
                    T t2 = (T) bVar.create();
                    concurrentHashMap.remove(cls);
                    if (t2 != null) {
                        a(cls, t2);
                        return t2;
                    }
                }
                T t3 = (T) c.a(cls);
                if (t3 != null) {
                    a(cls, t3);
                    return t3;
                }
                synchronized (cls) {
                    t = (T) a(cls);
                    if (t != null) {
                        a(cls, t);
                        return t;
                    }
                }
            }
        }
        return t;
    }

    public static <T> void registerService(Class<T> cls, T t) {
        f2621a.put(cls, t);
    }

    public static <T> void registerService(Class<T> cls, b<T> bVar) {
        f2622b.put(cls, bVar);
    }

    public static <T> void unregisterService(Class<T> cls, T t) {
        f2621a.remove(cls, t);
    }

    public static <T> void registerServiceLoadListener(Class<T> cls, d<T> dVar) {
        f2623c.put(cls, dVar);
    }

    private static <T> void a(Class<T> cls, T t) {
        f2621a.put(cls, t);
        ConcurrentHashMap<Class, d> concurrentHashMap = f2623c;
        d dVar = concurrentHashMap.get(cls);
        if (dVar != null) {
            dVar.onServiceLoaded(t);
            concurrentHashMap.remove(cls);
        }
    }

    private static <T> T a(Class<T> cls) {
        try {
            Object newInstance = Class.forName(String.format("%s__ServiceProxy", cls.getName())).newInstance();
            if (newInstance instanceof IServiceProxy) {
                return (T) ((IServiceProxy) newInstance).newInstance();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
