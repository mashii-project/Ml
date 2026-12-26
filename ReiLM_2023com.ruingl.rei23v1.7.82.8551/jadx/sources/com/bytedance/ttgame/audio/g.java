package com.bytedance.ttgame.audio;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: LibsLoader.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    private static final String f2719b = "LibLoader";

    /* renamed from: c, reason: collision with root package name */
    private static final Map<String, Boolean> f2720c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public static b f2718a = null;

    /* compiled from: LibsLoader.java */
    /* loaded from: classes2.dex */
    public interface b {
        boolean a(String str);
    }

    public static boolean a(String str) {
        Map<String, Boolean> map = f2720c;
        Boolean bool = map.get(str);
        boolean z = true;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        synchronized (g.class) {
            Boolean bool2 = map.get(str);
            if (bool2 != null && bool2.booleanValue()) {
                return true;
            }
            try {
                b bVar = f2718a;
                if (bVar != null) {
                    bVar.a(str);
                } else {
                    System.loadLibrary(str);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                c.e(f2719b, th.getMessage(), th);
                z = false;
            }
            c.e(f2719b, "load " + str + " result: " + z);
            f2720c.put(str, Boolean.valueOf(z));
            return z;
        }
    }

    /* compiled from: LibsLoader.java */
    /* loaded from: classes2.dex */
    public static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        b f2721a;

        public a(b bVar) {
            this.f2721a = bVar;
        }

        @Override // com.bytedance.ttgame.audio.g.b
        public boolean a(String str) {
            if (this.f2721a == null) {
                c.e(g.f2719b, "lib loader is null");
                return false;
            }
            if (AudioHook.LIB_NAME.equals(str)) {
                return this.f2721a.a("shadowhook") && this.f2721a.a(AudioHook.LIB_NAME);
            }
            return this.f2721a.a(str);
        }
    }
}
