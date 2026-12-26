package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class l implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final l f3378a = new l();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicReference<f> f3379b = new AtomicReference<>(null);

    private l() {
    }

    @Override // com.google.android.play.core.splitinstall.e
    public final f a() {
        return f3379b.get();
    }

    public final void b(f fVar) {
        f3379b.set(fVar);
    }
}
