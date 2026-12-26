package com.bytedance.watson.assist.core.abnormal;

import android.os.SystemClock;
import com.bytedance.watson.assist.api.a;
import com.bytedance.watson.assist.api.c;
import com.bytedance.watson.assist.utils.b;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* compiled from: AbnormalManager.java */
/* loaded from: classes2.dex */
public class a {
    private static final long d = 5000;

    /* renamed from: a, reason: collision with root package name */
    private c f2765a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2766b = false;

    /* renamed from: c, reason: collision with root package name */
    private long f2767c;

    public boolean isAbnormalThread(int i) {
        return false;
    }

    public a(c cVar) {
        this.f2765a = cVar;
    }

    public boolean isCpuSampleEnvironment() {
        a();
        return this.f2766b;
    }

    private void a() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f2767c;
        if (j == 0 || elapsedRealtime - j >= 5000) {
            this.f2767c = elapsedRealtime;
            float batteryTemperature = this.f2765a.getBatteryTemperature();
            int batteryLevel = this.f2765a.getBatteryLevel();
            int isPowerSaveMode = this.f2765a.isPowerSaveMode();
            boolean z = batteryTemperature <= ((float) this.f2765a.getConfig().getCpuSampleBatteryTemp());
            if (batteryLevel < this.f2765a.getConfig().getCpuSampleBatteryLevel()) {
                z = false;
            }
            boolean z2 = isPowerSaveMode != 1 ? z : false;
            b.d("updateCpuSampleEnvironment:" + z2 + ", temp:" + batteryTemperature + ", level:" + batteryLevel + ", powerSave:" + isPowerSaveMode);
            this.f2766b = z2;
        }
    }

    public boolean isAbnormalProcess(float f) {
        if (!isCpuSampleEnvironment()) {
            return false;
        }
        a.C0098a cpuAbnormalConfig = this.f2765a.getConfig().getCpuAbnormalConfig();
        if (cpuAbnormalConfig == null) {
            return true;
        }
        if (f >= cpuAbnormalConfig.getCpuSpeed()) {
            return ((double) cpuAbnormalConfig.getBigCpuCoreTimePercent()) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || this.f2765a.getProcessCpuTimePercent().bigCoreSum > cpuAbnormalConfig.getBigCpuCoreTimePercent();
        }
        return false;
    }
}
