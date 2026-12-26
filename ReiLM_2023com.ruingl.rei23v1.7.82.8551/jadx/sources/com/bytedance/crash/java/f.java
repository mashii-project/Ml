package com.bytedance.crash.java;

import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.z;

/* compiled from: LaunchCrashUtil.java */
/* loaded from: classes.dex */
public class f {
    public static boolean isLaunchCrash(long j) {
        if (z.shouldReturn(2)) {
            return true;
        }
        return (z.shouldReturn(1024) || j - NpthBus.getAppStartTime() > NpthBus.getConfigManager().getLaunchCrashInterval() || (NpthBus.isCurrentMiniAppProcess() && NpthBus.getMiniAppId() == 0)) ? false : true;
    }
}
