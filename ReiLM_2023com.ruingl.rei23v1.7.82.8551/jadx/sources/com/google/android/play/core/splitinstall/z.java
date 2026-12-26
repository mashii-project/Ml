package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.ce;
import java.io.File;

/* loaded from: classes2.dex */
public final class z implements ce<File> {

    /* renamed from: a, reason: collision with root package name */
    private final ce<Context> f3431a;

    public z(ce<Context> ceVar) {
        this.f3431a = ceVar;
    }

    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ File a() {
        return x.c(((y) this.f3431a).a());
    }
}
