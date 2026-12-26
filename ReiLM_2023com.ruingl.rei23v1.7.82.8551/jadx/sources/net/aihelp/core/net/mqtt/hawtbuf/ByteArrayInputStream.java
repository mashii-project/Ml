package net.aihelp.core.net.mqtt.hawtbuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* loaded from: classes3.dex */
public class ByteArrayInputStream extends InputStream {
    byte[] buffer;
    int limit;
    int mark;
    int pos;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public ByteArrayInputStream(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public ByteArrayInputStream(Buffer buffer) {
        this(buffer.getData(), buffer.getOffset(), buffer.getLength());
    }

    public ByteArrayInputStream(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.mark = i;
        this.pos = i;
        this.limit = i + i2;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = this.pos;
        if (i >= this.limit) {
            return -1;
        }
        byte[] bArr = this.buffer;
        this.pos = i + 1;
        return bArr[i] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3 = this.pos;
        int i4 = this.limit;
        if (i3 >= i4) {
            return -1;
        }
        int min = Math.min(i2, i4 - i3);
        if (min > 0) {
            System.arraycopy(this.buffer, this.pos, bArr, i, min);
            this.pos += min;
        }
        return min;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        if (this.pos >= this.limit) {
            return -1L;
        }
        long min = Math.min(j, r1 - r0);
        if (min > 0) {
            this.pos = (int) (this.pos + min);
        }
        return min;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.limit - this.pos;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.mark = this.pos;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.pos = this.mark;
    }
}
