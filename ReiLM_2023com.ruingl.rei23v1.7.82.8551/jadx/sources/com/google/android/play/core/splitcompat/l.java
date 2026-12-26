package com.google.android.play.core.splitcompat;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l implements com.google.android.play.core.splitinstall.n {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitCompat f3311a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(SplitCompat splitCompat) {
        this.f3311a = splitCompat;
    }

    @Override // com.google.android.play.core.splitinstall.n
    public final Set<String> a() {
        Set<String> f;
        f = this.f3311a.f();
        return f;
    }
}
