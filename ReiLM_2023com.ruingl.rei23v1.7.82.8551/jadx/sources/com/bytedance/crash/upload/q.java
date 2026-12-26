package com.bytedance.crash.upload;

import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* compiled from: ZipWithZipOutputStream.java */
/* loaded from: classes.dex */
class q extends GZIPOutputStream {
    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.zip.GZIPOutputStream, java.util.zip.DeflaterOutputStream
    public void finish() {
    }

    public q(OutputStream outputStream, int i) {
        super(outputStream, i);
    }

    public q(OutputStream outputStream) {
        super(outputStream);
    }

    public void realClose() {
        super.close();
    }

    public void realFinish() {
        super.finish();
    }
}
