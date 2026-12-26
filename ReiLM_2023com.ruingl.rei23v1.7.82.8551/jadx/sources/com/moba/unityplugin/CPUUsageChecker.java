package com.moba.unityplugin;

import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class CPUUsageChecker {
    private static final String TAG = "CPUUsageChecker";
    private static CPUUsageChecker mInstance;
    private ScheduledExecutorService scheduledExecutorService;
    private boolean mDebug = false;
    private boolean mIsRunning = false;
    private long mCheckThreadId = 0;
    private long mCheckProcessId = 0;
    private long mIntervalTimeMillis = 1000;
    private List<CPUUsageInfo> mUsageInfos = null;
    private float mCurrentProcessRateTotal = 0.0f;
    private float mTotalRateTotal = 0.0f;

    /* loaded from: classes2.dex */
    private class CPUUsageInfo {
        public float mCurrentProcessCPURate = 0.0f;
        public float mTotalCPURate = 0.0f;

        public CPUUsageInfo() {
        }
    }

    public static CPUUsageChecker getInstance() {
        if (mInstance == null) {
            synchronized (CPUUsageChecker.class) {
                if (mInstance == null) {
                    mInstance = new CPUUsageChecker();
                }
            }
        }
        return mInstance;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public boolean isRunning() {
        return this.mIsRunning;
    }

    public void start(long j) {
        if (this.mIsRunning) {
            if (this.mDebug) {
                Log.w(TAG, "start, threadId: " + this.mCheckThreadId + ", processId: " + this.mCheckProcessId + ", is running...");
                return;
            }
            return;
        }
        this.mIsRunning = true;
        this.mIntervalTimeMillis = j;
        if (j <= 0) {
            this.mIntervalTimeMillis = 1000L;
        }
        this.mCheckProcessId = Process.myPid();
        this.mCurrentProcessRateTotal = 0.0f;
        this.mTotalRateTotal = 0.0f;
        this.scheduledExecutorService = Executors.newScheduledThreadPool(1);
        try {
            List<CPUUsageInfo> list = this.mUsageInfos;
            if (list == null) {
                this.mUsageInfos = new ArrayList();
            } else {
                list.clear();
            }
            this.scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.moba.unityplugin.CPUUsageChecker.1
                @Override // java.lang.Runnable
                public void run() {
                    if (CPUUsageChecker.this.mCheckThreadId == 0) {
                        CPUUsageChecker.this.mCheckThreadId = Thread.currentThread().getId();
                    }
                    float[] cpuRate = AndroidUtile.getCpuRate();
                    if (cpuRate != null || cpuRate.length == 2) {
                        float f = cpuRate[0];
                        float f2 = cpuRate[1];
                        if (CPUUsageChecker.this.mUsageInfos != null) {
                            synchronized (CPUUsageChecker.this.mUsageInfos) {
                                if (CPUUsageChecker.this.mUsageInfos != null && f2 >= 0.0f && f2 <= Float.MAX_VALUE && f >= 0.0f && f <= Float.MAX_VALUE) {
                                    CPUUsageChecker.this.mCurrentProcessRateTotal += f2;
                                    CPUUsageChecker.this.mTotalRateTotal += f;
                                    CPUUsageInfo cPUUsageInfo = new CPUUsageInfo();
                                    cPUUsageInfo.mCurrentProcessCPURate = f2;
                                    cPUUsageInfo.mTotalCPURate = f;
                                    CPUUsageChecker.this.mUsageInfos.add(cPUUsageInfo);
                                }
                            }
                        }
                    }
                }
            }, 0L, this.mIntervalTimeMillis, TimeUnit.MILLISECONDS);
            if (this.mDebug) {
                Log.d(TAG, "start, threadId: " + this.mCheckThreadId + ", processId: " + this.mCheckProcessId + ", check stoped");
            }
        } catch (Throwable th) {
            if (this.mDebug) {
                Log.e(TAG, "start, Exception: " + th.toString());
            }
            this.mIsRunning = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, String> stop() {
        HashMap hashMap;
        HashMap hashMap2;
        List<CPUUsageInfo> list;
        ScheduledExecutorService scheduledExecutorService = this.scheduledExecutorService;
        if (scheduledExecutorService != null) {
            try {
                scheduledExecutorService.shutdown();
            } catch (Throwable th) {
                if (this.mDebug) {
                    Log.e(TAG, "stop, Throwable 1: " + th.toString());
                }
            }
        }
        this.mIsRunning = false;
        try {
            List<CPUUsageInfo> list2 = this.mUsageInfos;
            if (list2 != null) {
                synchronized (list2) {
                    try {
                        if (this.mUsageInfos != null) {
                            float size = this.mCurrentProcessRateTotal / r4.size();
                            float size2 = this.mTotalRateTotal / this.mUsageInfos.size();
                            float f = 0.0f;
                            float f2 = 0.0f;
                            for (int i = 0; i < this.mUsageInfos.size(); i++) {
                                CPUUsageInfo cPUUsageInfo = this.mUsageInfos.get(i);
                                if (cPUUsageInfo == null) {
                                    if (this.mDebug) {
                                        Log.e(TAG, "stop, i: " + i + ", tempCPUUsageInfo is null");
                                    }
                                } else {
                                    float f3 = cPUUsageInfo.mCurrentProcessCPURate - size;
                                    f += f3 * f3;
                                    float f4 = cPUUsageInfo.mTotalCPURate - size2;
                                    f2 += f4 * f4;
                                }
                            }
                            if (this.mDebug) {
                                Log.d(TAG, "stop, currentProcessRateAVG: " + size + ", currentProcessRateVariance: " + f + ", totalRateAVG: " + size2 + ", totalRateVariance: " + f2 + ", count: " + this.mUsageInfos.size());
                            }
                            try {
                                hashMap2 = new HashMap();
                                try {
                                    hashMap2.put("currentProcessRateAVG", String.valueOf(size));
                                    hashMap2.put("currentProcessRateVariance", String.valueOf(f));
                                    hashMap2.put("totalRateAVG", String.valueOf(size2));
                                    hashMap2.put("totalRateVariance", String.valueOf(f2));
                                    hashMap2.put("count", String.valueOf(this.mUsageInfos.size()));
                                    hashMap2.put("threadId", String.valueOf(this.mCheckThreadId));
                                    hashMap2.put("processId", String.valueOf(this.mCheckProcessId));
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        if (this.mDebug) {
                                            Log.w(TAG, "stop, Throwable 2: " + th.toString());
                                        }
                                        list = this.mUsageInfos;
                                        if (list != null) {
                                        }
                                        this.mCurrentProcessRateTotal = 0.0f;
                                        this.mTotalRateTotal = 0.0f;
                                        return hashMap2;
                                    } catch (Throwable th3) {
                                        hashMap = hashMap2;
                                        th = th3;
                                        while (true) {
                                            try {
                                                try {
                                                    break;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    if (this.mDebug) {
                                                        Log.w(TAG, "stop, Throwable: " + th.toString());
                                                    }
                                                    hashMap2 = hashMap;
                                                    list = this.mUsageInfos;
                                                    if (list != null) {
                                                    }
                                                    this.mCurrentProcessRateTotal = 0.0f;
                                                    this.mTotalRateTotal = 0.0f;
                                                    return hashMap2;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                hashMap2 = null;
                            }
                        } else {
                            hashMap2 = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        hashMap = null;
                    }
                }
            } else {
                hashMap2 = null;
            }
        } catch (Throwable th8) {
            th = th8;
            hashMap = null;
        }
        list = this.mUsageInfos;
        if (list != null) {
            list.clear();
            this.mUsageInfos = null;
        }
        this.mCurrentProcessRateTotal = 0.0f;
        this.mTotalRateTotal = 0.0f;
        return hashMap2;
    }

    private CPUUsageChecker() {
    }
}
