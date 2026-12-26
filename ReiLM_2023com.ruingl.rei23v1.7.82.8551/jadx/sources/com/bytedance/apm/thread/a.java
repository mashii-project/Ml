package com.bytedance.apm.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ApmHandlerThread.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static HashSet<HandlerThread> f1060a = new HashSet<>();

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f1061b = new Handler(Looper.getMainLooper());

    public static Handler getDefaultMainHandler() {
        return f1061b;
    }

    public static HandlerThread getNewHandlerThread(String str) {
        return getNewHandlerThread(str, -1);
    }

    public static HandlerThread getNewHandlerThread(String str, int i) {
        Iterator<HandlerThread> it = f1060a.iterator();
        while (it.hasNext()) {
            if (!it.next().isAlive()) {
                it.remove();
            }
        }
        HandlerThread handlerThread = new HandlerThread(str);
        if (i != -1) {
            handlerThread.setPriority(i);
        }
        handlerThread.start();
        f1060a.add(handlerThread);
        return handlerThread;
    }

    public static d getThreadWithHandler(String str) {
        d dVar = new d(str);
        dVar.start();
        return dVar;
    }
}
