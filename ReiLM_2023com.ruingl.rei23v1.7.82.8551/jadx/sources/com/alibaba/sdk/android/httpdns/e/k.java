package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.d.c f37a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.d.d f38a;

    /* renamed from: a, reason: collision with other field name */
    private b f39a;

    /* renamed from: a, reason: collision with other field name */
    private g f40a;

    /* renamed from: a, reason: collision with other field name */
    private j f41a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.probe.b f42a;
    private boolean enableExpiredIp = true;

    /* renamed from: a, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.d.b f246a = new com.alibaba.sdk.android.httpdns.d.b();

    public k(com.alibaba.sdk.android.httpdns.d.d dVar, com.alibaba.sdk.android.httpdns.probe.b bVar, g gVar, j jVar, b bVar2, com.alibaba.sdk.android.httpdns.d.c cVar) {
        this.f38a = dVar;
        this.f42a = bVar;
        this.f40a = gVar;
        this.f41a = jVar;
        this.f39a = bVar2;
        this.f37a = cVar;
    }

    private void a(final String str, final RequestIpType requestIpType, Map<String, String> map, final String str2) {
        if (this.f37a.m15a(str, requestIpType, str2)) {
            final String region = this.f38a.getRegion();
            this.f40a.a(str, requestIpType, map, str2, new com.alibaba.sdk.android.httpdns.g.i<h>() { // from class: com.alibaba.sdk.android.httpdns.e.k.1
                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void a(h hVar) {
                    if (HttpDnsLog.e()) {
                        HttpDnsLog.i("ip request for " + str + " " + requestIpType + " return " + hVar.toString());
                    }
                    k.this.f41a.a(region, str, requestIpType, hVar.f(), str2, hVar);
                    if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                        k.this.f42a.a(str, hVar.getIps(), new com.alibaba.sdk.android.httpdns.probe.a() { // from class: com.alibaba.sdk.android.httpdns.e.k.1.1
                            @Override // com.alibaba.sdk.android.httpdns.probe.a
                            public void a(String str3, String[] strArr) {
                                if (HttpDnsLog.e()) {
                                    HttpDnsLog.i("ip probe for " + str3 + " " + requestIpType + " return " + com.alibaba.sdk.android.httpdns.j.a.a(strArr));
                                }
                                k.this.f41a.b(str3, RequestIpType.v4, str2, strArr);
                            }
                        });
                    }
                    k.this.f37a.a(str, requestIpType, str2);
                }

                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void b(Throwable th) {
                    HttpDnsLog.w("ip request for " + str + " fail", th);
                    if ((th instanceof com.alibaba.sdk.android.httpdns.g.b) && ((com.alibaba.sdk.android.httpdns.g.b) th).h()) {
                        h a2 = h.a(str, 3600);
                        k.this.f41a.a(region, str, requestIpType, a2.f(), str2, a2);
                    }
                    k.this.f37a.a(str, requestIpType, str2);
                }
            });
        }
    }

    private void a(final String str, final RequestIpType requestIpType, Map<String, String> map, final String str2, HTTPDNSResult hTTPDNSResult) {
        String str3;
        RequestIpType requestIpType2;
        if (this.f246a.m11a(str, requestIpType, str2)) {
            final String region = this.f38a.getRegion();
            this.f40a.a(str, requestIpType, map, str2, new com.alibaba.sdk.android.httpdns.g.i<h>() { // from class: com.alibaba.sdk.android.httpdns.e.k.2
                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void a(h hVar) {
                    if (HttpDnsLog.e()) {
                        HttpDnsLog.i("ip request for " + str + " " + requestIpType + " return " + hVar.toString());
                    }
                    k.this.f41a.a(region, str, requestIpType, hVar.f(), str2, hVar);
                    if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                        k.this.f42a.a(str, hVar.getIps(), new com.alibaba.sdk.android.httpdns.probe.a() { // from class: com.alibaba.sdk.android.httpdns.e.k.2.1
                            @Override // com.alibaba.sdk.android.httpdns.probe.a
                            public void a(String str4, String[] strArr) {
                                if (HttpDnsLog.e()) {
                                    HttpDnsLog.i("ip probe for " + str4 + " " + requestIpType + " return " + com.alibaba.sdk.android.httpdns.j.a.a(strArr));
                                }
                                k.this.f41a.b(str4, RequestIpType.v4, str2, strArr);
                            }
                        });
                    }
                    k.this.f246a.a(str, requestIpType, str2);
                }

                @Override // com.alibaba.sdk.android.httpdns.g.i
                public void b(Throwable th) {
                    HttpDnsLog.w("ip request for " + str + " fail", th);
                    if ((th instanceof com.alibaba.sdk.android.httpdns.g.b) && ((com.alibaba.sdk.android.httpdns.g.b) th).h()) {
                        h a2 = h.a(str, 3600);
                        k.this.f41a.a(region, str, requestIpType, a2.f(), str2, a2);
                    }
                    k.this.f246a.a(str, requestIpType, str2);
                }
            });
        }
        if (hTTPDNSResult == null || !this.enableExpiredIp) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("wait for request finish");
            }
            try {
                str3 = str2;
                requestIpType2 = requestIpType;
            } catch (InterruptedException e) {
                e = e;
                str3 = str2;
                requestIpType2 = requestIpType;
            }
            try {
                this.f246a.a(str, requestIpType, str2, 15L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                e = e2;
                e.printStackTrace();
                this.f246a.a(str, requestIpType2, str3);
            }
            this.f246a.a(str, requestIpType2, str3);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public HTTPDNSResult m31a(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        RequestIpType requestIpType2;
        if (this.f39a.b(str)) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.d("request host " + str + ", which is filtered");
            }
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("request host " + str + " with type " + requestIpType + " extras : " + com.alibaba.sdk.android.httpdns.j.a.b(map) + " cacheKey " + str2);
        }
        HTTPDNSResult a2 = this.f41a.a(str, requestIpType, str2);
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("host " + str + " result is " + com.alibaba.sdk.android.httpdns.j.a.toString(a2));
        }
        if (a2 == null || a2.isExpired() || a2.isFromDB()) {
            if (requestIpType == RequestIpType.both) {
                HTTPDNSResult a3 = this.f41a.a(str, RequestIpType.v4, str2);
                HTTPDNSResult a4 = this.f41a.a(str, RequestIpType.v6, str2);
                boolean z = a3 == null || a3.isExpired() || a3.isFromDB();
                boolean z2 = a4 == null || a4.isExpired() || a4.isFromDB();
                if (!z || !z2) {
                    if (z) {
                        requestIpType2 = RequestIpType.v4;
                    } else if (z2) {
                        requestIpType2 = RequestIpType.v6;
                    }
                    a(str, requestIpType2, map, str2);
                }
            }
            a(str, requestIpType, map, str2);
        }
        if (a2 == null || !(!a2.isExpired() || this.enableExpiredIp || a2.isFromDB())) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.i("request host " + str + " and return empty immediately");
            }
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (HttpDnsLog.e()) {
            HttpDnsLog.i("request host " + str + " for " + requestIpType + " and return " + a2.toString() + " immediately");
        }
        return a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HTTPDNSResult b(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        k kVar;
        String str3;
        RequestIpType requestIpType2;
        HTTPDNSResult a2;
        if (this.f39a.b(str)) {
            HttpDnsLog.d("request host " + str + ", which is filtered");
            return com.alibaba.sdk.android.httpdns.j.b.f286a;
        }
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("request host " + str + " sync with type " + requestIpType + " extras : " + com.alibaba.sdk.android.httpdns.j.a.b(map) + " cacheKey " + str2);
        }
        HTTPDNSResult a3 = this.f41a.a(str, requestIpType, str2);
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("host " + str + " result is " + com.alibaba.sdk.android.httpdns.j.a.toString(a3));
        }
        if (a3 != null && !a3.isExpired() && !a3.isFromDB()) {
            if (HttpDnsLog.e()) {
                HttpDnsLog.i("request host " + str + " for " + requestIpType + " and return " + a3.toString() + " immediately");
            }
            return a3;
        }
        if (requestIpType == RequestIpType.both) {
            HTTPDNSResult a4 = this.f41a.a(str, RequestIpType.v4, str2);
            HTTPDNSResult a5 = this.f41a.a(str, RequestIpType.v6, str2);
            boolean z = a4 == null || a4.isExpired() || a4.isFromDB();
            boolean z2 = a5 == null || a5.isExpired() || a5.isFromDB();
            if (!z || !z2) {
                if (!z) {
                    if (z2) {
                        requestIpType2 = RequestIpType.v6;
                    }
                    a2 = this.f41a.a(str, requestIpType, str2);
                    if (a2 != null || (a2.isExpired() && !this.enableExpiredIp && !a2.isFromDB())) {
                        if (HttpDnsLog.e()) {
                            HttpDnsLog.i("request host " + str + " and return empty after request");
                        }
                        return com.alibaba.sdk.android.httpdns.j.b.f286a;
                    }
                    if (HttpDnsLog.e()) {
                        HttpDnsLog.i("request host " + str + " for " + requestIpType + " and return " + a2.toString() + " after request");
                    }
                    return a2;
                }
                requestIpType2 = RequestIpType.v4;
                kVar = this;
                str3 = str;
                kVar.a(str3, requestIpType2, map, str2, a3);
                a2 = this.f41a.a(str, requestIpType, str2);
                if (a2 != null) {
                }
                if (HttpDnsLog.e()) {
                }
                return com.alibaba.sdk.android.httpdns.j.b.f286a;
            }
        }
        kVar = this;
        str3 = str;
        requestIpType2 = requestIpType;
        kVar.a(str3, requestIpType2, map, str2, a3);
        a2 = this.f41a.a(str, requestIpType, str2);
        if (a2 != null) {
        }
        if (HttpDnsLog.e()) {
        }
        return com.alibaba.sdk.android.httpdns.j.b.f286a;
    }

    public void e(boolean z) {
        this.enableExpiredIp = z;
    }
}
