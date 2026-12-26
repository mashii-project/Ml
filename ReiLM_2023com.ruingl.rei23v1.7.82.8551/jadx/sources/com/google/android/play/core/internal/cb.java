package com.google.android.play.core.internal;

/* loaded from: classes2.dex */
public final class cb<T> implements ce<T> {

    /* renamed from: a, reason: collision with root package name */
    private ce<T> f3249a;

    public static <T> void b(ce<T> ceVar, ce<T> ceVar2) {
        bh.j(ceVar2);
        cb cbVar = (cb) ceVar;
        if (cbVar.f3249a != null) {
            throw new IllegalStateException();
        }
        cbVar.f3249a = ceVar2;
    }

    @Override // com.google.android.play.core.internal.ce
    public final T a() {
        ce<T> ceVar = this.f3249a;
        if (ceVar != null) {
            return ceVar.a();
        }
        throw new IllegalStateException();
    }
}
