package com.google.android.gms.games;

import java.util.Collections;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-games-v2@@17.0.0 */
/* loaded from: classes2.dex */
final class zzg extends zzj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzg() {
        super(null);
    }

    @Override // com.google.android.gms.common.api.Api.BaseClientBuilder
    public final /* synthetic */ List getImpliedScopes(Object obj) {
        return Collections.singletonList(Games.zzb);
    }
}
