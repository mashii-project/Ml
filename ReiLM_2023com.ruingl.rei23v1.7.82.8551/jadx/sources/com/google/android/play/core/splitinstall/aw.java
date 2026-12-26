package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class aw implements ce<av> {

    /* renamed from: a, reason: collision with root package name */
    private final ce f3362a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f3363b = 0;

    public aw(ce<Context> ceVar) {
        this.f3362a = ceVar;
    }

    public aw(ce<Context> ceVar, byte[] bArr) {
        this.f3362a = ceVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.play.core.splitinstall.au, com.google.android.play.core.splitinstall.av] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ av a() {
        return this.f3363b != 0 ? new au(((y) this.f3362a).a()) : new av(((y) this.f3362a).a());
    }
}
