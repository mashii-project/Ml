package com.unity3d.player;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public class GoogleVrApi {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicReference f3836a = new AtomicReference();

    private GoogleVrApi() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        f3836a.set(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(f fVar) {
        f3836a.compareAndSet(null, new GoogleVrProxy(fVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GoogleVrProxy b() {
        return (GoogleVrProxy) f3836a.get();
    }

    public static GoogleVrVideo getGoogleVrVideo() {
        return (GoogleVrVideo) f3836a.get();
    }
}
