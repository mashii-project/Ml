package com.bytedance.apm.agent.instrumentation;

import okhttp3.OkHttpClient;

/* compiled from: OkHttp3Instrumentation.java */
/* loaded from: classes.dex */
public class e {
    public static OkHttpClient init() {
        return new OkHttpClient.Builder().addInterceptor(new com.bytedance.apm.agent.instrumentation.interceptor.a()).eventListenerFactory(new com.bytedance.apm.agent.instrumentation.okhttp3.c(null)).build();
    }

    public static OkHttpClient build(OkHttpClient.Builder builder) {
        return builder.addInterceptor(new com.bytedance.apm.agent.instrumentation.interceptor.a()).eventListenerFactory(new com.bytedance.apm.agent.instrumentation.okhttp3.c(builder.build().eventListenerFactory())).build();
    }
}
