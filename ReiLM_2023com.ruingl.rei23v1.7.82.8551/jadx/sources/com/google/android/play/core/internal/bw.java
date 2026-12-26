package com.google.android.play.core.internal;

/* loaded from: classes.dex */
final class bw extends bt {

    /* renamed from: a, reason: collision with root package name */
    private final bv f3247a = new bv();

    @Override // com.google.android.play.core.internal.bt
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.f3247a.a(th).add(th2);
    }
}
