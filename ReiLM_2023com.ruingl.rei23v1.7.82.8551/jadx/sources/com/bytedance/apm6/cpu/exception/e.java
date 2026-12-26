package com.bytedance.apm6.cpu.exception;

/* compiled from: CpuLoadCollector.java */
/* loaded from: classes.dex */
public class e {
    public static double collectRate() {
        long totalCPUTime = com.bytedance.apm.util.d.getTotalCPUTime();
        long appCPUTime = com.bytedance.apm.util.d.getAppCPUTime();
        try {
            Thread.sleep(360L);
        } catch (InterruptedException unused) {
        }
        long appCPUTime2 = com.bytedance.apm.util.d.getAppCPUTime();
        if (com.bytedance.apm.util.d.getTotalCPUTime() - totalCPUTime > 0) {
            return (((float) appCPUTime2) - ((float) appCPUTime)) / ((float) r8);
        }
        return -1.0d;
    }

    public static double collectSpeed() {
        long currentTimeMillis = System.currentTimeMillis();
        long appCPUTime = com.bytedance.apm.util.d.getAppCPUTime();
        try {
            Thread.sleep(360L);
        } catch (InterruptedException unused) {
        }
        double appCPUTime2 = com.bytedance.apm.util.d.getAppCPUTime();
        double d = appCPUTime;
        Double.isNaN(appCPUTime2);
        Double.isNaN(d);
        double currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Double.isNaN(currentTimeMillis2);
        double d2 = ((appCPUTime2 - d) * 1000.0d) / currentTimeMillis2;
        double scClkTck = com.bytedance.apm.util.d.getScClkTck(100L);
        Double.isNaN(scClkTck);
        return d2 / scClkTck;
    }
}
