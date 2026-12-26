package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final LogLevel f304a = LogLevel.WARN;

    /* renamed from: b, reason: collision with root package name */
    private boolean f305b = true;

    /* renamed from: c, reason: collision with root package name */
    private LogLevel f306c = f304a;

    public void a(LogLevel logLevel) {
        this.f306c = logLevel;
    }

    public void a(boolean z) {
        this.f305b = z;
    }

    public boolean b(LogLevel logLevel) {
        return this.f305b && logLevel.ordinal() >= this.f306c.ordinal();
    }
}
