package com.alibaba.sdk.android.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.a.b;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f169a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f170b;
    private b d;

    /* renamed from: c, reason: collision with root package name */
    private final com.alibaba.sdk.android.crashdefend.a.a f171c = new com.alibaba.sdk.android.crashdefend.a.a();
    private final Map<String, String> f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final int[] f172g = new int[5];
    private final List<b> h = new ArrayList();
    private final ExecutorService e = new com.alibaba.sdk.android.crashdefend.b.a().a();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alibaba.sdk.android.crashdefend.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0031a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private b f175b;

        /* renamed from: c, reason: collision with root package name */
        private int f176c;

        RunnableC0031a(b bVar, int i) {
            this.f175b = bVar;
            this.f176c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            do {
                try {
                    Thread.sleep(1000L);
                    i = this.f176c - 1;
                    this.f176c = i;
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    Log.d("CrashDefend", e.getMessage(), e);
                }
            } while (i > 0);
            if (i <= 0) {
                a.this.c(this.f175b);
                com.alibaba.sdk.android.crashdefend.c.a.a(a.this.f170b, a.this.f171c, a.this.h);
            }
        }
    }

    private a(Context context) {
        this.f170b = context.getApplicationContext();
        for (int i = 0; i < 5; i++) {
            this.f172g[i] = (i * 5) + 5;
        }
        this.f.put("sdkId", "crashdefend");
        this.f.put(RemoteConfigConstants.RequestFieldKey.SDK_VERSION, "0.0.6");
        try {
            a();
            b();
        } catch (Exception e) {
            Log.d("CrashDefend", e.getMessage(), e);
        }
    }

    public static a a(Context context) {
        if (f169a == null) {
            synchronized (a.class) {
                if (f169a == null) {
                    f169a = new a(context);
                }
            }
        }
        return f169a;
    }

    private void a() {
        if (!com.alibaba.sdk.android.crashdefend.c.a.b(this.f170b, this.f171c, this.h)) {
            this.f171c.f173a = 1L;
        } else {
            this.f171c.f173a++;
        }
    }

    private boolean a(b bVar) {
        if (bVar.d >= bVar.f179c) {
            b bVar2 = this.d;
            if (bVar2 == null || !bVar2.f177a.equals(bVar.f177a)) {
                return false;
            }
            bVar.d = bVar.f179c - 1;
        }
        bVar.f180g = bVar.f;
        return true;
    }

    private boolean a(b bVar, CrashDefendCallback crashDefendCallback) {
        b b2;
        String str;
        if (bVar != null && crashDefendCallback != null) {
            try {
                if (TextUtils.isEmpty(bVar.f178b) || TextUtils.isEmpty(bVar.f177a) || (b2 = b(bVar, crashDefendCallback)) == null) {
                    return false;
                }
                boolean a2 = a(b2);
                b2.d++;
                com.alibaba.sdk.android.crashdefend.c.a.a(this.f170b, this.f171c, this.h);
                if (a2) {
                    b(b2);
                    str = "START:" + b2.f177a + " --- limit:" + b2.f179c + "  count:" + (b2.d - 1) + "  restore:" + b2.h + "  startSerialNumber:" + b2.f180g + "  registerSerialNumber:" + b2.f;
                } else if (b2.h >= 5) {
                    crashDefendCallback.onSdkClosed(b2.h);
                    str = "CLOSED: " + b2.f177a + " --- restored " + b2.h + ", has more than retry limit, so closed it";
                } else {
                    crashDefendCallback.onSdkStop(b2.f179c, b2.d - 1, b2.h, b2.i);
                    str = "STOP:" + b2.f177a + " --- limit:" + b2.f179c + "  count:" + (b2.d - 1) + "  restore:" + b2.h + "  startSerialNumber:" + b2.f180g + "  registerSerialNumber:" + b2.f;
                }
                com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", str);
                return true;
            } catch (Exception e) {
                Log.d("CrashDefend", e.getMessage(), e);
            }
        }
        return false;
    }

    private synchronized b b(b bVar, CrashDefendCallback crashDefendCallback) {
        b bVar2 = null;
        if (this.h.size() > 0) {
            Iterator<b> it = this.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b next = it.next();
                if (next != null && next.f177a.equals(bVar.f177a)) {
                    if (!next.f178b.equals(bVar.f178b)) {
                        next.f178b = bVar.f178b;
                        next.f179c = bVar.f179c;
                        next.e = bVar.e;
                        next.d = 0;
                        next.h = 0;
                        next.i = 0L;
                    }
                    if (next.j) {
                        com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", "SDK " + bVar.f177a + " has been registered");
                        return null;
                    }
                    next.j = true;
                    next.k = crashDefendCallback;
                    next.f = this.f171c.f173a;
                    bVar2 = next;
                }
            }
        }
        if (bVar2 == null) {
            bVar2 = (b) bVar.clone();
            bVar2.j = true;
            bVar2.k = crashDefendCallback;
            bVar2.d = 0;
            bVar2.f = this.f171c.f173a;
            this.h.add(bVar2);
        }
        return bVar2;
    }

    private void b() {
        String str;
        String str2;
        this.d = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.h) {
            for (b bVar : this.h) {
                if (bVar.d >= bVar.f179c) {
                    arrayList.add(bVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b bVar2 = (b) it.next();
                if (bVar2.h < 5) {
                    long j = this.f171c.f173a - this.f172g[bVar2.h];
                    long j2 = (bVar2.f180g - j) + 1;
                    com.alibaba.sdk.android.crashdefend.c.b.a("CrashDefend", "after restart " + j2 + " times, sdk will be restore");
                    bVar2.i = j2;
                    if (bVar2.f180g < j) {
                        this.d = bVar2;
                        break;
                    }
                } else {
                    com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", "SDK " + bVar2.f177a + " has been closed");
                }
            }
            b bVar3 = this.d;
            if (bVar3 == null) {
                str = "CrashDefend";
                str2 = "NO SDK restore";
            } else {
                bVar3.h++;
                str = "CrashDefend";
                str2 = this.d.f177a + " will restore --- startSerialNumber:" + this.d.f180g + "   crashCount:" + this.d.d;
            }
            com.alibaba.sdk.android.crashdefend.c.b.b(str, str2);
        }
    }

    private void b(b bVar) {
        if (bVar == null) {
            return;
        }
        d(bVar);
        if (bVar.k != null) {
            bVar.k.onSdkStart(bVar.f179c, bVar.d - 1, bVar.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.d = 0;
        bVar.h = 0;
    }

    private void d(b bVar) {
        if (bVar == null) {
            return;
        }
        this.e.execute(new RunnableC0031a(bVar, bVar.e));
    }

    public boolean a(String str, String str2, int i, int i2, CrashDefendCallback crashDefendCallback) {
        b bVar = new b();
        bVar.f177a = str;
        bVar.f178b = str2;
        bVar.f179c = i;
        bVar.e = i2;
        return a(bVar, crashDefendCallback);
    }
}
