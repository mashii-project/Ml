package com.bytedance.watson.assist.core.cpu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ProcTimeInStateInfo.java */
/* loaded from: classes2.dex */
public class d implements com.bytedance.watson.assist.file.b {

    /* renamed from: a, reason: collision with root package name */
    private List<LinkedHashMap<Long, Long>> f2781a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private List<LinkedHashMap<Long, Long>> f2782b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private List<LinkedHashMap<Long, Long>> f2783c = new ArrayList();
    private List<Integer> d = com.bytedance.watson.assist.utils.a.getClusterCpuNum();
    private long e = 0;
    private long f = 0;

    /* renamed from: g, reason: collision with root package name */
    private long f2784g = 0;

    @Override // com.bytedance.watson.assist.file.b
    public void calculateDelta(com.bytedance.watson.assist.file.b bVar) {
        if (bVar == null) {
            this.f2782b.addAll(this.f2781a);
            return;
        }
        List<LinkedHashMap<Long, Long>> freqTimeMapList = ((d) bVar).getFreqTimeMapList();
        if (freqTimeMapList.isEmpty()) {
            return;
        }
        if (this.f2781a.size() != freqTimeMapList.size()) {
            com.bytedance.watson.assist.utils.b.w("calculate freqTimeDetla size error");
            return;
        }
        this.f2782b.clear();
        for (int i = 0; i != this.f2781a.size(); i++) {
            LinkedHashMap<Long, Long> linkedHashMap = this.f2781a.get(i);
            LinkedHashMap<Long, Long> linkedHashMap2 = freqTimeMapList.get(i);
            LinkedHashMap<Long, Long> linkedHashMap3 = new LinkedHashMap<>();
            for (Map.Entry<Long, Long> entry : linkedHashMap.entrySet()) {
                Long key = entry.getKey();
                Long value = entry.getValue();
                Long l = linkedHashMap2.get(key);
                if (l != null) {
                    linkedHashMap3.put(key, Long.valueOf(value.longValue() - l.longValue()));
                } else {
                    com.bytedance.watson.assist.utils.b.e("calculate freqTimeDetla freq not found " + key);
                }
            }
            this.f2782b.add(linkedHashMap3);
        }
    }

    @Override // com.bytedance.watson.assist.file.b
    public void merge(com.bytedance.watson.assist.file.b bVar) {
        if (bVar == null) {
            return;
        }
        d dVar = (d) bVar;
        List<LinkedHashMap<Long, Long>> freqTimeMapList = dVar.getFreqTimeMapList();
        List<LinkedHashMap<Long, Long>> freqDeltaTimeMapList = dVar.getFreqDeltaTimeMapList();
        if (!freqDeltaTimeMapList.isEmpty()) {
            freqTimeMapList = freqDeltaTimeMapList;
        }
        if (this.f2783c.isEmpty()) {
            this.f2783c.addAll(freqTimeMapList);
            com.bytedance.watson.assist.utils.b.d("merge first");
            return;
        }
        int size = this.f2783c.size();
        if (size != freqTimeMapList.size()) {
            com.bytedance.watson.assist.utils.b.w("merge freqTime size error");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i != size; i++) {
            LinkedHashMap<Long, Long> linkedHashMap = this.f2783c.get(i);
            LinkedHashMap<Long, Long> linkedHashMap2 = freqTimeMapList.get(i);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<Long, Long> entry : linkedHashMap.entrySet()) {
                Long key = entry.getKey();
                Long value = entry.getValue();
                Long l = linkedHashMap2.get(key);
                if (l != null) {
                    linkedHashMap3.put(key, Long.valueOf(value.longValue() + l.longValue()));
                } else {
                    com.bytedance.watson.assist.utils.b.w("merge freqTimeDetla freq not found " + key);
                }
            }
            arrayList.add(linkedHashMap3);
        }
        this.f2783c = arrayList;
    }

    public void addFreqTimeItem(LinkedHashMap<Long, Long> linkedHashMap) {
        if (linkedHashMap != null) {
            this.f2781a.add(linkedHashMap);
        }
    }

    public List<LinkedHashMap<Long, Long>> getFreqTimeMapList() {
        return this.f2781a;
    }

    public List<LinkedHashMap<Long, Long>> getFreqDeltaTimeMapList() {
        return this.f2782b;
    }

    public List<LinkedHashMap<Long, Long>> getFreqMergeTimeMapList() {
        return this.f2783c;
    }

    private long a(List<LinkedHashMap<Long, Long>> list) {
        int size;
        long j = 0;
        if (list != null && !list.isEmpty() && (size = list.size()) == this.d.size()) {
            for (int i = 0; i != size; i++) {
                Iterator<Map.Entry<Long, Long>> it = list.get(i).entrySet().iterator();
                while (it.hasNext()) {
                    j += it.next().getValue().longValue();
                }
            }
        }
        return j;
    }

    public long getTotalCpuTime() {
        if (this.e == 0) {
            this.e = a(this.f2781a);
        }
        return this.e;
    }

    public long getTotalDeltaCpuTime() {
        if (this.f == 0) {
            this.f = a(this.f2782b);
        }
        return this.f;
    }

    public long getTotalMergeDeltaCpuTime() {
        if (this.f2784g == 0) {
            this.f2784g = a(this.f2783c);
        }
        return this.f2784g;
    }

    public void reset() {
        this.f2781a.clear();
        this.f2782b.clear();
        this.f2783c.clear();
        this.e = 0L;
        this.f = 0L;
        this.f2784g = 0L;
    }

    public String toString() {
        return "ProcTimeInStateInfo{freqTimeMapList=" + this.f2781a + ", freqDeltaTimeMapList=" + this.f2782b + ", totalCpuTime=" + getTotalCpuTime() + ", totalDeltaCpuTime=" + getTotalDeltaCpuTime() + ", totalMergeCpuTime=" + getTotalMergeDeltaCpuTime() + '}';
    }
}
