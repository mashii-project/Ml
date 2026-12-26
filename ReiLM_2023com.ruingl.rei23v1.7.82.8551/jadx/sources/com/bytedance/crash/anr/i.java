package com.bytedance.crash.anr;

import com.bytedance.crash.anr.h;
import com.bytedance.crash.util.q;
import com.bytedance.crash.util.y;
import com.facebook.internal.ServerProtocol;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnrDataCallbackList.java */
/* loaded from: classes.dex */
public class i {
    private List<Pattern> l;

    /* renamed from: b, reason: collision with root package name */
    private final g f1854b = new g();

    /* renamed from: c, reason: collision with root package name */
    private HashMap<String, String> f1855c = new HashMap<>();
    private HashMap<String, String> d = new HashMap<>();
    private HashMap<String, Long> e = new HashMap<>();
    private HashMap<String, Float> f = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private HashMap<String, String> f1856g = new HashMap<>();
    private h.a h = new h.a() { // from class: com.bytedance.crash.anr.i.1
        @Override // com.bytedance.crash.anr.h.a
        public void addResult(String str, String str2) {
            i.this.f1855c.put(str, str2);
        }

        @Override // com.bytedance.crash.anr.h.a
        public void addFeature(String str, String str2) {
            i.this.d.put(str, str2);
        }

        @Override // com.bytedance.crash.anr.h.a
        public void addFeature(String str, long j) {
            i.this.e.put(str, Long.valueOf(j));
        }

        @Override // com.bytedance.crash.anr.h.a
        public void addFeature(String str, float f) {
            i.this.f.put(str, Float.valueOf(f));
        }

        @Override // com.bytedance.crash.anr.h.a
        public void addCustomResult(String str, String str2) {
            i.this.f1856g.put(str, str2);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    final int[] f1853a = {0, 0, 0};
    private String i = "unknown";
    private String j = "unknown";
    private String k = "unknown";

    public void endAll() {
    }

    public void onFindCpuThreadLater(String str, String str2, String str3, float f, float f2) {
    }

    public void onFindCpuThreadLater2(String str, String str2, String str3, float f, float f2) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f1855c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
    }

    public void onFindReason(String str) {
        this.h.addResult("anr_reason", str);
    }

    public void onFindInputTimeoutType(String str) {
        this.h.addResult("input_timeout_type", str);
    }

    public void onFindTag(String str) {
        this.h.addResult("anr_tag", str);
    }

    public void onFindLoad(float f, float f2, float f3) {
        this.h.addResult("load_0", String.valueOf(f));
        this.h.addResult("load_1", String.valueOf(f2));
        this.h.addResult("load_2", String.valueOf(f3));
        this.f1854b.a(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    public void onFindCpuTotalAgo(float f, float f2, float f3, float f4, float f5, float f6, float f7, long j) {
        this.h.addResult("anr_has_ago", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
        this.h.addFeature("cpu_total", f + f2 + f3 + f4 + f5);
        this.h.addFeature("cpu_user", f);
        this.h.addFeature("cpu_kernel", f2);
        this.h.addFeature("cpu_iowait", f3);
        if (j > 0) {
            float f8 = (float) j;
            this.h.addFeature("minor_rate", f6 / f8);
            this.h.addFeature("major_rate", f7 / f8);
        }
        this.f1854b.a(f, f2, f3, f6, f7);
    }

    public void onFindCpuTotalLater(float f, float f2, float f3, float f4, float f5, float f6, float f7, long j) {
        this.h.addFeature("cpu_total", f + f2 + f3 + f4 + f5);
        this.h.addFeature("cpu_user", f);
        this.h.addFeature("cpu_kernel", f2);
        this.h.addFeature("cpu_iowait", f3);
        if (j > 0) {
            float f8 = (float) j;
            this.h.addFeature("minor_rate", f6 / f8);
            this.h.addFeature("major_rate", f7 / f8);
        }
        this.f1854b.a(f, f2, f3, f6, f7);
    }

    public void onFindCpuTotalLater2(float f, float f2, float f3, float f4, float f5, float f6, float f7, long j) {
        this.f1854b.b(f, f2, f3, f6, f7);
    }

    public void onFindCpuAgo(String str, String str2, float f, float f2) {
        float f3 = f + f2;
        if (str2.contains("kworker")) {
            this.f1854b.a(Float.valueOf(f3));
            this.h.addFeature("cpu_kwork", this.f1854b.a().floatValue());
        } else if (str2.contains("kswapd")) {
            this.h.addFeature("cpu_kswapd", f3);
            this.f1854b.c(Float.valueOf(f3));
        } else if (str2.contains("mmcqd")) {
            this.h.addFeature("cpu_mmcqd", f3);
            this.f1854b.b(Float.valueOf(f3));
        } else if (str2.contains("dex2oat")) {
            this.h.addFeature("cpu_dex2oat", f3);
            this.f1854b.a(Integer.valueOf(str).intValue(), Float.valueOf(f3));
        } else if (str2.contains("system_server")) {
            this.h.addFeature("cpu_system_server", f3);
            this.f1854b.d(Float.valueOf(f3));
        } else if (str2.contains("lmkd")) {
            this.h.addFeature("cpu_lmkd", f3);
            this.f1854b.e(Float.valueOf(f3));
        } else if (com.bytedance.crash.util.b.getCurProcessName().equals(str2)) {
            this.h.addFeature("cpu_app_total", f3);
            this.h.addFeature("cpu_app_user", f);
            this.h.addFeature("cpu_app_kernel", f2);
        }
        this.f1854b.c(str2, Integer.valueOf(str).intValue(), Float.valueOf(f3));
    }

    public void onFindCpuProcessLater(String str, String str2, float f, float f2) {
        float f3 = f + f2;
        if (str2.contains("kworker")) {
            this.f1854b.a(Float.valueOf(f3));
            this.h.addFeature("cpu_kwork", this.f1854b.a().floatValue());
        } else if (str2.contains("kswapd")) {
            this.h.addFeature("cpu_kswapd", f3);
            this.f1854b.c(Float.valueOf(f3));
        } else if (str2.contains("mmcqd")) {
            this.h.addFeature("cpu_mmcqd", f3);
            this.f1854b.b(Float.valueOf(f3));
        } else if (str2.contains("dex2oat")) {
            this.h.addFeature("cpu_dex2oat", f3);
            this.f1854b.a(Integer.valueOf(str).intValue(), Float.valueOf(f3));
        } else if (str2.contains("system_server")) {
            this.h.addFeature("cpu_system_server", f3);
            this.f1854b.d(Float.valueOf(f3));
        } else if (str2.contains("lmkd")) {
            this.h.addFeature("cpu_lmkd", f3);
            this.f1854b.e(Float.valueOf(f3));
        } else if (com.bytedance.crash.util.b.getCurProcessName().equals(str2)) {
            this.h.addFeature("cpu_app_total", f3);
            this.h.addFeature("cpu_app_user", f);
            this.h.addFeature("cpu_app_kernel", f2);
        }
        this.f1854b.a(str2, Integer.valueOf(str).intValue(), Float.valueOf(f3));
    }

    public void onFindCpuProcessLater2(String str, String str2, float f, float f2) {
        this.f1854b.b(str2, Integer.valueOf(str).intValue(), Float.valueOf(f + f2));
    }

    public void endFindAnrInfo() {
        this.h.addResult("success_end_anrinfo", ServerProtocol.DIALOG_RETURN_SCOPES_TRUE);
    }

    private boolean a(String str, h.a aVar) {
        String str2;
        if (this.l == null) {
            JSONArray maxUtmThreadIgnore = com.bytedance.crash.runtime.b.getMaxUtmThreadIgnore();
            if (maxUtmThreadIgnore != null) {
                this.l = new LinkedList();
                str2 = maxUtmThreadIgnore.optString(0);
                for (int i = 1; i < maxUtmThreadIgnore.length(); i++) {
                    try {
                        this.l.add(Pattern.compile(maxUtmThreadIgnore.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            } else {
                str2 = "npth_inner_default";
            }
            if (this.l == null) {
                LinkedList linkedList = new LinkedList();
                this.l = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.l.add(Pattern.compile("^default_npth_thread$"));
                this.l.add(Pattern.compile("^RenderThread$"));
                this.l.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
            this.h.addResult("max_utm_thread_version", str2);
        }
        Iterator<Pattern> it = this.l.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public void onFindTraceInfo(String str, String str2, String str3, JSONArray jSONArray, int i, int i2, int i3, long j, long j2, long j3) {
        if (!a(str3, this.h)) {
            int[] iArr = this.f1853a;
            if (i > iArr[0]) {
                iArr[0] = i;
                this.i = str3;
            }
            if (i2 > iArr[1]) {
                iArr[1] = i2;
                this.j = str3;
            }
            int i4 = i + i2;
            if (i4 > iArr[2]) {
                iArr[2] = i4;
                this.k = str3;
            }
        }
        this.f1854b.a(str2, str3, Integer.valueOf(str).intValue(), i + i2, i3, j, j2, j3);
    }

    public void endFindTraceInfo() {
        this.h.addResult("max_utm_thread", this.i);
        this.h.addResult("max_stm_thread", this.j);
        this.h.addResult("max_utm_stm_thread", this.k);
        y.i("AnrDataCallback", "end trace: " + this.k);
        int[] iArr = this.f1853a;
        iArr[2] = 0;
        iArr[1] = 0;
        iArr[0] = 0;
        this.i = "unknown";
        this.j = "unknown";
        this.k = "unknown";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        for (Map.Entry<String, String> entry : this.f1855c.entrySet()) {
            q.jsonPutWithCatch(jSONObject, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(JSONObject jSONObject) {
        for (Map.Entry<String, String> entry : this.d.entrySet()) {
            q.jsonPutWithCatch(jSONObject, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(JSONObject jSONObject) {
        for (Map.Entry<String, Long> entry : this.e.entrySet()) {
            q.jsonPutWithCatch(jSONObject, entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, Float> entry2 : this.f.entrySet()) {
            q.jsonPutWithCatch(jSONObject, entry2.getKey(), entry2.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(JSONObject jSONObject) {
        for (Map.Entry<String, String> entry : this.f1856g.entrySet()) {
            q.jsonPutWithCatch(jSONObject, entry.getKey(), entry.getValue());
        }
    }

    public String getTopProcessName() {
        return this.f1854b.getTopProcessName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject b() {
        return this.f1854b.getAnrAtribution();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        this.f1854b.setCurProcessName(str, str2);
    }
}
