package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
final class av extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f2983a;

    /* renamed from: b, reason: collision with root package name */
    private long f2984b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public av(InputStream inputStream, long j) {
        this.f2983a = inputStream;
        this.f2984b = j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f2983a.close();
        this.f2984b = 0L;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        long j = this.f2984b;
        if (j <= 0) {
            return -1;
        }
        this.f2984b = j - 1;
        return this.f2983a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.f2984b;
        if (j <= 0) {
            return -1;
        }
        int read = this.f2983a.read(bArr, i, (int) Math.min(i2, j));
        if (read != -1) {
            this.f2984b -= read;
        }
        return read;
    }
}
