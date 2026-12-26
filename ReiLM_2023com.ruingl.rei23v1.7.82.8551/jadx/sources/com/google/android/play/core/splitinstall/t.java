package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
final class t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallRequest f3393a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ v f3394b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(v vVar, SplitInstallRequest splitInstallRequest) {
        this.f3394b = vVar;
        this.f3393a = splitInstallRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar;
        List e;
        sVar = this.f3394b.f3424b;
        List<String> moduleNames = this.f3393a.getModuleNames();
        e = v.e(this.f3393a.getLanguages());
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", 0);
        bundle.putInt("status", 5);
        bundle.putInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, 0);
        if (!moduleNames.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(moduleNames));
        }
        if (!e.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(e));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        sVar.k(SplitInstallSessionState.d(bundle));
    }
}
