package com.bytedance.watson.assist.core.thermal;

import android.content.Context;
import android.os.PowerManager;
import com.bytedance.watson.assist.api.c;
import com.bytedance.watson.assist.core.b;

/* compiled from: ThermalInfoManager.java */
/* loaded from: classes2.dex */
public class a extends b {

    /* renamed from: c, reason: collision with root package name */
    private PowerManager f2785c;

    public a(Context context, c cVar) {
        super(context, cVar);
        this.f2785c = (PowerManager) this.f2768a.getSystemService(com.bytedance.apm.battery.config.c.BATTERY_POWER_LOCK);
    }

    public int getCurrentThermalStatus() {
        PowerManager powerManager = this.f2785c;
        if (powerManager != null) {
            return powerManager.getCurrentThermalStatus();
        }
        return 0;
    }
}
