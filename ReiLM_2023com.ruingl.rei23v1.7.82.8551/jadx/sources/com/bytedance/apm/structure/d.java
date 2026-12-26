package com.bytedance.apm.structure;

import java.util.LinkedList;
import java.util.List;

/* compiled from: ListStack.java */
/* loaded from: classes.dex */
public class d<T> implements a<T> {

    /* renamed from: a, reason: collision with root package name */
    private List<T> f1057a = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    private int f1059c = 0;

    /* renamed from: b, reason: collision with root package name */
    int f1058b = 0;

    @Override // com.bytedance.apm.structure.a
    public void clear() {
    }

    @Override // com.bytedance.apm.structure.a
    public T pop() {
        T t = this.f1057a.get(this.f1059c - 1);
        this.f1057a.remove(this.f1059c - 1);
        this.f1058b--;
        return t;
    }

    @Override // com.bytedance.apm.structure.a
    public void push(T t) {
        this.f1057a.add(t);
        this.f1058b++;
        this.f1059c++;
    }

    @Override // com.bytedance.apm.structure.a
    public T peek() {
        return this.f1057a.get(this.f1059c - 1);
    }

    @Override // com.bytedance.apm.structure.a
    public boolean isEmpty() {
        return this.f1058b == 0;
    }

    public int size() {
        return this.f1057a.size();
    }
}
