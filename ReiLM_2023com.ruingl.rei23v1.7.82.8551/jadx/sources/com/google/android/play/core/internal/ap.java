package com.google.android.play.core.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ap implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f3215a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ ap(aq aqVar) {
        this.f3215a = aqVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ag agVar;
        agVar = this.f3215a.f3218c;
        agVar.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f3215a.r(new an(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ag agVar;
        agVar = this.f3215a.f3218c;
        agVar.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f3215a.r(new ao(this));
    }
}
