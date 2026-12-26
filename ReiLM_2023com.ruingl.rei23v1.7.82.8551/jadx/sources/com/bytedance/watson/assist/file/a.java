package com.bytedance.watson.assist.file;

import java.io.File;

/* compiled from: BaseStatFile.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* renamed from: b, reason: collision with root package name */
    private String f2787b;

    /* renamed from: a, reason: collision with root package name */
    protected b f2786a = null;

    /* renamed from: c, reason: collision with root package name */
    private File f2788c = null;

    protected b a(File file) {
        return null;
    }

    public a(String str) {
        this.f2787b = null;
        this.f2787b = str;
    }

    public b refresh() {
        if (this.f2787b == null) {
            com.bytedance.watson.assist.utils.b.w("refresh and path null");
            return null;
        }
        if (this.f2788c == null) {
            this.f2788c = new File(this.f2787b);
        }
        b a2 = a(this.f2788c);
        this.f2786a = a2;
        return a2;
    }

    public b getInfo() {
        return this.f2786a;
    }

    public String toString() {
        return "BaseStatFile{mPath='" + this.f2787b + "', mFile=" + this.f2788c + ", mLastInfo=" + this.f2786a + '}';
    }
}
