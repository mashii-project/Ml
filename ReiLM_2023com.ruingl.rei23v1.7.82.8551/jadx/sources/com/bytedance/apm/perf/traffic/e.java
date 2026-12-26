package com.bytedance.apm.perf.traffic;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;

/* compiled from: NewTrafficStatisticsImpl.java */
/* loaded from: classes.dex */
public class e implements c {
    public static final String NETSTATS_UID_BUCKET_DURATION = "netstats_uid_bucket_duration";
    private static final long k = 3600000;
    private static final long l = 1000;
    private static final long m = 1024;
    private static final String n = "NewTrafficStatisticsImp";
    private NetworkStatsManager i;

    /* renamed from: a, reason: collision with root package name */
    private long f1021a = 0;

    /* renamed from: b, reason: collision with root package name */
    private long f1022b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long f1023c = 0;
    private long d = 0;
    private long e = 0;
    private long f = 0;

    /* renamed from: g, reason: collision with root package name */
    private long f1024g = -1;
    private boolean h = true;
    private long j = -1;
    private int o = -1;

    @Override // com.bytedance.apm.perf.traffic.c
    public void init() {
        Context context = com.bytedance.apm.c.getContext();
        if (context != null) {
            this.j = Settings.Global.getLong(context.getContentResolver(), NETSTATS_UID_BUCKET_DURATION, 3600000L);
        } else {
            this.j = 3600000L;
        }
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.traffic.e.1
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                e.this.f1024g = currentTimeMillis;
                long j = currentTimeMillis - (currentTimeMillis % e.this.j);
                long j2 = e.this.j + j;
                e eVar = e.this;
                eVar.f1021a = eVar.a(j, j2, 1);
                e eVar2 = e.this;
                eVar2.f1022b = eVar2.a(j, j2, 0);
            }
        });
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileBytes() {
        a();
        return this.d + this.f;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiBytes() {
        a();
        return this.f1023c + this.e;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getBackBytes() {
        a();
        return this.d + this.f1023c;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getFrontBytes() {
        a();
        return this.f + this.e;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileFrontBytes() {
        a();
        return this.f;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileBackBytes() {
        a();
        return this.d;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiFrontBytes() {
        a();
        return this.e;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiBackBytes() {
        a();
        return this.f1023c;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getTotalBytes() {
        return getMobileBytes() + getWifiBytes();
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public void onStatusChange(boolean z) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.traffic.e.2
            @Override // java.lang.Runnable
            public void run() {
                e.this.a();
            }
        });
        this.h = !z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f1024g;
        if (currentTimeMillis - j2 < 1000) {
            return;
        }
        long j3 = this.j;
        long j4 = currentTimeMillis - (currentTimeMillis % j3);
        long j5 = 0;
        if (j2 >= j4 && currentTimeMillis <= j4 + j3) {
            long a2 = a(j2, currentTimeMillis, 0);
            j5 = a2 - this.f1022b;
            this.f1022b = a2;
            long a3 = a(this.f1024g, currentTimeMillis, 1);
            j = a3 - this.f1021a;
            this.f1021a = a3;
        } else if (j2 < j4) {
            long j6 = j4 - j3;
            long j7 = j4 - 1;
            long a4 = a(j6, j7, 0) - this.f1022b;
            long a5 = a(j4, currentTimeMillis, 0);
            long j8 = a4 < 1024 ? a5 : a4 + a5;
            this.f1022b = a5;
            long a6 = a(j6, j7, 1) - this.f1021a;
            long a7 = a(j4, currentTimeMillis, 1);
            long j9 = a6 < 1024 ? a7 : a6 + a7;
            this.f1021a = a7;
            j = j9;
            j5 = j8;
        } else {
            j = 0;
        }
        if (this.h) {
            this.f += j5;
            this.e += j;
        } else {
            this.d += j5;
            this.f1023c += j;
        }
        this.f1024g = currentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(long j, long j2, int i) {
        Context context = com.bytedance.apm.c.getContext();
        if (this.i == null) {
            this.i = (NetworkStatsManager) context.getApplicationContext().getSystemService("netstats");
        }
        if (this.i == null) {
            return -1L;
        }
        NetworkStats networkStats = null;
        NetworkStats.Bucket bucket = new NetworkStats.Bucket();
        long j3 = 0;
        try {
            networkStats = this.i.querySummary(i, null, j, j2);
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

    private int a(Context context) {
        if (this.o == -1) {
            try {
                PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 128);
                if (packageInfo != null) {
                    this.o = packageInfo.applicationInfo.uid;
                }
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
            }
        }
        return this.o;
    }
}
