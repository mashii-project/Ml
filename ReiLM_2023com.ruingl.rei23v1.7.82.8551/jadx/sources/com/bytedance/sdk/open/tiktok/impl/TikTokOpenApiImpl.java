package com.bytedance.sdk.open.tiktok.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.open.tiktok.BuildConfig;
import com.bytedance.sdk.open.tiktok.api.TikTokOpenApi;
import com.bytedance.sdk.open.tiktok.authorize.AuthImpl;
import com.bytedance.sdk.open.tiktok.authorize.handler.SendAuthDataHandler;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.base.IAPPCheckHelper;
import com.bytedance.sdk.open.tiktok.common.constants.ParamKeyConstants;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.handler.IDataHandler;
import com.bytedance.sdk.open.tiktok.helper.MusicallyCheckHelperImpl;
import com.bytedance.sdk.open.tiktok.helper.TikTokCheckHelperImpl;
import com.bytedance.sdk.open.tiktok.share.Share;
import com.bytedance.sdk.open.tiktok.share.ShareDataHandler;
import com.bytedance.sdk.open.tiktok.share.ShareImpl;
import com.bytedance.sdk.open.tiktok.share.ShareRequest;
import com.bytedance.sdk.open.tiktok.ui.TikTokWebAuthorizeActivity;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class TikTokOpenApiImpl implements TikTokOpenApi {
    private static final int API_TYPE_LOGIN = 0;
    private static final int API_TYPE_SHARE = 1;
    private static final String LOCAL_ENTRY_ACTIVITY = "tiktokapi.TikTokEntryActivity";
    private static final String MUSICALLY_PACKAGE = "com.zhiliaoapp.musically";
    private static final String REMOTE_SHARE_ACTIVITY = "share.SystemShareActivity";
    private static final String TIKTOK_PACKAGE = "com.ss.android.ugc.trill";
    private static final int TYPE_AUTH_HANDLER = 1;
    private static final int TYPE_SHARE_HANDLER = 2;
    private static final String US_CONTRY_CODE = "US";
    private AuthImpl authImpl;
    private Map<Integer, IDataHandler> handlerMap;
    private final IAPPCheckHelper[] mAuthcheckApis;
    private Context mContext;
    private final IAPPCheckHelper[] mSharecheckApis;
    private ShareImpl shareImpl;

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public String getSdkVersion() {
        return BuildConfig.SDK_OVERSEA_VERSION;
    }

    public TikTokOpenApiImpl(Context context, AuthImpl authImpl, ShareImpl shareImpl) {
        HashMap hashMap = new HashMap(2);
        this.handlerMap = hashMap;
        this.mContext = context;
        this.shareImpl = shareImpl;
        this.authImpl = authImpl;
        hashMap.put(1, new SendAuthDataHandler());
        this.handlerMap.put(2, new ShareDataHandler());
        this.mAuthcheckApis = new IAPPCheckHelper[]{new MusicallyCheckHelperImpl(context), new TikTokCheckHelperImpl(context)};
        this.mSharecheckApis = new IAPPCheckHelper[]{new MusicallyCheckHelperImpl(context), new TikTokCheckHelperImpl(context)};
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean handleIntent(Intent intent, IApiEventHandler iApiEventHandler) {
        if (iApiEventHandler == null) {
            return false;
        }
        if (intent == null) {
            iApiEventHandler.onErrorIntent(intent);
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            iApiEventHandler.onErrorIntent(intent);
            return false;
        }
        int i = extras.getInt(ParamKeyConstants.BaseParams.TYPE);
        if (i == 0) {
            i = extras.getInt(ParamKeyConstants.ShareParams.TYPE);
        }
        if (i == 1 || i == 2) {
            return this.handlerMap.get(1).handle(i, extras, iApiEventHandler);
        }
        if (i == 3 || i == 4) {
            return this.handlerMap.get(2).handle(i, extras, iApiEventHandler);
        }
        return this.handlerMap.get(1).handle(i, extras, iApiEventHandler);
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppInstalled() {
        for (IAPPCheckHelper iAPPCheckHelper : this.mAuthcheckApis) {
            if (iAPPCheckHelper.isAppInstalled()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isSupportLiteAuthorize() {
        for (IAPPCheckHelper iAPPCheckHelper : this.mAuthcheckApis) {
            if (iAPPCheckHelper.isAppSupportAPI(6)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppSupportAuthorization() {
        return getSupportApiAppInfo(1) != null;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isAppSupportShare() {
        return getSupportApiAppInfo(1) != null;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean isShareSupportFileProvider() {
        for (IAPPCheckHelper iAPPCheckHelper : this.mSharecheckApis) {
            if (iAPPCheckHelper.isShareSupportFileProvider()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean authorize(Authorization.Request request) {
        IAPPCheckHelper supportApiAppInfo = getSupportApiAppInfo(0);
        if (supportApiAppInfo != null) {
            return this.authImpl.authorizeNative(request, supportApiAppInfo.getPackageName(), supportApiAppInfo.getRemoteAuthEntryActivity(), LOCAL_ENTRY_ACTIVITY, BuildConfig.SDK_OVERSEA_NAME, BuildConfig.SDK_OVERSEA_VERSION);
        }
        return sendWebAuthRequest(request);
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean share(Share.Request request) {
        if (request == null || !isAppSupportShare()) {
            return false;
        }
        return this.shareImpl.share(LOCAL_ENTRY_ACTIVITY, getSupportApiAppInfo(1).getPackageName(), REMOTE_SHARE_ACTIVITY, request, getSupportApiAppInfo(1).getRemoteAuthEntryActivity(), BuildConfig.SDK_OVERSEA_NAME, BuildConfig.SDK_OVERSEA_VERSION);
    }

    @Override // com.bytedance.sdk.open.tiktok.api.TikTokOpenApi
    public boolean share(ShareRequest shareRequest) {
        return share(shareRequest.getShareRequest());
    }

    private boolean sendWebAuthRequest(Authorization.Request request) {
        return this.authImpl.authorizeWeb(TikTokWebAuthorizeActivity.class, request);
    }

    private IAPPCheckHelper getSupportApiAppInfo(int i) {
        int i2 = 0;
        if (i == 0) {
            IAPPCheckHelper[] iAPPCheckHelperArr = this.mAuthcheckApis;
            int length = iAPPCheckHelperArr.length;
            while (i2 < length) {
                IAPPCheckHelper iAPPCheckHelper = iAPPCheckHelperArr[i2];
                if (iAPPCheckHelper.isAppSupportAuthorization()) {
                    return iAPPCheckHelper;
                }
                i2++;
            }
            return null;
        }
        if (i != 1) {
            return null;
        }
        IAPPCheckHelper[] iAPPCheckHelperArr2 = this.mSharecheckApis;
        int length2 = iAPPCheckHelperArr2.length;
        while (i2 < length2) {
            IAPPCheckHelper iAPPCheckHelper2 = iAPPCheckHelperArr2[i2];
            if (iAPPCheckHelper2.isAppSupportShare()) {
                return iAPPCheckHelper2;
            }
            i2++;
        }
        return null;
    }
}
