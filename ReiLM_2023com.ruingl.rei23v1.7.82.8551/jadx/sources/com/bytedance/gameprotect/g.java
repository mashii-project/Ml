package com.bytedance.gameprotect;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends b {
    public g(Context context, UserConfig userConfig) {
        super(context, userConfig);
    }

    @Override // com.bytedance.gameprotect.b
    public void a() {
    }

    @Override // com.bytedance.gameprotect.b
    public void a(Context context) {
        q.a(context);
        m.a(context);
        j.a(context);
        i.a(context);
        a.a(context);
    }

    @Override // com.bytedance.gameprotect.b
    public void a(UserConfig userConfig) {
        String str = userConfig.appId;
        String str2 = userConfig.productFlavor;
        int i = userConfig.region;
        boolean z = userConfig.isSandbox;
        boolean z2 = userConfig.usePacketChannel;
        tt.g.p.f.n.n.a().a(userConfig.appContext, Long.parseLong(userConfig.appId));
        IlIlllIiI.a(str, str2, i, z, z2, false);
    }
}
