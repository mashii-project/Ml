package com.google.android.play.core.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class bg<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3236a;

    /* renamed from: b, reason: collision with root package name */
    private final Field f3237b;

    /* renamed from: c, reason: collision with root package name */
    private final Class<T> f3238c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bg(Object obj, Field field, Class<T> cls) {
        this.f3236a = obj;
        this.f3237b = field;
        this.f3238c = cls;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bg(Object obj, Field field, Class cls, byte[] bArr) {
        this(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    private Class f() {
        return c().getType().getComponentType();
    }

    public final T a() {
        try {
            return this.f3238c.cast(this.f3237b.get(this.f3236a));
        } catch (Exception e) {
            throw new bi(String.format("Failed to get value of field %s of type %s on object of type %s", this.f3237b.getName(), this.f3236a.getClass().getName(), this.f3238c.getName()), e);
        }
    }

    public final void b(T t) {
        try {
            this.f3237b.set(this.f3236a, t);
        } catch (Exception e) {
            throw new bi(String.format("Failed to set value of field %s of type %s on object of type %s", this.f3237b.getName(), this.f3236a.getClass().getName(), this.f3238c.getName()), e);
        }
    }

    protected final Field c() {
        return this.f3237b;
    }

    public void d(Collection collection) {
        Object[] objArr = (Object[]) a();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) f(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        b(objArr2);
    }

    public void e(Collection collection) {
        Object[] objArr = (Object[]) a();
        int i = 0;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) f(), (objArr == null ? 0 : objArr.length) + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i] = it.next();
            i++;
        }
        b(objArr2);
    }
}
