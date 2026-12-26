package com.bytedance.monitor.collector;

import android.util.Pair;

/* compiled from: ProcMonitor.java */
/* loaded from: classes.dex */
public class p extends b {
    com.bytedance.monitor.util.thread.e f;

    /* renamed from: g, reason: collision with root package name */
    private int f2550g;
    private int h;
    private boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(int i) {
        super(i, n.PROC_MONITOR);
        this.f2550g = 200;
        this.h = 1000;
        this.i = true;
        this.f = com.bytedance.monitor.util.thread.c.wrapLightWeightTask("collect-proc", new Runnable() { // from class: com.bytedance.monitor.collector.p.1
            @Override // java.lang.Runnable
            public void run() {
                p.this.collect();
            }
        });
    }

    public static void init() {
        try {
            if (o.f2543a) {
                MonitorJni.doInit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public void start() {
        super.start();
        try {
            if (o.f2543a) {
                boolean z = this.i;
                if (z) {
                    this.h = 5000;
                } else {
                    this.h = 1000;
                }
                MonitorJni.keepProcHyperOpen(z);
                MonitorJni.doStart();
                if (this.e != null) {
                    this.e.scheduleWithFixedDelay(this.f, 0L, this.h);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void collect() {
        if (o.f2543a) {
            MonitorJni.doCollect();
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public void stop() {
        super.stop();
        try {
            if (o.f2543a) {
                if (this.e != null) {
                    this.e.removeTask(this.f);
                }
                MonitorJni.doStop();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.monitor.collector.b
    protected void a(int i) {
        try {
            if (o.f2543a) {
                stop();
                if (i != 0) {
                    if (i == 1) {
                        this.f2550g = 200;
                        this.h = 1000;
                        MonitorJni.setBufferSize(200);
                    } else if (i == 2 || i == 3) {
                        this.f2550g = 400;
                        this.h = 1000;
                        MonitorJni.setBufferSize(400);
                    }
                    start();
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public void destroy() {
        super.destroy();
        try {
            if (o.f2543a) {
                MonitorJni.doDestroy();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public synchronized Pair<String, String> dumpInfo() {
        try {
            if (!o.f2543a) {
                return null;
            }
            return new Pair<>(this.f2486a, MonitorJni.getProcInfos());
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.b
    public synchronized Pair<String, String> dumpInfosRange(long j, long j2) {
        try {
            if (!o.f2543a) {
                return null;
            }
            return new Pair<>(this.f2486a, MonitorJni.getProcInfoTimeRange(j, j2));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.monitor.collector.b
    public void a(long j, long j2, long j3) {
        try {
            if (o.f2543a && !this.i) {
                MonitorJni.dumpProcInfoTimeRangeToALog(j - j3, j2);
            }
        } catch (Throwable unused) {
        }
    }

    public static long getCpuTime(int i) {
        try {
            if (o.f2543a) {
                return MonitorJni.doGetCpuTime(i) * r.getJiffyMills();
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static String getThreadSchedInfo(int i) {
        return !o.f2543a ? "" : MonitorJni.doGetSchedInfo(i);
    }

    public void setALogCollectMode(boolean z) {
        if (z == this.i) {
            return;
        }
        this.i = z;
        start();
    }
}
