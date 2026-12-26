package com.alibaba.sdk.android.httpdns.d;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b {
    private Object lock = new Object();

    /* renamed from: a, reason: collision with root package name */
    private a f199a = new a(null);

    /* renamed from: a, reason: collision with other field name */
    private HashMap<String, a> f4a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.sdk.android.httpdns.d.b$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f200c;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f200c = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f200c[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f200c[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private HashSet<String> f201a;

        /* renamed from: b, reason: collision with root package name */
        private HashMap<String, CountDownLatch> f202b;

        /* renamed from: b, reason: collision with other field name */
        private HashSet<String> f5b;

        /* renamed from: c, reason: collision with root package name */
        private HashMap<String, CountDownLatch> f203c;

        /* renamed from: c, reason: collision with other field name */
        private HashSet<String> f6c;
        private HashMap<String, CountDownLatch> d;
        private Object lock;

        private a() {
            this.f201a = new HashSet<>();
            this.f5b = new HashSet<>();
            this.f6c = new HashSet<>();
            this.f202b = new HashMap<>();
            this.f203c = new HashMap<>();
            this.d = new HashMap<>();
            this.lock = new Object();
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        private CountDownLatch a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> hashMap;
            int i = AnonymousClass1.f200c[requestIpType.ordinal()];
            if (i == 1) {
                hashMap = this.f202b;
            } else if (i == 2) {
                hashMap = this.f203c;
            } else {
                if (i != 3) {
                    return null;
                }
                hashMap = this.d;
            }
            return hashMap.get(str);
        }

        private void a(String str, HashMap<String, CountDownLatch> hashMap) {
            hashMap.put(str, new CountDownLatch(1));
        }

        private void b(String str, HashMap<String, CountDownLatch> hashMap) {
            CountDownLatch countDownLatch = hashMap.get(str);
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m12a(String str, RequestIpType requestIpType) {
            HashMap<String, CountDownLatch> hashMap;
            int i = AnonymousClass1.f200c[requestIpType.ordinal()];
            if (i == 1) {
                this.f201a.remove(str);
                hashMap = this.f202b;
            } else if (i == 2) {
                this.f5b.remove(str);
                hashMap = this.f203c;
            } else {
                if (i != 3) {
                    return;
                }
                this.f6c.remove(str);
                hashMap = this.d;
            }
            b(str, hashMap);
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m13a(String str, RequestIpType requestIpType) {
            if (requestIpType == RequestIpType.both) {
                if (this.f6c.contains(str)) {
                    return false;
                }
                synchronized (this.lock) {
                    if (this.f6c.contains(str)) {
                        return false;
                    }
                    this.f6c.add(str);
                    a(str, this.d);
                    return true;
                }
            }
            if (requestIpType == RequestIpType.v4) {
                if (this.f201a.contains(str)) {
                    return false;
                }
                synchronized (this.lock) {
                    if (this.f201a.contains(str)) {
                        return false;
                    }
                    this.f201a.add(str);
                    a(str, this.f202b);
                    return true;
                }
            }
            if (requestIpType != RequestIpType.v6 || this.f5b.contains(str)) {
                return false;
            }
            synchronized (this.lock) {
                if (this.f5b.contains(str)) {
                    return false;
                }
                this.f5b.add(str);
                a(str, this.f203c);
                return true;
            }
        }

        public boolean a(String str, RequestIpType requestIpType, long j, TimeUnit timeUnit) {
            CountDownLatch a2 = a(str, requestIpType);
            if (a2 != null) {
                return a2.await(j, timeUnit);
            }
            return true;
        }
    }

    private a a(String str) {
        a aVar;
        if (str == null || str.isEmpty()) {
            return this.f199a;
        }
        a aVar2 = this.f4a.get(str);
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this.lock) {
            aVar = this.f4a.get(str);
            if (aVar == null) {
                aVar = new a(null);
                this.f4a.put(str, aVar);
            }
        }
        return aVar;
    }

    public void a(String str, RequestIpType requestIpType, String str2) {
        a(str2).m12a(str, requestIpType);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m11a(String str, RequestIpType requestIpType, String str2) {
        return a(str2).m13a(str, requestIpType);
    }

    public boolean a(String str, RequestIpType requestIpType, String str2, long j, TimeUnit timeUnit) {
        return a(str2).a(str, requestIpType, j, timeUnit);
    }
}
