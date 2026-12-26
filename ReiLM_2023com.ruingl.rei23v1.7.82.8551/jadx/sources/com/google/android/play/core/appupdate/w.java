package com.google.android.play.core.appupdate;

import android.content.Context;
import com.google.android.play.core.internal.cc;
import com.google.android.play.core.internal.ce;

/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    private ce<Context> f2931a;

    /* renamed from: b, reason: collision with root package name */
    private ce<q> f2932b;

    /* renamed from: c, reason: collision with root package name */
    private ce<o> f2933c;
    private ce<a> d;
    private ce<d> e;
    private ce<AppUpdateManager> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ w(f fVar) {
        h hVar = new h(fVar);
        this.f2931a = hVar;
        ce<q> b2 = cc.b(new g(hVar, (char[]) null));
        this.f2932b = b2;
        this.f2933c = cc.b(new p(this.f2931a, b2));
        ce<a> b3 = cc.b(new g(this.f2931a, (byte[]) null));
        this.d = b3;
        ce<d> b4 = cc.b(new e(this.f2933c, b3, this.f2931a));
        this.e = b4;
        this.f = cc.b(new g(b4));
    }

    public final AppUpdateManager a() {
        return this.f.a();
    }
}
