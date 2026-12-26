package com.bytedance.apm6.hub.config;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: CpuOnlineConfigManager.java */
/* loaded from: classes.dex */
public class b implements com.bytedance.apm6.cpu.config.b {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1493a = "cpu";

    /* renamed from: b, reason: collision with root package name */
    private static final String f1494b = "enable_upload";

    /* renamed from: c, reason: collision with root package name */
    private static final String f1495c = "front_collect_interval";
    private static final String d = "back_collect_interval";
    private static final String e = "monitor_interval";
    private static final String f = "main_thread_collect_enabled";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1496g = "exception_collect_all_process";
    private static final String h = "exception_process_back_max_speed";
    private static final String i = "exception_process_fore_max_speed";
    private static final String j = "exception_thread_max_usage";
    private static final String k = "exception_switch";
    private static final String l = "exception_fore_max_speed_scene";
    private static final String m = "exception_back_max_speed_scene";
    private com.bytedance.apm6.cpu.config.a n;
    private com.bytedance.apm6.cpu.config.c o;

    public b() {
        com.bytedance.apm6.hub.config.internal.b.getInstance().init();
        com.bytedance.apm6.hub.config.internal.b.getInstance().registerConfigListener(new com.bytedance.apm6.hub.config.internal.c() { // from class: com.bytedance.apm6.hub.config.b.1
            @Override // com.bytedance.apm6.hub.config.internal.c
            public void onConfigChanged(JSONObject jSONObject, boolean z) {
                b.this.a(jSONObject, z);
            }
        });
    }

    @Override // com.bytedance.apm6.cpu.config.b
    public com.bytedance.apm6.cpu.config.a getConfig() {
        return this.n;
    }

    @Override // com.bytedance.apm6.cpu.config.b
    public com.bytedance.apm6.cpu.config.c getExceptionConfig() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        JSONObject parseData = com.bytedance.apm6.perf.base.a.parseData(jSONObject, "cpu");
        if (parseData != null) {
            this.n = new com.bytedance.apm6.cpu.config.a();
            this.n.setEnableUpload(parseData.optInt("enable_upload", 0) == 1);
            long optLong = parseData.optLong(f1495c, 0L);
            if (optLong > 0) {
                this.n.setFrontCollectInterval(optLong);
            }
            long optLong2 = parseData.optLong(d, 0L);
            if (optLong2 > 0) {
                this.n.setBackCollectInterval(optLong2);
            }
            long optLong3 = parseData.optLong("monitor_interval", 0L);
            if (optLong3 > 0) {
                this.n.setMonitorInterval(optLong3);
            }
            this.o = new com.bytedance.apm6.cpu.config.c();
            this.o.setOpen(parseData.optInt(k, 0) == 1);
            double optDouble = parseData.optDouble(h, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            if (optDouble > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this.o.setMaxProcessBackCpuSpeed(optDouble);
            }
            double optDouble2 = parseData.optDouble(i, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            if (optDouble2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this.o.setMaxProcessForeCpuSpeed(optDouble2);
            }
            this.o.setCollectMainThread(parseData.optInt("main_thread_collect_enabled", 0) == 1);
            this.o.setCollectAllProcess(parseData.optInt(f1496g, 0) == 1);
            double optDouble3 = parseData.optDouble(j, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            if (optDouble3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                this.o.setMaxThreadCpuRate(optDouble3);
            }
            JSONObject optJSONObject = parseData.optJSONObject(l);
            HashMap hashMap = new HashMap();
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    double optDouble4 = optJSONObject.optDouble(next, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    if (optDouble4 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        hashMap.put(next, Double.valueOf(optDouble4));
                    }
                }
            }
            this.o.setForeSceneMaxSpeedMap(hashMap);
            JSONObject optJSONObject2 = parseData.optJSONObject(m);
            HashMap hashMap2 = new HashMap();
            if (optJSONObject2 != null) {
                Iterator<String> keys2 = optJSONObject2.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    double optDouble5 = optJSONObject2.optDouble(next2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                    if (optDouble5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        hashMap2.put(next2, Double.valueOf(optDouble5));
                    }
                }
            }
            this.o.setBackSceneMaxSpeedMap(hashMap2);
        }
        com.bytedance.apm6.util.log.b.d(com.bytedance.apm6.cpu.d.TAG, getConfig() + " " + getExceptionConfig());
        com.bytedance.apm6.cpu.collect.b.getInstance().updateConfig(getConfig());
        com.bytedance.apm6.cpu.exception.c.getInstance().updateConfig(getExceptionConfig());
    }
}
