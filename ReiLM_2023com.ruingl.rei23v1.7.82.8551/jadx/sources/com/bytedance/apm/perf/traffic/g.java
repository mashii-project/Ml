package com.bytedance.apm.perf.traffic;

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.apm.constant.p;
import com.bytedance.apm.l;
import com.bytedance.apm.perf.traffic.b;
import com.bytedance.apm.util.ak;
import com.bytedance.apm.util.v;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TrafficCollector.java */
/* loaded from: classes.dex */
public class g extends com.bytedance.apm.perf.a {

    /* renamed from: c, reason: collision with root package name */
    private static final String f1030c = "TrafficCollector";
    private static final int d = -1;
    private static int n = 0;
    private static int o = 1;
    private static int p = 2;
    private static String r = "bg_never_front";
    private long e;
    private long f;

    /* renamed from: g, reason: collision with root package name */
    private long f1031g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private int q;
    private long s;
    private Map<String, v<Long, Long>> t;
    private long u;
    private h v;

    public static void setCallback(com.bytedance.apm.listener.f fVar) {
    }

    @Override // com.bytedance.apm.perf.a
    protected boolean a() {
        return true;
    }

    @Override // com.bytedance.apm.perf.a
    protected long b() {
        return 600000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TrafficCollector.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final g f1037a = new g();

        private a() {
        }
    }

    public static g getInstance() {
        return a.f1037a;
    }

    private g() {
        this.e = 500000000L;
        this.f = 1L;
        this.f1031g = -1L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.m = 0L;
        this.q = n;
        this.f943a = "traffic";
        h hVar = h.getInstance();
        this.v = hVar;
        hVar.a(f());
    }

