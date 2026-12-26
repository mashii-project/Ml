package com.bytedance.crash.anr;

import androidx.core.app.NotificationCompat;
import com.bytedance.crash.util.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AnrAtribution.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private float f1849a;

    /* renamed from: b, reason: collision with root package name */
    private float f1850b;

    /* renamed from: c, reason: collision with root package name */
    private float f1851c;
    private float d;
    private float e;
    private float f;

    /* renamed from: g, reason: collision with root package name */
    private float f1852g;
    private float h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private String p;
    private String q;
    private JSONArray s;
    private JSONObject t;
    private JSONObject u;
    private JSONObject w;
    private JSONArray x;
    private float y;
    private int r = -1;
    private JSONObject v = null;
    private final int z = 1000;
    private int A = -1;
    private final long B = 100;

    private int b() {
        if (this.A == -1) {
            this.A = com.bytedance.crash.runtime.b.anrAtributeLongMessageTime(1000);
        }
        return this.A;
    }

    public JSONObject getAnrAtribution() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("kswapd", this.f1849a);
            jSONObject2.put("mmcqd", this.f1850b);
            jSONObject2.put("kwork", this.f1851c);
            jSONObject2.put("system_server", this.d);
            jSONObject2.put("lmkd", this.e);
            jSONObject2.put("user", this.f);
            jSONObject2.put(NotificationCompat.CATEGORY_SYSTEM, this.f1852g);
            jSONObject2.put("iowait", this.h);
            jSONObject2.put("minor", this.i);
            jSONObject2.put("major", this.j);
            jSONObject2.put("user2", this.k);
            jSONObject2.put("sys2", this.l);
            jSONObject2.put("iowait2", this.m);
            jSONObject2.put("minor2", this.n);
            jSONObject2.put("major2", this.o);
            jSONObject2.put("process_name", this.p);
            jSONObject2.put("top_cpu_process_name", this.q);
            jSONObject2.put("top_cpu_process_is_anrapp", this.r);
            jSONObject2.put("load", this.s);
            jSONObject2.put("before_cpu_list", this.t);
            jSONObject2.put("after_cpu_list", this.u);
            jSONObject2.put("cpu_thread_list", this.w);
            jSONObject2.put("dex2oat", this.x);
            jSONObject2.put("main_thread_cpu", this.y);
            jSONObject.put("cpu", jSONObject2);
        } catch (Throwable unused) {
        }
        reset();
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float f2, float f3, float f4, float f5) {
        this.f = f;
        this.f1852g = f2;
        this.h = f3;
        this.i = f4;
        this.j = f5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(float f, float f2, float f3, float f4, float f5) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = f4;
        this.o = f5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Float f) {
        this.f1851c += f.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Float a() {
        return Float.valueOf(this.f1851c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Float f) {
        this.f1850b = f.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Float f) {
        this.f1849a = f.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Float f) {
        this.d = f.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Float f) {
        this.e = f.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, Float f) {
        if (this.x == null) {
            this.x = new JSONArray();
        }
        this.x.put(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, int i, int i2, int i3, long j, long j2, long j3) {
        if (this.w == null) {
            this.w = new JSONObject();
        }
        if ("main".equals(str2)) {
            this.y = i2;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("thread_name", str2);
            jSONObject.put("cpu", i2);
            jSONObject.put("nice", i3);
            jSONObject.put("runTime", j);
            jSONObject.put("waitTime", j2);
            jSONObject.put("switchCount", j3);
            this.w.put(String.valueOf(i), jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, int i, Float f) {
        if (this.u == null) {
            this.u = new JSONObject();
        }
        if (this.r == -1) {
            this.r = str.equals(this.p) ? 1 : 0;
            this.q = str;
        }
        q.jsonPutWithCatch(this.u, String.valueOf(i), q.jsonPutWithCatch(q.jsonPutWithCatch(new JSONObject(), "process_name", str), "cpu", f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, int i, Float f) {
        if (this.v == null) {
            this.v = new JSONObject();
        }
        try {
            this.v.put(String.valueOf(i), new JSONObject().put("process_name", str).put("cpu", f));
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String str, int i, Float f) {
        if (this.t == null) {
            this.t = new JSONObject();
        }
        if (this.r == -1) {
            this.r = str.equals(this.p) ? 1 : 0;
            this.q = str;
        }
        q.jsonPutWithCatch(this.t, String.valueOf(i), q.jsonPutWithCatch(q.jsonPutWithCatch(new JSONObject(), "process_name", str), "cpu", f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Float f, Float f2, Float f3) {
        JSONArray jSONArray = new JSONArray();
        this.s = jSONArray;
        jSONArray.put(f);
        this.s.put(f2);
        this.s.put(f3);
    }

    public void setCurProcessName(String str, String str2) {
        this.p = str;
    }

    public String getTopProcessName() {
        String str = this.q;
        return str != null ? str : "";
    }

    public void reset() {
        this.f1851c = 0.0f;
        this.f1849a = 0.0f;
        this.f1850b = 0.0f;
        this.f1851c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 0.0f;
        this.f1852g = 0.0f;
        this.h = 0.0f;
        this.r = -1;
        this.q = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.w = null;
        this.x = null;
        this.y = 0.0f;
    }
}
