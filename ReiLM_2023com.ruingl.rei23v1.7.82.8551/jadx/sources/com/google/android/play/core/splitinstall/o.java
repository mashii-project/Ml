package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReference<n> f3382a = new AtomicReference<>(null);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n a() {
        return f3382a.get();
    }

    public static void b(n nVar) {
        f3382a.compareAndSet(null, nVar);
    }
}
