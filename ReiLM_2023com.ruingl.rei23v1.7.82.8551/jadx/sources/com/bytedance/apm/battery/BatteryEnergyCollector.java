package com.bytedance.apm.battery;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.apm.constant.i;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.f;
import com.bytedance.apm.perf.traffic.h;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BatteryEnergyCollector extends com.bytedance.apm.perf.a implements com.bytedance.apm.battery.internal.c {

    /* renamed from: c, reason: collision with root package name */
    private static final String f569c = "BatteryEnergyCollector";
    private static final int d = 3000;
    private static final long e = 120000;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f570g;
    private long h;
    private String i;
    private ConcurrentHashMap<String, a> j;
    private final Object k;
    private long l;
    private float m;
    private long n;
    private long o;
    private boolean p;
    private h q;
    private CopyOnWriteArrayList<Long> r;
    private com.ss.thor.c s;

    static /* synthetic */ long j(BatteryEnergyCollector batteryEnergyCollector) {
        long j = batteryEnergyCollector.l + 1;
        batteryEnergyCollector.l = j;
        return j;
    }

    private BatteryEnergyCollector() {
        this.j = new ConcurrentHashMap<>();
        this.k = new Object();
        this.l = 0L;
        this.m = 0.0f;
        this.n = 0L;
        this.o = 0L;
        this.q = h.getInstance();
        this.r = new CopyOnWriteArrayList<>();
        this.s = new com.ss.thor.c() { // from class: com.bytedance.apm.battery.BatteryEnergyCollector.1
            @Override // com.ss.thor.c
            public void onStart() {
                BatteryEnergyCollector.this.h();
            }

            @Override // com.ss.thor.c
            public void onUpdate(float f, float f2, long j) {
                synchronized (BatteryEnergyCollector.this.k) {
                    if (TextUtils.isEmpty(BatteryEnergyCollector.this.i)) {
                        return;
                    }
                    if (!BatteryEnergyCollector.this.f() && !BatteryEnergyCollector.this.p) {
                        if (BatteryEnergyCollector.this.l == 0) {
                            BatteryEnergyCollector.this.n = com.bytedance.apm.util.d.getAppCPUTime();
                            BatteryEnergyCollector batteryEnergyCollector = BatteryEnergyCollector.this;
                            batteryEnergyCollector.o = batteryEnergyCollector.q.getTotalBytes();
                            BatteryEnergyCollector.this.r.clear();
                        }
                        BatteryEnergyCollector.j(BatteryEnergyCollector.this);
                        BatteryEnergyCollector.this.m += f;
                        if (BatteryEnergyCollector.this.l > 20) {
                            if (BatteryEnergyCollector.this.m > 200.0f) {
                                float f3 = BatteryEnergyCollector.this.m / ((float) BatteryEnergyCollector.this.l);
                                a aVar = new a();
                                aVar.a(f3);
                                aVar.setCurrentCapacity(j);
                                aVar.a(com.bytedance.apm.util.d.getAppCPUTime() - BatteryEnergyCollector.this.n);
                                aVar.b(BatteryEnergyCollector.this.q.getTotalBytes() - BatteryEnergyCollector.this.o);
                                aVar.a(BatteryEnergyCollector.this.r);
                                BatteryEnergyCollector.this.j.put(BatteryEnergyCollector.this.i, aVar);
                            }
                            BatteryEnergyCollector.this.h();
                        }
                        return;
                    }
                    BatteryEnergyCollector.this.g();
                }
            }

            @Override // com.ss.thor.c
            public void onStop() {
                BatteryEnergyCollector.this.h();
            }
        };
        this.f943a = "battery";
        a(com.bytedance.apm.c.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private static final BatteryEnergyCollector f575a = new BatteryEnergyCollector();

        private b() {
        }
    }

    public static BatteryEnergyCollector getInstance() {
        return b.f575a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void a(JSONObject jSONObject) {
        boolean z = Build.VERSION.SDK_INT >= 21 && jSONObject.optInt(p.PERF_BATTERY_ENERGY_ENABLE_UPLOAD, 0) == 1;
        this.f = z;
        if (z) {
            this.f570g = jSONObject.optInt(p.PERF_BATTERY_ENERGY_SAMPLE_INTERVAL, 3000);
            this.h = jSONObject.optLong(p.PERF_BATTERY_ENERGY_UPLOAD_INTERVAL, 120000L);
        } else {
            ActivityLifeObserver.getInstance().unregister(this);
            com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
        }
    }

    public void startSceneMonitor(String str) {
        if (!this.f || f() || this.p) {
            return;
        }
        synchronized (this.k) {
            com.ss.thor.b.start(com.bytedance.apm.c.getContext(), this.s, 5, this.f570g);
            if (TextUtils.isEmpty(this.i)) {
                com.bytedance.apm.thread.b.getInstance().addTimeTask(this);
            }
            this.i = str;
            h();
        }
    }

    public void endSceneMonitor(String str) {
        if (this.f) {
            synchronized (this.k) {
                if (str.equals(this.i)) {
                    this.i = null;
                    com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
                    com.ss.thor.b.stop();
                    h();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (TextUtils.isEmpty(this.i)) {
            return;
        }
        this.i = null;
        com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
        com.ss.thor.b.stop();
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void onStart() {
        super.onStart();
        for (Map.Entry<String, a> entry : this.j.entrySet()) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("scene", entry.getKey());
                jSONObject.put(i.KEY_CURRENT_GALVANIC, entry.getValue().a());
                jSONObject.put(i.KEY_CURRENT_CAPACITY, entry.getValue().getCurrentCapacity());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("cpu_time", entry.getValue().b());
                jSONObject3.put("traffic", entry.getValue().c());
                jSONObject3.put("loc", entry.getValue().d());
                com.bytedance.apm.data.pipeline.a.getInstance().handle(new f("battery", "", jSONObject, jSONObject2, jSONObject3));
            } catch (JSONException unused) {
            }
        }
        this.j.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void c() {
        super.c();
    }

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return !f();
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        super.onFront(activity);
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
        super.onBackground(activity);
        com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
        synchronized (this.k) {
            g();
        }
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.l = 0L;
        this.m = 0.0f;
    }

    @Override // com.bytedance.apm.battery.internal.c
    public void onLocRequest(long j) {
        synchronized (this.k) {
            this.r.add(Long.valueOf(j));
        }
    }

    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        float f572a;

        /* renamed from: b, reason: collision with root package name */
        long f573b;

        /* renamed from: c, reason: collision with root package name */
        long f574c;
        long d;
        StringBuilder e = new StringBuilder();

        public a() {
        }

        float a() {
            return this.f572a;
        }

        void a(float f) {
            this.f572a = f;
        }

        long b() {
            return this.f573b;
        }

        void a(long j) {
            this.f573b = j;
        }

        long c() {
            return this.f574c;
        }

        void b(long j) {
            this.f574c = j;
        }

        public long getCurrentCapacity() {
            return this.d;
        }

        public void setCurrentCapacity(long j) {
            this.d = j;
        }

        String d() {
            return this.e.toString();
        }

        void a(List<Long> list) {
            if (list == null || list.size() == 0) {
                return;
            }
            for (int i = 0; i < list.size() - 1; i++) {
                StringBuilder sb = this.e;
                sb.append(list.get(i));
                sb.append(',');
            }
            this.e.append(list.get(list.size() - 1));
        }
    }

    private void a(Context context) {
        boolean z;
        try {
            Intent registerReceiver = context.registerReceiver(new PowerConnectionReceiver(), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("status", -1);
                if (intExtra != 2 && intExtra != 5) {
                    z = false;
                    this.p = z;
                    return;
                }
                z = true;
                this.p = z;
                return;
            }
        } catch (Throwable unused) {
        }
        this.p = true;
    }

    /* loaded from: classes.dex */
    public class PowerConnectionReceiver extends BroadcastReceiver {
        public PowerConnectionReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("status", -1);
            BatteryEnergyCollector.this.p = intExtra == 2 || intExtra == 5;
            if (BatteryEnergyCollector.this.p) {
                synchronized (BatteryEnergyCollector.this.k) {
                    BatteryEnergyCollector.this.g();
                }
            }
        }
    }
}
