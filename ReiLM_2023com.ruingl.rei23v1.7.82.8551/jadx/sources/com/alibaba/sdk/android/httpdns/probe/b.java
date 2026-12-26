package com.alibaba.sdk.android.httpdns.probe;

import com.alibaba.sdk.android.httpdns.d.d;
import com.alibaba.sdk.android.httpdns.probe.c;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private d f293a;

    /* renamed from: a, reason: collision with other field name */
    private c.a f62a = new c.a() { // from class: com.alibaba.sdk.android.httpdns.probe.b.1
        @Override // com.alibaba.sdk.android.httpdns.probe.c.a
        public Socket a() {
            return new Socket();
        }
    };

    /* renamed from: a, reason: collision with other field name */
    private ConcurrentSkipListSet<String> f63a = new ConcurrentSkipListSet<>();

    /* renamed from: b, reason: collision with root package name */
    private List<IPProbeItem> f294b;

    public b(d dVar) {
        this.f293a = dVar;
    }

    private IPProbeItem a(String str) {
        List<IPProbeItem> list = this.f294b;
        if (list == null || list.size() <= 0) {
            return null;
        }
        Iterator it = new ArrayList(this.f294b).iterator();
        while (it.hasNext()) {
            IPProbeItem iPProbeItem = (IPProbeItem) it.next();
            if (str.equals(iPProbeItem.getHostName())) {
                return iPProbeItem;
            }
        }
        return null;
    }

    public void a(String str, String[] strArr, final a aVar) {
        IPProbeItem a2;
        if (this.f293a.m24d() || (a2 = a(str)) == null || strArr == null || strArr.length <= 1 || this.f63a.contains(str)) {
            return;
        }
        this.f63a.add(str);
        try {
            this.f293a.m19a().execute(new c(this.f62a, str, strArr, a2, new a() { // from class: com.alibaba.sdk.android.httpdns.probe.b.2
                @Override // com.alibaba.sdk.android.httpdns.probe.a
                public void a(String str2, String[] strArr2) {
                    b.this.f63a.remove(str2);
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(str2, strArr2);
                    }
                }
            }));
        } catch (Exception unused) {
            this.f63a.remove(str);
        }
    }

    public void d(List<IPProbeItem> list) {
        this.f294b = list;
    }
}
