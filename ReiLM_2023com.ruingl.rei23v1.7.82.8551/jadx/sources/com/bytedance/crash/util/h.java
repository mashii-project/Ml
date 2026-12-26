package com.bytedance.crash.util;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* compiled from: DigestPrintWriter.java */
/* loaded from: classes.dex */
public class h extends PrintWriter {

    /* renamed from: a, reason: collision with root package name */
    private MessageDigest f2244a;

    /* renamed from: b, reason: collision with root package name */
    private Charset f2245b;

    /* renamed from: c, reason: collision with root package name */
    private a f2246c;

    /* compiled from: DigestPrintWriter.java */
    /* loaded from: classes.dex */
    public static class a {
        public boolean shouldDigest(String str) {
            return true;
        }
    }

    public h(Writer writer, MessageDigest messageDigest) {
        super(writer);
        this.f2244a = messageDigest;
        if (messageDigest != null) {
            this.f2245b = Charset.defaultCharset();
        }
    }

    public h(OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.f2244a = messageDigest;
        this.f2246c = aVar;
        if (messageDigest != null) {
            this.f2245b = Charset.defaultCharset();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        super.write(cArr, i, i2);
        MessageDigest messageDigest = this.f2244a;
        if (messageDigest != null) {
            messageDigest.update(this.f2245b.encode(CharBuffer.wrap(cArr)).array());
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int i) {
        super.write(i);
        MessageDigest messageDigest = this.f2244a;
        if (messageDigest != null) {
            messageDigest.update((byte) i);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i, int i2) {
        super.write(str, i, i2);
        if (this.f2244a != null) {
            a aVar = this.f2246c;
            if (aVar == null || aVar.shouldDigest(str)) {
                this.f2244a.update(this.f2245b.encode(CharBuffer.wrap(str, i, i2 + i)).array());
            }
        }
    }

    public static String getMd5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return ae.byteArrayToHex(messageDigest.digest());
        } catch (Throwable unused) {
            return null;
        }
    }
}
