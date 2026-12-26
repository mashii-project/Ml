package com.google.android.play.core.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ak extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f3211a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ak(aq aqVar) {
        this.f3211a = aqVar;
    }

    @Override // com.google.android.play.core.internal.ah
    public final void a() {
        IInterface iInterface;
        ag agVar;
        Context context;
        ServiceConnection serviceConnection;
        iInterface = this.f3211a.l;
        if (iInterface != null) {
            agVar = this.f3211a.f3218c;
            agVar.d("Unbind from service.", new Object[0]);
            context = this.f3211a.f3217b;
            serviceConnection = this.f3211a.k;
            context.unbindService(serviceConnection);
            this.f3211a.f = false;
            this.f3211a.l = null;
            this.f3211a.k = null;
        }
    }
}