    public synchronized void startMetric(final String str, final boolean z) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.traffic.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (g.this.t == null) {
                    g.this.t = new HashMap();
                }
                g.this.t.put(str, new v(Long.valueOf(System.currentTimeMillis()), Long.valueOf(g.this.v.getTotalBytes())));
                if (z) {
                    b.getInstance().initCustomMetricBizTrafficStats(str);
                }
            }
        });
    }

    public synchronized void stopMetric(final String str) {
        com.bytedance.apm.thread.b.getInstance().post(new Runnable() { // from class: com.bytedance.apm.perf.traffic.g.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (g.this.t == null || !g.this.t.containsKey(str)) {
                    return;
                }
                long longValue = ((Long) ((v) g.this.t.get(str)).first).longValue();
                long totalBytes = g.this.v.getTotalBytes() - ((Long) ((v) g.this.t.get(str)).second).longValue();
                g.this.t.remove(str);
                if (totalBytes < 0) {
                    b.getInstance().clearCustomMetricStats(str);
                    return;
                }
                Map<String, b.a> customMetricBizStats = b.getInstance().getCustomMetricBizStats(str);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_INIT_TIME, longValue);
                    jSONObject.put(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_ACCU_TIME, System.currentTimeMillis());
                    if (customMetricBizStats != null && customMetricBizStats.size() > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        try {
                            Iterator<Map.Entry<String, b.a>> it = customMetricBizStats.entrySet().iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next().getValue().toJSONObject());
                            }
                            jSONObject2.put("usage", jSONArray);
                            jSONObject.put("detail", jSONObject2);
                        } catch (JSONException unused) {
                        }
                    }
                    b.getInstance().clearCustomMetricStats(str);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(str, totalBytes);
                    com.bytedance.apm.data.type.f fVar = new com.bytedance.apm.data.type.f();
                    fVar.serviceName(g.this.f943a).extraValues(jSONObject3).extraLog(jSONObject);
                    g.this.a(fVar);
                } catch (JSONException e) {
                    l.getInstance().ensureNotReachHere(e, "apm_error");
                }
            }
        });
    }

    @Override // com.bytedance.apm.perf.a
    protected void onInit() {
        g gVar;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2 = com.bytedance.apm.c.getContext().getSharedPreferences(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC, 0);
        long j = sharedPreferences2.getLong("init", -1L);
        long j2 = sharedPreferences2.getLong(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_INIT_TIME, 0L);
        if (j > -1) {
            long j3 = sharedPreferences2.getLong("usage", 0L);
            long j4 = sharedPreferences2.getLong(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_ACCU_TIME, 0L);
            long j5 = j3 - j;
            if (j5 > 0) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_TOTAL, j5);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_TOTAL_DURATION, ((j4 - j2) / 1000) / 60);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_INIT_TIME, j2);
                    jSONObject3.put(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_ACCU_TIME, j4);
                    sharedPreferences = sharedPreferences2;
                    try {
                        jSONObject3.put(com.bytedance.apm.perf.traffic.a.KEY_BIZ_STATS, sharedPreferences.getLong(com.bytedance.apm.perf.traffic.a.KEY_BIZ_STATS, 0L));
                        jSONObject3.put("init", j);
                        jSONObject3.put("usage", j3);
                        String string = sharedPreferences.getString(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_BIZ_RECORD_JSON, "");
                        if (string != "") {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("usage", new JSONArray(string));
                            jSONObject3.put("detail", jSONObject4);
                        }
                        com.bytedance.apm.data.type.f fVar = new com.bytedance.apm.data.type.f();
                        gVar = this;
                        try {
                            fVar.serviceName(gVar.f943a).extraValues(jSONObject).extraStatus(jSONObject2).extraLog(jSONObject3);
                            gVar.a(fVar);
                        } catch (JSONException unused) {
                        }
                    } catch (JSONException unused2) {
                        gVar = this;
                    }
                } catch (JSONException unused3) {
                }
            }
            gVar = this;
            sharedPreferences = sharedPreferences2;
        } else {
            gVar = this;
            sharedPreferences = sharedPreferences2;
        }
        gVar.m = gVar.v.getTotalBytes();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putLong("init", gVar.m);
        edit.putLong(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_INIT_TIME, System.currentTimeMillis());
        edit.putLong("usage", 0L);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ea A[LOOP:2: B:68:0x02e4->B:70:0x02ea, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0310  */
    @Override // com.bytedance.apm.perf.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        long j;
        String str;
        SharedPreferences.Editor edit;
        Map<String, b.a> totalBizTraffic;
        Iterator<Map.Entry<String, b.a>> it;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        List<i> sortedList;
        super.onStart();
        if (!f()) {
            r = com.bytedance.apm.perf.traffic.a.VALUE_TRAFFIC_STATUS_BG;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long totalBytes = this.v.getTotalBytes();
        long mobileBackBytes = this.v.getMobileBackBytes();
        long mobileFrontBytes = this.v.getMobileFrontBytes();
        long wifiBackBytes = this.v.getWifiBackBytes();
        long wifiFrontBytes = this.v.getWifiFrontBytes();
        String str2 = com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_ACCU_TIME;
        if (this.f1031g == -1) {
            this.f1031g = totalBytes;
            this.h = mobileBackBytes;
            this.i = mobileFrontBytes;
            this.j = wifiBackBytes;
            this.k = wifiFrontBytes;
            this.l = currentTimeMillis;
            return;
        }
        JSONArray jSONArray = new JSONArray();
        long j2 = totalBytes - this.f1031g;
        long j3 = mobileBackBytes - this.h;
        long j4 = mobileFrontBytes - this.i;
        long j5 = wifiBackBytes - this.j;
        long j6 = wifiFrontBytes - this.k;
        long j7 = this.e;
        if (j7 > 0 && j2 > j7) {
            jSONArray.put(com.bytedance.apm.perf.traffic.a.EXCEPTION_TOTAL_USAGE);
        } else {
            long j8 = this.f;
            if (j8 > 0 && j3 + j5 > j8) {
                if (TextUtils.equals(r, com.bytedance.apm.perf.traffic.a.VALUE_TRAFFIC_STATUS_BG_NEVER_FRONT)) {
                    jSONArray.put(com.bytedance.apm.perf.traffic.a.EXCEPTION_NEVER_FRONT_TOTAL_USAGE);
                } else {
                    jSONArray.put(com.bytedance.apm.perf.traffic.a.EXCEPTION_BG_TOTAL_USAGE);
                }
            }
        }
        ak<i> topPathTraffic = b.getInstance().getTopPathTraffic();
        if (topPathTraffic != null && topPathTraffic.size() > 0) {
            jSONArray.put(com.bytedance.apm.perf.traffic.a.EXCEPTION_LARGE_REQUEST);
        }
        if (d.getInstance().getMaxFreq() > this.s) {
            jSONArray.put(com.bytedance.apm.perf.traffic.a.EXCEPTION_HIGH_FREQ);
        }
        long j9 = totalBytes;
        this.f1031g = j9;
        this.k = wifiFrontBytes;
        this.j = wifiBackBytes;
        this.h = mobileBackBytes;
        this.i = mobileFrontBytes;
        JSONObject jSONObject4 = new JSONObject();
        Map<String, b.a> bizTraffic = b.getInstance().getBizTraffic();
        if (bizTraffic != null && bizTraffic.size() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            try {
                Iterator<Map.Entry<String, b.a>> it2 = bizTraffic.entrySet().iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next().getValue().toJSONObject());
                }
                jSONObject4.put("usage", jSONArray2);
            } catch (JSONException unused) {
            }
        }
        try {
            jSONObject = new JSONObject();
            jSONObject.put(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_PERIOD, j2);
            jSONObject.put("mobile_back", j3);
            jSONObject.put("mobile_front", j4);
            jSONObject.put("wifi_back", j5);
            jSONObject.put("wifi_front", j6);
            jSONObject2 = new JSONObject();
            com.bytedance.apm.data.type.f fVar = new com.bytedance.apm.data.type.f();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("detail", jSONObject4);
            long bizIntervalTotalBytes = b.getInstance().getBizIntervalTotalBytes();
            str = com.bytedance.apm.perf.traffic.a.KEY_BIZ_STATS;
            try {
                jSONObject5.put(str, bizIntervalTotalBytes);
                jSONObject5.put(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC_INIT_TIME, this.l);
                try {
                    jSONObject5.put(str2, currentTimeMillis);
                    str2 = str2;
                    fVar.serviceName(this.f943a).extraStatus(jSONObject2).extraValues(jSONObject).extraLog(jSONObject5);
                    a(fVar);
                    this.l = currentTimeMillis;
                } catch (JSONException unused2) {
                    j = j9;
                    str2 = str2;
                }
            } catch (JSONException unused3) {
            }
        } catch (JSONException unused4) {
            j = j9;
            str = com.bytedance.apm.perf.traffic.a.KEY_BIZ_STATS;
        }
        if (jSONArray.length() > 0) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("exception", true);
            jSONObject6.put(com.bytedance.apm.perf.traffic.a.KEY_EXCEPTION_TYPE, jSONArray);
            Map<String, i> highFreqMap = d.getInstance().getHighFreqMap();
            if (highFreqMap != null) {
                Iterator<Map.Entry<String, i>> it3 = highFreqMap.entrySet().iterator();
                JSONArray jSONArray3 = new JSONArray();
                while (it3.hasNext()) {
                    Map.Entry<String, i> next = it3.next();
                    Iterator<Map.Entry<String, i>> it4 = it3;
                    j = j9;
                    JSONObject jSONObject7 = jSONObject2;
                    try {
                        if (next.getValue().requestCount > this.s) {
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("path", next.getValue().path);
                            jSONObject8.put(com.bytedance.apm.perf.traffic.a.KEY_FREQ, next.getValue().requestCount);
                            jSONObject8.put(com.bytedance.apm.perf.traffic.a.KEY_BIZ, next.getValue().clientType);
                            jSONArray3.put(jSONObject8);
                        }
                        jSONObject2 = jSONObject7;
                        it3 = it4;
                        j9 = j;
                    } catch (JSONException unused5) {
                    }
                }
                jSONObject3 = jSONObject2;
                j = j9;
                jSONObject4.put(com.bytedance.apm.perf.traffic.a.KEY_HIGH_FREQ, jSONArray3);
            } else {
                jSONObject3 = jSONObject2;
                j = j9;
            }
            if (topPathTraffic != null && (sortedList = topPathTraffic.sortedList()) != null && sortedList.size() > 0) {
                JSONArray jSONArray4 = new JSONArray();
                for (i iVar : sortedList) {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("path", iVar.path);
                    jSONObject9.put("usage", iVar.trafficBytes);
                    jSONObject9.put(com.bytedance.apm.perf.traffic.a.KEY_BIZ, iVar.clientType);
                    jSONArray4.put(jSONObject9);
                }
                jSONObject4.put(com.bytedance.apm.perf.traffic.a.KEY_LARGE_USAGE, jSONArray4);
            }
            jSONObject6.put("detail", jSONObject4);
            jSONObject6.put(str, b.getInstance().getBizIntervalTotalBytes());
            com.bytedance.apm.data.type.f fVar2 = new com.bytedance.apm.data.type.f();
            fVar2.serviceName(this.f943a).extraStatus(jSONObject3).extraValues(jSONObject).extraLog(jSONObject6);
            a(fVar2);
            edit = com.bytedance.apm.c.getContext().getSharedPreferences(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC, 0).edit();
            long j10 = j;
            edit.putLong("usage", j10);
            long bizIntervalTotalBytes2 = this.u + b.getInstance().getBizIntervalTotalBytes();
            this.u = bizIntervalTotalBytes2;
            edit.putLong(str, bizIntervalTotalBytes2);
            edit.putLong(str2, System.currentTimeMillis());
            totalBizTraffic = b.getInstance().getTotalBizTraffic();
            if (totalBizTraffic != null && totalBizTraffic.size() > 0) {
                JSONArray jSONArray5 = new JSONArray();
                it = totalBizTraffic.entrySet().iterator();
                while (it.hasNext()) {
                    jSONArray5.put(it.next().getValue().toJSONObject());
                }
                edit.putString(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_BIZ_RECORD_JSON, jSONArray5.toString());
            }
            edit.apply();
            if (com.bytedance.apm.c.isDebugMode()) {
                Log.d(f1030c, "traffic since app boot: " + (j10 - this.m));
                Log.d(f1030c, "traffic stats from biz (include ttnet/ok/httpurl plus trafficStats): " + b.getInstance().getBizIntervalTotalBytes());
            }
            b.getInstance().clear();
            d.getInstance().clear();
        }
        j = j9;
        edit = com.bytedance.apm.c.getContext().getSharedPreferences(com.bytedance.apm.perf.traffic.a.SP_TRAFFIC, 0).edit();
        long j102 = j;
        edit.putLong("usage", j102);
        long bizIntervalTotalBytes22 = this.u + b.getInstance().getBizIntervalTotalBytes();
        this.u = bizIntervalTotalBytes22;
        edit.putLong(str, bizIntervalTotalBytes22);
        edit.putLong(str2, System.currentTimeMillis());
        totalBizTraffic = b.getInstance().getTotalBizTraffic();
        if (totalBizTraffic != null) {
            JSONArray jSONArray52 = new JSONArray();
            it = totalBizTraffic.entrySet().iterator();
            while (it.hasNext()) {
            }
            edit.putString(com.bytedance.apm.perf.traffic.a.KEY_TRAFFIC_BIZ_RECORD_JSON, jSONArray52.toString());
        }
        edit.apply();
        if (com.bytedance.apm.c.isDebugMode()) {
        }
        b.getInstance().clear();
        d.getInstance().clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.apm.perf.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        if (jSONObject.optInt(p.PERF_TRAFFIC_CAUSE_ANALYSIS_ENABLE, 0) == 1) {
            b.getInstance().start();
            this.e = jSONObject.optInt(p.PERF_TRAFFIC_EXCEPTION_THRESHOLD_10_MINUTES_MB, 500) * 1000 * 1000;
            this.f = jSONObject.optInt(p.PERF_TRAFFIC_EXCEPTION_THRESHOLD_10_MINUTES_BG_MB, 500) * 1000 * 1000;
            this.s = jSONObject.optInt(p.PERF_TRAFFIC_EXCEPTION_HIGH_FREQ_THRESHOLD, 200);
            b.getInstance().setSingleRequestTrafficThresholdBytes(jSONObject.optDouble(p.PERF_TRAFFIC_EXCEPTION_LARGE_USAGE_THRESHOLD_MB, 10.0d) * 1000.0d * 1000.0d);
        }
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        super.onFront(activity);
        r = com.bytedance.apm.perf.traffic.a.VALUE_TRAFFIC_STATUS_BG;
        this.v.a(false);
    }

    @Override // com.bytedance.apm.perf.a, com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
        super.onBackground(activity);
        this.v.a(true);
    }
}
