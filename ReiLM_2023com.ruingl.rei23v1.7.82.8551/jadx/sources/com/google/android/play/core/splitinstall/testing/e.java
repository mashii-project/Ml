package com.google.android.play.core.splitinstall.testing;

import com.google.android.play.core.splitinstall.SplitInstallSessionState;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements i {

    /* renamed from: a, reason: collision with root package name */
    private final int f3409a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f3410b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i) {
        this.f3409a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i, byte[] bArr) {
        this.f3409a = i;
    }

    @Override // com.google.android.play.core.splitinstall.testing.i
    public final SplitInstallSessionState a(SplitInstallSessionState splitInstallSessionState) {
        if (this.f3410b == 0) {
            return FakeSplitInstallManager.g(this.f3409a, splitInstallSessionState);
        }
        int i = this.f3409a;
        int i2 = FakeSplitInstallManager.f3395a;
        if (splitInstallSessionState == null) {
            return null;
        }
        return SplitInstallSessionState.create(splitInstallSessionState.sessionId(), 6, i, splitInstallSessionState.bytesDownloaded(), splitInstallSessionState.totalBytesToDownload(), splitInstallSessionState.moduleNames(), splitInstallSessionState.languages());
    }
}
