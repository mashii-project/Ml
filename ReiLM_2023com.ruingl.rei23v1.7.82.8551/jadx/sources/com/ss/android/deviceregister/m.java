package com.ss.android.deviceregister;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MigrateDetectorHelper.java */
/* loaded from: classes3.dex */
public final class m {
    m() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        l lVar = new l(context);
        if (lVar.b()) {
            i.clearSp(context);
            com.ss.android.deviceregister.core.cache.a provider = h.getProvider(context);
            com.ss.android.deviceregister.base.e.setOldDeviceId(provider.getDeviceId());
            provider.clear("openudid");
            provider.clear("clientudid");
            provider.clear(com.ss.android.deviceregister.base.a.KEY_UDID);
            provider.clear(com.ss.android.deviceregister.base.a.KEY_UDID_LIST);
            provider.clear("device_id");
            DeviceRegisterManager.clearDidAndIid(context, "clearMigrationInfo");
        }
        lVar.a();
    }
}
