package com.bytedance.apm.agent.instrumentation.io;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: StreamCompleteListenerManager.java */
/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private boolean f399a = false;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<d> f400b = new ArrayList<>();

    public boolean isComplete() {
        boolean z;
        synchronized (this) {
            z = this.f399a;
        }
        return z;
    }

    public void addStreamCompleteListener(d dVar) {
        synchronized (this.f400b) {
            this.f400b.add(dVar);
        }
    }

    public void removeStreamCompleteListener(d dVar) {
        synchronized (this.f400b) {
            this.f400b.remove(dVar);
        }
    }

    public void notifyStreamComplete(c cVar) {
        if (a()) {
            return;
        }
        Iterator<d> it = b().iterator();
        while (it.hasNext()) {
            it.next().streamComplete(cVar);
        }
    }

    public void notifyStreamError(c cVar) {
        if (a()) {
            return;
        }
        Iterator<d> it = b().iterator();
        while (it.hasNext()) {
            it.next().streamError(cVar);
        }
    }

    private boolean a() {
        boolean isComplete;
        synchronized (this) {
            isComplete = isComplete();
            if (!isComplete) {
                this.f399a = true;
            }
        }
        return isComplete;
    }

    private List<d> b() {
        ArrayList arrayList;
        synchronized (this.f400b) {
            arrayList = new ArrayList(this.f400b);
            this.f400b.clear();
        }
        return arrayList;
    }
}
