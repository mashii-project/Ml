package com.bytedance.crash.upload;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* compiled from: DataWithoutCloseStream.java */
/* loaded from: classes.dex */
class h extends DataOutputStream {
    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public h(OutputStream outputStream) {
        super(outputStream);
    }

    public void realClose() {
        super.close();
    }
}
