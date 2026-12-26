package com.google.android.play.core.internal;

import android.util.Log;
import java.util.List;

/* loaded from: classes.dex */
final class as implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f3220a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.play.core.splitinstall.d f3221b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ at f3222c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public as(at atVar, List list, com.google.android.play.core.splitinstall.d dVar) {
        this.f3222c = atVar;
        this.f3220a = list;
        this.f3221b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        av avVar;
        try {
            avVar = this.f3222c.f3225c;
            if (avVar.c(this.f3220a)) {
                at.c(this.f3222c, this.f3221b);
            } else {
                at.d(this.f3222c, this.f3220a, this.f3221b);
            }
        } catch (Exception e) {
            Log.e("SplitCompat", "Error checking verified files.", e);
            this.f3221b.c(-11);
        }
    }
}
