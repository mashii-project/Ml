package com.bytedance.apm.launch;

import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LaunchPerfDataFetcher.java */
/* loaded from: classes.dex */
public class h {
    /* JADX WARN: Can't wrap try/catch for region: R(16:1|2|3|4|(2:5|6)|(4:7|8|(3:10|(3:44|45|46)(3:12|13|(3:41|42|43)(3:15|16|(3:38|39|40)(3:18|19|(3:35|36|37)(3:21|22|(3:32|33|34)(3:24|25|(3:27|28|29)(1:31))))))|30)(0)|47)|48|(2:50|51)|52|53|(1:55)|57|58|(2:62|63)|60|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:1|2|3|4|5|6|(4:7|8|(3:10|(3:44|45|46)(3:12|13|(3:41|42|43)(3:15|16|(3:38|39|40)(3:18|19|(3:35|36|37)(3:21|22|(3:32|33|34)(3:24|25|(3:27|28|29)(1:31))))))|30)(0)|47)|48|(2:50|51)|52|53|(1:55)|57|58|(2:62|63)|60|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:7|8|(3:10|(3:44|45|46)(3:12|13|(3:41|42|43)(3:15|16|(3:38|39|40)(3:18|19|(3:35|36|37)(3:21|22|(3:32|33|34)(3:24|25|(3:27|28|29)(1:31))))))|30)(0))|47) */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127 A[Catch: all -> 0x015b, TRY_LEAVE, TryCatch #5 {all -> 0x015b, blocks: (B:53:0x0121, B:55:0x0127), top: B:52:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a getLaunchTraceData() {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        a aVar = new a();
        try {
            int myPid = Process.myPid();
            BufferedReader bufferedReader3 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/" + myPid + "/task/" + myPid + "/sched"), 100);
            } catch (Throwable unused) {
            }
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (!readLine.contains("se.statistics.iowait_sum")) {
                            if (!readLine.contains("se.statistics.wait_sum")) {
                                if (!readLine.contains("se.statistics.sum_sleep_runtime")) {
                                    if (!readLine.contains("nr_voluntary_switches")) {
                                        if (!readLine.contains("nr_involuntary_switches")) {
                                            if (readLine.contains("se.sum_exec_runtime")) {
                                                aVar.e = Double.parseDouble(readLine.substring(readLine.lastIndexOf(" ") + 1));
                                            }
                                        } else {
                                            aVar.f920g = Long.parseLong(readLine.substring(readLine.lastIndexOf(" ") + 1));
                                        }
                                    } else {
                                        aVar.f = Long.parseLong(readLine.substring(readLine.lastIndexOf(" ") + 1));
                                    }
                                } else {
                                    aVar.j = Double.parseDouble(readLine.substring(readLine.lastIndexOf(" ") + 1));
                                }
                            } else {
                                aVar.i = Double.parseDouble(readLine.substring(readLine.lastIndexOf(" ") + 1));
                            }
                        } else {
                            aVar.h = Double.parseDouble(readLine.substring(readLine.lastIndexOf(" ") + 1));
                        }
                    }
                } catch (Throwable unused2) {
                    bufferedReader3 = bufferedReader;
                    bufferedReader = bufferedReader3;
                    break;
                    bufferedReader2 = new BufferedReader(new FileReader("/proc/" + myPid + "/task/" + myPid + "/stat"), 100);
                    String[] split = bufferedReader2.readLine().split(" ");
                    aVar.m = Long.parseLong(split[9]);
                    aVar.n = Long.parseLong(split[11]);
                    if (Build.VERSION.SDK_INT >= 23) {
                    }
                    a(aVar);
                    if (bufferedReader2 != null) {
                    }
                    return aVar;
                }
                break;
            }
            bufferedReader2 = new BufferedReader(new FileReader("/proc/" + myPid + "/task/" + myPid + "/stat"), 100);
        } finally {
            return aVar;
        }
        try {
            String[] split2 = bufferedReader2.readLine().split(" ");
            aVar.m = Long.parseLong(split2[9]);
            aVar.n = Long.parseLong(split2[11]);
        } catch (Throwable unused3) {
            bufferedReader = bufferedReader2;
            bufferedReader2 = bufferedReader;
            if (Build.VERSION.SDK_INT >= 23) {
            }
            a(aVar);
            if (bufferedReader2 != null) {
            }
            return aVar;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            aVar.f917a = Long.parseLong(Debug.getRuntimeStat(com.bytedance.apm.constant.i.ART_GC_GC_COUNT));
            aVar.f918b = Long.parseLong(Debug.getRuntimeStat(com.bytedance.apm.constant.i.ART_GC_GC_TIME));
            aVar.f919c = Long.parseLong(Debug.getRuntimeStat(com.bytedance.apm.constant.i.ART_GC_BLOCKING_GC_COUNT));
            aVar.d = Long.parseLong(Debug.getRuntimeStat(com.bytedance.apm.constant.i.ART_GC_BLOCKING_GC_TIME));
        }
        a(aVar);
        if (bufferedReader2 != null) {
            try {
                bufferedReader2.close();
            } catch (Throwable unused4) {
            }
        }
        return aVar;
    }

    private static void a(a aVar) {
        int i;
        ThreadGroup threadGroup;
        try {
            i = new File("/proc/self/task/").listFiles().length;
        } catch (Throwable unused) {
            i = 0;
        }
        if (i == 0 || (threadGroup = Looper.getMainLooper().getThread().getThreadGroup()) == null) {
            return;
        }
        while (threadGroup.getParent() != null) {
            threadGroup = threadGroup.getParent();
        }
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int enumerate = threadGroup.enumerate(threadArr);
        LinkedList linkedList = new LinkedList();
        for (int i2 = 0; i2 < enumerate; i2++) {
            String name = threadArr[i2].getName();
            if (!TextUtils.isEmpty(name)) {
                linkedList.add(name);
            }
        }
        aVar.o = i;
        aVar.p = linkedList;
    }

    /* compiled from: LaunchPerfDataFetcher.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private long f917a = -1;

        /* renamed from: b, reason: collision with root package name */
        private long f918b = -1;

        /* renamed from: c, reason: collision with root package name */
        private long f919c = -1;
        private long d = -1;
        private double e = -1.0d;
        private long f = -1;

        /* renamed from: g, reason: collision with root package name */
        private long f920g = -1;
        private double h = -1.0d;
        private double i = -1.0d;
        private double j = -1.0d;
        private long k = -1;
        private long l = -1;
        private long m = -1;
        private long n = -1;
        private long o = -1;
        private List<String> p = null;

        public List<String> getJavaThreadNameList() {
            return this.p;
        }

        public long getGcCount() {
            return this.f917a;
        }

        public long getGcTime() {
            return this.f918b;
        }

        public long getBlockGcCount() {
            return this.f919c;
        }

        public long getBlockGcTime() {
            return this.d;
        }

        public double getIowaitTime() {
            return this.h;
        }

        public double getRunnableTime() {
            return this.i;
        }

        public double getSleepTime() {
            return this.j;
        }

        public long getMinorFault() {
            return this.m;
        }

        public long getMajorFault() {
            return this.n;
        }

        public long getAllThreadCount() {
            return this.o;
        }

        public double getCpuTime() {
            return this.e;
        }

        public long getVoluntarySwitches() {
            return this.f;
        }

        public long getInVoluntarySwitches() {
            return this.f920g;
        }

        public long getLockTime() {
            return this.k;
        }

        public void setLockTime(long j) {
            this.k = j;
        }

        public long getBinderTime() {
            return this.l;
        }

        public void setBinderTime(long j) {
            this.l = j;
        }

        public String toString() {
            return "LaunchTraceData{gcCount=" + this.f917a + ", gcTime=" + this.f918b + ", blockGcCount=" + this.f919c + ", blockGcTime=" + this.d + ", cpuTime=" + this.e + ", voluntarySwitches=" + this.f + ", inVoluntarySwitches=" + this.f920g + ", iowaitTime=" + this.h + ", runnableTime=" + this.i + ", sleepTime=" + this.j + ", minorFault=" + this.m + ", majorFault=" + this.n + ", allThreadCount=" + this.o + ", javaThreadNameList=" + this.p + ", lockTime=" + this.k + ", binderTime=" + this.l + '}';
        }
    }
}
