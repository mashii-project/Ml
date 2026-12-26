package com.bytedance.common.utility.collection;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: WeakValueMap.java */
/* loaded from: classes.dex */
public class h<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap<K, a<K, V>> f1710a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<V> f1711b = new ReferenceQueue<>();

    /* compiled from: WeakValueMap.java */
    /* loaded from: classes.dex */
    public static final class a<K, V> extends WeakReference<V> {

        /* renamed from: a, reason: collision with root package name */
        final K f1712a;

        public a(K k, V v, ReferenceQueue<V> referenceQueue) {
            super(v, referenceQueue);
            this.f1712a = k;
        }
    }

    private void a() {
        while (true) {
            a aVar = (a) this.f1711b.poll();
            if (aVar == null) {
                return;
            }
            if (!this.f1710a.isEmpty()) {
                this.f1710a.remove(aVar.f1712a);
            }
        }
    }

    public V get(K k) {
        a<K, V> aVar;
        a();
        if (k == null || (aVar = this.f1710a.get(k)) == null) {
            return null;
        }
        return (V) aVar.get();
    }

    public void put(K k, V v) {
        if (k == null || v == null) {
            return;
        }
        this.f1710a.remove(k);
        a();
        this.f1710a.put(k, new a<>(k, v, this.f1711b));
    }

    public void remove(K k) {
        a();
        if (k != null) {
            this.f1710a.remove(k);
        }
    }

    public void clear() {
        this.f1710a.clear();
        a();
    }

    public boolean isEmpty() {
        a();
        return this.f1710a.isEmpty();
    }

    public int size() {
        a();
        return this.f1710a.size();
    }
}
