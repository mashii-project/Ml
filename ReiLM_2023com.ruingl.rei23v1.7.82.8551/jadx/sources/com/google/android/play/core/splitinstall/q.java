package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
final class q implements d {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallSessionState f3386a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f3387b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Context f3388c;
    final /* synthetic */ s d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(s sVar, SplitInstallSessionState splitInstallSessionState, Intent intent, Context context) {
        this.d = sVar;
        this.f3386a = splitInstallSessionState;
        this.f3387b = intent;
        this.f3388c = context;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void a() {
        r0.d.post(new r(this.d, this.f3386a, 5, 0));
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void b() {
        com.google.android.play.core.internal.ag agVar;
        if (this.f3387b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            agVar = this.d.f3264a;
            agVar.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.f3387b.putExtra("triggered_from_app_after_verification", true);
            this.f3388c.sendBroadcast(this.f3387b);
        }
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void c(int i) {
        r0.d.post(new r(this.d, this.f3386a, 6, i));
    }
}
