package com.bytedancehttpdns.httpdns;

import android.content.Context;

/* loaded from: classes2.dex */
public interface IHttpDnsDepend {
    String getAppId();

    Context getContext();

    String getHttpdnsAccountID();

    String getHttpdnsSecretKey();

    @Deprecated
    long getHttpdnsTemporaryKeyTimeStamp();

    String[] getPreloadDomains();

    @Deprecated
    boolean isTemporaryAuthentication();
}
