package com.bytedance.gameprotect;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class b extends Thread {

    /* renamed from: a, reason: collision with root package name */
    protected final UserConfig f2424a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f2425b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            tt.g.p.f.n.l.a().a(j.b());
        }
    }

    public b(Context context, UserConfig userConfig) {
        Context applicationContext = context.getApplicationContext();
        this.f2425b = applicationContext;
        this.f2424a = userConfig;
        a(userConfig);
        a(applicationContext);
    }

    static void b() {
        AppLifecycleListener.a();
    }

    static void c() {
        j.a(new a());
    }

    public abstract void a();

    public abstract void a(Context context);

    public abstract void a(UserConfig userConfig);

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        b();
        c();
        a();
        o.a(this.f2425b.getAssets());
        IlIlllIiI.a();
    }
}
