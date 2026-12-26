package com.alibaba.sdk.android.httpdns.g;

/* loaded from: classes.dex */
public class k<T> extends h<T> {
    private int f;

    public k(c<T> cVar, int i) {
        super(cVar);
        this.f = i;
    }

    private boolean b(Throwable th) {
        if (th instanceof b) {
            return ((b) th).g();
        }
        return true;
    }

    @Override // com.alibaba.sdk.android.httpdns.g.h, com.alibaba.sdk.android.httpdns.g.c
    /* renamed from: a */
    public T mo36a() {
        while (true) {
            try {
                return (T) super.mo36a();
            } catch (Throwable th) {
                if (!b(th)) {
                    throw th;
                }
                int i = this.f;
                if (i <= 0) {
                    throw th;
                }
                this.f = i - 1;
            }
        }
    }
}
