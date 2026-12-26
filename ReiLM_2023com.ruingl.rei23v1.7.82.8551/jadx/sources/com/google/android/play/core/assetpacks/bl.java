package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bl {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.play.core.internal.ag f3024a = new com.google.android.play.core.internal.ag("ExtractorLooper");

    /* renamed from: b, reason: collision with root package name */
    private final ca f3025b;

    /* renamed from: c, reason: collision with root package name */
    private final bj f3026c;
    private final dd d;
    private final co e;
    private final ct f;

    /* renamed from: g, reason: collision with root package name */
    private final cx f3027g;
    private final com.google.android.play.core.internal.ca<t> h;
    private final cd i;
    private final AtomicBoolean j = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public bl(ca caVar, com.google.android.play.core.internal.ca<t> caVar2, bj bjVar, dd ddVar, co coVar, ct ctVar, cx cxVar, cd cdVar) {
        this.f3025b = caVar;
        this.h = caVar2;
        this.f3026c = bjVar;
        this.d = ddVar;
        this.e = coVar;
        this.f = ctVar;
        this.f3027g = cxVar;
        this.i = cdVar;
    }

    private final void b(int i, Exception exc) {
        try {
            this.f3025b.p(i);
            this.f3025b.g(i);
        } catch (bk unused) {
            f3024a.b("Error during error handling: %s", exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        com.google.android.play.core.internal.ag agVar = f3024a;
        agVar.a("Run extractor loop", new Object[0]);
        if (!this.j.compareAndSet(false, true)) {
            agVar.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            cc ccVar = null;
            try {
                ccVar = this.i.a();
            } catch (bk e) {
                f3024a.b("Error while getting next extraction task: %s", e.getMessage());
                if (e.f3023a >= 0) {
                    this.h.a().g(e.f3023a);
                    b(e.f3023a, e);
                }
            }
            if (ccVar == null) {
                this.j.set(false);
                return;
            }
            try {
                if (ccVar instanceof bi) {
                    this.f3026c.a((bi) ccVar);
                } else if (ccVar instanceof dc) {
                    this.d.a((dc) ccVar);
                } else if (ccVar instanceof cn) {
                    this.e.a((cn) ccVar);
                } else if (ccVar instanceof cq) {
                    this.f.a((cq) ccVar);
                } else if (ccVar instanceof cw) {
                    this.f3027g.a((cw) ccVar);
                } else {
                    f3024a.b("Unknown task type: %s", ccVar.getClass().getName());
                }
            } catch (Exception e2) {
                f3024a.b("Error during extraction task: %s", e2.getMessage());
                this.h.a().g(ccVar.j);
                b(ccVar.j, e2);
            }
        }
    }
}
