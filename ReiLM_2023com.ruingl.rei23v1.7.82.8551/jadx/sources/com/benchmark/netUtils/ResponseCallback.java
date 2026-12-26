package com.benchmark.netUtils;

/* loaded from: classes.dex */
public interface ResponseCallback<T> {
    void onFailure(int i, String str);

    void onResponse(T t);
}
