package com.bytedance.framwork.core.sdklib.config;

import java.util.List;
import org.json.JSONObject;

/* compiled from: DefaultMonitorConfigure.java */
/* loaded from: classes.dex */
public class a implements b {
    @Override // com.bytedance.framwork.core.sdklib.config.b
    public long getMonitorLogMaxSaveCount() {
        return 5000L;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public boolean getRemoveSwitch() {
        return false;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public boolean isLogSendSwitch() {
        return true;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportCount() {
        return 100;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportFailRepeatBaseTime() {
        return 15;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportFailRepeatCount() {
        return 4;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public int reportInterval() {
        return 120;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public JSONObject reportJsonHeaderInfo() {
        return null;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public List<String> reportUrl(String str) {
        return null;
    }

    @Override // com.bytedance.framwork.core.sdklib.config.b
    public long stopMoreChannelInterval() {
        return 600000L;
    }
}
