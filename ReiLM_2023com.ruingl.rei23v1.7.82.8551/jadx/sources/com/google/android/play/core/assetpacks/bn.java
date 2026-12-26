package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes2.dex */
final class bn extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private final cm f3032a = new cm();

    /* renamed from: b, reason: collision with root package name */
    private final File f3033b;

    /* renamed from: c, reason: collision with root package name */
    private final cz f3034c;
    private long d;
    private long e;
    private FileOutputStream f;

    /* renamed from: g, reason: collision with root package name */
    private de f3035g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bn(File file, cz czVar) {
        this.f3033b = file;
        this.f3034c = czVar;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int min;
        while (i2 > 0) {
            if (this.d == 0 && this.e == 0) {
                int a2 = this.f3032a.a(bArr, i, i2);
                if (a2 == -1) {
                    return;
                }
                i += a2;
                i2 -= a2;
                de b2 = this.f3032a.b();
                this.f3035g = b2;
                if (b2.h()) {
                    this.d = 0L;
                    this.f3034c.m(this.f3035g.i(), this.f3035g.i().length);
                    this.e = this.f3035g.i().length;
                } else if (!this.f3035g.c() || this.f3035g.b()) {
                    byte[] i3 = this.f3035g.i();
                    this.f3034c.m(i3, i3.length);
                    this.d = this.f3035g.e();
                } else {
                    this.f3034c.g(this.f3035g.i());
                    File file = new File(this.f3033b, this.f3035g.d());
                    file.getParentFile().mkdirs();
                    this.d = this.f3035g.e();
                    this.f = new FileOutputStream(file);
                }
            }
            if (!this.f3035g.b()) {
                if (this.f3035g.h()) {
                    this.f3034c.i(this.e, bArr, i, i2);
                    this.e += i2;
                    min = i2;
                } else if (this.f3035g.c()) {
                    min = (int) Math.min(i2, this.d);
                    this.f.write(bArr, i, min);
                    long j = this.d - min;
                    this.d = j;
                    if (j == 0) {
                        this.f.close();
                    }
                } else {
                    min = (int) Math.min(i2, this.d);
                    this.f3034c.i((this.f3035g.i().length + this.f3035g.e()) - this.d, bArr, i, min);
                    this.d -= min;
                }
                i += min;
                i2 -= min;
            }
        }
    }
}
