package com.bytedance.apm.perf.traffic;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.apm.util.m;
import com.qiniu.android.common.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: OldTrafficStatisticsImpl.java */
/* loaded from: classes.dex */
public class f implements c {

    /* renamed from: a, reason: collision with root package name */
    private File f1027a;

    /* renamed from: b, reason: collision with root package name */
    private List<String> f1028b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private long f1029c = -1;

    @Override // com.bytedance.apm.perf.traffic.c
    public void onStatusChange(boolean z) {
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public void init() {
        this.f1027a = new File("/proc/net/xt_qtaguid/stats");
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileBytes() {
        return getMobileBackBytes() + getMobileFrontBytes();
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiBytes() {
        return getWifiBackBytes() + getWifiFrontBytes();
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getBackBytes() {
        return getMobileBackBytes() + getWifiBackBytes();
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getFrontBytes() {
        return getMobileFrontBytes() + getWifiFrontBytes();
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileFrontBytes() {
        int myUid = Process.myUid();
        a();
        if (m.isEmpty(this.f1028b)) {
            return -1L;
        }
        Iterator<String> it = this.f1028b.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            try {
                if (!TextUtils.equals(split[3], "uid_tag_int") && myUid == Integer.parseInt(split[3])) {
                    long parseLong = Long.parseLong(split[5]);
                    long parseLong2 = Long.parseLong(split[7]);
                    if (Long.valueOf(split[4]).longValue() == 1 && split[1].startsWith("rmnet_data")) {
                        j2 += parseLong2;
                        j += parseLong;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return j + j2;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getMobileBackBytes() {
        int myUid = Process.myUid();
        a();
        if (m.isEmpty(this.f1028b)) {
            return -1L;
        }
        Iterator<String> it = this.f1028b.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            try {
                if (!TextUtils.equals(split[3], "uid_tag_int") && myUid == Integer.parseInt(split[3])) {
                    long parseLong = Long.parseLong(split[5]);
                    long parseLong2 = Long.parseLong(split[7]);
                    if (Long.valueOf(split[4]).longValue() == 0 && split[1].startsWith("rmnet_data")) {
                        j2 += parseLong2;
                        j += parseLong;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return j + j2;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiFrontBytes() {
        int myUid = Process.myUid();
        a();
        if (m.isEmpty(this.f1028b)) {
            return -1L;
        }
        Iterator<String> it = this.f1028b.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            try {
                if (!TextUtils.equals(split[3], "uid_tag_int") && myUid == Integer.parseInt(split[3])) {
                    long parseLong = Long.parseLong(split[5]);
                    long parseLong2 = Long.parseLong(split[7]);
                    if (Long.valueOf(split[4]).longValue() == 1 && split[1].startsWith("wlan")) {
                        j2 += parseLong2;
                        j += parseLong;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return j + j2;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getWifiBackBytes() {
        int myUid = Process.myUid();
        a();
        if (m.isEmpty(this.f1028b)) {
            return -1L;
        }
        Iterator<String> it = this.f1028b.iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            String[] split = it.next().split(" ");
            try {
                if (!TextUtils.equals(split[3], "uid_tag_int") && myUid == Integer.parseInt(split[3])) {
                    long parseLong = Long.parseLong(split[5]);
                    long parseLong2 = Long.parseLong(split[7]);
                    if (Long.valueOf(split[4]).longValue() == 0 && split[1].startsWith("wlan")) {
                        j2 += parseLong2;
                        j += parseLong;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return j + j2;
    }

    @Override // com.bytedance.apm.perf.traffic.c
    public long getTotalBytes() {
        return getMobileBytes() + getWifiBytes();
    }

    private void a() {
        BufferedReader bufferedReader;
        Throwable th;
        if (this.f1027a != null && System.currentTimeMillis() - this.f1029c >= 1000) {
            this.f1029c = System.currentTimeMillis();
            try {
                ArrayList arrayList = new ArrayList();
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.f1027a), Constants.UTF_8));
                int i = 1;
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (i >= 0) {
                            arrayList.add(readLine);
                        }
                        i++;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                        } finally {
                            com.bytedance.monitor.util.c.safeClose(bufferedReader);
                        }
                    }
                }
                this.f1028b.clear();
                this.f1028b.addAll(arrayList);
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
    }
}
