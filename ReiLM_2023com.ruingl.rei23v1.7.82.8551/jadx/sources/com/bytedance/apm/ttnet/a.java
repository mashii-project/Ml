package com.bytedance.apm.ttnet;

import com.bytedance.apm.data.pipeline.d;
import com.bytedance.apm.util.m;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;

/* compiled from: TTNetSampleInterceptor.java */
/* loaded from: classes.dex */
public class a implements Interceptor {
    public static final String X_TT_TRACE_LOG = "x-tt-trace-log";

    public SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (m.isEmpty(request.headers("x-tt-trace-log")) && d.getInstance().isNetWorkV2()) {
            if (d.getInstance().isEnableBaseApiAll() && d.getInstance().isEnableHookNetSample()) {
                return chain.proceed(a(request, "01"));
            }
            if (d.getInstance().getReportSLA() == 1 && d.getInstance().isEnableHookNetSample()) {
                return chain.proceed(a(request, "02"));
            }
        }
        return chain.proceed(request);
    }

    private Request a(Request request, String str) {
        ArrayList arrayList = new ArrayList(request.getHeaders());
        Request.Builder newBuilder = request.newBuilder();
        arrayList.add(new Header("x-tt-trace-log", str));
        return newBuilder.headers(arrayList).build();
    }
}
