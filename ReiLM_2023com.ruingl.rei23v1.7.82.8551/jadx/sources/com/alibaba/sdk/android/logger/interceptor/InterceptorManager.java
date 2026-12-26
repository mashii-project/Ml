package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class InterceptorManager {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<ILogInterceptor> f318a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private ArrayList<c> f319b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private a f320c;
    private b d;

    public InterceptorManager(a aVar, b bVar) {
        this.f320c = aVar;
        this.d = bVar;
    }

    public InterceptorManager a() {
        InterceptorManager interceptorManager = new InterceptorManager(this.f320c, this.d);
        interceptorManager.f318a.addAll(this.f318a);
        interceptorManager.f319b.addAll(this.f319b);
        return interceptorManager;
    }

    public void a(LogLevel logLevel, String str, Object[] objArr) {
        toNextLogInterceptor(-1, logLevel, str, objArr);
    }

    public void a(ILogInterceptor iLogInterceptor) {
        this.f318a.add(iLogInterceptor);
    }

    public void a(c cVar) {
        this.f319b.add(cVar);
    }

    public void toNextLogInterceptor(int i, LogLevel logLevel, String str, Object[] objArr) {
        int i2 = i + 1;
        if (i2 >= this.f318a.size()) {
            this.f320c.handle(this, i2, logLevel, str, objArr);
        } else {
            this.f318a.get(i2).handle(this, i2, logLevel, str, objArr);
        }
    }

    public void toNextLoggerInterceptor(int i, LogLevel logLevel, String str, String str2) {
        int i2 = i + 1;
        if (i2 >= this.f319b.size()) {
            this.d.a(this, i2, logLevel, str, str2);
        } else {
            this.f319b.get(i2).a(this, i2, logLevel, str, str2);
        }
    }
}
