package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
final class an extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f3212a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f3213b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public an(ap apVar, IBinder iBinder) {
        this.f3213b = apVar;
        this.f3212a = iBinder;
    }

    @Override // com.google.android.play.core.internal.ah
    public final void a() {
        am amVar;
        List list;
        List list2;
        aq aqVar = this.f3213b.f3215a;
        amVar = aqVar.h;
        aqVar.l = (IInterface) amVar.a(this.f3212a);
        aq.j(this.f3213b.f3215a);
        this.f3213b.f3215a.f = false;
        list = this.f3213b.f3215a.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        list2 = this.f3213b.f3215a.e;
        list2.clear();
    }
}
