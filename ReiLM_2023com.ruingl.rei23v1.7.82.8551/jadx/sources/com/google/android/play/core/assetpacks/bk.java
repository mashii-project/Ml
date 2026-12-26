package com.google.android.play.core.assetpacks;

/* loaded from: classes2.dex */
final class bk extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    final int f3023a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bk(String str) {
        super(str);
        this.f3023a = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bk(String str, int i) {
        super(str);
        this.f3023a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bk(String str, Exception exc) {
        super(str, exc);
        this.f3023a = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bk(String str, Exception exc, int i) {
        super(str, exc);
        this.f3023a = i;
    }
}
