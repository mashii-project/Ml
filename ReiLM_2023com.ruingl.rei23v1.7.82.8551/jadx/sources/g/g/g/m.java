package g.g.g;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes3.dex */
public final class m extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static HandlerThread f4018a;

    /* renamed from: g, reason: collision with root package name */
    public static m f4019g;

    /* loaded from: classes3.dex */
    public static final class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public g.g.g.e.g f4020a;

        /* renamed from: g, reason: collision with root package name */
        public int f4021g;
        public Bundle m;

        public g(int i, g.g.g.e.g gVar, Bundle bundle) {
            this.f4021g = i;
            this.f4020a = gVar;
            this.m = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4021g != 1) {
                return;
            }
            int i = this.m.getInt("thermal_level");
            g.g.g.e.g gVar = this.f4020a;
            if (gVar instanceof a.r.g.e.g) {
                ((a.r.g.e.g) gVar).g(i);
            }
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("GameHelperThread");
        f4018a = handlerThread;
        handlerThread.start();
    }

    public m() {
        super(f4018a.getLooper());
    }

    public static m g() {
        if (f4019g == null) {
            synchronized (m.class) {
                if (f4019g == null) {
                    f4019g = new m();
                }
            }
        }
        return f4019g;
    }
}
