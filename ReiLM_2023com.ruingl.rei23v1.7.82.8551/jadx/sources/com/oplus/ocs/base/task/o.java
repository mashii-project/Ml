package com.oplus.ocs.base.task;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class o implements Continuation<Void, Task<List<Task<?>>>> {

    /* renamed from: a, reason: collision with root package name */
    private Collection f3588a;

    public o(Collection collection) {
        this.f3588a = collection;
    }

    @Override // com.oplus.ocs.base.task.Continuation
    public final /* synthetic */ Task<List<Task<?>>> then(Task<Void> task) {
        com.oplus.ocs.base.utils.d.a(task);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3588a);
        return Tasks.forResult(arrayList);
    }
}
