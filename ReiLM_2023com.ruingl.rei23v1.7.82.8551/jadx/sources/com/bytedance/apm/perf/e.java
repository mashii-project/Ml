package com.bytedance.apm.perf;

import com.bytedance.apm.constant.p;
import com.bytedance.apm.util.l;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: PerfConfigManager.java */
/* loaded from: classes.dex */
public class e implements com.bytedance.services.slardar.config.a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f953a = "PerfConfigManager";

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, Boolean> f954b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Boolean> f955c;
    private List<String> d;
    private List<String> e;
    private List<String> f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f956g;
    private volatile JSONObject h;

    @Override // com.bytedance.services.slardar.config.a
    public void onReady() {
    }

    private e() {
        this.f954b = new ConcurrentHashMap();
        this.f955c = new ConcurrentHashMap();
        this.f956g = new HashMap();
        LinkedList linkedList = new LinkedList();
        this.d = linkedList;
        linkedList.addAll(Arrays.asList("battery", p.PERF_KEY_SMOOTH, "cpu", "disk", "memory", "thread", p.PERF_KEY_FD, "page_load", "page_load_trace", "start", "start_trace", "traffic", p.PERF_KEY_UI));
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        arrayList.add("enable_upload");
        this.e.add(p.PERF_SMOOTH_DROP_ENABLE_UPLOAD);
        this.e.add(p.PERF_SMOOTH_SERIOUS_BLOCK_ENABLE_UPLOAD);
        this.e.add(p.PERF_SMOOTH_BLOCK_ENABLE_UPLOAD);
        this.e.add(p.PERF_SMOOTH_SLOW_METHOD_ENABLE_UPLOAD);
        LinkedList linkedList2 = new LinkedList();
        this.f = linkedList2;
        linkedList2.add(p.PERF_KEY_PERF_DATA_COLLECT);
        this.f956g.put("enable_upload", "fps");
        this.f956g.put(p.PERF_SMOOTH_DROP_ENABLE_UPLOAD, "fps_drop");
        this.f956g.put(p.PERF_SMOOTH_BLOCK_ENABLE_UPLOAD, "block_monitor");
        this.f956g.put(p.PERF_SMOOTH_SLOW_METHOD_ENABLE_UPLOAD, "drop_frame_stack");
        this.f956g.put(p.PERF_SMOOTH_SERIOUS_BLOCK_ENABLE_UPLOAD, "serious_block_monitor");
        ((IConfigManager) com.bytedance.news.common.service.manager.e.getService(IConfigManager.class)).registerConfigListener(this);
    }

    public static e getInstance() {
        return a.f957a;
    }

    /* compiled from: PerfConfigManager.java */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final e f957a = new e();

        private a() {
        }
    }

    @Override // com.bytedance.services.slardar.config.a
    public void onRefresh(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return;
        }
        a(jSONObject);
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("performance_modules");
        if (optJSONObject == null) {
            return;
        }
        for (String str : this.d) {
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(str);
            if (p.PERF_KEY_SMOOTH.equals(str)) {
                c(optJSONObject2);
            } else {
                if ("memory".equals(str)) {
                    d(optJSONObject2);
                }
                if ("battery".equals(str)) {
                    e(optJSONObject2);
                }
                if ("cpu".equals(str)) {
                    f(optJSONObject2);
                }
                if ("start_trace".equals(str)) {
                    b(optJSONObject2);
                }
                if (optJSONObject2 != null && optJSONObject2.optInt("enable_upload", 0) == 1) {
                    this.f954b.put(str, true);
                } else {
                    this.f954b.put(str, false);
                }
            }
        }
        this.h = l.optJSONObject(optJSONObject, p.PERF_KEY_SMOOTH, p.PERF_SMOOTH_SCENE_ENABLE_UPLOAD);
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : this.f) {
            try {
                this.f955c.put(str, Boolean.valueOf(jSONObject.optInt(str, 0) == 1));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : this.e) {
            try {
                this.f955c.put(this.f956g.get(str), Boolean.valueOf(jSONObject.optInt(str, 0) == 1));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f955c.put("memory_object_monitor", Boolean.valueOf(jSONObject.optInt("memory_object_monitor", 0) == 1));
    }

    private void e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f955c.put(com.bytedance.apm.constant.d.MONITOR_TYPE_TEMPERATURE, Boolean.valueOf(jSONObject.optInt(p.PERF_KEY_BATTERY_TEMPERATURE_ENABLE_UPLOAD, 0) == 1));
        this.f955c.put("battery_trace", Boolean.valueOf(jSONObject.optInt(p.PERF_BATTERY_EXCEPTION, 0) == 1));
    }

    private void f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f955c.put("cpu_trace", Boolean.valueOf(jSONObject.optInt("exception", 0) == 1));
    }

    public boolean getPerfAllowSwitch(String str) {
        Boolean bool = this.f954b.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean getPerfFpsAllowSwitch(String str, String str2) {
        Boolean bool = this.f955c.get(str);
        return (bool != null && bool.booleanValue()) || (this.h != null && this.h.optInt(str2) == 1);
    }

    public boolean getPerfSecondStageSwitch(String str) {
        Boolean bool = this.f955c.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
