package com.alibaba.sdk.android.httpdns.g;

/* loaded from: classes.dex */
public abstract class a<T> implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private i<T> f271a;

    public a(i<T> iVar) {
        this.f271a = iVar;
    }

    public abstract T a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f271a.a(a());
        } catch (Throwable th) {
            th.printStackTrace();
            this.f271a.b(th);
        }
    }
}
