package com.google.android.play.core.internal;

import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class af<StateT> {

    /* renamed from: a, reason: collision with root package name */
    protected final Set<StateUpdatedListener<StateT>> f3205a = new HashSet();

    public final synchronized void a(StateUpdatedListener<StateT> stateUpdatedListener) {
        this.f3205a.add(stateUpdatedListener);
    }

    public final synchronized void b(StateUpdatedListener<StateT> stateUpdatedListener) {
        this.f3205a.remove(stateUpdatedListener);
    }

    public final synchronized void c(StateT statet) {
        Iterator<StateUpdatedListener<StateT>> it = this.f3205a.iterator();
        while (it.hasNext()) {
            it.next().onStateUpdate(statet);
        }
    }
}
