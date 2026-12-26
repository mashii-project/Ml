package com.bytedance.framwork.core.sdklog;

import android.content.Context;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LogQueue.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    static final boolean f2347a = false;

    /* renamed from: b, reason: collision with root package name */
    static final String f2348b = "LogQueue";

    /* renamed from: c, reason: collision with root package name */
    private static d f2349c = null;
    private static final int i = 2000;
    private final Context d;
    private final Map<String, a> e;
    private final f f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f2350g;
    private final LinkedList<b> h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2) {
    }

    public static d getInstance(Context context) {
        if (f2349c == null) {
            synchronized (d.class) {
                if (f2349c == null) {
                    f2349c = new d(context);
                }
            }
        }
        return f2349c;
    }

    public static void quit() {
        synchronized (d.class) {
            d dVar = f2349c;
            if (dVar != null) {
                dVar.c();
            }
        }
    }

    private d(Context context) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f2350g = atomicBoolean;
        LinkedList<b> linkedList = new LinkedList<>();
        this.h = linkedList;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.e = new ConcurrentHashMap();
        f fVar = new f(applicationContext, this, linkedList, atomicBoolean);
        this.f = fVar;
        fVar.start();
    }

    public void registerLogHandler(String str, a aVar) {
        if (b() || aVar == null) {
            return;
        }
        this.e.put(str, aVar);
    }

    public void unregisterLogHandler(a aVar) {
        if (b() || aVar == null) {
            return;
        }
        this.e.remove(aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a b(String str) {
        return this.e.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, a> a() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(String str, byte[] bArr) {
        if (b() || bArr == null || bArr.length <= 0 || b(str) == null) {
            return false;
        }
        synchronized (this.h) {
            if (this.f2350g.get()) {
                return false;
            }
            if (this.h.size() >= 2000) {
                this.h.poll();
            }
            boolean add = this.h.add(new b(str, bArr));
            this.f.a();
            return add;
        }
    }

    boolean b() {
        return this.f2350g.get();
    }

    void c() {
        synchronized (this.h) {
            this.h.clear();
        }
        this.f2350g.set(true);
        this.f.b();
    }
}
