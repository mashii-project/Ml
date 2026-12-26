package com.bytedance.apm.maps;

import java.util.Map;

/* compiled from: ApmMapsInfoApi.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static InterfaceC0049a f928a;

    /* compiled from: ApmMapsInfoApi.java */
    /* renamed from: com.bytedance.apm.maps.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0049a {
        void addInfo(Map<Object, Object> map);
    }

    public static void addMapInfo(Map<Object, Object> map) {
        InterfaceC0049a interfaceC0049a = f928a;
        if (interfaceC0049a != null) {
            try {
                interfaceC0049a.addInfo(map);
            } catch (Throwable unused) {
            }
        }
    }

    public static void SetCallback(InterfaceC0049a interfaceC0049a) {
        if (interfaceC0049a != null) {
            f928a = interfaceC0049a;
        }
    }
}
