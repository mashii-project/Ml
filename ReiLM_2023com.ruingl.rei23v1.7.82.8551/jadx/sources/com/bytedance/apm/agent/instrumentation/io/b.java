package com.bytedance.apm.agent.instrumentation.io;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: CountingOutputStream.java */
/* loaded from: classes.dex */
public final class b extends OutputStream implements f {

    /* renamed from: a, reason: collision with root package name */
    private final OutputStream f393a;

    /* renamed from: b, reason: collision with root package name */
    private long f394b = 0;

    /* renamed from: c, reason: collision with root package name */
    private final e f395c = new e();

    public b(OutputStream outputStream) {
        this.f393a = outputStream;
    }

    @Override // com.bytedance.apm.agent.instrumentation.io.f
    public void addStreamCompleteListener(d dVar) {
        this.f395c.addStreamCompleteListener(dVar);
    }

    @Override // com.bytedance.apm.agent.instrumentation.io.f
    public void removeStreamCompleteListener(d dVar) {
        this.f395c.removeStreamCompleteListener(dVar);
    }

    public long getCount() {
        return this.f394b;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        try {
            this.f393a.write(i);
            this.f394b++;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        try {
            this.f393a.write(bArr);
            this.f394b += bArr.length;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        try {
            this.f393a.write(bArr, i, i2);
            this.f394b += i2;
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        try {
            this.f393a.flush();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f393a.close();
            a();
        } catch (IOException e) {
            a(e);
            throw e;
        }
    }

    private void a() {
        if (this.f395c.isComplete()) {
            return;
        }
        this.f395c.notifyStreamComplete(new c(this, this.f394b));
    }

    private void a(Exception exc) {
        if (this.f395c.isComplete()) {
            return;
        }
        this.f395c.notifyStreamError(new c(this, this.f394b, exc));
    }
}
