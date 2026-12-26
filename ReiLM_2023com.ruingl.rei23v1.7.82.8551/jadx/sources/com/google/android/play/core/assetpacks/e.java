package com.google.android.play.core.assetpacks;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final i f3145a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ int f3146b = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(i iVar) {
        this.f3145a = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(i iVar, byte[] bArr) {
        this.f3145a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3146b != 0) {
            this.f3145a.d();
        } else {
            this.f3145a.c();
        }
    }
}
