package com.unity3d.player;

import android.os.Build;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    static final boolean f3961a;

    /* renamed from: b, reason: collision with root package name */
    static final boolean f3962b;

    /* renamed from: c, reason: collision with root package name */
    static final boolean f3963c;
    static final e d;

    static {
        f3961a = Build.VERSION.SDK_INT >= 21;
        boolean z = Build.VERSION.SDK_INT >= 23;
        f3962b = z;
        f3963c = Build.VERSION.SDK_INT >= 24;
        d = z ? new h() : null;
    }
}
