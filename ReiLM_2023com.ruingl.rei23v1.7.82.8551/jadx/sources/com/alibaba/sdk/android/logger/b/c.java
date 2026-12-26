package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* loaded from: classes.dex */
public class c implements ILogInterceptor {

    /* renamed from: a, reason: collision with root package name */
    private e f307a;

    public c(e eVar) {
        this.f307a = eVar;
    }

    @Override // com.alibaba.sdk.android.logger.interceptor.ILogInterceptor
    public void handle(InterceptorManager interceptorManager, int i, LogLevel logLevel, String str, Object[] objArr) {
        if (this.f307a.a(logLevel)) {
            interceptorManager.toNextLogInterceptor(i, logLevel, str, objArr);
        }
    }
}
