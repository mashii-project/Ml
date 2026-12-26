package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import com.facebook.internal.NativeProtocol;
import java.util.List;

/* loaded from: classes2.dex */
class ag<T> extends com.google.android.play.core.internal.u {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.play.core.tasks.i<T> f2957a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ an f2958b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(an anVar, com.google.android.play.core.tasks.i<T> iVar) {
        this.f2958b = anVar;
        this.f2957a = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(an anVar, com.google.android.play.core.tasks.i iVar, byte[] bArr) {
        this(anVar, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(an anVar, com.google.android.play.core.tasks.i iVar, char[] cArr) {
        this(anVar, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(an anVar, com.google.android.play.core.tasks.i iVar, int[] iArr) {
        this(anVar, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(an anVar, com.google.android.play.core.tasks.i iVar, short[] sArr) {
        this(anVar, iVar);
    }

    @Override // com.google.android.play.core.internal.v
    public void b(int i, Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onStartDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void c(List<Bundle> list) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onGetSessionStates", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void d(Bundle bundle, Bundle bundle2) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.f;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // com.google.android.play.core.internal.v
    public void e(Bundle bundle, Bundle bundle2) throws RemoteException {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onGetChunkFileDescriptor", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void f(Bundle bundle, Bundle bundle2) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public void g(Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        int i = bundle.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE);
        agVar = an.f2964a;
        agVar.b("onError(%d)", Integer.valueOf(i));
        this.f2957a.d(new AssetPackException(i));
    }

    @Override // com.google.android.play.core.internal.v
    public final void h(int i) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onCancelDownload(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void i() {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onCancelDownloads()", new Object[0]);
    }

    @Override // com.google.android.play.core.internal.v
    public final void j(int i) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onGetSession(%d)", Integer.valueOf(i));
    }

    @Override // com.google.android.play.core.internal.v
    public void k(Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString(com.bytedance.apm.constant.r.STATS_KEY_MODULE_NAME), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.v
    public void l(Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString(com.bytedance.apm.constant.r.STATS_KEY_MODULE_NAME), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.v
    public void m(Bundle bundle) {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // com.google.android.play.core.internal.v
    public void n() {
        com.google.android.play.core.internal.aq aqVar;
        com.google.android.play.core.internal.ag agVar;
        aqVar = this.f2958b.e;
        aqVar.b();
        agVar = an.f2964a;
        agVar.d("onRemoveModule()", new Object[0]);
    }
}
