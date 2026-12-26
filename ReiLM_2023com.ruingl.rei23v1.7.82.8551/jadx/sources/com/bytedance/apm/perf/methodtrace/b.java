package com.bytedance.apm.perf.methodtrace;

/* compiled from: ThreadTimeItem.java */
/* loaded from: classes.dex */
public class b {
    public int threadId;
    public String threadName;
    public long threadTime;
    public float threadUsage = 0.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i, String str, long j) {
        this.threadId = i;
        this.threadName = str;
        this.threadTime = j;
    }
}
