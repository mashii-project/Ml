package com.google.android.play.core.splitcompat;

import android.content.Context;
import com.google.android.play.core.splitinstall.s;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3312a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Context context) {
        this.f3312a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s.b(this.f3312a).e(true);
    }
}
