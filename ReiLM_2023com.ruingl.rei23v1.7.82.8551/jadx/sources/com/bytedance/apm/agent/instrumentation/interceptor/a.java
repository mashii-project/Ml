package com.bytedance.apm.agent.instrumentation.interceptor;

import android.text.TextUtils;
import com.bytedance.apm.data.pipeline.d;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AddHeaderInterceptor.java */
/* loaded from: classes.dex */
public class a implements Interceptor {
    public static final String X_TT_TRACE_LOG = "x-tt-trace-log";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Request.Builder newBuilder = request.newBuilder();
        if (TextUtils.isEmpty(request.header("x-tt-trace-log")) && d.getInstance().isNetWorkV2()) {
            if (d.getInstance().isEnableBaseApiAll() && d.getInstance().isEnableHookNetSample()) {
                newBuilder.addHeader("x-tt-trace-log", "01");
            } else if (d.getInstance().getReportSLA() == 1 && d.getInstance().isEnableHookNetSample()) {
                newBuilder.addHeader("x-tt-trace-log", "02");
            }
        }
        return chain.proceed(newBuilder.build());
    }
}
