package com.google.android.play.core.assetpacks;

import android.content.Context;

/* loaded from: classes2.dex */
public final class cp implements com.google.android.play.core.internal.ce<co> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3101a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f3102b = 0;

    public cp(com.google.android.play.core.internal.ce<au> ceVar) {
        this.f3101a = ceVar;
    }

    public cp(com.google.android.play.core.internal.ce<t> ceVar, byte[] bArr) {
        this.f3101a = ceVar;
    }

    public cp(com.google.android.play.core.internal.ce<Context> ceVar, char[] cArr) {
        this.f3101a = ceVar;
    }

    public cp(com.google.android.play.core.internal.ce<au> ceVar, short[] sArr) {
        this.f3101a = ceVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.play.core.assetpacks.co, com.google.android.play.core.assetpacks.bc] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.play.core.assetpacks.co, com.google.android.play.core.assetpacks.cv] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.play.core.assetpacks.co, com.google.android.play.core.assetpacks.dd] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ co a() {
        int i = this.f3102b;
        return i != 0 ? i != 1 ? i != 2 ? new dd((au) this.f3101a.a()) : new cv(((p) this.f3101a).a()) : new bc(com.google.android.play.core.internal.cc.c(this.f3101a)) : new co((au) this.f3101a.a());
    }
}
