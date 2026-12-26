package com.google.android.play.core.splitcompat;

import android.util.Log;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f3314a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ SplitCompat f3315b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(SplitCompat splitCompat, Set set) {
        this.f3315b = splitCompat;
        this.f3314a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        try {
            for (String str : this.f3314a) {
                cVar = this.f3315b.f3290b;
                cVar.n(str);
            }
        } catch (Exception e) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e);
        }
    }
}
