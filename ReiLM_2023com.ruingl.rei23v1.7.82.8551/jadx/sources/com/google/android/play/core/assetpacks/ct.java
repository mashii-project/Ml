package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ct {

    /* renamed from: a, reason: collision with root package name */
    private final au f3108a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.ca<t> f3109b;

    /* renamed from: c, reason: collision with root package name */
    private final ca f3110c;
    private final com.google.android.play.core.internal.ca<Executor> d;
    private final bo e;
    private final com.google.android.play.core.common.a f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ct(au auVar, com.google.android.play.core.internal.ca<t> caVar, ca caVar2, com.google.android.play.core.internal.ca<Executor> caVar3, bo boVar, com.google.android.play.core.common.a aVar) {
        this.f3108a = auVar;
        this.f3109b = caVar;
        this.f3110c = caVar2;
        this.d = caVar3;
        this.e = boVar;
        this.f = aVar;
    }

    public final void a(final cq cqVar) {
        Executor a2;
        Runnable a3;
        File j = this.f3108a.j(cqVar.k, cqVar.f3103a, cqVar.f3104b);
        File p = this.f3108a.p(cqVar.k, cqVar.f3103a, cqVar.f3104b);
        if (!j.exists() || !p.exists()) {
            throw new bk(String.format("Cannot find pack files to move for pack %s.", cqVar.k), cqVar.j);
        }
        File f = this.f3108a.f(cqVar.k, cqVar.f3103a, cqVar.f3104b);
        f.mkdirs();
        if (!j.renameTo(f)) {
            throw new bk("Cannot move merged pack files to final location.", cqVar.j);
        }
        new File(this.f3108a.f(cqVar.k, cqVar.f3103a, cqVar.f3104b), "merge.tmp").delete();
        File g2 = this.f3108a.g(cqVar.k, cqVar.f3103a, cqVar.f3104b);
        g2.mkdirs();
        if (!p.renameTo(g2)) {
            throw new bk("Cannot move metadata files to final location.", cqVar.j);
        }
        if (this.f.a()) {
            a2 = this.d.a();
            a3 = new Runnable(this, cqVar) { // from class: com.google.android.play.core.assetpacks.cr

                /* renamed from: a, reason: collision with root package name */
                private final ct f3105a;

                /* renamed from: b, reason: collision with root package name */
                private final cq f3106b;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f3105a = this;
                    this.f3106b = cqVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f3105a.b(this.f3106b);
                }
            };
        } else {
            a2 = this.d.a();
            au auVar = this.f3108a;
            auVar.getClass();
            a3 = cs.a(auVar);
        }
        a2.execute(a3);
        this.f3110c.f(cqVar.k, cqVar.f3103a, cqVar.f3104b);
        this.e.a(cqVar.k);
        this.f3109b.a().f(cqVar.j, cqVar.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(cq cqVar) {
        this.f3108a.r(cqVar.k, cqVar.f3103a, cqVar.f3104b);
    }
}
