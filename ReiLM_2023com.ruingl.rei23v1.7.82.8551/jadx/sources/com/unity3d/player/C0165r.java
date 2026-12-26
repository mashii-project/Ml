package com.unity3d.player;

import android.app.Activity;
import android.content.Context;
import com.unity3d.player.q;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.unity3d.player.r, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0165r {

    /* renamed from: a, reason: collision with root package name */
    private UnityPlayer f3997a;

    /* renamed from: c, reason: collision with root package name */
    private a f3999c;

    /* renamed from: b, reason: collision with root package name */
    private Context f3998b = null;
    private final Semaphore d = new Semaphore(0);
    private final Lock e = new ReentrantLock();
    private q f = null;

    /* renamed from: g, reason: collision with root package name */
    private int f4000g = 2;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.unity3d.player.r$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4001a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4002b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4003c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;
        final /* synthetic */ long f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f4004g;

        AnonymousClass1(String str, int i, int i2, int i3, boolean z, long j, long j2) {
            this.f4001a = str;
            this.f4002b = i;
            this.f4003c = i2;
            this.d = i3;
            this.e = z;
            this.f = j;
            this.f4004g = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C0165r.this.f != null) {
                g.Log(5, "Video already playing");
                C0165r.this.f4000g = 2;
                C0165r.this.d.release();
            } else {
                C0165r.this.f = new q(C0165r.this.f3998b, this.f4001a, this.f4002b, this.f4003c, this.d, this.e, this.f, this.f4004g, new q.a() { // from class: com.unity3d.player.r.1.1
                    @Override // com.unity3d.player.q.a
                    public final void a(int i) {
                        C0165r.this.e.lock();
                        C0165r.this.f4000g = i;
                        if (i == 3 && C0165r.this.i) {
                            C0165r.this.runOnUiThread(new Runnable() { // from class: com.unity3d.player.r.1.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0165r.this.d();
                                    C0165r.this.f3997a.resume();
                                }
                            });
                        }
                        if (i != 0) {
                            C0165r.this.d.release();
                        }
                        C0165r.this.e.unlock();
                    }
                });
                if (C0165r.this.f != null) {
                    C0165r.this.f3997a.addView(C0165r.this.f);
                }
            }
        }
    }

    /* renamed from: com.unity3d.player.r$a */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0165r(UnityPlayer unityPlayer) {
        this.f3997a = null;
        this.f3997a = unityPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        q qVar = this.f;
        if (qVar != null) {
            this.f3997a.removeViewFromPlayer(qVar);
            this.i = false;
            this.f.destroyPlayer();
            this.f = null;
            a aVar = this.f3999c;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    static /* synthetic */ boolean h(C0165r c0165r) {
        c0165r.i = true;
        return true;
    }

    public final void a() {
        this.e.lock();
        q qVar = this.f;
        if (qVar != null) {
            if (this.f4000g == 0) {
                qVar.CancelOnPrepare();
            } else if (this.i) {
                boolean a2 = qVar.a();
                this.h = a2;
                if (!a2) {
                    this.f.pause();
                }
            }
        }
        this.e.unlock();
    }

    public final boolean a(Context context, String str, int i, int i2, int i3, boolean z, long j, long j2, a aVar) {
        this.e.lock();
        this.f3999c = aVar;
        this.f3998b = context;
        this.d.drainPermits();
        this.f4000g = 2;
        runOnUiThread(new AnonymousClass1(str, i, i2, i3, z, j, j2));
        boolean z2 = false;
        try {
            this.e.unlock();
            this.d.acquire();
            this.e.lock();
            if (this.f4000g != 2) {
                z2 = true;
            }
        } catch (InterruptedException unused) {
        }
        runOnUiThread(new Runnable() { // from class: com.unity3d.player.r.2
            @Override // java.lang.Runnable
            public final void run() {
                C0165r.this.f3997a.pause();
            }
        });
        runOnUiThread((!z2 || this.f4000g == 3) ? new Runnable() { // from class: com.unity3d.player.r.4
            @Override // java.lang.Runnable
            public final void run() {
                C0165r.this.d();
                C0165r.this.f3997a.resume();
            }
        } : new Runnable() { // from class: com.unity3d.player.r.3
            @Override // java.lang.Runnable
            public final void run() {
                if (C0165r.this.f != null) {
                    C0165r.this.f3997a.addViewToPlayer(C0165r.this.f, true);
                    C0165r.h(C0165r.this);
                    C0165r.this.f.requestFocus();
                }
            }
        });
        this.e.unlock();
        return z2;
    }

    public final void b() {
        this.e.lock();
        q qVar = this.f;
        if (qVar != null && this.i && !this.h) {
            qVar.start();
        }
        this.e.unlock();
    }

    public final void c() {
        this.e.lock();
        q qVar = this.f;
        if (qVar != null) {
            qVar.updateVideoLayout();
        }
        this.e.unlock();
    }

    protected final void runOnUiThread(Runnable runnable) {
        Context context = this.f3998b;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            g.Log(5, "Not running from an Activity; Ignoring execution request...");
        }
    }
}
