package com.bytedance.crash.anr;

import com.bytedance.crash.anr.c;
import com.bytedance.crash.util.q;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnrEvent.java */
/* loaded from: classes.dex */
public class j {
    j() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(c.a aVar) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (aVar.l) {
            q.jsonPutWithCatch(jSONObject, "from_signal", "1");
        }
        if (aVar.j >= 0) {
            q.jsonPutWithCatch(jSONObject2, "trace_cost", Long.valueOf(aVar.j));
        }
        com.bytedance.crash.runtime.m.reportEvent("anr_event", jSONObject, jSONObject2);
    }
}
