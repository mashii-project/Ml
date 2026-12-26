package com.google.android.play.core.assetpacks;

import com.google.android.play.core.tasks.OnSuccessListener;
import java.util.List;

/* loaded from: classes2.dex */
final /* synthetic */ class f implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    private final au f3147a;

    private f(au auVar) {
        this.f3147a = auVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static OnSuccessListener a(au auVar) {
        return new f(auVar);
    }

    @Override // com.google.android.play.core.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f3147a.A((List) obj);
    }
}
