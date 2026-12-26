package com.bytedance.crash.upload;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* compiled from: CountableOutputStream.java */
/* loaded from: classes.dex */
public class b extends FilterOutputStream {
    public long mCount;
    public long mLastCount;

    public b(OutputStream outputStream) {
        super(outputStream);
        this.mCount = 0L;
        this.mLastCount = 0L;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        this.mCount++;
        this.out.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.mCount += i2;
        this.out.write(bArr, i, i2);
    }

    public long count() {
        long j = this.mCount;
        long j2 = j - this.mLastCount;
        this.mLastCount = j;
        return j2;
    }

    public long length() {
        return this.mCount;
    }
}
