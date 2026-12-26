package com.google.android.play.core.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
final class bv {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<bu, List<Throwable>> f3245a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f3246b = new ReferenceQueue<>();

    public final List<Throwable> a(Throwable th) {
        while (true) {
            Reference<? extends Throwable> poll = this.f3246b.poll();
            if (poll == null) {
                break;
            }
            this.f3245a.remove(poll);
        }
        List<Throwable> list = this.f3245a.get(new bu(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f3245a.putIfAbsent(new bu(th, this.f3246b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
