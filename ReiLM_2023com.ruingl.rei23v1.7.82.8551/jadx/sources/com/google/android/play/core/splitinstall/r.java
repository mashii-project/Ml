package com.google.android.play.core.splitinstall;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class r implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallSessionState f3389a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f3390b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f3391c;
    final /* synthetic */ s d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(s sVar, SplitInstallSessionState splitInstallSessionState, int i, int i2) {
        this.d = sVar;
        this.f3389a = splitInstallSessionState;
        this.f3390b = i;
        this.f3391c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.d;
        SplitInstallSessionState splitInstallSessionState = this.f3389a;
        sVar.k(new a(splitInstallSessionState.sessionId(), this.f3390b, this.f3391c, splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.a(), splitInstallSessionState.b(), splitInstallSessionState.resolutionIntent(), splitInstallSessionState.c()));
    }
}
