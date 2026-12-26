package com.google.android.play.core.assetpacks;

import android.content.Context;

/* loaded from: classes2.dex */
public class AssetPackManagerFactory {
    public static synchronized AssetPackManager getInstance(Context context) {
        AssetPackManager a2;
        synchronized (AssetPackManagerFactory.class) {
            a2 = ck.j(context).a();
        }
        return a2;
    }
}
