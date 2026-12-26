package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class cu implements com.google.android.play.core.internal.ce<ct> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3111a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3112b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3113c;
    private final com.google.android.play.core.internal.ce d;
    private final com.google.android.play.core.internal.ce e;
    private final com.google.android.play.core.internal.ce f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ int f3114g = 0;

    public cu(com.google.android.play.core.internal.ce<au> ceVar, com.google.android.play.core.internal.ce<t> ceVar2, com.google.android.play.core.internal.ce<ca> ceVar3, com.google.android.play.core.internal.ce<Executor> ceVar4, com.google.android.play.core.internal.ce<bo> ceVar5, com.google.android.play.core.internal.ce<com.google.android.play.core.common.a> ceVar6) {
        this.f3111a = ceVar;
        this.f3112b = ceVar2;
        this.f3113c = ceVar3;
        this.d = ceVar4;
        this.e = ceVar5;
        this.f = ceVar6;
    }

    public cu(com.google.android.play.core.internal.ce<String> ceVar, com.google.android.play.core.internal.ce<ar> ceVar2, com.google.android.play.core.internal.ce<bo> ceVar3, com.google.android.play.core.internal.ce<Context> ceVar4, com.google.android.play.core.internal.ce<cv> ceVar5, com.google.android.play.core.internal.ce<Executor> ceVar6, byte[] bArr) {
        this.f = ceVar;
        this.f3112b = ceVar2;
        this.e = ceVar3;
        this.d = ceVar4;
        this.f3113c = ceVar5;
        this.f3111a = ceVar6;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.play.core.assetpacks.cj, com.google.android.play.core.assetpacks.ct] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ ct a() {
        if (this.f3114g == 0) {
            Object a2 = this.f3111a.a();
            com.google.android.play.core.internal.ca c2 = com.google.android.play.core.internal.cc.c(this.f3112b);
            Object a3 = this.f3113c.a();
            return new ct((au) a2, c2, (ca) a3, com.google.android.play.core.internal.cc.c(this.d), (bo) this.e.a(), (com.google.android.play.core.common.a) this.f.a());
        }
        String str = (String) this.f.a();
        Object a4 = this.f3112b.a();
        Object a5 = this.e.a();
        Context a6 = ((p) this.d).a();
        Object a7 = this.f3113c.a();
        return new cj(str != null ? new File(a6.getExternalFilesDir(null), str) : a6.getExternalFilesDir(null), (ar) a4, (bo) a5, a6, (cv) a7, com.google.android.play.core.internal.cc.c(this.f3111a));
    }
}
