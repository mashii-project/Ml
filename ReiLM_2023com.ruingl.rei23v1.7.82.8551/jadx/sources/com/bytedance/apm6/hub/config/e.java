package com.bytedance.apm6.hub.config;

import com.bytedance.apm.config.h;
import org.json.JSONObject;

/* compiled from: FluencyConfigManager.java */
/* loaded from: classes.dex */
public class e implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final long f1506a = 4000;

    /* renamed from: b, reason: collision with root package name */
    private static final long f1507b = 2500;

    /* renamed from: c, reason: collision with root package name */
    private static final long f1508c = 1000;
    private static final String d = "smooth";
    private static final String e = "block_monitor_mode";
    private static final String f = "block_threshold";

    /* renamed from: g, reason: collision with root package name */
    private static final String f1509g = "serious_block_threshold";
    private static final String h = "enable_gfx_monitor";
    private static final String i = "block_dump_stack_enable";
    private static final String j = "enable_upload";
    private static final String k = "drop_enable_upload";
    private static final String l = "block_enable_upload";
    private static final String m = "serious_block_enable_upload";
    private static final String n = "slow_method_enable_upload";
    private static final String o = "scene_enable_upload";
    private static final String p = "atrace_tag";
    private static final String q = "enable_trace";
    private static final String r = "enable_stack_sampling";
    private static final String s = "drop_threshold";
    private static final String t = "drop_slow_method_switch";
    private com.bytedance.apm.config.g u;

    public e() {
        com.bytedance.apm6.hub.config.internal.b.getInstance().init();
        com.bytedance.apm6.hub.config.internal.b.getInstance().registerConfigListener(new com.bytedance.apm6.hub.config.internal.c() { // from class: com.bytedance.apm6.hub.config.e.1
            @Override // com.bytedance.apm6.hub.config.internal.c
            public void onConfigChanged(JSONObject jSONObject, boolean z) {
                e.this.a(jSONObject, z);
            }
        });
    }

    @Override // com.bytedance.apm.config.h
    public com.bytedance.apm.config.g getConfig() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, boolean z) {
        JSONObject parseData;
        if (jSONObject == null || (parseData = com.bytedance.apm6.perf.base.a.parseData(jSONObject, "smooth")) == null) {
            return;
        }
        this.u = new com.bytedance.apm.config.g();
        this.u.setEnableStackSampling(parseData.optInt("enable_stack_sampling", 0) == 1);
        this.u.setEnableTrace(parseData.optInt("enable_trace", 0) == 1);
        this.u.setAtraceTag(parseData.optLong("atrace_tag", 0L));
        this.u.setBlockDumpStackEnable(parseData.optInt("block_dump_stack_enable", 1) == 1);
        this.u.setEnableGfxMonitor(parseData.optInt("enable_gfx_monitor", 0) == 1);
        this.u.setBlockMonitorMode(parseData.optInt("block_monitor_mode", 1001));
        this.u.setSeriousBlockEnableUpload(parseData.optInt("serious_block_enable_upload", 1) == 1);
        this.u.setSeriousBlockThreshold(parseData.optLong("serious_block_threshold", f1506a));
        this.u.setSlowMethodEnableUpload(parseData.optInt("slow_method_enable_upload", 1) == 1);
        this.u.setDropEnableUpload(parseData.optInt("drop_enable_upload", 1) == 1);
        this.u.setFpsEnableUpload(parseData.optInt("enable_upload", 0) == 1);
        this.u.setBlockThreshold(parseData.optLong("block_threshold", 2500L));
        this.u.setSlowMethodDropThreshold(parseData.optLong("drop_threshold", 1000L));
        this.u.setBlockEnableUpload(parseData.optInt("block_enable_upload", 0) == 1);
        this.u.setDropSlowMethodSwitch(parseData.optBoolean("drop_slow_method_switch", true));
        this.u.setAllowScene(parseData.optJSONObject("scene_enable_upload"));
        com.bytedance.apm.h.getInstance().updateConfig(getConfig());
    }
}
