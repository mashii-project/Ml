package com.google.android.play.core.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class h<ResultT> {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3450a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue<g<ResultT>> f3451b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3452c;

    public final void a(g<ResultT> gVar) {
        synchronized (this.f3450a) {
            if (this.f3451b == null) {
                this.f3451b = new ArrayDeque();
            }
            this.f3451b.add(gVar);
        }
    }

    public final void b(Task<ResultT> task) {
        g<ResultT> poll;
        synchronized (this.f3450a) {
            if (this.f3451b != null && !this.f3452c) {
                this.f3452c = true;
                while (true) {
                    synchronized (this.f3450a) {
                        poll = this.f3451b.poll();
                        if (poll == null) {
                            this.f3452c = false;
                            return;
                        }
                    }
                    poll.a(task);
                }
            }
        }
    }
}
