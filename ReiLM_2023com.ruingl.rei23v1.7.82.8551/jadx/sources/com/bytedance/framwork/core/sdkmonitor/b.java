package com.bytedance.framwork.core.sdkmonitor;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: CacheData.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedList<k> f2395a = new LinkedList<>();

    /* renamed from: b, reason: collision with root package name */
    private final LinkedList<c> f2396b = new LinkedList<>();

    /* renamed from: c, reason: collision with root package name */
    private final LinkedList<a> f2397c = new LinkedList<>();
    private int d = 200;
    private boolean e;

    public void insertServiceMonitorData(k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.f2395a) {
            if (this.f2395a.size() > this.d) {
                this.f2395a.poll();
            }
            this.f2395a.add(kVar);
        }
    }

    public void insertCommonLogData(c cVar) {
        if (cVar == null) {
            return;
        }
        synchronized (this.f2396b) {
            if (this.f2396b.size() > this.d) {
                this.f2396b.poll();
            }
            this.f2396b.add(cVar);
        }
    }

    public void insertApiData(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (this.f2397c) {
            if (this.f2397c.size() > this.d) {
                this.f2397c.poll();
            }
            this.f2397c.add(aVar);
        }
    }

    public void handleCacheData(final SDKMonitor sDKMonitor) {
        if (this.e) {
            return;
        }
        this.e = true;
        com.bytedance.framwork.core.sdklib.thread.a.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.b.1
            @Override // java.lang.Runnable
            public void run() {
                LinkedList linkedList;
                LinkedList linkedList2;
                LinkedList linkedList3;
                try {
                    synchronized (b.this.f2395a) {
                        linkedList = new LinkedList(b.this.f2395a);
                        b.this.f2395a.clear();
                    }
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        b.this.a(sDKMonitor, (k) it.next());
                    }
                    synchronized (b.this.f2396b) {
                        linkedList2 = new LinkedList(b.this.f2396b);
                        b.this.f2396b.clear();
                    }
                    Iterator it2 = linkedList2.iterator();
                    while (it2.hasNext()) {
                        b.this.a(sDKMonitor, (c) it2.next());
                    }
                    synchronized (b.this.f2397c) {
                        linkedList3 = new LinkedList(b.this.f2397c);
                        b.this.f2397c.clear();
                    }
                    Iterator it3 = linkedList3.iterator();
                    while (it3.hasNext()) {
                        b.this.a(sDKMonitor, (a) it3.next());
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SDKMonitor sDKMonitor, k kVar) {
        if (kVar == null || TextUtils.isEmpty(kVar.f2418a)) {
            return;
        }
        sDKMonitor.b(kVar.f2418a, kVar.f2419b, kVar.f2420c, kVar.category, kVar.metric, kVar.d, kVar.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SDKMonitor sDKMonitor, c cVar) {
        if (cVar == null) {
            return;
        }
        sDKMonitor.b(cVar.f2400a, cVar.f2401b, cVar.f2402c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SDKMonitor sDKMonitor, a aVar) {
        if (aVar == null || TextUtils.isEmpty(aVar.apiType)) {
            return;
        }
        if (aVar.apiType.equals("api_error")) {
            sDKMonitor.monitorApiError(aVar.duration, aVar.sendTime, aVar.sendUrl, aVar.sendIp, aVar.traceCode, aVar.status, aVar.extJson);
        } else if (aVar.apiType.equals("api_all")) {
            sDKMonitor.monitorSLA(aVar.duration, aVar.sendTime, aVar.sendUrl, aVar.sendIp, aVar.traceCode, aVar.status, aVar.extJson);
        }
    }
}
