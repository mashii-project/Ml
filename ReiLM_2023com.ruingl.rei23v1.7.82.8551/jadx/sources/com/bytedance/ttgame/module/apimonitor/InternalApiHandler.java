package com.bytedance.ttgame.module.apimonitor;

import com.bytedance.ttgame.framework.module.spi.IModuleApi;
import com.bytedance.ttgame.library.api_common.annotations.InternalApi;
import com.bytedance.ttgame.library.api_common.exceptions.DontCallThisException;
import com.bytedance.ttgame.module.apimonitor.Handler;
import com.bytedance.ttgame.module.apimonitor.IProxyApiCallHandler;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
final class InternalApiHandler implements IProxyApiCallHandler {
    @Override // com.bytedance.ttgame.module.apimonitor.Handler
    public /* synthetic */ Method findMethod(Class cls, String str, String[] strArr) {
        return Handler.CC.$default$findMethod(this, cls, str, strArr);
    }

    @Override // com.bytedance.ttgame.module.apimonitor.IProxyApiCallHandler
    public /* synthetic */ void onProxyApiExit(String str, Class cls, Class cls2, String str2, String[] strArr, String str3) {
        IProxyApiCallHandler.CC.$default$onProxyApiExit(this, str, cls, cls2, str2, strArr, str3);
    }

    @Override // com.bytedance.ttgame.module.apimonitor.Handler
    public /* synthetic */ CallingEntity parseEntity(String str) {
        return Handler.CC.$default$parseEntity(this, str);
    }

    @Override // com.bytedance.ttgame.module.apimonitor.IProxyApiCallHandler
    public void onProxyApiEnter(String str, Class<IModuleApi> cls, Class<IModuleApi> cls2, String str2, String[] strArr, String str3) {
        Method findMethod;
        InternalApi internalApi = (InternalApi) cls.getAnnotation(InternalApi.class);
        if (internalApi == null && (findMethod = findMethod(cls, str2, strArr)) != null) {
            internalApi = (InternalApi) findMethod.getAnnotation(InternalApi.class);
        }
        if (internalApi == null) {
            return;
        }
        throw new DontCallThisException(internalApi.value() + "\n Service: " + cls.getName() + ", method: " + str2);
    }
}
