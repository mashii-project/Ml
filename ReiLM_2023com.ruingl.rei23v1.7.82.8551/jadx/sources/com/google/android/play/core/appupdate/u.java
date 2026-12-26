package com.google.android.play.core.appupdate;

import android.content.Context;

/* loaded from: classes2.dex */
public final /* synthetic */ class u {

    /* renamed from: a, reason: collision with root package name */
    private static w f2929a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized w a(Context context) {
        w wVar;
        synchronized (u.class) {
            if (f2929a == null) {
                v vVar = new v(null);
                vVar.b(new f(com.google.android.play.core.splitcompat.p.c(context)));
                f2929a = vVar.a();
            }
            wVar = f2929a;
        }
        return wVar;
    }
}
