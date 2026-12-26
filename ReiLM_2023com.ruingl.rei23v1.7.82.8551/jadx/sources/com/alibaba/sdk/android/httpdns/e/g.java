package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.d.d f229a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.d.j f27a;

    /* renamed from: a, reason: collision with other field name */
    private a f28a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.h.a f29a;

    /* renamed from: g, reason: collision with root package name */
    private HashMap<String, String> f230g = new HashMap<>();

    public g(com.alibaba.sdk.android.httpdns.d.d dVar, com.alibaba.sdk.android.httpdns.h.a aVar, com.alibaba.sdk.android.httpdns.d.j jVar) {
        this.f229a = dVar;
        this.f29a = aVar;
        this.f28a = new a(aVar);
        this.f27a = jVar;
    }

    public void a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, com.alibaba.sdk.android.httpdns.g.i<h> iVar) {
        if (this.f229a.m23b()) {
            com.alibaba.sdk.android.httpdns.g.d a2 = f.a(this.f229a, str, requestIpType, map, str2, this.f230g, this.f27a);
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("start async ip request for " + str + " " + requestIpType);
            }
            this.f28a.a().a(this.f229a, a2, iVar);
            return;
        }
        if (HttpDnsLog.e()) {
            HttpDnsLog.w("requestInterpretHost region miss match [" + this.f229a.getRegion() + "] [" + this.f229a.m18a().getRegion() + "]");
        }
        iVar.b(com.alibaba.sdk.android.httpdns.j.b.f59a);
        this.f29a.h();
    }

    public void a(ArrayList<String> arrayList, RequestIpType requestIpType, com.alibaba.sdk.android.httpdns.g.i<m> iVar) {
        if (!this.f229a.m23b()) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.w("requestResolveHost region miss match [" + this.f229a.getRegion() + "] [" + this.f229a.m18a().getRegion() + "]");
            }
            iVar.b(com.alibaba.sdk.android.httpdns.j.b.f59a);
            this.f29a.h();
            return;
        }
        com.alibaba.sdk.android.httpdns.g.d a2 = f.a(this.f229a, arrayList, requestIpType, this.f27a);
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("start resolve hosts async for " + arrayList.toString() + " " + requestIpType);
        }
        try {
            this.f229a.m19a().execute(new com.alibaba.sdk.android.httpdns.g.f(new com.alibaba.sdk.android.httpdns.g.k(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.g(new com.alibaba.sdk.android.httpdns.g.c(a2, new n()), new com.alibaba.sdk.android.httpdns.g.e(com.alibaba.sdk.android.httpdns.f.b.a(this.f229a.getAccountId()))), new p(this.f229a, this.f29a, this.f28a)), 1), iVar));
        } catch (Throwable th) {
            iVar.b(th);
        }
    }

    public void clearSdnsGlobalParams() {
        this.f230g.clear();
    }

    public void e() {
        this.f28a.reset();
    }

    public void setSdnsGlobalParams(Map<String, String> map) {
        this.f230g.clear();
        if (map != null) {
            this.f230g.putAll(map);
        }
    }
}
