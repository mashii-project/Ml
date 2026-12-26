package com.bytedance.ttgame.glog.api;

/* loaded from: classes2.dex */
public interface GLogApi {
    void changeLevel(int i);

    @Deprecated
    void cloudCollect(String str, long j, long j2);

    void d(String str, String str2);

    void e(String str, String str2);

    void e(String str, String str2, Throwable th);

    void e(String str, Throwable th);

    @Deprecated
    String getLogDirPath();

    void header(int i, String str, String str2);

    void i(String str, String str2);

    void init(GLogConfig gLogConfig);

    void log(int i, String str, String str2, Object obj);

    void v(String str, String str2);

    void w(String str, String str2);

    void w(String str, String str2, Throwable th);

    void w(String str, Throwable th);
}
