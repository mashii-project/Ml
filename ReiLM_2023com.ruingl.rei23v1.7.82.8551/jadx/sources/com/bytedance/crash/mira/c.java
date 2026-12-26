package com.bytedance.crash.mira;

import org.json.JSONArray;

/* compiled from: NpthMiraApi.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    static a f1936a;

    /* renamed from: b, reason: collision with root package name */
    private static InterfaceC0082c f1937b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1938c;

    /* compiled from: NpthMiraApi.java */
    /* loaded from: classes.dex */
    interface a {
        void setMiraCallbackImpl(b bVar);
    }

    /* compiled from: NpthMiraApi.java */
    /* loaded from: classes.dex */
    public static class b {
        public void onPluginInstallResult(String str, boolean z) {
        }

        public void onPluginLoaded(String str) {
        }
    }

    /* compiled from: NpthMiraApi.java */
    /* renamed from: com.bytedance.crash.mira.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0082c {
        JSONArray getPluginInfo();
    }

    public static void setPluginInfoCallback(InterfaceC0082c interfaceC0082c) {
        f1937b = interfaceC0082c;
    }

    public static JSONArray getPluginInfo() {
        try {
            InterfaceC0082c interfaceC0082c = f1937b;
            if (interfaceC0082c == null) {
                return null;
            }
            return interfaceC0082c.getPluginInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean miraInited() {
        return f1938c;
    }

    public static void setMiraInited() {
        f1938c = true;
    }

    public static void registerMiraCallback(b bVar) {
        a aVar = f1936a;
        if (aVar != null) {
            try {
                aVar.setMiraCallbackImpl(bVar);
            } catch (Throwable unused) {
            }
        }
    }

    static void a(a aVar) {
        f1936a = aVar;
    }
}
