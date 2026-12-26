package com.bytedance.framwork.core.sdklib.config;

import java.util.List;
import org.json.JSONObject;

/* compiled from: IMonitorConfigure.java */
/* loaded from: classes.dex */
public interface b {
    long getMonitorLogMaxSaveCount();

    boolean getRemoveSwitch();

    boolean isLogSendSwitch();

    int reportCount();

    int reportFailRepeatBaseTime();

    int reportFailRepeatCount();

    int reportInterval();

    JSONObject reportJsonHeaderInfo();

    List<String> reportUrl(String str);

    long stopMoreChannelInterval();
}
