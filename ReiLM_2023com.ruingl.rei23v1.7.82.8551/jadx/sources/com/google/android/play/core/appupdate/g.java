package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.bh;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class g implements ce<AppUpdateManager> {

    /* renamed from: a, reason: collision with root package name */
    private final ce f2898a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f2899b = 0;

    public g(ce<d> ceVar) {
        this.f2898a = ceVar;
    }

    public g(ce<Context> ceVar, byte[] bArr) {
        this.f2898a = ceVar;
    }

    public g(ce<Context> ceVar, char[] cArr) {
        this.f2898a = ceVar;
    }

    public g(ce<Context> ceVar, short[] sArr) {
        this.f2898a = ceVar;
    }

    public static g b(ce<Context> ceVar) {
        return new g(ceVar, (short[]) null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.play.core.appupdate.AppUpdateManager, com.google.android.play.core.appupdate.a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.play.core.appupdate.AppUpdateManager, com.google.android.play.core.appupdate.q] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.play.core.appupdate.AppUpdateManager, com.google.android.play.core.splitinstall.p] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ AppUpdateManager a() {
        int i = this.f2899b;
        if (i != 0) {
            return i != 1 ? i != 2 ? new com.google.android.play.core.splitinstall.p((Context) this.f2898a.a()) : new q(((h) this.f2898a).a()) : new a(((h) this.f2898a).a());
        }
        d dVar = (d) this.f2898a.a();
        bh.k(dVar);
        return dVar;
    }
}
