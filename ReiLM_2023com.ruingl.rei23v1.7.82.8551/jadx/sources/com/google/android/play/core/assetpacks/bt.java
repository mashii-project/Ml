package com.google.android.play.core.assetpacks;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt implements bz {

    /* renamed from: a, reason: collision with root package name */
    private final ca f3047a;

    /* renamed from: b, reason: collision with root package name */
    private final List f3048b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ int f3049c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public bt(ca caVar, List list) {
        this.f3047a = caVar;
        this.f3048b = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bt(ca caVar, List list, byte[] bArr) {
        this.f3047a = caVar;
        this.f3048b = list;
    }

    @Override // com.google.android.play.core.assetpacks.bz
    public final Object a() {
        return this.f3049c != 0 ? this.f3047a.j(this.f3048b) : this.f3047a.i(this.f3048b);
    }
}
