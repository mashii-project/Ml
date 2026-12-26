package com.bytedance.crash.runtime.task;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.crash.NpthBus;
import com.bytedance.crash.util.y;

/* compiled from: DeviceIdTask.java */
/* loaded from: classes.dex */
public class c extends a {
    @Override // com.bytedance.crash.runtime.task.a
    public /* bridge */ /* synthetic */ Handler getHandler() {
        return super.getHandler();
    }

    public c(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (NpthBus.getSettingManager().isDidSet()) {
            return;
        }
        String deviceId = NpthBus.getCommonParams().getDeviceId();
        if (TextUtils.isEmpty(deviceId) || "0".equals(deviceId)) {
            a(a());
            y.i("[DeviceIdTask] did is null, continue check.");
            return;
        }
        NpthBus.getSettingManager().setDeviceId(deviceId);
        y.i("[DeviceIdTask] did is " + deviceId);
    }
}
