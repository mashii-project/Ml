package com.bytedance.common.utility.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: WeakContainer.java */
/* loaded from: classes.dex */
public class e<E> implements Iterable<E> {

    /* renamed from: a, reason: collision with root package name */
    private final WeakHashMap<E, Object> f1706a = new WeakHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final Object f1707b = new Object();

    public void add(E e) {
        if (e == null) {
            this.f1706a.size();
        } else {
            this.f1706a.put(e, this.f1707b);
        }
    }

    public void clear() {
        this.f1706a.clear();
    }

    public boolean isEmpty() {
        return this.f1706a.isEmpty();
    }

    public int size() {
        return this.f1706a.size();
    }

    public void remove(E e) {
        if (e == null) {
            this.f1706a.size();
        } else {
            this.f1706a.remove(e);
        }
    }

    public E peek() {
        E e = null;
        if (this.f1706a.size() == 0) {
            return null;
        }
        Iterator<E> it = this.f1706a.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            E next = it.next();
            if (next != null) {
                e = next;
                break;
            }
        }
        this.f1706a.remove(e);
        return e;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        ArrayList arrayList = new ArrayList(this.f1706a.size());
        for (E e : this.f1706a.keySet()) {
            if (e != null) {
                arrayList.add(e);
            }
        }
        return arrayList.iterator();
    }

    public boolean contains(E e) {
        return this.f1706a.containsKey(e);
    }
}
