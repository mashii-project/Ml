package com.bytedance.apm;

import java.util.List;

/* compiled from: LooperMonitorApi.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static a f868a;

    /* compiled from: LooperMonitorApi.java */
    /* loaded from: classes.dex */
    public interface a {
        List<com.bytedance.crash.entity.f> dumpMainLooperHistoryMsg();

        com.bytedance.crash.entity.f getDispatchingMsg();
    }

    public static a getLooperMonitorImpl() {
        return f868a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(a aVar) {
        f868a = aVar;
    }
}
