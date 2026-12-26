package com.bytedance.android.bytehook;

/* loaded from: classes.dex */
public class ByteHook {
    private static final boolean defaultDebug = false;
    private static final com.bytedance.android.bytehook.a defaultLibLoader = null;
    private static final int defaultMode = c.AUTOMATIC.a();
    private static int initStatus = 1;
    private static boolean inited = false;
    private static final String libName = "bytehook";

    private static native int nativeInit(int i, boolean z);

    private static native void nativeSetDebug(boolean z);

    public static int init() {
        if (inited) {
            return initStatus;
        }
        return init(new b().build());
    }

    public static synchronized int init(a aVar) {
        synchronized (ByteHook.class) {
            if (inited) {
                return initStatus;
            }
            inited = true;
            try {
                if (aVar.getLibLoader() == null) {
                    System.loadLibrary(libName);
                } else {
                    aVar.getLibLoader().loadLibrary(libName);
                }
                try {
                    initStatus = nativeInit(aVar.getMode(), aVar.getDebug());
                } catch (Throwable unused) {
                    initStatus = 101;
                }
                return initStatus;
            } catch (Throwable unused2) {
                initStatus = 100;
                return 100;
            }
        }
    }

    public static void setDebug(boolean z) {
        nativeSetDebug(z);
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.bytehook.a f355a;

        /* renamed from: b, reason: collision with root package name */
        private int f356b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f357c;

        public void setLibLoader(com.bytedance.android.bytehook.a aVar) {
            this.f355a = aVar;
        }

        public com.bytedance.android.bytehook.a getLibLoader() {
            return this.f355a;
        }

        public void setMode(int i) {
            this.f356b = i;
        }

        public int getMode() {
            return this.f356b;
        }

        public void setDebug(boolean z) {
            this.f357c = z;
        }

        public boolean getDebug() {
            return this.f357c;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.bytehook.a f358a = ByteHook.defaultLibLoader;

        /* renamed from: b, reason: collision with root package name */
        private int f359b = ByteHook.defaultMode;

        /* renamed from: c, reason: collision with root package name */
        private boolean f360c = false;

        public b setLibLoader(com.bytedance.android.bytehook.a aVar) {
            this.f358a = aVar;
            return this;
        }

        public b setMode(c cVar) {
            this.f359b = cVar.a();
            return this;
        }

        public b setDebug(boolean z) {
            this.f360c = z;
            return this;
        }

        public a build() {
            a aVar = new a();
            aVar.setLibLoader(this.f358a);
            aVar.setMode(this.f359b);
            aVar.setDebug(this.f360c);
            return aVar;
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        AUTOMATIC(0),
        MANUAL(1);


        /* renamed from: a, reason: collision with root package name */
        private final int f362a;

        c(int i) {
            this.f362a = i;
        }

        int a() {
            return this.f362a;
        }
    }
}
