package com.oplus.ocs.base.task;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes2.dex */
public final class q<TResult> {

    /* renamed from: a, reason: collision with root package name */
    private Object f3590a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue<b<TResult>> f3591b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3592c;

    public final void a(b<TResult> bVar) {
        com.oplus.ocs.base.utils.d.a(bVar, "Cancellable is not be null");
        synchronized (this.f3590a) {
            if (this.f3591b == null) {
                this.f3591b = new ArrayDeque();
            }
            this.f3591b.add(bVar);
        }
    }

    public final void a(Task<TResult> task) {
        b<TResult> poll;
        com.oplus.ocs.base.utils.d.a(task, "Task is not be null");
        synchronized (this.f3590a) {
            if (this.f3591b != null && !this.f3592c) {
                this.f3592c = true;
                while (true) {
                    synchronized (this.f3590a) {
                        poll = this.f3591b.poll();
                        if (poll == null) {
                            this.f3592c = false;
                            return;
                        }
                    }
                    poll.a(task);
                }
            }
        }
    }
}
