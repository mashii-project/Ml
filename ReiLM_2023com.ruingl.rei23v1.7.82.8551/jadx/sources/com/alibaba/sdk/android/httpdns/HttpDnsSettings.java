package com.alibaba.sdk.android.httpdns;

import android.content.Context;

/* loaded from: classes.dex */
public class HttpDnsSettings {

    /* renamed from: a, reason: collision with root package name */
    private static NetworkChecker f184a = new NetworkChecker() { // from class: com.alibaba.sdk.android.httpdns.HttpDnsSettings.1
        @Override // com.alibaba.sdk.android.httpdns.HttpDnsSettings.NetworkChecker
        public boolean isIpv6Only() {
            return false;
        }
    };

    /* renamed from: a, reason: collision with other field name */
    private static boolean f0a = true;

    /* loaded from: classes.dex */
    public interface NetworkChecker {
        boolean isIpv6Only();
    }

    /* loaded from: classes.dex */
    public interface NetworkDetector {
        NetType getNetType(Context context);
    }

    public static void setDailyReport(boolean z) {
        f0a = z;
    }

    @Deprecated
    public static void setNetworkChecker(NetworkChecker networkChecker) {
        f184a = networkChecker;
    }
}
