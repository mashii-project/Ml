package com.bytedance.apm.structure;

import java.util.LinkedList;

/* compiled from: LimitQueue.java */
/* loaded from: classes.dex */
public class b<T> {

    /* renamed from: a, reason: collision with root package name */
    private LinkedList<T> f1054a = new LinkedList<>();

    /* renamed from: b, reason: collision with root package name */
    private int f1055b;

    public b(int i) {
        this.f1055b = i;
    }

    public void enqueue(T t) {
        if (this.f1054a.size() > this.f1055b) {
            this.f1054a.removeFirst();
        }
        this.f1054a.addLast(t);
    }

    public LinkedList<T> toList() {
        return this.f1054a;
    }

    public boolean isEmpty() {
        return this.f1054a.isEmpty();
    }

    public int size() {
        return this.f1054a.size();
    }

    public void clear() {
        this.f1054a.clear();
    }
}
