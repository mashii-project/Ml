package com.google.android.play.core.internal;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class bs extends br {

    /* renamed from: a, reason: collision with root package name */
    private final br f3241a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3242b;

    /* renamed from: c, reason: collision with root package name */
    private final long f3243c;

    public bs(br brVar, long j, long j2) {
        this.f3241a = brVar;
        long d = d(j);
        this.f3242b = d;
        this.f3243c = d(d + j2);
    }

    private final long d(long j) {
        if (j < 0) {
            return 0L;
        }
        return j > this.f3241a.a() ? this.f3241a.a() : j;
    }

    @Override // com.google.android.play.core.internal.br
    public final long a() {
        return this.f3243c - this.f3242b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.core.internal.br
    public final InputStream b(long j, long j2) throws IOException {
        long d = d(this.f3242b);
        return this.f3241a.b(d, d(j2 + d) - d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}
