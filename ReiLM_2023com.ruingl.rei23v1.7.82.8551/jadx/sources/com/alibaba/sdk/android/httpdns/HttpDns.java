package com.alibaba.sdk.android.httpdns;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.d.f;
import com.alibaba.sdk.android.httpdns.d.h;

/* loaded from: classes.dex */
public class HttpDns {
    private static final f holder = new f(new h());

    public static synchronized HttpDnsService getService(Context context) {
        HttpDnsService b2;
        synchronized (HttpDns.class) {
            b2 = holder.b(context, com.alibaba.sdk.android.httpdns.j.a.a(context), com.alibaba.sdk.android.httpdns.j.a.b(context));
        }
        return b2;
    }

    public static synchronized HttpDnsService getService(Context context, String str) {
        HttpDnsService b2;
        synchronized (HttpDns.class) {
            b2 = holder.b(context, str, null);
        }
        return b2;
    }

    public static synchronized HttpDnsService getService(Context context, String str, String str2) {
        HttpDnsService b2;
        synchronized (HttpDns.class) {
            b2 = holder.b(context, str, str2);
        }
        return b2;
    }

    @Deprecated
    public static synchronized void switchDnsService(boolean z) {
        synchronized (HttpDns.class) {
        }
    }
}
