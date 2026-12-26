package com.bytedance.ttgame.module.webview.api;

import com.bytedance.apm.perf.traffic.a;
import com.bytedance.ttgame.module.webview.api.common.GSDKError;
import kotlin.Metadata;

/* compiled from: IWebViewErrorCodeCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/ttgame/module/webview/api/IWebViewErrorCodeCallback;", "", "onErrorResponse", "", a.TTNET_RESPONSE, "Lcom/bytedance/ttgame/module/webview/api/common/GSDKError;", "webview_impl_isolate_i18nRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public interface IWebViewErrorCodeCallback {
    void onErrorResponse(GSDKError response);
}
