package com.bytedance.apm.npth;

import java.util.Map;

/* compiled from: NpthUtil.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static c f933a;

    /* renamed from: b, reason: collision with root package name */
    private static b f934b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f935c;

    /* compiled from: NpthUtil.java */
    /* renamed from: com.bytedance.apm.npth.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0050a {
        Map<String, String> getUserData();
    }

    /* compiled from: NpthUtil.java */
    /* loaded from: classes.dex */
    public interface b {
        void startMonitor();
    }

    /* compiled from: NpthUtil.java */
    /* loaded from: classes.dex */
    public interface c {
        void addAttachUserData(InterfaceC0050a interfaceC0050a);

        void addTags(Map<String, String> map);
    }

    public static void setMonitorListener(b bVar) {
        f934b = bVar;
    }

    public static void startMonitor() {
        b bVar;
        if (f935c || (bVar = f934b) == null) {
            return;
        }
        bVar.startMonitor();
        f935c = true;
    }

    public static void setNpthCallback(c cVar) {
        f933a = cVar;
    }

    public static void addNpthTags(Map<String, String> map) {
        c cVar = f933a;
        if (cVar != null) {
            cVar.addTags(map);
        }
    }

    public static void addNpthUserData(InterfaceC0050a interfaceC0050a) {
        c cVar = f933a;
        if (cVar != null) {
            cVar.addAttachUserData(interfaceC0050a);
        }
    }
}
