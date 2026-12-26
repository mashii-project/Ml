package com.bytedance.apm.util;

/* compiled from: AbsMinHeap.java */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private T[] f1181a;

    private int a(int i) {
        return (i + 1) << 1;
    }

    private int b(int i) {
        return ((i + 1) << 1) - 1;
    }

    abstract boolean a(T t, T t2);

    public a(T[] tArr) {
        this.f1181a = tArr;
        buildHeap(tArr.length);
    }

    public void buildHeap(int i) {
        for (int i2 = (i / 2) - 1; i2 >= 0; i2--) {
            heapify(i2, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (a(r2[r0], r2[r5]) != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0024, code lost:
    
        if (a(r2[r1], r2[r0]) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void heapify(int i, int i2) {
        int a2 = a(i);
        int b2 = b(i);
        if (a2 < i2) {
            T[] tArr = this.f1181a;
        }
        a2 = i;
        if (b2 < i2) {
            T[] tArr2 = this.f1181a;
        }
        b2 = a2;
        if (b2 == i) {
            return;
        }
        swap(i, b2);
        heapify(b2, i2);
    }

    public void swap(int i, int i2) {
        T[] tArr = this.f1181a;
        T t = tArr[i];
        tArr[i] = tArr[i2];
        tArr[i2] = t;
    }

    public T getRoot() {
        return this.f1181a[0];
    }

    public void setRoot(T t) {
        T[] tArr = this.f1181a;
        tArr[0] = t;
        heapify(0, tArr.length);
    }
}
