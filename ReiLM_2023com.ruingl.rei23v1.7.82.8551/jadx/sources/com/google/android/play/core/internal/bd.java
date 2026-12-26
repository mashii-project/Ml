package com.google.android.play.core.internal;

import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bd implements bc {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f3234a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bd(byte[] bArr) {
    }

    @Override // com.google.android.play.core.internal.bc
    public final Object[] a(Object obj, List list, List list2) {
        return (Object[]) (this.f3234a != 0 ? bh.b(obj, "makePathElements", Object[].class, List.class, list, File.class, null, List.class, list2) : bh.a(obj, "makePathElements", Object[].class, List.class, list));
    }
}
