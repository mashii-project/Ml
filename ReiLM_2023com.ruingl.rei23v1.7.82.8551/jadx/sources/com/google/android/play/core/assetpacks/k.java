package com.google.android.play.core.assetpacks;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes2.dex */
final /* synthetic */ class k implements ThreadFactory {

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f3161c = 0;

    /* renamed from: b, reason: collision with root package name */
    static final ThreadFactory f3160b = new k(null);

    /* renamed from: a, reason: collision with root package name */
    static final ThreadFactory f3159a = new k();

    private k() {
    }

    private k(byte[] bArr) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return this.f3161c != 0 ? new Thread(runnable, "AssetPackBackgroundExecutor") : new Thread(runnable, "UpdateListenerExecutor");
    }
}
