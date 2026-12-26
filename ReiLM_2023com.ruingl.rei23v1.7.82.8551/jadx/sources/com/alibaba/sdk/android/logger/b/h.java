package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* loaded from: classes.dex */
public class h implements com.alibaba.sdk.android.logger.interceptor.d {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f315a = {"null"};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f316b = {HttpUrl.PATH_SEGMENT_ENCODE_SET_URI};

    /* renamed from: c, reason: collision with root package name */
    private com.alibaba.sdk.android.logger.a.a f317c;

    public h(com.alibaba.sdk.android.logger.a.a aVar) {
        this.f317c = aVar;
    }

    private String[] a(Object[] objArr) {
        if (objArr == null) {
            return f315a;
        }
        if (objArr.length == 0) {
            return f316b;
        }
        String[] strArr = new String[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            strArr[i] = this.f317c.a(objArr[i]);
        }
        return strArr;
    }

    private String[] a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : strArr) {
            if (str == null) {
                str = "";
            }
            if (z) {
                z = false;
            } else {
                sb.append(" ");
            }
            if (str.contains("\n")) {
                String[] split = str.split("\n");
                for (int i = 0; i < split.length; i++) {
                    sb.append(split[i]);
                    if (i < split.length - 1) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                    } else if (i == split.length - 1 && str.endsWith("\n")) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                        z = true;
                    }
                }
            } else {
                sb.append(str);
            }
        }
        arrayList.add(sb.toString());
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // com.alibaba.sdk.android.logger.interceptor.d
    public void a(LogLevel logLevel, String str, Object[] objArr, ILogger iLogger) {
        for (String str2 : a(a(objArr))) {
            iLogger.print(logLevel, str, str2);
        }
    }
}
