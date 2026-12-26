package com.bytedance.apm.structure;

/* compiled from: LimitStack.java */
/* loaded from: classes.dex */
public class c<T> extends d<T> {

    /* renamed from: a, reason: collision with root package name */
    int f1056a;

    public c(int i) {
        this.f1056a = 0;
        this.f1056a = i;
    }

    @Override // com.bytedance.apm.structure.d, com.bytedance.apm.structure.a
    public void push(T t) {
        if (this.f1058b >= this.f1056a) {
            pop();
        }
        super.push(t);
    }
}
