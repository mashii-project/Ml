package com.bytedance.apm.battery;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import org.json.JSONObject;

/* compiled from: BatteryTemperatureCollector.java */
/* loaded from: classes.dex */
public class c extends com.bytedance.apm.perf.a {

    /* renamed from: c, reason: collision with root package name */
    private static final String f583c = "TemperatureCollector";
    private BroadcastReceiver d;
    private IntentFilter e;
    private boolean f;

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return false;
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return 0L;
    }

    public c() {
        this.f943a = "battery";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f944b = jSONObject.optInt(p.PERF_KEY_BATTERY_TEMPERATURE_ENABLE_UPLOAD, 0) == 1;
    }

    @Override // com.bytedance.apm.perf.a
    protected void onInit() {
        this.d = new BroadcastReceiver() { // from class: com.bytedance.apm.battery.BatteryTemperatureCollector$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                final float intExtra = intent.getIntExtra(com.bytedance.apm.constant.d.MONITOR_TYPE_TEMPERATURE, 0) / 10.0f;
                final float intExtra2 = (intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0) * 100.0f) / intent.getIntExtra("scale", 100);
                final String topActivityClassName = ActivityLifeObserver.getInstance().getTopActivityClassName();
                if (TextUtils.isEmpty(topActivityClassName)) {
                    return;
                }
                com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.battery.BatteryTemperatureCollector$1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(com.bytedance.apm.battery.config.d.KEY_BATTERY_TEMPERATURE, intExtra);
                            jSONObject.put(com.bytedance.apm.battery.config.d.KEY_BATTERY_REMAINING_ENERGY, intExtra2);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("scene", topActivityClassName);
                            com.bytedance.apm.data.pipeline.a.getInstance().handle(new f(com.bytedance.apm.constant.d.MONITOR_TYPE_TEMPERATURE, "", jSONObject, jSONObject2, null));
                            if (com.bytedance.apm.logging.a.isFeedbackALogEnabled()) {
                                com.bytedance.apm.logging.a.feedbackI("TemperatureCollector", jSONObject.toString());
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        };
        this.e = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    }

    private void g() {
        if (this.f) {
            return;
        }
        try {
            com.bytedance.apm.c.getContext().registerReceiver(this.d, this.e);
            this.f = true;
        } catch (Exception unused) {
        }
    }

    private void h() {
        if (this.f) {
            try {
                com.bytedance.apm.c.getContext().unregisterReceiver(this.d);
                this.f = false;
            } catch (Exception unused) {
            }
        }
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
}
