package com.monitor.cloudmessage.callback;

import org.json.JSONObject;

/* compiled from: IMonitorLogConsumer.java */
/* loaded from: classes2.dex */
public interface f {
    void handleLogData(long j, long j2, String str, com.bytedance.services.apm.api.i iVar);

    void notifyLogDataConsumed(String str, String str2);

    String[] parseLogType(JSONObject jSONObject);
}
