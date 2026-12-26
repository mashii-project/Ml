package com.google.android.play.core.internal;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bb implements az {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f3233a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bb() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bb(byte[] bArr) {
    }

    @Override // com.google.android.play.core.internal.az
    public final Object[] a(Object obj, ArrayList arrayList, File file, ArrayList arrayList2) {
        return (Object[]) (this.f3233a != 0 ? bh.b(obj, "makeDexElements", Object[].class, ArrayList.class, arrayList, File.class, file, ArrayList.class, arrayList2) : bh.b(obj, "makePathElements", Object[].class, List.class, arrayList, File.class, file, List.class, arrayList2));
    }
}
