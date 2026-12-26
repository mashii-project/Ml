package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class cb implements com.google.android.play.core.internal.ce<ca> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3067a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3068b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3069c;
    private final com.google.android.play.core.internal.ce d;
    private final /* synthetic */ int e = 0;

    public cb(com.google.android.play.core.internal.ce<au> ceVar, com.google.android.play.core.internal.ce<t> ceVar2, com.google.android.play.core.internal.ce<bo> ceVar3, com.google.android.play.core.internal.ce<Executor> ceVar4) {
        this.f3067a = ceVar;
        this.f3068b = ceVar2;
        this.f3069c = ceVar3;
        this.d = ceVar4;
    }

    public cb(com.google.android.play.core.internal.ce<au> ceVar, com.google.android.play.core.internal.ce<t> ceVar2, com.google.android.play.core.internal.ce<ar> ceVar3, com.google.android.play.core.internal.ce<bo> ceVar4, byte[] bArr) {
        this.f3067a = ceVar;
        this.f3068b = ceVar2;
        this.f3069c = ceVar3;
        this.d = ceVar4;
    }

    public cb(com.google.android.play.core.internal.ce<ca> ceVar, com.google.android.play.core.internal.ce<au> ceVar2, com.google.android.play.core.internal.ce<bc> ceVar3, com.google.android.play.core.internal.ce<com.google.android.play.core.common.a> ceVar4, char[] cArr) {
        this.f3069c = ceVar;
        this.f3068b = ceVar2;
        this.f3067a = ceVar3;
        this.d = ceVar4;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.play.core.assetpacks.ca, com.google.android.play.core.assetpacks.bj] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.play.core.assetpacks.ca, com.google.android.play.core.assetpacks.cd] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ ca a() {
        int i = this.e;
        if (i == 0) {
            Object a2 = this.f3067a.a();
            return new ca((au) a2, com.google.android.play.core.internal.cc.c(this.f3068b), (bo) this.f3069c.a(), com.google.android.play.core.internal.cc.c(this.d));
        }
        if (i == 1) {
            return new bj((au) this.f3067a.a(), com.google.android.play.core.internal.cc.c(this.f3068b), com.google.android.play.core.internal.cc.c(this.f3069c), (bo) this.d.a());
        }
        Object a3 = this.f3069c.a();
        Object a4 = this.f3068b.a();
        return new cd((ca) a3, (au) a4, (bc) this.f3067a.a(), (com.google.android.play.core.common.a) this.d.a());
    }
}
