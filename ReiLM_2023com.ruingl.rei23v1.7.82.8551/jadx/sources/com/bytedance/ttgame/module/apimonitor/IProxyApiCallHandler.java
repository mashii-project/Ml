package com.bytedance.ttgame.module.apimonitor;

import com.bytedance.ttgame.framework.module.spi.IModuleApi;

/* loaded from: classes2.dex */
interface IProxyApiCallHandler extends Handler {

    /* renamed from: com.bytedance.ttgame.module.apimonitor.IProxyApiCallHandler$-CC, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static void $default$onProxyApiEnter(IProxyApiCallHandler iProxyApiCallHandler, String str, Class cls, Class cls2, String str2, String[] strArr, String str3) {
        }

        public static void $default$onProxyApiExit(IProxyApiCallHandler iProxyApiCallHandler, String str, Class cls, Class cls2, String str2, String[] strArr, String str3) {
        }
    }

    void onProxyApiEnter(String str, Class<IModuleApi> cls, Class<IModuleApi> cls2, String str2, String[] strArr, String str3);

    void onProxyApiExit(String str, Class<IModuleApi> cls, Class<IModuleApi> cls2, String str2, String[] strArr, String str3);
}
