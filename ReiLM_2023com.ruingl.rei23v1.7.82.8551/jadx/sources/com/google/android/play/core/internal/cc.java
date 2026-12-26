package com.google.android.play.core.internal;

/* loaded from: classes2.dex */
public final class cc<T> implements ce, ca {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f3250a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private volatile ce<T> f3251b;

    /* renamed from: c, reason: collision with root package name */
    private volatile Object f3252c = f3250a;

    private cc(ce<T> ceVar) {
        this.f3251b = ceVar;
    }

    public static <P extends ce<T>, T> ce<T> b(P p) {
        bh.j(p);
        return p instanceof cc ? p : new cc(p);
    }

    public static <P extends ce<T>, T> ca<T> c(P p) {
        if (p instanceof ca) {
            return (ca) p;
        }
        bh.j(p);
        return new cc(p);
    }

    @Override // com.google.android.play.core.internal.ce
    public final T a() {
        T t = (T) this.f3252c;
        Object obj = f3250a;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f3252c;
                if (t == obj) {
                    t = this.f3251b.a();
                    Object obj2 = this.f3252c;
                    if (obj2 != obj && !(obj2 instanceof cd) && obj2 != t) {
                        String valueOf = String.valueOf(obj2);
                        String valueOf2 = String.valueOf(t);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 118 + String.valueOf(valueOf2).length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(valueOf);
                        sb.append(" & ");
                        sb.append(valueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.f3252c = t;
                    this.f3251b = null;
                }
            }
        }
        return t;
    }
}
