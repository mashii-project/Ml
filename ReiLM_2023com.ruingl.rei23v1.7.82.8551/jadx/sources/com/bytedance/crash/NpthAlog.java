package com.bytedance.crash;

import com.bytedance.crash.NpthAlogApi;
import com.ss.android.agilelogger.a;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class NpthAlog {
    NpthAlog() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        NpthAlogApi.a(new Runnable() { // from class: com.bytedance.crash.NpthAlog.1
            @Override // java.lang.Runnable
            public void run() {
                a.syncFlush();
            }
        });
        NpthAlogApi.a(new NpthAlogApi.AlogGetFilesInterface() { // from class: com.bytedance.crash.NpthAlog.2
            @Override // com.bytedance.crash.NpthAlogApi.AlogGetFilesInterface
            public List<String> getFiles(long j, String str) {
                long j2 = j / 1000;
                return a.getALogFiles(str, null, j2 - 3600, j2);
            }
        });
        NpthAlogApi.a(new NpthAlogApi.AlogInitInterface() { // from class: com.bytedance.crash.NpthAlog.3
            @Override // com.bytedance.crash.NpthAlogApi.AlogInitInterface
            public boolean isInited() {
                return a.isInitSuccess();
            }
        });
    }
}
