package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f3296a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(e eVar) {
        this.f3296a = eVar;
    }

    @Override // com.google.android.play.core.splitcompat.i
    public final void a(j jVar, File file, boolean z) throws IOException {
        this.f3296a.f3298b.add(file);
        if (z) {
            return;
        }
        this.f3296a.f3299c.set(false);
    }
}
