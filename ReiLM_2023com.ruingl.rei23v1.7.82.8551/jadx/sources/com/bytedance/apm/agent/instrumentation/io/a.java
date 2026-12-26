package com.bytedance.apm.agent.instrumentation.io;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: CountingInputStream.java */
/* loaded from: classes.dex */
public final class a extends InputStream implements f {
    private static final int f = 2048;

    /* renamed from: g, reason: collision with root package name */
    private static final com.bytedance.apm.agent.logging.a f389g = com.bytedance.apm.agent.logging.b.getAgentLog();

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f390a;

    /* renamed from: b, reason: collision with root package name */
    private long f391b;

    /* renamed from: c, reason: collision with root package name */
    private final e f392c;
    private final ByteBuffer d;
    private boolean e;

    public a(InputStream inputStream) {
        this.f391b = 0L;
        this.f392c = new e();
        this.e = false;
        this.f390a = inputStream;
        this.d = null;
    }

    public a(InputStream inputStream, boolean z) {
        this.f391b = 0L;
        this.f392c = new e();
        this.e = false;
        this.f390a = inputStream;
        this.e = z;
        if (z) {
            this.d = ByteBuffer.allocate(2048);
            fillBuffer();
        } else {
            this.d = null;
        }
    }

    @Override // com.bytedance.apm.agent.instrumentation.io.f
    public void addStreamCompleteListener(d dVar) {
        this.f392c.addStreamCompleteListener(dVar);
    }

    @Override // com.bytedance.apm.agent.instrumentation.io.f
    public void removeStreamCompleteListener(d dVar) {
        this.f392c.removeStreamCompleteListener(dVar);
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.e) {
            synchronized (this.d) {
                if (a(1L)) {
                    int a2 = a();
                    if (a2 >= 0) {
                        this.f391b++;
                    }
                    return a2;
                }
            }
        }
        try {
            int read = this.f390a.read();
            if (read >= 0) {
                this.f391b++;
            } else {
                c();
            }
            return read;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        if (this.e) {
            synchronized (this.d) {
                if (a(length)) {
                    int a2 = a(bArr);
                    if (a2 >= 0) {
                        this.f391b += a2;
                        return a2;
                    }
                    throw new IOException("readBufferBytes failed");
                }
                int remaining = this.d.remaining();
                if (remaining > 0) {
                    i = a(bArr, 0, remaining);
                    if (i < 0) {
                        throw new IOException("partial read from buffer failed");
                    }
                    length -= i;
                    this.f391b += i;
                }
            }
        }
        try {
            int read = this.f390a.read(bArr, i, length);
            if (read >= 0) {
                this.f391b += read;
                return read + i;
            }
            if (i > 0) {
                return i;
            }
            c();
            return read;
        } catch (IOException e) {
            f389g.error(e.toString());
            System.out.println("NOTIFY STREAM ERROR: " + e);
            e.printStackTrace();
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3 = 0;
        if (this.e) {
            synchronized (this.d) {
                if (a(i2)) {
                    int a2 = a(bArr, i, i2);
                    if (a2 >= 0) {
                        this.f391b += a2;
                        return a2;
                    }
                    throw new IOException("readBufferBytes failed");
                }
                int remaining = this.d.remaining();
                if (remaining > 0) {
                    i3 = a(bArr, i, remaining);
                    if (i3 < 0) {
                        throw new IOException("partial read from buffer failed");
                    }
                    i2 -= i3;
                    this.f391b += i3;
                }
            }
        }
        try {
            int read = this.f390a.read(bArr, i + i3, i2);
            if (read >= 0) {
                this.f391b += read;
                return read + i3;
            }
            if (i3 > 0) {
                return i3;
            }
            c();
            return read;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (this.e) {
            synchronized (this.d) {
                if (a(j)) {
                    this.d.position((int) j);
                    this.f391b += j;
                    return j;
                }
                j -= this.d.remaining();
                if (j > 0) {
                    ByteBuffer byteBuffer = this.d;
                    byteBuffer.position(byteBuffer.remaining());
                } else {
                    throw new IOException("partial read from buffer (skip) failed");
                }
            }
        }
        try {
            long skip = this.f390a.skip(j);
            this.f391b += skip;
            return skip;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        try {
            return (this.e ? this.d.remaining() : 0) + this.f390a.available();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f390a.close();
            c();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        if (markSupported()) {
            this.f390a.mark(i);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f390a.markSupported();
    }

    @Override // java.io.InputStream
    public void reset() {
        if (markSupported()) {
            try {
                this.f390a.reset();
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }
    }

    private int a() {
        if (b()) {
            return -1;
        }
        return this.d.get();
    }

    private int a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    private int a(byte[] bArr, int i, int i2) {
        if (b()) {
            return -1;
        }
        int remaining = this.d.remaining();
        this.d.get(bArr, i, i2);
        return remaining - this.d.remaining();
    }

    private boolean a(long j) {
        return ((long) this.d.remaining()) >= j;
    }

    private boolean b() {
        return !this.d.hasRemaining();
    }

    public void fillBuffer() {
        int i;
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer == null || !byteBuffer.hasArray()) {
            return;
        }
        synchronized (this.d) {
            try {
                i = this.f390a.read(this.d.array(), 0, this.d.capacity());
            } catch (IOException e) {
                f389g.error(e.toString());
                i = 0;
            }
            if (i <= 0) {
                this.d.limit(0);
            } else if (i < this.d.capacity()) {
                this.d.limit(i);
            }
        }
    }

    private void c() {
        if (this.f392c.isComplete()) {
            return;
        }
        this.f392c.notifyStreamComplete(new c(this, this.f391b));
    }

    private void a(Exception exc) {
        if (this.f392c.isComplete()) {
            return;
        }
        this.f392c.notifyStreamError(new c(this, this.f391b, exc));
    }

    public void setBufferingEnabled(boolean z) {
        this.e = z;
    }

    public String getBufferAsString() {
        String str;
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer == null) {
            return "";
        }
        synchronized (byteBuffer) {
            byte[] bArr = new byte[this.d.limit()];
            for (int i = 0; i < this.d.limit(); i++) {
                bArr[i] = this.d.get(i);
            }
            str = new String(bArr);
        }
        return str;
    }
}
