package com.bytedance.common.utility.concurrent;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SimpleThreadFactory.java */
/* loaded from: classes.dex */
public class b implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private String f1714a;

    /* renamed from: b, reason: collision with root package name */
    private AtomicInteger f1715b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1716c;

    public b(String str) {
        this(str, false);
    }

    public b(String str, boolean z) {
        this.f1715b = new AtomicInteger();
        this.f1714a = str;
        this.f1716c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f1714a + "-" + this.f1715b.incrementAndGet());
        if (!this.f1716c) {
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
        }
        return thread;
    }
}
