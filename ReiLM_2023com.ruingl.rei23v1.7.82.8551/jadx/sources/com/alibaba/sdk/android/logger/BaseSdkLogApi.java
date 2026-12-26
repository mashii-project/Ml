package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.a.a;
import com.alibaba.sdk.android.logger.b.b;
import com.alibaba.sdk.android.logger.b.c;
import com.alibaba.sdk.android.logger.b.e;
import com.alibaba.sdk.android.logger.b.f;
import com.alibaba.sdk.android.logger.b.g;
import com.alibaba.sdk.android.logger.b.h;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* loaded from: classes.dex */
public class BaseSdkLogApi {

    /* renamed from: a, reason: collision with root package name */
    private g f300a;
    private InterceptorManager d;

    /* renamed from: c, reason: collision with root package name */
    private a f302c = new a();
    private b e = new b();

    /* renamed from: b, reason: collision with root package name */
    private e f301b = new e(this.e);

    public BaseSdkLogApi(String str, boolean z) {
        this.f300a = new g(str);
        InterceptorManager interceptorManager = new InterceptorManager(new com.alibaba.sdk.android.logger.interceptor.a(new h(this.f302c)), new com.alibaba.sdk.android.logger.interceptor.b(this.f301b));
        this.d = interceptorManager;
        interceptorManager.a(new c(this.f301b));
        if (z) {
            this.e.a(LogLevel.DEBUG);
            this.d.a(new com.alibaba.sdk.android.logger.b.a());
        }
    }

    public void addILogger(ILogger iLogger) {
        this.f301b.b(iLogger);
    }

    public <T> void addObjectFormat(Class<T> cls, IObjectLogFormat<T> iObjectLogFormat) {
        this.f302c.a(cls, iObjectLogFormat);
    }

    public void enable(boolean z) {
        this.e.a(z);
    }

    public LogBuilder getLogBuilder(Object obj) {
        return new LogBuilder(this.d, obj, this.f300a);
    }

    public ILog getLogger(Object obj) {
        return new f(this.f300a.a(obj), this.d);
    }

    public void removeILogger(ILogger iLogger) {
        this.f301b.c(iLogger);
    }

    public void setILogger(ILogger iLogger) {
        this.f301b.a(iLogger);
    }

    public void setLevel(LogLevel logLevel) {
        this.e.a(logLevel);
    }
}
