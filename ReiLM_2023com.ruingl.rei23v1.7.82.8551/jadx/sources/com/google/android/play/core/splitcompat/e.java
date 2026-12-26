package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f3297a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f3298b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AtomicBoolean f3299c;
    final /* synthetic */ k d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(k kVar, q qVar, Set set, AtomicBoolean atomicBoolean) {
        this.d = kVar;
        this.f3297a = qVar;
        this.f3298b = set;
        this.f3299c = atomicBoolean;
    }

    @Override // com.google.android.play.core.splitcompat.h
    public final void a(ZipFile zipFile, Set<j> set) throws IOException {
        this.d.f(this.f3297a, set, new d(this));
    }
}
