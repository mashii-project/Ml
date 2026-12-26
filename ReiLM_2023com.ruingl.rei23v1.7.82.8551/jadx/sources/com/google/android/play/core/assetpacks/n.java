package com.google.android.play.core.assetpacks;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;

/* loaded from: classes2.dex */
public final class n implements com.google.android.play.core.internal.ce<AssetPackManager> {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3166a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ce f3167b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f3168c = 0;

    public n(com.google.android.play.core.internal.ce<i> ceVar, com.google.android.play.core.internal.ce<Context> ceVar2) {
        this.f3166a = ceVar;
        this.f3167b = ceVar2;
    }

    public n(com.google.android.play.core.internal.ce<Context> ceVar, com.google.android.play.core.internal.ce<au> ceVar2, byte[] bArr) {
        this.f3167b = ceVar;
        this.f3166a = ceVar2;
    }

    public n(com.google.android.play.core.internal.ce<Context> ceVar, com.google.android.play.core.internal.ce<bo> ceVar2, char[] cArr) {
        this.f3166a = ceVar;
        this.f3167b = ceVar2;
    }

    public n(com.google.android.play.core.internal.ce<au> ceVar, com.google.android.play.core.internal.ce<t> ceVar2, int[] iArr) {
        this.f3167b = ceVar;
        this.f3166a = ceVar2;
    }

    public n(com.google.android.play.core.internal.ce<Context> ceVar, com.google.android.play.core.internal.ce<cv> ceVar2, short[] sArr) {
        this.f3166a = ceVar;
        this.f3167b = ceVar2;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.play.core.assetpacks.AssetPackManager, com.google.android.play.core.assetpacks.b] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.play.core.assetpacks.an, com.google.android.play.core.assetpacks.AssetPackManager] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.android.play.core.assetpacks.au, com.google.android.play.core.assetpacks.AssetPackManager] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.play.core.assetpacks.cx, com.google.android.play.core.assetpacks.AssetPackManager] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ AssetPackManager a() {
        int i = this.f3168c;
        if (i == 0) {
            Object a2 = this.f3166a.a();
            Context a3 = ((p) this.f3167b).a();
            i iVar = (i) a2;
            com.google.android.play.core.internal.bh.h(a3.getPackageManager(), new ComponentName(a3.getPackageName(), "com.google.android.play.core.assetpacks.AssetPackExtractionService"), 4);
            com.google.android.play.core.internal.bh.h(a3.getPackageManager(), new ComponentName(a3.getPackageName(), "com.google.android.play.core.assetpacks.ExtractionForegroundService"), 4);
            PlayCoreDialogWrapperActivity.a(a3);
            com.google.android.play.core.internal.bh.k(iVar);
            return iVar;
        }
        if (i == 1) {
            return new b(((p) this.f3167b).a(), (au) this.f3166a.a());
        }
        if (i == 2) {
            return new an(((p) this.f3166a).a(), (bo) this.f3167b.a());
        }
        if (i == 3) {
            return new au(((p) this.f3166a).a(), (cv) this.f3167b.a());
        }
        return new cx((au) this.f3167b.a(), com.google.android.play.core.internal.cc.c(this.f3166a));
    }
}
