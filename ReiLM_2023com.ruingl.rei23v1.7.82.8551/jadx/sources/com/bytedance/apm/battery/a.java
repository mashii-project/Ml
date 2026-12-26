package com.bytedance.apm.battery;

import android.app.Activity;
import android.os.Build;
import com.bytedance.apm.battery.stats.e;
import com.bytedance.apm.battery.stats.f;
import com.bytedance.apm.battery.stats.g;
import com.bytedance.apm.battery.stats.h;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: BatteryCollector.java */
/* loaded from: classes.dex */
public class a extends com.bytedance.apm.perf.a {
    public static final String TAG = "BatteryCollector";
    private static final long h = 10;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, h> f579c;
    private long d;
    private boolean e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f580g;

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return true;
    }

    private a() {
        this.f579c = new ConcurrentHashMap();
        this.d = -1L;
        this.f943a = "battery";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BatteryCollector.java */
    /* renamed from: com.bytedance.apm.battery.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0045a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f581a = new a();

        private C0045a() {
        }
    }

    public static a getInstance() {
        return C0045a.f581a;
    }

    @Override // com.bytedance.apm.perf.a
    public void onInit() {
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 29) {
            return;
        }
        this.e = ActivityLifeObserver.getInstance().isForeground();
        this.d = System.currentTimeMillis();
        com.bytedance.apm.battery.stats.d dVar = new com.bytedance.apm.battery.stats.d();
        g gVar = new g();
        try {
            com.bytedance.apm.battery.hook.b bVar = new com.bytedance.apm.battery.hook.b();
            bVar.addHook("alarm", dVar);
            bVar.addHook(com.bytedance.apm.battery.config.c.BATTERY_POWER_LOCK, gVar);
            bVar.hookService();
            e eVar = new e();
            f fVar = new f();
            this.f579c.put("alarm", dVar);
            this.f579c.put(com.bytedance.apm.battery.config.c.BATTERY_CPU_ACTIVE, eVar);
            this.f579c.put("traffic", fVar);
            this.f579c.put(com.bytedance.apm.battery.config.c.BATTERY_POWER_LOCK, gVar);
            com.bytedance.apm.thread.b.getInstance().addTimeTask(this);
            if (com.bytedance.apm.c.isMainProcess() && e()) {
                com.bytedance.apm.battery.internal.a.getInstance().handleReportAndHandleCache();
            }
        } catch (Exception e) {
            if (com.bytedance.apm.c.isDebugMode()) {
                com.bytedance.apm.logging.e.e(com.bytedance.apm.logging.b.TAG_BATTERY, "hook failed: " + e.getMessage());
            }
            ActivityLifeObserver.getInstance().unregister(this);
            ((IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class)).unregisterConfigListener(this);
        }
    }

    @Override // com.bytedance.apm.perf.a
    protected void a(JSONObject jSONObject) {
        this.f = jSONObject.optLong(p.PERF_BATTERY_RECORD_INTERVAL, 10L);
        int optInt = jSONObject.optInt("enable_upload", 0);
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.e(com.bytedance.apm.logging.b.TAG_BATTERY, "mRecordInterval:" + this.f + ",mBatteryCollectEnabled" + optInt);
        }
        if (optInt <= 0 || this.f <= 0) {
            this.f579c.clear();
            ActivityLifeObserver.getInstance().unregister(this);
            com.bytedance.apm.thread.b.getInstance().removeTimeTask(this);
        }
        boolean z = jSONObject.optInt(p.PERF_BATTERY_TRACE_ENABLE, 0) == 1;
        this.f580g = z;
        if (z) {
            com.bytedance.apm.battery.config.a.setMaxSingleWakeLockHoldTimeMs(jSONObject.optLong(com.bytedance.apm.battery.config.a.KEY_MAX_SINGLE_WAKE_LOCK_HOLD_TIME, 120L) * 1000);
            com.bytedance.apm.battery.config.a.setMaxTotalWakeLockAcquireCount(jSONObject.optInt(com.bytedance.apm.battery.config.a.KEY_MAX_TOTAL_WAKE_LOCK_ACQUIRE_COUNT_10_MINS, 5));
            com.bytedance.apm.battery.config.a.setMaxTotalWakeLockHoldTimeMs(jSONObject.optLong(com.bytedance.apm.battery.config.a.KEY_MAX_TOTAL_WAKE_LOCK_HOLD_TIME_10_MINS, 240L) * 1000);
            com.bytedance.apm.battery.config.a.setMaxWakeUpAlarmInvokeCount(jSONObject.optInt(com.bytedance.apm.battery.config.a.KEY_MAX_WAKE_UP_ALARM_INVOKE_COUNT_10_MINS, 5));
            com.bytedance.apm.battery.config.a.setMaxNormalAlarmInvokeCount(jSONObject.optInt(com.bytedance.apm.battery.config.a.KEY_MAX_NORMAL_ALARM_INVOKE_COUNT_10_MINS, 10));
            com.bytedance.apm.battery.config.a.setMaxSingleLocRequestTimeMs(jSONObject.optLong(com.bytedance.apm.battery.config.a.KEY_MAX_SINGLE_LOC_REQUEST_TIME, 120L) * 1000);
            com.bytedance.apm.battery.config.a.setMaxTotalLocRequestCount(jSONObject.optInt(com.bytedance.apm.battery.config.a.KEY_MAX_TOTAL_LOC_REQUEST_COUNT_10_MINS, 5));
            com.bytedance.apm.battery.config.a.setMaxTotalLocRequestTimeMs(jSONObject.optLong(com.bytedance.apm.battery.config.a.KEY_MAX_TOTAL_LOC_REQUEST_TIME_10_MINS, 240L) * 1000);
        }
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return this.f * 60000;
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.slardar.config.a
    public void onReady() {
        super.onReady();
        com.bytedance.apm.battery.internal.a.getInstance().handleReportAndHandleCache();
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
        super.onBackground(activity);
        h();
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        super.onFront(activity);
        g();
    }

    private void g() {
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "onChangeToFront, record data");
        }
        i();
        Iterator<h> it = this.f579c.values().iterator();
        while (it.hasNext()) {
            it.next().onFront();
        }
        this.e = true;
    }

    private void h() {
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "onChangeToBack, record data");
        }
        i();
        Iterator<h> it = this.f579c.values().iterator();
        while (it.hasNext()) {
            it.next().onBack();
        }
        this.e = false;
    }

    @Override // com.bytedance.apm.perf.a
    public void onStart() {
        if (com.bytedance.apm.c.isDebugMode()) {
            com.bytedance.apm.logging.e.i(com.bytedance.apm.logging.b.TAG_BATTERY, "onTimer record, current is background? : " + ActivityLifeObserver.getInstance().isForeground());
        }
        i();
        Iterator<h> it = this.f579c.values().iterator();
        while (it.hasNext()) {
            it.next().onTimer();
        }
    }

    private void i() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.d != -1) {
            com.bytedance.apm.battery.internal.a.getInstance().setCurrentActivityName(ActivityLifeObserver.getInstance().getTopActivityClassName());
            com.bytedance.apm.battery.internal.a.getInstance().record(new com.bytedance.apm.entity.b(this.e, currentTimeMillis, com.bytedance.apm.battery.config.c.BATTERY_GROUND_RECORD, currentTimeMillis - this.d));
        }
        this.d = currentTimeMillis;
    }

    public Map<String, h> getBatteryStatsMap() {
        return this.f579c;
    }

    public boolean isEnableTrace() {
        return this.f580g;
    }
}
