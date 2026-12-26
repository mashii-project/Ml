package com.bytedance.apm.perf.traffic;

/* compiled from: TrafficUsageModel.java */
/* loaded from: classes.dex */
public class i implements Comparable {
    public String clientType;
    public String path;
    public long trafficBytes;
    public long requestTs = System.currentTimeMillis();
    public int requestCount = 1;

    public i(String str, long j, String str2) {
        this.path = str;
        this.trafficBytes = j;
        this.clientType = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long j = this.trafficBytes;
        long j2 = ((i) obj).trafficBytes;
        if (j == j2) {
            return 0;
        }
        return j > j2 ? 1 : -1;
    }
}
