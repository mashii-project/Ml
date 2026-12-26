package com.bytedance.watson.assist.core.cpu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: CpuTimeStatInfo.java */
/* loaded from: classes2.dex */
public class b implements com.bytedance.watson.assist.file.b {

    /* renamed from: a, reason: collision with root package name */
    private List<LinkedHashMap<Long, Long>> f2774a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private long f2775b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long f2776c = 0;
    private long d = 0;

    public long getDeltaCpuTime() {
        return this.f2776c;
    }

    public long getTotalCpuTime() {
        if (this.f2775b == 0 && !this.f2774a.isEmpty()) {
            Iterator<LinkedHashMap<Long, Long>> it = this.f2774a.iterator();
            while (it.hasNext()) {
                Iterator<Map.Entry<Long, Long>> it2 = it.next().entrySet().iterator();
                while (it2.hasNext()) {
                    this.f2775b += it2.next().getValue().longValue();
                }
            }
        }
        return this.f2775b;
    }

    public long getMergedDeltaCpuTime() {
        return this.d;
    }

    public void putFreqTimeMap(LinkedHashMap<Long, Long> linkedHashMap) {
        this.f2774a.add(linkedHashMap);
    }

    @Override // com.bytedance.watson.assist.file.b
    public void calculateDelta(com.bytedance.watson.assist.file.b bVar) {
        if (bVar == null) {
            return;
        }
        long totalCpuTime = getTotalCpuTime() - ((b) bVar).getTotalCpuTime();
        this.f2776c = totalCpuTime;
        if (this.d == 0) {
            this.d = totalCpuTime;
        }
    }

    @Override // com.bytedance.watson.assist.file.b
    public void merge(com.bytedance.watson.assist.file.b bVar) {
        if (bVar == null) {
            return;
        }
        this.d += ((b) bVar).getMergedDeltaCpuTime();
    }

    public void reset() {
        this.f2774a.clear();
        this.f2775b = 0L;
        this.f2776c = 0L;
        this.d = 0L;
    }

    public String toString() {
        return "cputime:{deltaTime:" + getDeltaCpuTime() + " totaltime:" + getTotalCpuTime() + "}";
    }

    public String toMergeString() {
        return "cputime:{deltaTime:" + getMergedDeltaCpuTime() + "}";
    }
}
