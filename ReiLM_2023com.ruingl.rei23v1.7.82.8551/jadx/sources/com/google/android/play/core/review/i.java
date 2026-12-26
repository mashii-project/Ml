package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.internal.ac;
import com.google.android.play.core.internal.ag;
import com.google.android.play.core.internal.aq;
import com.google.android.play.core.internal.bp;
import com.google.android.play.core.tasks.Task;
import com.google.android.play.core.tasks.Tasks;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static final ag f3284b = new ag("ReviewService");

    /* renamed from: a, reason: collision with root package name */
    aq<ac> f3285a;

    /* renamed from: c, reason: collision with root package name */
    private final String f3286c;

    public i(Context context) {
        this.f3286c = context.getPackageName();
        if (bp.a(context)) {
            this.f3285a = new aq<>(context, f3284b, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), d.f3278a);
        }
    }

    public final Task<ReviewInfo> a() {
        ag agVar = f3284b;
        agVar.d("requestInAppReview (%s)", this.f3286c);
        if (this.f3285a == null) {
            agVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.b(new e());
        }
        com.google.android.play.core.tasks.i iVar = new com.google.android.play.core.tasks.i();
        this.f3285a.a(new f(this, iVar, iVar));
        return iVar.c();
    }
}
