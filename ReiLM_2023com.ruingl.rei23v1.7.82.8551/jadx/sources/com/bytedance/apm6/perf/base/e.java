package com.bytedance.apm6.perf.base;

import android.os.Debug;
import android.text.TextUtils;
import com.bytedance.apm6.util.g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PerfFilterManager.java */
/* loaded from: classes.dex */
public class e implements com.bytedance.apm6.service.perf.b {

    /* renamed from: g, reason: collision with root package name */
    private static volatile e f1552g;

    /* renamed from: a, reason: collision with root package name */
    private CopyOnWriteArraySet<String> f1553a = new CopyOnWriteArraySet<>();

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, String> f1554b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private long f1555c;
    private boolean d;
    private long e;
    private long f;

    private e() {
    }

    public static e getInstance() {
        if (f1552g == null) {
            synchronized (e.class) {
                if (f1552g == null) {
                    f1552g = new e();
                }
            }
        }
        return f1552g;
    }

    @Override // com.bytedance.apm6.service.perf.b
    public void startScene(String str) {
        this.f1553a.add(str);
    }

    @Override // com.bytedance.apm6.service.perf.b
    public void stopScene(String str) {
        this.f1553a.remove(str);
    }

    @Override // com.bytedance.apm6.service.perf.b
    public void addPerfTag(String str, String str2) {
        this.f1554b.put(str, str2);
    }

    @Override // com.bytedance.apm6.service.perf.b
    public String getSceneString() {
        String arrayToString = g.arrayToString(this.f1553a.toArray(), "#");
        if (!TextUtils.isEmpty(arrayToString)) {
            return arrayToString;
        }
        com.bytedance.apm6.service.lifecycle.a aVar = (com.bytedance.apm6.service.lifecycle.a) com.bytedance.apm6.service.d.getService(com.bytedance.apm6.service.lifecycle.a.class);
        return aVar != null ? aVar.getTopActivityClassName() : "";
    }

    @Override // com.bytedance.apm6.service.perf.b
    public JSONObject getPerfFiltersJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.f1554b.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject getPerfFiltersJson(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.f1554b.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            if (z) {
                com.bytedance.apm.util.g.getInstance().addRealTimeDeviceInfo(jSONObject);
                com.bytedance.apm.util.g.getInstance().addConstantDeviceInfo(jSONObject);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.apm6.service.perf.b
    public CopyOnWriteArraySet<String> getSceneSet() {
        return this.f1553a;
    }

    @Override // com.bytedance.apm6.service.perf.b
    public ConcurrentHashMap<String, String> getPerfFilters() {
        return this.f1554b;
    }

    @Override // com.bytedance.apm6.service.perf.b
    public void removePerfTag(String str, String str2) {
        this.f1554b.remove(str, str2);
    }

    @Override // com.bytedance.apm6.service.perf.b
    public JSONObject getRealTimeMemInfo() {
        try {
            JSONObject jSONObject = new JSONObject();
            a();
            jSONObject.put("apm_native_heap_size", this.f1555c);
            jSONObject.put("apm_java_heap_leak", this.d);
            jSONObject.put("apm_java_heap_used", this.f);
            jSONObject.put("apm_java_heap_max", this.e);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private void a() {
        this.f1555c = Debug.getNativeHeapAllocatedSize() / 1048576;
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        long j = runtime.totalMemory();
        this.e = maxMemory / 1048576;
        long j2 = j - freeMemory;
        this.f = j2 / 1048576;
        this.d = ((float) j2) > ((float) maxMemory) * 0.95f;
    }
}
