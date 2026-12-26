package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f implements h {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f3300a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f3301b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f3302c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(k kVar, Set set, q qVar) {
        this.f3302c = kVar;
        this.f3300a = set;
        this.f3301b = qVar;
    }

    @Override // com.google.android.play.core.splitcompat.h
    public final void a(ZipFile zipFile, Set<j> set) throws IOException {
        this.f3300a.addAll(k.d(this.f3302c, set, this.f3301b, zipFile));
    }
}
