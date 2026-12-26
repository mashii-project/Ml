package com.bytedance.crash.upload;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private String f2186a;

    /* renamed from: b, reason: collision with root package name */
    private String f2187b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2188c;
    private boolean d;
    private byte[] e;

    private o() {
    }

    public String url() {
        return this.f2186a;
    }

    public String method() {
        return this.f2187b;
    }

    public boolean enableGzip() {
        return this.f2188c;
    }

    public boolean encrypt() {
        return this.d;
    }

    public byte[] postBytes() {
        return this.e;
    }

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2189a;

        /* renamed from: b, reason: collision with root package name */
        private String f2190b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2191c;
        private boolean d;
        private byte[] e;

        public a url(String str) {
            this.f2189a = str;
            return this;
        }

        public a method(String str) {
            this.f2190b = str;
            return this;
        }

        public a enableGzip(boolean z) {
            this.f2191c = z;
            return this;
        }

        public a encrypt(boolean z) {
            this.d = z;
            return this;
        }

        public a postBytes(byte[] bArr) {
            this.e = bArr;
            return this;
        }

        public o build() {
            o oVar = new o();
            oVar.f2186a = this.f2189a;
            oVar.f2187b = this.f2190b;
            oVar.f2188c = this.f2191c;
            oVar.d = this.d;
            oVar.e = this.e;
            return oVar;
        }
    }
}
