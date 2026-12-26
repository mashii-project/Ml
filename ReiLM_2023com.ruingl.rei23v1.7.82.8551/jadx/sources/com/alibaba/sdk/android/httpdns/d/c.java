package com.alibaba.sdk.android.httpdns.d;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class c {
    private Object lock = new Object();

    /* renamed from: a, reason: collision with root package name */
    private a f204a = new a(null);

    /* renamed from: a, reason: collision with other field name */
    private HashMap<String, a> f7a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.alibaba.sdk.android.httpdns.d.c$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f205c;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f205c = iArr;
            try {
                iArr[RequestIpType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f205c[RequestIpType.v6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f205c[RequestIpType.both.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private HashSet<String> f206a;

        /* renamed from: b, reason: collision with root package name */
        private HashSet<String> f207b;

        /* renamed from: c, reason: collision with root package name */
        private HashSet<String> f208c;
        private Object lock;

        private a() {
            this.f206a = new HashSet<>();
            this.f207b = new HashSet<>();
            this.f208c = new HashSet<>();
            this.lock = new Object();
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        public void a(String str, RequestIpType requestIpType) {
            HashSet<String> hashSet;
            int i = AnonymousClass1.f205c[requestIpType.ordinal()];
            if (i == 1) {
                hashSet = this.f206a;
            } else if (i == 2) {
                hashSet = this.f207b;
            } else if (i != 3) {
                return;
            } else {
                hashSet = this.f208c;
            }
            hashSet.remove(str);
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m16a(String str, RequestIpType requestIpType) {
            if (requestIpType == RequestIpType.both) {
                if (this.f208c.contains(str) || (this.f206a.contains(str) && this.f207b.contains(str))) {
                    return false;
                }
                synchronized (this.lock) {
                    if (!this.f208c.contains(str) && (!this.f206a.contains(str) || !this.f207b.contains(str))) {
                        this.f208c.add(str);
                        return true;
                    }
                    return false;
                }
            }
            if (requestIpType == RequestIpType.v4) {
                if (this.f206a.contains(str) || this.f208c.contains(str)) {
                    return false;
                }
                synchronized (this.lock) {
                    if (!this.f206a.contains(str) && !this.f208c.contains(str)) {
                        this.f206a.add(str);
                        return true;
                    }
                    return false;
                }
            }
            if (requestIpType != RequestIpType.v6 || this.f207b.contains(str) || this.f208c.contains(str)) {
                return false;
            }
            synchronized (this.lock) {
                if (!this.f207b.contains(str) && !this.f208c.contains(str)) {
                    this.f207b.add(str);
                    return true;
                }
                return false;
            }
        }
    }

    private a a(String str) {
        a aVar;
        if (str == null || str.isEmpty()) {
            return this.f204a;
        }
        a aVar2 = this.f7a.get(str);
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this.lock) {
            aVar = this.f7a.get(str);
            if (aVar == null) {
                aVar = new a(null);
                this.f7a.put(str, aVar);
            }
        }
        return aVar;
    }

    public void a(String str, RequestIpType requestIpType) {
        a(str, requestIpType, (String) null);
    }

    public void a(String str, RequestIpType requestIpType, String str2) {
        a(str2).a(str, requestIpType);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m14a(String str, RequestIpType requestIpType) {
        return m15a(str, requestIpType, (String) null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m15a(String str, RequestIpType requestIpType, String str2) {
        return a(str2).m16a(str, requestIpType);
    }
}
