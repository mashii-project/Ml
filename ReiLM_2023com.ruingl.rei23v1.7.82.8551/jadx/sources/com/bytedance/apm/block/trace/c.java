package com.bytedance.apm.block.trace;

import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.apm.trace.fps.RealFpsTracer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: FrameTracer.java */
/* loaded from: classes.dex */
public class c extends com.bytedance.apm.block.trace.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f668a = "FrameTracer";

    /* renamed from: b, reason: collision with root package name */
    private final long f669b = 10000;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<RealFpsTracer> f670c = new ArrayList<>();
    private HashMap<String, b> d = new HashMap<>();
    private a e = new a();

    public c() {
        g.getMonitor().setFullFpsTracer(true);
        FpsTracer.setFullFpsTracer(true);
    }

    @Override // com.bytedance.apm.block.a
    public void doFrame(String str, long j, long j2) {
        super.doFrame(str, j, j2);
        a(str, j, j2);
        for (int i = 0; i < this.f670c.size(); i++) {
            this.f670c.get(i).doDropCompute(j, j2);
        }
    }

    public void doBlock(final long j, final boolean z) {
        g.getMonitor().f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.e.collect(j, z);
                for (int i = 0; i < c.this.f670c.size(); i++) {
                    ((RealFpsTracer) c.this.f670c.get(i)).doBlock(j, z);
                }
            }
        });
    }

    public void addFpsTracer(final RealFpsTracer realFpsTracer) {
        g.getMonitor().f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.f670c.add(realFpsTracer);
            }
        });
    }

    public void removeFpsTracer(final RealFpsTracer realFpsTracer) {
        g.getMonitor().f693a.post(new Runnable() { // from class: com.bytedance.apm.block.trace.c.3
            @Override // java.lang.Runnable
            public void run() {
                c.this.f670c.remove(realFpsTracer);
            }
        });
    }

    private void a(String str, long j, long j2) {
        if (((int) (j2 - j)) <= 0) {
            return;
        }
        b bVar = this.d.get(str);
        if (bVar == null) {
            bVar = new b(str);
            this.d.put(str, bVar);
        }
        bVar.a(j, j2);
        if (bVar.f679b >= 10000) {
            this.d.remove(str);
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FrameTracer.java */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        String f678a;

        /* renamed from: b, reason: collision with root package name */
        long f679b;

        /* renamed from: c, reason: collision with root package name */
        int f680c = 0;
        int d;
        int[] e;
        int f;

        b(String str) {
            this.f678a = str;
            int refreshRate = com.bytedance.apm.util.j.getRefreshRate() - 1;
            this.f = refreshRate;
            this.e = new int[(refreshRate - 0) + 1];
        }

        void a(long j, long j2) {
            float frameIntervalMillis = com.bytedance.apm.util.j.getFrameIntervalMillis();
            long j3 = j2 - j;
            this.f679b += j3;
            int min = Math.min(Math.max((int) (((float) j3) / frameIntervalMillis), 0), this.f);
            int[] iArr = this.e;
            iArr[min] = iArr[min] + 1;
            this.d += min;
            this.f680c++;
        }

        void a() {
            try {
                float frameIntervalMillis = com.bytedance.apm.util.j.getFrameIntervalMillis();
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i <= this.f; i++) {
                    if (this.e[i] > 0) {
                        jSONObject.put(String.valueOf(i), this.e[i]);
                    }
                }
                int refreshRate = ((this.f680c * 100) * com.bytedance.apm.util.j.getRefreshRate()) / (this.f680c + this.d);
                com.bytedance.apm.trace.fps.a aVar = com.bytedance.apm.trace.fps.a.getInstance();
                String str = this.f678a;
                double d = refreshRate;
                Double.isNaN(d);
                aVar.aggregate(str, (float) (d / 100.0d));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("scene", this.f678a);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("total_scroll_time", this.f679b);
                jSONObject3.put(com.bytedance.apm.constant.c.KEY_DROP_RATE, 1.0f - ((this.f680c * 1.0f) / ((int) (((float) this.f679b) / frameIntervalMillis))));
                jSONObject3.put("refresh_rate", this.f + 1);
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new com.bytedance.apm.data.type.f("fps_drop", this.f678a, jSONObject, jSONObject2, jSONObject3));
            } catch (Throwable unused) {
            }
            this.f680c = 0;
            this.d = 0;
            this.f679b = 0L;
        }

        public String toString() {
            return "visibleScene=" + this.f678a + ", sumFrame=" + this.f680c + ", sumDroppedFrames=" + this.d + ", sumFrameCost=" + this.f679b + ", dropLevel=" + Arrays.toString(this.e);
        }
    }

    /* compiled from: FrameTracer.java */
    /* loaded from: classes.dex */
    public static class a {
        public int frameBlockCount = 0;
        public int blockCount = 0;
        public long blockDuration = 0;

        public void collect(long j, boolean z) {
            if (z) {
                this.frameBlockCount++;
            }
            this.blockCount++;
            this.blockDuration += j;
        }
    }
}
