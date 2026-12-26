package com.bytedance.apm.util;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.qiniu.android.common.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TrafficUtils.java */
/* loaded from: classes.dex */
public class al {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1203a = 0;

    /* renamed from: b, reason: collision with root package name */
    private static volatile String f1204b = null;

    /* renamed from: c, reason: collision with root package name */
    private static volatile int f1205c = -1;

    public static boolean canCheck() {
        return Build.VERSION.SDK_INT > 22 && Build.VERSION.SDK_INT < 28 && ContextCompat.checkSelfPermission(com.bytedance.apm.c.getContext(), "android.permission.READ_PHONE_STATE") == 0;
    }

    public static com.bytedance.apm.entity.j getTrafficBytes() {
        if (Build.VERSION.SDK_INT >= 28) {
            return null;
        }
        int myUid = Process.myUid();
        List<String> a2 = a(new File("/proc/net/xt_qtaguid/stats"), Constants.UTF_8);
        if (m.isEmpty(a2)) {
            return null;
        }
        return a(myUid, a2);
    }

    public static long getNetStats(Context context, long j, long j2) {
        return getNetStats(context, j, j2, 1) + getNetStats(context, j, j2, 0);
    }

    public static long getNetStats(Context context, long j, long j2, int i) {
        NetworkStatsManager networkStatsManager;
        long j3 = 0;
        if (!canCheck() || (networkStatsManager = (NetworkStatsManager) context.getApplicationContext().getSystemService("netstats")) == null) {
            return 0L;
        }
        NetworkStats networkStats = null;
        NetworkStats.Bucket bucket = new NetworkStats.Bucket();
        try {
            networkStats = networkStatsManager.querySummary(i, null, j, j2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        long j4 = 0;
        while (networkStats != null && networkStats.hasNextBucket()) {
            networkStats.getNextBucket(bucket);
            if (a(context) == bucket.getUid()) {
                j3 += bucket.getRxBytes();
                j4 += bucket.getTxBytes();
            }
        }
        if (networkStats != null) {
            networkStats.close();
        }
        return j3 + j4;
    }

    private static com.bytedance.apm.entity.j a(int i, List<String> list) {
        long j;
        long j2;
        long j3;
        com.bytedance.apm.entity.j jVar = new com.bytedance.apm.entity.j();
        Iterator<String> it = list.iterator();
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            Iterator<String> it2 = it;
            try {
            } catch (Exception unused) {
                j = j8;
                j2 = j10;
                j3 = j11;
            }
            if (!TextUtils.equals(split[3], "uid_tag_int")) {
                if (i == Integer.parseInt(split[3])) {
                    long parseLong = Long.parseLong(split[5]);
                    long parseLong2 = Long.parseLong(split[7]);
                    if (Long.valueOf(split[4]).longValue() == 0) {
                        j = j8;
                        j13 += parseLong + parseLong2;
                        try {
                            if (split[1].startsWith("rmnet_data")) {
                                j5 += parseLong2;
                                j4 += parseLong;
                            } else if (split[1].startsWith("wlan")) {
                                j7 += parseLong2;
                                j6 += parseLong;
                            }
                        } catch (Exception unused2) {
                            j2 = j10;
                            j3 = j11;
                            j11 = j3;
                            j10 = j2;
                            j8 = j;
                            it = it2;
                        }
                    } else {
                        j = j8;
                        long j14 = j13;
                        j12 += parseLong + parseLong2;
                        try {
                            if (split[1].startsWith("rmnet_data")) {
                                j9 += parseLong2;
                                j8 = j + parseLong;
                                j13 = j14;
                            } else {
                                if (split[1].startsWith("wlan")) {
                                    j11 += parseLong2;
                                    j10 += parseLong;
                                }
                                j13 = j14;
                            }
                        } catch (Exception unused3) {
                            j3 = j11;
                            j2 = j10;
                            j13 = j14;
                            j11 = j3;
                            j10 = j2;
                            j8 = j;
                            it = it2;
                        }
                    }
                    j8 = j;
                } else {
                    j = j8;
                    j2 = j10;
                    j10 = j2;
                    j8 = j;
                }
            }
            it = it2;
        }
        long j15 = j8;
        jVar.setBackMobileRecBytes(j4);
        jVar.setBackMobileSendBytes(j5);
        jVar.setBackWifiRecBytes(j6);
        jVar.setBackWifiSendBytes(j7);
        jVar.setFrontMobileRecBytes(j15);
        jVar.setFrontMobileSendBytes(j9);
        jVar.setFrontWifiRecBytes(j10);
        jVar.setFrontWifiSendBytes(j11);
        jVar.setFrontTotalBytes(j12);
        jVar.setBackTotalBytes(j13);
        return jVar;
    }

    private static int a(Context context) {
        if (f1205c == -1) {
            try {
                PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 128);
                if (packageInfo != null) {
                    f1205c = packageInfo.applicationInfo.uid;
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return f1205c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> a(File file, String str) {
        BufferedReader bufferedReader;
        String readLine;
        if (file == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int i = 1;
            if (str != null && str.trim().length() != 0) {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), str));
                while (true) {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            return arrayList;
                        }
                        if (i >= 0) {
                            arrayList.add(readLine);
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                            return null;
                        } finally {
                            com.bytedance.monitor.util.c.safeClose(bufferedReader);
                        }
                    }
                }
            }
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                readLine = bufferedReader.readLine();
                if (readLine != null) {
                }
                i++;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }
}
