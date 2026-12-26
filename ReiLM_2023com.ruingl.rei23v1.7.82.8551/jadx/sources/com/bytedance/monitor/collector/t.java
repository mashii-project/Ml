package com.bytedance.monitor.collector;

import com.bytedance.monitor.collector.i;
import org.json.JSONObject;

/* compiled from: ApmLooperMonitorUtil.java */
/* loaded from: classes.dex */
public class t {
    public static com.bytedance.crash.entity.f convert(final i.e eVar) {
        com.bytedance.crash.entity.f fVar = new com.bytedance.crash.entity.f() { // from class: com.bytedance.monitor.collector.t.1
            @Override // com.bytedance.crash.entity.f
            public JSONObject toJson() {
                return i.e.this.toJson();
            }
        };
        fVar.mMsgs = eVar.d;
        fVar.mType = eVar.f2515c;
        fVar.mDurationTick = 1L;
        fVar.mDuration = eVar.e;
        fVar.mDurationCpuTime = eVar.f;
        fVar.mScheduleMsg = eVar.h;
        fVar.mBlockStack = s.stackToString(eVar.i);
        fVar.mSeriousBlockStack = s.stackToString(eVar.j);
        fVar.uuid = eVar.l;
        return fVar;
    }
}
