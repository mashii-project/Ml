package com.bytedance.monitor.collector;

import android.util.Pair;

/* compiled from: AtraceMonitor.java */
/* loaded from: classes.dex */
public class c extends b {
    @Override // com.bytedance.monitor.collector.b
    protected void a(int i) {
    }

    public c(int i) {
        super(i, n.ATRACE_MONITOR);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.monitor.collector.b
    public Pair<String, ?> dumpInfo() {
        try {
            if (o.f2543a) {
                return new Pair<>(this.f2486a, c());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.monitor.collector.b
    public Pair<String, ?> dumpInfosRange(long j, long j2) {
        try {
            if (o.f2543a) {
                return new Pair<>(this.f2486a, a(j, j2));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.monitor.collector.b
    public void a(long j, long j2, long j3) {
        try {
            if (o.f2543a) {
                if (j2 - j > 250) {
                    j2 = j + 250;
                }
                MonitorJni.doDumpAtraceRangeToALog(j, j2);
            }
        } catch (Throwable unused) {
        }
    }

    public void enableAtrace(long j) {
        try {
            if (o.f2543a) {
                MonitorJni.doEnableAtrace(this.f2488c, j);
            }
        } catch (Throwable unused) {
        }
    }

    public void disableAtrace() {
        try {
            if (o.f2543a) {
                MonitorJni.doDisableAtrace();
            }
        } catch (Throwable unused) {
        }
    }

    public void enableLock() {
        try {
            if (o.f2543a) {
                MonitorJni.doEnableLock();
            }
        } catch (Throwable unused) {
        }
    }

    private String c() {
        if (o.f2543a) {
            return MonitorJni.doDumpAtrace();
        }
        return null;
    }

    private String a(long j, long j2) {
        if (o.f2543a) {
            return MonitorJni.doDumpAtraceRange(j, j2);
        }
        return null;
    }
}
