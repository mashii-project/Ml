package com.alibaba.sdk.android.httpdns.e;

/* loaded from: classes.dex */
public class a implements s {

    /* renamed from: a, reason: collision with root package name */
    private EnumC0033a f218a = EnumC0033a.NORMAL;

    /* renamed from: a, reason: collision with other field name */
    private l f25a;

    /* renamed from: a, reason: collision with other field name */
    private q f26a;

    /* renamed from: com.alibaba.sdk.android.httpdns.e.a$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[EnumC0033a.values().length];
            e = iArr;
            try {
                iArr[EnumC0033a.DISABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[EnumC0033a.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[EnumC0033a.PRE_DISABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.alibaba.sdk.android.httpdns.e.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    enum EnumC0033a {
        NORMAL,
        PRE_DISABLE,
        DISABLE
    }

    public a(com.alibaba.sdk.android.httpdns.h.a aVar) {
        this.f25a = new l(aVar, this);
        this.f26a = new q(aVar, this);
    }

    public e a() {
        return AnonymousClass1.e[this.f218a.ordinal()] != 1 ? this.f25a : this.f26a;
    }

    @Override // com.alibaba.sdk.android.httpdns.e.s
    public void c() {
        EnumC0033a enumC0033a;
        int i = AnonymousClass1.e[this.f218a.ordinal()];
        if (i == 2) {
            enumC0033a = EnumC0033a.PRE_DISABLE;
        } else if (i != 3) {
            return;
        } else {
            enumC0033a = EnumC0033a.DISABLE;
        }
        this.f218a = enumC0033a;
    }

    @Override // com.alibaba.sdk.android.httpdns.e.s
    public void d() {
        this.f218a = EnumC0033a.NORMAL;
    }

    public void reset() {
        this.f218a = EnumC0033a.NORMAL;
        this.f26a.reset();
    }
}
