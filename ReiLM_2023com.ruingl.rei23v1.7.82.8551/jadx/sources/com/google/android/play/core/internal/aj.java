package com.google.android.play.core.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class aj extends ah {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f3209a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ aq f3210b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(aq aqVar, com.google.android.play.core.tasks.i iVar, ah ahVar) {
        super(iVar);
        this.f3210b = aqVar;
        this.f3209a = ahVar;
    }

    @Override // com.google.android.play.core.internal.ah
    public final void a() {
        aq.d(this.f3210b, this.f3209a);
    }
}
