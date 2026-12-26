package com.google.android.play.core.common;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f3196a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f3197b = new AtomicBoolean(false);

    private final synchronized void b() {
        this.f3196a.put("assetOnlyUpdates", false);
    }

    public final synchronized boolean a() {
        if (!this.f3197b.get()) {
            b();
        }
        Object obj = this.f3196a.get("assetOnlyUpdates");
        if (!(obj instanceof Boolean)) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
