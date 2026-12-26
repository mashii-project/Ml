package com.bytedance.apm.block.trace;

import org.json.JSONObject;

/* compiled from: JankTracer.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    private static volatile e f682b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f683c;
    private static final int d = 0;

    /* renamed from: a, reason: collision with root package name */
    private b f684a = new a();

    /* compiled from: JankTracer.java */
    /* loaded from: classes.dex */
    public interface b {
        void collectEnd();

        void doFrame(long j, long[] jArr);

        boolean needFilter();
    }

    public void reportJank(JSONObject jSONObject) {
    }

    private e() {
    }

    public static e getInstance() {
        if (f682b == null) {
            synchronized (e.class) {
                if (f682b == null) {
                    f682b = new e();
                }
            }
        }
        return f682b;
    }

    public void setJankCalculator(b bVar) {
        if (bVar != null) {
            this.f684a = bVar;
        }
    }

    public void doFrame(final long[] jArr, final long j) {
        if (!this.f684a.needFilter()) {
            g.getMonitor().f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.f684a.doFrame(j, jArr);
                }
            });
            f683c = true;
        } else if (f683c) {
            g.getMonitor().f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.e.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.f684a.collectEnd();
                }
            });
            f683c = false;
        }
    }

    public com.bytedance.apm.thread.d getThreadWithHandler() {
        return g.getMonitor().f693a;
    }

    /* compiled from: JankTracer.java */
    /* loaded from: classes.dex */
    static class a implements b {
        @Override // com.bytedance.apm.block.trace.e.b
        public void collectEnd() {
        }

        @Override // com.bytedance.apm.block.trace.e.b
        public void doFrame(long j, long[] jArr) {
        }

        @Override // com.bytedance.apm.block.trace.e.b
        public boolean needFilter() {
            return false;
        }

        a() {
        }
    }
}
