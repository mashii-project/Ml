package com.bytedance.apm.util;

import java.lang.Comparable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: TopK.java */
/* loaded from: classes.dex */
public class ak<E extends Comparable> {

    /* renamed from: a, reason: collision with root package name */
    private PriorityQueue<E> f1200a;

    /* renamed from: b, reason: collision with root package name */
    private int f1201b;

    public ak(int i) {
        if (i <= 0) {
            throw new IllegalStateException();
        }
        this.f1201b = i;
        this.f1200a = new PriorityQueue<>(i, new Comparator<E>() { // from class: com.bytedance.apm.util.ak.1
            @Override // java.util.Comparator
            public int compare(E e, E e2) {
                return e.compareTo(e2);
            }
        });
    }

    public void add(E e) {
        if (this.f1200a.size() < this.f1201b) {
            this.f1200a.add(e);
        } else if (e.compareTo(this.f1200a.peek()) > 0) {
            this.f1200a.poll();
            this.f1200a.add(e);
        }
    }

    public List<E> toList() {
        return new ArrayList(this.f1200a);
    }

    public List<E> sortedList() {
        ArrayList arrayList = new ArrayList(this.f1200a);
        Collections.sort(arrayList);
        return arrayList;
    }

    public int size() {
        return this.f1200a.size();
    }

    public void clear() {
        this.f1200a.clear();
    }
}
