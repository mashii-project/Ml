package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public final class s implements com.google.android.play.core.internal.ce<Executor> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ int f3175a = 0;

    public s() {
    }

    public s(byte[] bArr) {
    }

    public s(char[] cArr) {
    }

    public s(short[] sArr) {
    }

    public static Executor b() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(k.f3159a);
        com.google.android.play.core.internal.bh.k(newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }

    public static Executor c() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(k.f3160b);
        com.google.android.play.core.internal.bh.k(newSingleThreadExecutor);
        return newSingleThreadExecutor;
    }

    public static be d() {
        return new be();
    }

    public static bo e() {
        return new bo();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.Executor, com.google.android.play.core.assetpacks.be] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.play.core.assetpacks.bo, java.util.concurrent.Executor] */
    @Override // com.google.android.play.core.internal.ce
    public final /* bridge */ /* synthetic */ Executor a() {
        int i = this.f3175a;
        return i != 0 ? i != 1 ? i != 2 ? e() : d() : c() : b();
    }
}
