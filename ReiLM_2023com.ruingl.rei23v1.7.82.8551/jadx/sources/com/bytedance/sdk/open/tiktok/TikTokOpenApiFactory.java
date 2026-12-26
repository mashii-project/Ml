package com.bytedance.sdk.open.tiktok;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.AuthImpl;
import com.bytedance.sdk.open.tiktok.impl.TikTokOpenApiImpl;
import com.bytedance.sdk.open.tiktok.share.ShareImpl;

/* loaded from: classes2.dex */
public class TikTokOpenApiFactory {
    private static TikTokOpenConfig sConfig;

    public static boolean init(TikTokOpenConfig tikTokOpenConfig) {
        if (tikTokOpenConfig == null || TextUtils.isEmpty(tikTokOpenConfig.clientKey)) {
            return false;
        }
        sConfig = tikTokOpenConfig;
        return true;
    }

    public static TikTokOpenApi create(Activity activity) {
        TikTokOpenConfig tikTokOpenConfig = sConfig;
        if (tikTokOpenConfig == null) {
            return null;
        }
        return new TikTokOpenApiImpl(activity, new AuthImpl(activity, tikTokOpenConfig.clientKey), new ShareImpl(activity, sConfig.clientKey));
    }
}
