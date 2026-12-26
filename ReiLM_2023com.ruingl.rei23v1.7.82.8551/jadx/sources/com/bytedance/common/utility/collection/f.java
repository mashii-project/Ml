package com.bytedance.common.utility.collection;

import android.database.DataSetObserver;
import java.util.Iterator;

/* compiled from: WeakDataSetObservable.java */
/* loaded from: classes.dex */
public class f<T extends DataSetObserver> {

    /* renamed from: a, reason: collision with root package name */
    protected final e<T> f1708a = new e<>();

    public void registerObserver(T t) {
        if (t == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.f1708a) {
            this.f1708a.add(t);
        }
    }

    public void unregisterObserver(T t) {
        if (t == null) {
            throw new IllegalArgumentException("The observer is null.");
        }
        synchronized (this.f1708a) {
            this.f1708a.remove(t);
        }
    }

    public void unregisterAll() {
        synchronized (this.f1708a) {
            this.f1708a.clear();
        }
    }

    public void notifyChanged() {
        synchronized (this.f1708a) {
            Iterator<T> it = this.f1708a.iterator();
            while (it.hasNext()) {
                it.next().onChanged();
            }
        }
    }

    public void notifyInvalidated() {
        synchronized (this.f1708a) {
            Iterator<T> it = this.f1708a.iterator();
            while (it.hasNext()) {
                it.next().onInvalidated();
            }
        }
    }
}
