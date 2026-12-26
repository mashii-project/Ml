package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.e.m;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private com.alibaba.sdk.android.httpdns.d.c f258a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.d.d f44a;

    /* renamed from: a, reason: collision with other field name */
    private b f45a;

    /* renamed from: a, reason: collision with other field name */
    private g f46a;

    /* renamed from: a, reason: collision with other field name */
    private j f47a;

    /* renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.httpdns.probe.b f48a;

    public o(com.alibaba.sdk.android.httpdns.d.d dVar, j jVar, g gVar, com.alibaba.sdk.android.httpdns.probe.b bVar, b bVar2, com.alibaba.sdk.android.httpdns.d.c cVar) {
        this.f44a = dVar;
        this.f47a = jVar;
        this.f46a = gVar;
        this.f48a = bVar;
        this.f45a = bVar2;
        this.f258a = cVar;
    }

    private void b(ArrayList<String> arrayList, final RequestIpType requestIpType) {
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = ((arrayList.size() + 5) - 1) / 5;
        for (int i = 0; i < size; i++) {
            final ArrayList<String> arrayList3 = new ArrayList<>();
            while (arrayList3.size() < 5 && arrayList2.size() > 0) {
                String str = (String) arrayList2.remove(0);
                if (this.f258a.m14a(str, requestIpType)) {
                    arrayList3.add(str);
                } else if (HttpDnsLog.e()) {
                    HttpDnsLog.d("resolve ignore host as already interpret " + str);
                }
            }
            if (arrayList3.size() > 0) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.i("resolve host " + arrayList3.toString() + " " + requestIpType);
                }
                final String region = this.f44a.getRegion();
                this.f46a.a(arrayList3, requestIpType, new com.alibaba.sdk.android.httpdns.g.i<m>() { // from class: com.alibaba.sdk.android.httpdns.e.o.1
                    @Override // com.alibaba.sdk.android.httpdns.g.i
                    public void a(m mVar) {
                        if (HttpDnsLog.e()) {
                            HttpDnsLog.d("resolve hosts for " + arrayList3.toString() + " " + requestIpType + " return " + mVar.toString());
                        }
                        o.this.f47a.a(region, requestIpType, mVar);
                        if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                            for (final m.a aVar : mVar.getItems()) {
                                if (aVar.m32a() == RequestIpType.v4) {
                                    o.this.f48a.a(aVar.getHost(), aVar.getIps(), new com.alibaba.sdk.android.httpdns.probe.a() { // from class: com.alibaba.sdk.android.httpdns.e.o.1.1
                                        @Override // com.alibaba.sdk.android.httpdns.probe.a
                                        public void a(String str2, String[] strArr) {
                                            o.this.f47a.b(aVar.getHost(), aVar.m32a(), null, strArr);
                                        }
                                    });
                                }
                            }
                        }
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            o.this.f258a.a((String) it.next(), requestIpType);
                        }
                    }

                    @Override // com.alibaba.sdk.android.httpdns.g.i
                    public void b(Throwable th) {
                        HttpDnsLog.w("resolve hosts for " + arrayList3.toString() + " fail", th);
                        if ((th instanceof com.alibaba.sdk.android.httpdns.g.b) && ((com.alibaba.sdk.android.httpdns.g.b) th).h()) {
                            o.this.f47a.a(region, requestIpType, m.a(arrayList3, requestIpType, 3600));
                        }
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            o.this.f258a.a((String) it.next(), requestIpType);
                        }
                    }
                });
            }
        }
    }

    public void a(ArrayList<String> arrayList, RequestIpType requestIpType) {
        if (HttpDnsLog.e()) {
            HttpDnsLog.d("resolve host " + arrayList.toString() + " " + requestIpType);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!com.alibaba.sdk.android.httpdns.j.a.f(next) || com.alibaba.sdk.android.httpdns.j.a.h(next) || this.f45a.b(next)) {
                if (HttpDnsLog.e()) {
                    HttpDnsLog.d("resolve ignore host as not invalid " + next);
                }
            } else if (requestIpType == RequestIpType.v4) {
                HTTPDNSResult a2 = this.f47a.a(next, requestIpType, (String) null);
                if (a2 != null && !a2.isExpired() && !a2.isFromDB()) {
                }
                arrayList2.add(next);
            } else if (requestIpType == RequestIpType.v6) {
                HTTPDNSResult a3 = this.f47a.a(next, requestIpType, (String) null);
                if (a3 != null && !a3.isExpired() && !a3.isFromDB()) {
                }
                arrayList3.add(next);
            } else {
                HTTPDNSResult a4 = this.f47a.a(next, RequestIpType.v4, (String) null);
                HTTPDNSResult a5 = this.f47a.a(next, RequestIpType.v6, (String) null);
                if ((a4 == null || a4.isExpired() || a4.isFromDB()) && (a5 == null || a5.isExpired() || a5.isFromDB())) {
                    arrayList4.add(next);
                } else {
                    if (a4 != null && !a4.isExpired() && !a4.isFromDB()) {
                        if (a5 != null && !a5.isExpired() && !a5.isFromDB()) {
                        }
                        arrayList3.add(next);
                    }
                    arrayList2.add(next);
                }
            }
        }
        b(arrayList2, RequestIpType.v4);
        b(arrayList3, RequestIpType.v6);
        b(arrayList4, RequestIpType.both);
    }
}
