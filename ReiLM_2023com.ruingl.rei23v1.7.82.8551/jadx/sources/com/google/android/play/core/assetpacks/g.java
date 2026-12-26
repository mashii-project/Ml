package com.google.android.play.core.assetpacks;

import com.google.android.play.core.tasks.OnFailureListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    static final OnFailureListener f3148a = new g();

    private g() {
    }

    @Override // com.google.android.play.core.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        i.f3151a.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
    }
}
