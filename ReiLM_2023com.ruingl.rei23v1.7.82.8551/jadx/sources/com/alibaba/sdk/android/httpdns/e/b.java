package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.DegradationFilter;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    DegradationFilter f222a;

    public void a(DegradationFilter degradationFilter) {
        this.f222a = degradationFilter;
    }

    public boolean b(String str) {
        DegradationFilter degradationFilter = this.f222a;
        return degradationFilter != null && degradationFilter.shouldDegradeHttpDNS(str);
    }
}
