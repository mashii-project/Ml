package com.alibaba.sdk.android.httpdns.e;

import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> f223a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> f224b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, HTTPDNSResult> f225c = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, HTTPDNSResult> d = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, HTTPDNSResult> e = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.sdk.android.httpdns.e.c$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f226c;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f226c = iArr;
            try {
                iArr[RequestIpType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f226c[RequestIpType.v4.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f226c[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private HTTPDNSResult a(String str, RequestIpType requestIpType, HTTPDNSResult hTTPDNSResult) {
        com.alibaba.sdk.android.httpdns.a.a aVar;
        int i = AnonymousClass1.f226c[requestIpType.ordinal()];
        if (i == 1) {
            aVar = this.f224b.get(str);
            if (aVar != null) {
                if (hTTPDNSResult == null) {
                    hTTPDNSResult = new HTTPDNSResult(str);
                }
                hTTPDNSResult.update(aVar);
            }
        } else if (i != 2) {
            com.alibaba.sdk.android.httpdns.a.a aVar2 = this.f223a.get(str);
            com.alibaba.sdk.android.httpdns.a.a aVar3 = this.f224b.get(str);
            if (aVar2 == null || aVar3 == null) {
                return hTTPDNSResult;
            }
            if (hTTPDNSResult == null) {
                hTTPDNSResult = new HTTPDNSResult(str);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar2);
            arrayList.add(aVar3);
            hTTPDNSResult.update(arrayList);
        } else {
            aVar = this.f223a.get(str);
            if (aVar != null) {
                if (hTTPDNSResult == null) {
                    hTTPDNSResult = new HTTPDNSResult(str);
                }
                hTTPDNSResult.update(aVar);
            }
        }
        return hTTPDNSResult;
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m26a(String str, RequestIpType requestIpType, HTTPDNSResult hTTPDNSResult) {
        ConcurrentHashMap<String, HTTPDNSResult> concurrentHashMap;
        if (hTTPDNSResult != null) {
            int i = AnonymousClass1.f226c[requestIpType.ordinal()];
            if (i == 1) {
                concurrentHashMap = this.d;
            } else if (i == 2) {
                concurrentHashMap = this.f225c;
            } else if (i != 3) {
                return;
            } else {
                concurrentHashMap = this.e;
            }
            concurrentHashMap.put(str, hTTPDNSResult);
        }
    }

    private HTTPDNSResult b(String str, RequestIpType requestIpType) {
        ConcurrentHashMap<String, HTTPDNSResult> concurrentHashMap;
        int i = AnonymousClass1.f226c[requestIpType.ordinal()];
        if (i == 1) {
            concurrentHashMap = this.d;
        } else if (i == 2) {
            concurrentHashMap = this.f225c;
        } else {
            if (i != 3) {
                return null;
            }
            concurrentHashMap = this.e;
        }
        return concurrentHashMap.get(str);
    }

    public HTTPDNSResult a(String str, RequestIpType requestIpType) {
        HTTPDNSResult a2 = a(str, requestIpType, b(str, requestIpType));
        m26a(str, requestIpType, a2);
        return a2;
    }

    public com.alibaba.sdk.android.httpdns.a.a a(String str, RequestIpType requestIpType, String[] strArr) {
        com.alibaba.sdk.android.httpdns.a.a aVar;
        int i = AnonymousClass1.f226c[requestIpType.ordinal()];
        if (i == 1) {
            aVar = this.f224b.get(str);
            if (aVar == null) {
                return null;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("type should be v4 or b6");
            }
            aVar = this.f223a.get(str);
            if (aVar == null) {
                return null;
            }
        }
        aVar.a(strArr);
        return aVar;
    }

    public HashMap<String, RequestIpType> a() {
        HashMap<String, RequestIpType> hashMap = new HashMap<>();
        for (com.alibaba.sdk.android.httpdns.a.a aVar : this.f223a.values()) {
            if (aVar.getIps() != null && aVar.getIps().length > 0) {
                hashMap.put(aVar.getHost(), RequestIpType.v4);
            }
        }
        for (com.alibaba.sdk.android.httpdns.a.a aVar2 : this.f224b.values()) {
            if (aVar2.getIps() != null && aVar2.getIps().length > 0) {
                hashMap.put(aVar2.getHost(), hashMap.get(aVar2.getHost()) == null ? RequestIpType.v6 : RequestIpType.both);
            }
        }
        return hashMap;
    }

    /* renamed from: a, reason: collision with other method in class */
    public List<com.alibaba.sdk.android.httpdns.a.a> m27a() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f223a.values());
        arrayList.addAll(this.f224b.values());
        this.f223a.clear();
        this.f224b.clear();
        this.f225c.clear();
        this.d.clear();
        this.e.clear();
        return arrayList;
    }

    public List<com.alibaba.sdk.android.httpdns.a.a> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            com.alibaba.sdk.android.httpdns.a.a remove = this.f223a.remove(it.next());
            if (remove != null) {
                arrayList.add(remove);
            }
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            com.alibaba.sdk.android.httpdns.a.a remove2 = this.f224b.remove(it2.next());
            if (remove2 != null) {
                arrayList.add(remove2);
            }
        }
        for (String str : list) {
            this.f225c.remove(str);
            this.d.remove(str);
            this.e.remove(str);
        }
        return arrayList;
    }

    public void a(com.alibaba.sdk.android.httpdns.a.a aVar) {
        ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> concurrentHashMap;
        if (aVar.getType() == RequestIpType.v4.ordinal()) {
            concurrentHashMap = this.f223a;
        } else if (aVar.getType() != RequestIpType.v6.ordinal()) {
            return;
        } else {
            concurrentHashMap = this.f224b;
        }
        concurrentHashMap.put(aVar.getHost(), aVar);
    }

    public com.alibaba.sdk.android.httpdns.a.a b(String str, String str2, RequestIpType requestIpType, String str3, String str4, String[] strArr, int i) {
        com.alibaba.sdk.android.httpdns.a.a aVar;
        ConcurrentHashMap<String, com.alibaba.sdk.android.httpdns.a.a> concurrentHashMap;
        int i2 = AnonymousClass1.f226c[requestIpType.ordinal()];
        if (i2 == 1) {
            aVar = this.f224b.get(str2);
            if (aVar == null) {
                aVar = com.alibaba.sdk.android.httpdns.a.a.a(str, str2, requestIpType, str3, str4, strArr, i);
                concurrentHashMap = this.f224b;
                concurrentHashMap.put(str2, aVar);
            }
            aVar.setRegion(str);
            aVar.a(System.currentTimeMillis());
            aVar.a(strArr);
            aVar.a(i);
            aVar.a(str3);
            aVar.a(false);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("type should be v4 or b6");
            }
            aVar = this.f223a.get(str2);
            if (aVar == null) {
                aVar = com.alibaba.sdk.android.httpdns.a.a.a(str, str2, requestIpType, str3, str4, strArr, i);
                concurrentHashMap = this.f223a;
                concurrentHashMap.put(str2, aVar);
            }
            aVar.setRegion(str);
            aVar.a(System.currentTimeMillis());
            aVar.a(strArr);
            aVar.a(i);
            aVar.a(str3);
            aVar.a(false);
        }
        return aVar;
    }
}
