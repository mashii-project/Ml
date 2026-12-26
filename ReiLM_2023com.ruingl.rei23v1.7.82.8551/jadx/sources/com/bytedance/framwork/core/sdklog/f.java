package com.bytedance.framwork.core.sdklog;

import android.content.Context;
import android.database.sqlite.SQLiteFullException;
import android.text.TextUtils;
import com.bytedance.framwork.core.sdklog.a;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LogSender.java */
/* loaded from: classes.dex */
public final class f extends Thread {

    /* renamed from: a, reason: collision with root package name */
    static final String f2354a = "magic_tag";

    /* renamed from: b, reason: collision with root package name */
    static final String f2355b = "log_queue";

    /* renamed from: c, reason: collision with root package name */
    static final String f2356c = "message";
    static final String d = "success";
    private static final String e = "LogSender";
    private static final long f = 120000;

    /* renamed from: g, reason: collision with root package name */
    private static final long f2357g = 600000;
    private static final long h = 864000000;
    private final Context i;
    private final Object j;
    private final AtomicBoolean k;
    private final e l;
    private long m;
    private long n;
    private long o;
    private d p;
    private final LinkedList<b> q;
    private int r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context, d dVar, LinkedList<b> linkedList, AtomicBoolean atomicBoolean) {
        super(e);
        this.j = new Object();
        this.m = -1L;
        this.n = 0L;
        this.o = 120000L;
        this.p = dVar;
        this.i = context;
        this.q = linkedList;
        this.k = atomicBoolean;
        this.l = e.a(context);
    }

    private void c() {
        a.b b2;
        if (f()) {
            return;
        }
        Map<String, a> a2 = this.p.a();
        if (a2 != null && !a2.isEmpty()) {
            for (String str : a2.keySet()) {
                if (f()) {
                    break;
                }
                a aVar = a2.get(str);
                if (aVar != null && (b2 = aVar.b()) != null) {
                    this.l.a(str, b2.getMaxRetryCount(), b2.getLogExpireTime());
                }
            }
        }
        this.l.a(null, -1, h);
    }

    private boolean d() {
        if (f()) {
            return false;
        }
        synchronized (this.q) {
            if (f()) {
                return false;
            }
            b poll = this.q.isEmpty() ? null : this.q.poll();
            boolean z = this.q.isEmpty() ? false : true;
            if (poll != null) {
                try {
                    if (this.l.a(poll.type, poll.value) >= Long.MAX_VALUE) {
                        this.l.c();
                    }
                } catch (SQLiteFullException unused) {
                    this.l.c();
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0164  */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.bytedance.framwork.core.sdklog.f] */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean e() {
        a aVar;
        boolean z;
        boolean z2;
        String redirectUrl;
        String str;
        boolean z3;
        boolean z4 = false;
        if (f()) {
            return false;
        }
        if (this.m < 0 && System.currentTimeMillis() - this.n > 600000) {
            this.m = 0L;
            c();
            this.n = System.currentTimeMillis();
        }
        if (!c.a(this.i)) {
            this.o = 120000L;
            return false;
        }
        b a2 = this.l.a(this.m);
        a.b bVar = null;
        if (a2 == null) {
            if (this.m == 0 && this.l.a((String) null) == 0) {
                this.o = 0L;
                return false;
            }
            if (this.m == -1) {
                this.o = 120000L;
            }
            this.m = -1L;
            return false;
        }
        if (this.m < a2.id) {
            this.m = a2.id;
        } else {
            this.m++;
        }
        if (a2.value == null || a2.value.length <= 0) {
            aVar = null;
            z4 = true;
            z = false;
        } else {
            a b2 = this.p.b(a2.type);
            if (b2 == null) {
                return true;
            }
            a.b b3 = b2.b();
            a.c c2 = b2.c();
            long currentTimeMillis = System.currentTimeMillis();
            long retryInterval = b3.getRetryInterval();
            if (c2 != null) {
                if (c2.getRemoveSwitch()) {
                    bVar = b3;
                    z = true;
                    aVar = b2;
                } else {
                    long stopInterval = c2.getStopInterval();
                    if (stopInterval > 0 && currentTimeMillis - b2.getLastStopTime() < stopInterval) {
                        return true;
                    }
                    b2.setLastStopTime(System.currentTimeMillis());
                }
            }
            if (retryInterval > 0 && a2.retryCount > 0 && currentTimeMillis - a2.retryTime < retryInterval * a2.retryCount) {
                return true;
            }
            ?? d2 = b2.d();
            List<String> channels = b3.getChannels();
            if (channels == null) {
                return true;
            }
            try {
                redirectUrl = b3.getRedirectUrl();
            } catch (Throwable th) {
                th = th;
                d2 = 0;
            }
            if (!TextUtils.isEmpty(redirectUrl)) {
                z3 = a(b2, redirectUrl, a2.value);
            } else {
                try {
                    if (!TextUtils.isEmpty(d2)) {
                        d2 = a(b2, d2, a2.value);
                        if (d2 == 0) {
                            b2.setLastSuccessChannel("");
                            d2 = d2;
                        }
                        z3 = d2;
                    } else {
                        if (c2.getMoreChannelSwitch()) {
                            this.r++;
                        }
                        int size = channels.size();
                        int i = this.r;
                        if (size > i && i >= 0) {
                            str = channels.get(i);
                        } else {
                            this.r = 0;
                            str = channels.get(0);
                        }
                        d2 = a(b2, str, a2.value);
                        if (d2 != 0) {
                            b2.setLastSuccessChannel(str);
                            d2 = d2;
                        }
                        z3 = d2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d.a(e, "send log exception: " + th);
                    z2 = d2;
                    bVar = b3;
                    z = z2;
                    aVar = b2;
                    if (!f()) {
                    }
                }
                bVar = b3;
                z = z2;
                aVar = b2;
            }
            z2 = z3;
            bVar = b3;
            z = z2;
            aVar = b2;
        }
        if (!f()) {
            return true;
        }
        if (z4) {
            this.l.a(a2.id, true, 0L, 0);
        } else {
            if (this.l.a(a2.id, z, bVar.getLogExpireTime(), bVar.getMaxRetryCount())) {
                long retryInterval2 = bVar.getRetryInterval() * (a2.retryCount + 1);
                if (retryInterval2 > 0) {
                    this.o = retryInterval2;
                }
                this.o = Math.min(120000L, this.o);
            } else {
                this.o = 120000L;
            }
            aVar.a(a2.value, z);
        }
        return true;
    }

    private boolean a(a aVar, String str, byte[] bArr) {
        if (bArr == null || bArr.length <= 0 || aVar == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return aVar.a(str, bArr);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        d.a(e, "LogSender start");
        while (!f()) {
            boolean d2 = d();
            if (f()) {
                break;
            }
            boolean z = e() || d2;
            if (f()) {
                break;
            }
            if (!z) {
                synchronized (this.j) {
                    try {
                        long j = this.o;
                        if (j == 0) {
                            this.j.wait();
                        } else {
                            this.j.wait(j);
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        d.a(e, "LogSender quit");
    }

    private boolean f() {
        return this.k.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        synchronized (this.j) {
            this.j.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a();
        this.l.b();
    }
}
