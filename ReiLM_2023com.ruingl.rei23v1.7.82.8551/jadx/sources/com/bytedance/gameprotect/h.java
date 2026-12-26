package com.bytedance.gameprotect;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class h {
    private static volatile h d;

    /* renamed from: b, reason: collision with root package name */
    private String f2429b;

    /* renamed from: a, reason: collision with root package name */
    private volatile int f2428a = 0;

    /* renamed from: c, reason: collision with root package name */
    private List<IEmulatorCallback> f2430c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IEmulatorCallback f2431a;

        a(IEmulatorCallback iEmulatorCallback) {
            this.f2431a = iEmulatorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.a().c(this.f2431a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IEmulatorCallback f2432a;

        b(IEmulatorCallback iEmulatorCallback) {
            this.f2432a = iEmulatorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.a().a(this.f2432a);
        }
    }

    /* loaded from: classes.dex */
    static class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2433a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2434b;

        c(String str, int i) {
            this.f2433a = str;
            this.f2434b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.a().a(this.f2433a, this.f2434b);
        }
    }

    private h() {
    }

    static /* synthetic */ h a() {
        return b();
    }

    public static void a(int i, int i2, String str) {
        if (i != 1) {
            return;
        }
        j.a(new c(str, i2));
    }

    public static void a(IEmulatorCallback iEmulatorCallback, long j) {
        j.a(new a(iEmulatorCallback));
        if (j != 0) {
            j.a(new b(iEmulatorCallback), j);
        }
    }

    private static synchronized h b() {
        h hVar;
        synchronized (h.class) {
            if (d == null) {
                d = new h();
            }
            hVar = d;
        }
        return hVar;
    }

    private void b(IEmulatorCallback iEmulatorCallback) {
        String str;
        boolean z = true;
        if (this.f2428a == 1) {
            str = this.f2429b;
            z = false;
        } else {
            if (this.f2428a != 2) {
                iEmulatorCallback.OnFailure(this.f2429b);
                return;
            }
            str = this.f2429b;
        }
        iEmulatorCallback.OnSuccess(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(IEmulatorCallback iEmulatorCallback) {
        synchronized (h.class) {
            if (this.f2428a == 0) {
                this.f2430c.add(iEmulatorCallback);
            } else {
                b(iEmulatorCallback);
            }
        }
    }

    public void a(IEmulatorCallback iEmulatorCallback) {
        synchronized (h.class) {
            if (this.f2428a == 0) {
                iEmulatorCallback.OnFailure("GP_Emulator_Err_TimeOut");
                this.f2430c.remove(iEmulatorCallback);
            }
        }
    }

    public void a(String str, int i) {
        synchronized (h.class) {
            this.f2428a = i;
            this.f2429b = str;
            Iterator<IEmulatorCallback> it = this.f2430c.iterator();
            while (it.hasNext()) {
                b(it.next());
                it.remove();
            }
        }
    }
}
