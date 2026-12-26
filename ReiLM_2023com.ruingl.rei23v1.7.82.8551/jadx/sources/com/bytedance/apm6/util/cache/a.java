package com.bytedance.apm6.util.cache;

import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LimitedQueue.java */
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f1571a;

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentLinkedQueue<T> f1572b = new ConcurrentLinkedQueue<>();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0065a<T> f1573c;

    /* compiled from: LimitedQueue.java */
    /* renamed from: com.bytedance.apm6.util.cache.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0065a<T> {
        void onEvict(T t);
    }

    public a(int i) {
        this.f1571a = i;
    }

    public void setEvictListener(InterfaceC0065a<T> interfaceC0065a) {
        this.f1573c = interfaceC0065a;
    }

    public void push(T t) {
        this.f1572b.add(t);
        if (this.f1572b.size() > this.f1571a) {
            T poll = this.f1572b.poll();
            InterfaceC0065a<T> interfaceC0065a = this.f1573c;
            if (interfaceC0065a != null) {
                interfaceC0065a.onEvict(poll);
            }
        }
    }

    public T pop() {
        return this.f1572b.poll();
    }

    public T peek() {
        return this.f1572b.peek();
    }

    public boolean isEmpty() {
        return this.f1572b.isEmpty();
    }

    public void clear() {
        this.f1572b.clear();
    }
}
