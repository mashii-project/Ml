package com.ss.android.deviceregister.utils;

/* compiled from: Singleton.java */
/* loaded from: classes3.dex */
public abstract class f<T> {

    /* renamed from: a, reason: collision with root package name */
    private volatile T f3774a;

    protected abstract T b(Object... objArr);

    public final T get(Object... objArr) {
        if (this.f3774a == null) {
            synchronized (this) {
                if (this.f3774a == null) {
                    this.f3774a = b(objArr);
                }
            }
        }
        return this.f3774a;
    }
}
