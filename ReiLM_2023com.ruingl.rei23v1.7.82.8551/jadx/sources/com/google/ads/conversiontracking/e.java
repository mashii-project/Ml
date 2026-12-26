package com.google.ads.conversiontracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.conversiontracking.g;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    private Context f2841c;
    private f f;

    /* renamed from: a, reason: collision with root package name */
    private final Object f2839a = new Object();
    private boolean d = true;
    private boolean e = false;

    /* renamed from: b, reason: collision with root package name */
    private final List<d> f2840b = new LinkedList();

    public e(Context context) {
        this.f2841c = context;
        this.f = new f(context);
        new Thread(new b()).start();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        long b2 = (g.b(context) + 300000) - g.a();
        scheduledThreadPoolExecutor.scheduleAtFixedRate(new a(), b2 > 0 ? b2 : 0L, 300000L, TimeUnit.MILLISECONDS);
    }

    public void a(String str, g.c cVar, boolean z, boolean z2, boolean z3) {
        final d dVar = new d(str, cVar, z, z2);
        synchronized (this.f2839a) {
            if (!z3) {
                a(new Runnable() { // from class: com.google.ads.conversiontracking.e.1
                    @Override // java.lang.Runnable
                    public void run() {
                        e.this.a(dVar);
                    }
                });
                return;
            }
            this.f.b(dVar);
            if (this.e && g.d(this.f2841c)) {
                this.f2840b.add(dVar);
                this.d = true;
                this.f2839a.notify();
            }
        }
    }

    protected void a(Runnable runnable) {
        new Thread(runnable).start();
    }

    /* loaded from: classes2.dex */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (e.this.f2839a) {
                if (e.this.e && g.d(e.this.f2841c) && !e.this.d) {
                    e.this.f2840b.addAll(e.this.f.a(100L));
                    g.c(e.this.f2841c);
                    e.this.d = true;
                    e.this.f2839a.notify();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        protected long f2845a = 0;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            try {
                e.this.e = true;
                while (true) {
                    synchronized (e.this.f2839a) {
                        while (e.this.f2840b.isEmpty()) {
                            e.this.d = false;
                            e.this.f2839a.wait();
                        }
                        e.this.d = true;
                        dVar = (d) e.this.f2840b.remove(0);
                    }
                    if (dVar != null) {
                        if (!g.a(e.this.f2841c, dVar.e, dVar.f, dVar.f2836b)) {
                            e.this.f.a(dVar);
                        } else {
                            int a2 = e.this.a(dVar);
                            if (a2 == 2) {
                                e.this.f.a(dVar);
                                this.f2845a = 0L;
                            } else if (a2 == 0) {
                                e.this.f.c(dVar);
                                a();
                                Thread.sleep(this.f2845a);
                            } else {
                                e.this.f.c(dVar);
                                this.f2845a = 0L;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Log.w("GoogleConversionReporter", "Dispatch thread is interrupted.");
                e.this.e = false;
            }
        }

        private void a() {
            long j = this.f2845a;
            if (j == 0) {
                this.f2845a = 1000L;
            } else {
                this.f2845a = Math.min(j * 2, 60000L);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        r4 = new java.lang.StringBuilder(33);
        r4.append("Receive response code ");
        r4.append(r0);
        android.util.Log.i("GoogleConversionReporter", r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (200 > r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r0 >= 300) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r6 != 2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        b(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        if (r2 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
    
        r2.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int a(d dVar) {
        HttpURLConnection httpURLConnection;
        String valueOf = String.valueOf(dVar.f2838g);
        Log.i("GoogleConversionReporter", valueOf.length() != 0 ? "Pinging: ".concat(valueOf) : new String("Pinging: "));
        HttpURLConnection httpURLConnection2 = null;
        String str = dVar.f2838g;
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i < 5) {
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(60000);
                    httpURLConnection.setUseCaches(false);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (300 > responseCode || responseCode >= 400) {
                        break;
                    }
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (TextUtils.isEmpty(headerField)) {
                        Log.i("GoogleConversionReporter", "Unable to follow redirect, no Location header.");
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return 0;
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    i++;
                    str = headerField;
                    httpURLConnection2 = httpURLConnection;
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnection2 = httpURLConnection;
                    Log.e("GoogleConversionReporter", "Error sending ping", e);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection2 = httpURLConnection;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            } else {
                Log.e("GoogleConversionReporter", "Ping failed; too many redirects.");
                return 1;
            }
        }
    }

    protected void b(d dVar) {
        if (dVar.f2836b || !dVar.f2835a) {
            return;
        }
        g.a(this.f2841c, dVar.e, dVar.f);
    }
}
