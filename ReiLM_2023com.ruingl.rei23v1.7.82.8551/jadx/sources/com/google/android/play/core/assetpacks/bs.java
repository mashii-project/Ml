package com.google.android.play.core.assetpacks;

/* loaded from: classes2.dex */
final /* synthetic */ class bs implements bz {

    /* renamed from: a, reason: collision with root package name */
    private final ca f3044a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3045b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f3046c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bs(ca caVar, int i) {
        this.f3044a = caVar;
        this.f3045b = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bs(ca caVar, int i, byte[] bArr) {
        this.f3044a = caVar;
        this.f3045b = i;
    }

    @Override // com.google.android.play.core.assetpacks.bz
    public final Object a() {
        if (this.f3046c != 0) {
            this.f3044a.n(this.f3045b);
            return null;
        }
        this.f3044a.o(this.f3045b);
        return null;
    }
}
