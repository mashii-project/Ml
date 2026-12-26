package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;

/* loaded from: classes2.dex */
public final class cl extends InputStream {

    /* renamed from: a, reason: collision with root package name */
    private final Enumeration<File> f3090a;

    /* renamed from: b, reason: collision with root package name */
    private InputStream f3091b;

    public cl(Enumeration<File> enumeration) throws IOException {
        this.f3090a = enumeration;
        a();
    }

    final void a() throws IOException {
        InputStream inputStream = this.f3091b;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f3091b = this.f3090a.hasMoreElements() ? new FileInputStream(this.f3090a.nextElement()) : null;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        InputStream inputStream = this.f3091b;
        if (inputStream != null) {
            inputStream.close();
            this.f3091b = null;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f3091b;
            if (inputStream == null) {
                return -1;
            }
            int read = inputStream.read();
            if (read != -1) {
                return read;
            }
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f3091b == null) {
            return -1;
        }
        bArr.getClass();
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        do {
            int read = this.f3091b.read(bArr, i, i2);
            if (read > 0) {
                return read;
            }
            a();
        } while (this.f3091b != null);
        return -1;
    }
}
