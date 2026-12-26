package com.oplus.ocs.base.common.api;

import android.content.Context;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.utils.ServiceCheck;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f3505a;

    private b() {
    }

    public static b a() {
        if (f3505a == null) {
            synchronized (b.class) {
                if (f3505a == null) {
                    f3505a = new b();
                }
            }
        }
        return f3505a;
    }

    public static e a(Context context, String str, c cVar, k kVar) {
        if (ServiceCheck.check(context, "com.oplus.ocs")) {
            return new g(context, str, cVar, kVar);
        }
        if (ServiceCheck.check(context, "com.coloros.ocs.opencapabilityservice")) {
            return new a(context, str, cVar, kVar);
        }
        return null;
    }

    public static e a(Context context, InternalClient internalClient, IAuthenticationListener iAuthenticationListener) {
        if (ServiceCheck.check(context, "com.oplus.ocs")) {
            return new h(context, internalClient, iAuthenticationListener);
        }
        if (ServiceCheck.check(context, "com.coloros.ocs.opencapabilityservice")) {
            return new f(context, internalClient, iAuthenticationListener);
        }
        return null;
    }
}
