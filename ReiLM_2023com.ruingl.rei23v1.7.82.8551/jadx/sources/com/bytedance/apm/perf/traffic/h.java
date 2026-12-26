package com.bytedance.apm.perf.traffic;

import android.os.Build;

/* compiled from: TrafficStatisticWrapper.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private c f1038a;

    private h() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1038a = new e();
        } else {
            this.f1038a = new f();
        }
        this.f1038a.init();
    }

    public static h getInstance() {
        return a.f1039a;
    }

    public long getMobileBytes() {
        return this.f1038a.getMobileBytes();
    }

    public long getWifiBytes() {
        return this.f1038a.getWifiBytes();
    }

    public long getBackBytes() {
        return this.f1038a.getBackBytes();
    }

    public long getFrontBytes() {
        return this.f1038a.getFrontBytes();
    }

    public long getMobileFrontBytes() {
        return this.f1038a.getMobileFrontBytes();
    }

    public long getMobileBackBytes() {
        return this.f1038a.getMobileBackBytes();
    }

    public long getWifiFrontBytes() {
        return this.f1038a.getWifiFrontBytes();
    }

    public long getWifiBackBytes() {
        return this.f1038a.getWifiBackBytes();
    }

    public long getTotalBytes() {
        return this.f1038a.getTotalBytes();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.f1038a.onStatusChange(z);
    }

    /* compiled from: TrafficStatisticWrapper.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static h f1039a = new h();

        private a() {
        }
    }
}
