package com.google.android.play.core.assetpacks;

/* loaded from: classes2.dex */
final /* synthetic */ class cs implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final au f3107a;

    private cs(au auVar) {
        this.f3107a = auVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(au auVar) {
        return new cs(auVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3107a.s();
    }
}
