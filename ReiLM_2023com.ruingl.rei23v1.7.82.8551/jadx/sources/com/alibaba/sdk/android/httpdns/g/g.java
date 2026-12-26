package com.alibaba.sdk.android.httpdns.g;

/* loaded from: classes.dex */
public class g<T> extends h<T> {

    /* renamed from: a, reason: collision with root package name */
    private a f277a;

    /* loaded from: classes.dex */
    public interface a {
        void a(d dVar);

        void a(d dVar, Object obj);

        void a(d dVar, Throwable th);
    }

    public g(c<T> cVar, a aVar) {
        super(cVar);
        this.f277a = aVar;
    }

    @Override // com.alibaba.sdk.android.httpdns.g.h, com.alibaba.sdk.android.httpdns.g.c
    /* renamed from: a */
    public T mo36a() {
        try {
            a aVar = this.f277a;
            if (aVar != null) {
                try {
                    aVar.a(mo36a());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            T t = (T) super.mo36a();
            a aVar2 = this.f277a;
            if (aVar2 != null) {
                try {
                    aVar2.a((d) mo36a(), (Object) t);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return t;
        } catch (Throwable th) {
            a aVar3 = this.f277a;
            if (aVar3 != null) {
                try {
                    aVar3.a((d) mo36a(), th);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }
}
